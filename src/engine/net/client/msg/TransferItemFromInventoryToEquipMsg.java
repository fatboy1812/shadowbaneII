// • ▌ ▄ ·.  ▄▄▄·  ▄▄ • ▪   ▄▄· ▄▄▄▄·  ▄▄▄·  ▐▄▄▄  ▄▄▄ .
// ·██ ▐███▪▐█ ▀█ ▐█ ▀ ▪██ ▐█ ▌▪▐█ ▀█▪▐█ ▀█ •█▌ ▐█▐▌·
// ▐█ ▌▐▌▐█·▄█▀▀█ ▄█ ▀█▄▐█·██ ▄▄▐█▀▀█▄▄█▀▀█ ▐█▐ ▐▌▐▀▀▀
// ██ ██▌▐█▌▐█ ▪▐▌▐█▄▪▐█▐█▌▐███▌██▄▪▐█▐█ ▪▐▌██▐ █▌▐█▄▄▌
// ▀▀  █▪▀▀▀ ▀  ▀ ·▀▀▀▀ ▀▀▀·▀▀▀ ·▀▀▀▀  ▀  ▀ ▀▀  █▪ ▀▀▀
//      Magicbane Emulator Project © 2013 - 2022
//                www.magicbane.com


package engine.net.client.msg;


import engine.Enum;
import engine.exception.SerializationException;
import engine.net.AbstractConnection;
import engine.net.ByteBufferReader;
import engine.net.ByteBufferWriter;
import engine.net.client.Protocol;
import engine.objects.AbstractCharacter;

public class TransferItemFromInventoryToEquipMsg extends ClientNetMsg {

    private int sourceType;
    private int sourceID;
    private int pad1;
    private int templateID;
    private int type;
    private int objectUUID;

    public Enum.EquipSlotType slot;
    private int pad2;
    private float unknown1, unknown2;

    /**
     * This is the general purpose constructor.
     */
    public TransferItemFromInventoryToEquipMsg() {
        super(Protocol.EQUIP);
    }

    public TransferItemFromInventoryToEquipMsg(AbstractCharacter source, Enum.EquipSlotType slot, int itemBaseID) {
        super(Protocol.EQUIP);
        this.sourceType = source.getObjectType().ordinal();
        this.sourceID = source.getObjectUUID();
        this.slot = slot;
        this.templateID = itemBaseID;
    }

    /**
     * This constructor is used by NetMsgFactory. It attempts to deserialize the
     * ByteBuffer into a message. If a BufferUnderflow occurs (based on reading
     * past the limit) then this constructor Throws that Exception to the
     * caller.
     */
    public TransferItemFromInventoryToEquipMsg(AbstractConnection origin, ByteBufferReader reader) {
        super(Protocol.EQUIP, origin, reader);
    }

    /**
     * Serializes the subclass specific items to the supplied NetMsgWriter.
     */
    @Override
    protected void _deserialize(ByteBufferReader reader) {
        this.sourceType = reader.getInt();
        this.sourceID = reader.getInt();
        pad1 = reader.getInt();
        templateID = reader.getInt();
        type = reader.getInt();
        objectUUID = reader.getInt();
        slot = Enum.EquipSlotType.values()[reader.getInt()];
        pad2 = reader.getInt();
        unknown1 = reader.getFloat();
        unknown2 = reader.getFloat();
    }

    /**
     * Deserializes the subclass specific items from the supplied NetMsgReader.
     */
    @Override
    protected void _serialize(ByteBufferWriter writer) throws SerializationException {
        writer.putInt(this.sourceType);
        writer.putInt(this.sourceID);
        writer.putInt(pad1);
        writer.putInt(templateID);
        writer.putInt(type);
        writer.putInt(objectUUID);
        writer.putInt(slot.ordinal());
        writer.putInt(pad2);
        writer.putFloat(unknown1);
        writer.putFloat(unknown1);
    }

    /**
     * @return the itemBase
     */
    public int getTemplateID() {
        return templateID;
    }

    /**
     * @param templateID the itemBase to set
     */
    public void setTemplateID(int templateID) {
        this.templateID = templateID;
    }

    /**
     * @return the type
     */
    public int getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(int type) {
        this.type = type;
    }

    /**
     * @return the objectUUID
     */
    public int getUUID() {
        return objectUUID;
    }

    /**
     * @return the unknown1
     */
    public float getUnknown1() {
        return unknown1;
    }

    /**
     * @param unknown1 the unknown1 to set
     */
    public void setUnknown1(float unknown1) {
        this.unknown1 = unknown1;
    }

    public int getSourceType() {
        return sourceType;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public int getSourceID() {
        return sourceID;
    }

    public void setSourceID(int sourceID) {
        this.sourceID = sourceID;
    }

}
