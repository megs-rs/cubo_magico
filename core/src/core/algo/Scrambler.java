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
        Move[] all = Move.values();
        int half = all.length / 2;
        for (int i = 0; i < length; i++) {
            Move m = all[RNG.nextInt(half)]; // choose base move
            if (RNG.nextBoolean()) {
                String invName = m.name().endsWith("_INV") ? m.name() : m.name() + "_INV";
                moves.add(Move.valueOf(invName));
            } else {
                moves.add(m);
            }
        }
        return List.copyOf(moves);
    }
}
