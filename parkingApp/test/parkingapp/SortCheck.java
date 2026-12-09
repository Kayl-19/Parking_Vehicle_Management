package parkingapp;

/**
 * Plain-Java console check for VehicleSorter (insertion sort).
 *
 * Compile: javac -d out parkingApp/src/parkingapp/ParkingData.java parkingApp/test/parkingapp/SortCheck.java
 * Run:     java -cp out parkingapp.SortCheck
 */
public class SortCheck {

    private static int failures = 0;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) {
            failures++;
        }
    }

    private static Vehicle[] sample() {
        Vehicle a = new Car("XYZ-1", "Mark", "C-09", "");
        Vehicle b = new Motorcycle("ABC-2", "john", "A-01", "");
        Vehicle c = new Car("MMM-3", "Jane", "B-12", "");
        a.setEntryTime(3000);
        b.setEntryTime(1000);
        c.setEntryTime(2000);
        return new Vehicle[]{a, b, c};
    }

    public static void main(String[] args) {
        Vehicle[] v = sample();
        Vehicle[] r = VehicleSorter.insertionSort(v, VehicleSorter.PLATE, true);
        check("plate ascending", r[0].getPlateNumber().equals("ABC-2") && r[2].getPlateNumber().equals("XYZ-1"));
        r = VehicleSorter.insertionSort(v, VehicleSorter.PLATE, false);
        check("plate descending", r[0].getPlateNumber().equals("XYZ-1") && r[2].getPlateNumber().equals("ABC-2"));
        r = VehicleSorter.insertionSort(v, VehicleSorter.OWNER, true);
        check("owner ascending ignores case", r[0].getOwnerName().equals("Jane") && r[1].getOwnerName().equals("john"));
        r = VehicleSorter.insertionSort(v, VehicleSorter.SPOT, true);
        check("spot ascending", r[0].getSpotId().equals("A-01") && r[2].getSpotId().equals("C-09"));
        r = VehicleSorter.insertionSort(v, VehicleSorter.ENTRY, true);
        check("entry time ascending (numeric)", r[0].getEntryTime() == 1000 && r[2].getEntryTime() == 3000);
        r = VehicleSorter.insertionSort(v, VehicleSorter.TYPE, true);
        check("type: Car before Motorcycle, equal types keep parked order",
                r[0].getPlateNumber().equals("XYZ-1") && r[1].getPlateNumber().equals("MMM-3")
                && r[2].getPlateNumber().equals("ABC-2"));
        check("original array not changed", v[0].getPlateNumber().equals("XYZ-1"));
        check("empty array", VehicleSorter.insertionSort(new Vehicle[0], VehicleSorter.PLATE, true).length == 0);

        System.out.println(failures == 0 ? "\nAll checks passed." : "\n" + failures + " check(s) FAILED.");
        System.exit(failures == 0 ? 0 : 1);
    }
}
