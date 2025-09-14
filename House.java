public class House {
    private final int walls;
    private final int floors;
    private final int windows;
    private final int doors;
    private final boolean hasGarage;
    private final boolean hasGarden;

    private House(Builder builder) {
        this.walls = builder.walls;
        this.floors = builder.floors;
        this.windows = builder.windows;
        this.doors = builder.doors;
        this.hasGarage = builder.hasGarage;
        this.hasGarden = builder.hasGarden;
    }

    @Override
    public String toString() {
        return String.format(
                "House -> Walls: %d, Floors: %d, Windows: %d, Doors: %d, Garage: %b, Garden: %b",
                walls, floors, windows, doors, hasGarage, hasGarden
        );
    }


    public static class Builder {
        private int walls;
        private int floors;
        private int windows;
        private int doors;
        private boolean hasGarage;
        private boolean hasGarden;

        public Builder walls(int walls) {
            this.walls = walls;
            return this;
        }

        public Builder floors(int floors) {
            this.floors = floors;
            return this;
        }

        public Builder windows(int windows) {
            this.windows = windows;
            return this;
        }

        public Builder doors(int doors) {
            this.doors = doors;
            return this;
        }

        public Builder garage(boolean hasGarage) {
            this.hasGarage = hasGarage;
            return this;
        }

        public Builder garden(boolean hasGarden) {
            this.hasGarden = hasGarden;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
}
