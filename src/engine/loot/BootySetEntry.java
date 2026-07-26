//  • ▌ ▄ ·.  ▄▄▄·  ▄▄ • ▪   ▄▄· ▄▄▄▄·  ▄▄▄·  ▐▄▄▄  ▄▄▄ .
//  ·██ ▐███▪▐█ ▀█ ▐█ ▀ ▪██ ▐█ ▌▪▐█ ▀█▪▐█ ▀█ •█▌ ▐█▐▌·
//  ▐█ ▌▐▌▐█·▄█▀▀█ ▄█ ▀█▄▐█·██ ▄▄▐█▀▀█▄▄█▀▀█ ▐█▐ ▐▌▐▀▀▀
//  ██ ██▌▐█▌▐█ ▪▐▌▐█▄▪▐█▐█▌▐███▌██▄▪▐█▐█ ▪▐▌██▐ █▌▐█▄▄▌
//  ▀▀  █▪▀▀▀ ▀  ▀ ·▀▀▀▀ ▀▀▀·▀▀▀ ·▀▀▀▀  ▀  ▀ ▀▀  █▪ ▀▀▀
//      Magicbane Emulator Project © 2013 - 2026
//                https://www.magicbane.com


package engine.loot;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BootySetEntry {

    public String bootyType;
    public int lowGold;
    public int highGold;
    public int templateID;
    public int genTable;
    public float dropChance;

    /**
     * ResultSet Constructor
     */

    public BootySetEntry(ResultSet rs) throws SQLException {
        this.bootyType = (rs.getString("bootyType"));
        this.lowGold = (rs.getInt("lowGold"));
        this.highGold = (rs.getInt("highGold"));
        this.templateID = (rs.getInt("templateID"));
        this.genTable = (rs.getInt("genTable"));
        this.dropChance = (rs.getFloat("dropChance"));
    }

}
