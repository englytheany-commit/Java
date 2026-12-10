public class StandardRoom extends Room {
    public StandardRoom(String roomNumber) {
        super(roomNumber, 50.0);
    }

    @Override
    public String getRoomType() {
        return "Standard";
    }
}