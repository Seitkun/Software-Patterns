public class Main {
    public static void main(String[] args) {
        House cottage = new House.Builder()
                .walls(4)
                .floors(1)
                .windows(6)
                .doors(2)
                .garden(true)
                .garage(false)
                .build();
        System.out.println(cottage);
    }
}
