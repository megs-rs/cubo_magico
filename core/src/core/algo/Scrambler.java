package core.algo;

import core.model.Move;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class Scrambler {
    private static final Random RNG = new Random();

    public List<Move> generate(int length) {
        if (length <= 0) return List.of();
        List<Move> moves = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            Move m = Move.values()[RNG.nextInt(Move.values().length / 2)]; // choose base move
            if (RNG.nextBoolean()) {
                // append inverse suffix based on enum name
                moves.add(Move.valueOf(m.name() + "_INV"));
            } else {
                moves.add(m);
            }
        }
        return List.copyOf(moves);
    }
}
