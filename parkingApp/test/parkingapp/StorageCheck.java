package parkingapp;

import java.io.File;

/**
 * Plain-Java console check for ParkingStorage, ParkingLot and findBySpot.
 *
 * Compile: javac -d out parkingApp/src/parkingapp/ParkingData.java parkingApp/test/parkingapp/StorageCheck.java
 * Run:     java -cp out parkingapp.StorageCheck
 */
public class StorageCheck {

    private static int failures = 0;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) {
            failures++;
        }
    }

    public static void main(String[] args) throws Exception {
        CustomDoublyLinkedList parked = new CustomDoublyLinkedList();
        parked.add(new Car("ABC-1234", "Doe, John", "A-01", "Sedan \"blue\""));
        parked.add(new CustomVehicle("TRK-5555", "Mark", "C-09", "Truck", "N/A"));

        Vehicle gone = new Motorcycle("XYZ-9876", "Jane", "B-12", "150cc");
        gone.setEntryTime(1000000L);
        gone.recordExit(1000000L + 45 * 60000L, 30.0);
        CustomDoublyLinkedList history = new CustomDoublyLinkedList();
        history.add(gone);

        check("findBySpot is case-insensitive", parked.findBySpot("a-01") != null
                && parked.findBySpot("a-01").getPlateNumber().equals("ABC-1234"));
        check("findBySpot returns null for a free spot", parked.findBySpot("Z-99") == null);
        check("lot is not full below the limit", !ParkingLot.isFull(ParkingLot.MAX_SLOTS - 1));
        check("lot is full at the limit", ParkingLot.isFull(ParkingLot.MAX_SLOTS));

        File file = File.createTempFile("parking", ".csv");
        file.deleteOnExit();
        ParkingStorage.save(file, parked.toArray(), history.toArray());

        CustomDoublyLinkedList parked2 = new CustomDoublyLinkedList();
        CustomDoublyLinkedList history2 = new CustomDoublyLinkedList();
        ParkingStorage.load(file, parked2, history2);

        check("parked vehicles are restored", parked2.getSize() == 2 && history2.getSize() == 1);
        Vehicle car = parked2.findByPlate("ABC-1234");
        check("commas and quotes survive the round trip", car != null
                && car.getOwnerName().equals("Doe, John") && car.getNotes().equals("Sedan \"blue\""));
        check("custom type is restored", parked2.findByPlate("TRK-5555").getVehicleType().equals("Truck"));
        check("entry time is restored", car.getEntryTime() == parked.findByPlate("ABC-1234").getEntryTime());
        Vehicle h = history2.findByPlate("XYZ-9876");
        check("history keeps exit time and fee", h != null && !h.isParked()
                && h.getFee() == 30.0 && h.getExitTime() == 1000000L + 45 * 60000L);

        System.out.println(failures == 0 ? "ALL CHECKS PASSED" : failures + " CHECK(S) FAILED");
        System.exit(failures == 0 ? 0 : 1);
    }
}
