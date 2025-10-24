public class Exercise2 {
    public int floors;
    public double area;
    public int occupants;

    
    public double areaPerPerson() {
        if (occupants == 0)
            return 0;
        return area / occupants;
    }

    
    public static void main(String[] args) {
        Exercise2 house = new Exercise2();
        house.floors = 2;
        house.area = 2500.0;
        house.occupants = 5;

        Exercise2 office = new Exercise2();
        office.floors = 5;
        office.area = 10000.0;
        office.occupants = 50;

        System.out.println("House Area per Person: " + house.areaPerPerson());
        System.out.println("Office Area per Person: " + office.areaPerPerson());
    }
}
