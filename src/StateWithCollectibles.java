public class StateWithCollectibles {
    Position pos;
    int collectedMask;

    public StateWithCollectibles(Position pos, int mask){
        this.pos = pos;
        this.collectedMask = mask;
    }
}
