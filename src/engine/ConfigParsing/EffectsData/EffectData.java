package engine.ConfigParsing.EffectsData;

import engine.mbEnums;

import java.util.ArrayList;

public class EffectData {
    public String id;
    public String name;
    public int icon;
    public ArrayList<mbEnums.EffectSourceType> sources;
    public ArrayList<mbEnums.ModType> mods;
    public ArrayList<String> conditions;
}
