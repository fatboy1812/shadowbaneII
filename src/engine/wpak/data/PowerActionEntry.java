// • ▌ ▄ ·.  ▄▄▄·  ▄▄ • ▪   ▄▄· ▄▄▄▄·  ▄▄▄·  ▐▄▄▄  ▄▄▄ .
// ·██ ▐███▪▐█ ▀█ ▐█ ▀ ▪██ ▐█ ▌▪▐█ ▀█▪▐█ ▀█ •█▌ ▐█▐▌·
// ▐█ ▌▐▌▐█·▄█▀▀█ ▄█ ▀█▄▐█·██ ▄▄▐█▀▀█▄▄█▀▀█ ▐█▐ ▐▌▐▀▀▀
// ██ ██▌▐█▌▐█ ▪▐▌▐█▄▪▐█▐█▌▐███▌██▄▪▐█▐█ ▪▐▌██▐ █▌▐█▄▄▌
// ▀▀  █▪▀▀▀ ▀  ▀ ·▀▀▀▀ ▀▀▀·▀▀▀ ·▀▀▀▀  ▀  ▀ ▀▀  █▪ ▀▀▀
//      Magicbane Emulator Project © 2013 - 2024
//                www.magicbane.com

package engine.wpak.data;

import engine.mbEnums;

import java.util.ArrayList;

public class PowerActionEntry {

    public String action_id;
    public String action_type;
    public ArrayList<EffectDescription> effects = new ArrayList<>();

    // Additional variables after header go here.

    public ArrayList<Integer> bodyparts = new ArrayList<>();
    public ArrayList<Integer> femaleBodyParts = new ArrayList<>();
    public boolean shouldShowWeapons = false;
    public boolean shouldShowArmor = false;
    public boolean bladeTrails = false;
    public boolean isResistible = false;
    public ArrayList<Float> scaleFactor = new ArrayList<>();
    public ArrayList<Integer> attackAnimations = new ArrayList<>();
    public boolean isAggressive;
    public mbEnums.DamageType damageType;
    public boolean applyEffectBlank = false;
    public boolean wearOffEffectBlank = false;
    public int petLevel;
    public int petRace;
    public boolean removeAll;

}
