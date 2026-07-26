//  • ▌ ▄ ·.  ▄▄▄·  ▄▄ • ▪   ▄▄· ▄▄▄▄·  ▄▄▄·  ▐▄▄▄  ▄▄▄ .
//  ·██ ▐███▪▐█ ▀█ ▐█ ▀ ▪██ ▐█ ▌▪▐█ ▀█▪▐█ ▀█ •█▌ ▐█▐▌·
//  ▐█ ▌▐▌▐█·▄█▀▀█ ▄█ ▀█▄▐█·██ ▄▄▐█▀▀█▄▄█▀▀█ ▐█▐ ▐▌▐▀▀▀
//  ██ ██▌▐█▌▐█ ▪▐▌▐█▄▪▐█▐█▌▐███▌██▄▪▐█▐█ ▪▐▌██▐ █▌▐█▄▄▌
//  ▀▀  █▪▀▀▀ ▀  ▀ ·▀▀▀▀ ▀▀▀·▀▀▀ ·▀▀▀▀  ▀  ▀ ▀▀  █▪ ▀▀▀
//      Magicbane Emulator Project © 2013 - 2026
//                https://www.magicbane.com


package engine.jobs;

import engine.gameManager.DispatchManager;
import engine.job.AbstractScheduleJob;
import engine.mbEnums.DoorState;
import engine.net.client.msg.DoorTryOpenMsg;
import engine.objects.Blueprint;
import engine.objects.Building;

public class DoorCloseJob extends AbstractScheduleJob {

    Building building;
    int door;

    public DoorCloseJob(Building building, int door) {
        super();
        this.building = building;
        this.door = door;
    }

    @Override
    protected void doJob() {

        int doorNumber;

        if (this.building == null)
            return;

        doorNumber = Blueprint.getDoorNumberbyMesh(this.door);

        this.building.setDoorState(doorNumber, DoorState.CLOSED);

        DoorTryOpenMsg msg = new DoorTryOpenMsg(door, this.building.getObjectUUID(), 0, (byte) 0);
        DispatchManager.sendToAllInRange(building, msg);

    }

    @Override
    protected void _cancelJob() {
    }
}
