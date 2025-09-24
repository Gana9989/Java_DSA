public class Interfaces {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.moves();

    }
}

interface Herbivore {
    void eats();
}

interface Cornivore {
    void eats();
}


class Bear implements Herbivore, Cornivore {
    public void eats() {
        System.out.println("Bears eat both plants and meat");
    }
}
interface ChessPlayer {
    void moves();
}

class Queen implements ChessPlayer {
    public void moves() {
        System.out.println("up, down, left, right, diagonal(in all 4 directions)");
    }
}

class Rook implements ChessPlayer {
    public void moves() {
        System.out.println("up, down, left, right");
    }
}

class King implements ChessPlayer {
    public void moves() {
        System.out.println("up, down, left, right, diagonal - (by 1 step)");
    }
}