package core.model;

public final class Cube {
    // representation: 6 faces, each with 9 stickers (flattened array of ints)
    // Faces order: UP, DOWN, LEFT, RIGHT, FRONT, BACK
    // Colors coded as integers 0-5 for simplicity

    private final int[] state; // length 54

    public Cube() {
        this.state = new int[54];
        // initialize solved cube
        for (int face = 0; face < 6; face++) {
            for (int i = 0; i < 9; i++) {
                state[face * 9 + i] = face;
            }
        }
    }

    private Cube(int[] state) {
        this.state = state;
    }

    public int getSticker(int face, int index) {
        return state[face * 9 + index];
    }

    public Cube rotate(core.model.Move move) {
        // Placeholder – real rotation logic will be added later.
        return this;
        // TODO: implement proper face rotations producing a new cube state.
        return this; // placeholder
    }

    public String toJson() {
        // Simple JSON representation using java.util.Base64
        try {
            java.lang.String json = "[" + java.util.Arrays.stream(state).mapToObj(Integer::toString).reduce((a,b)->a+","+b).orElse("") + "]";
            return json;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Cube fromJson(String json) {
        try {
            String[] parts = json.replace("[", "").replace("]", "").split(",");
            int[] st = java.util.Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();
            if (st.length != 54) throw new IllegalArgumentException("Invalid cube size");
            return new Cube(st);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
