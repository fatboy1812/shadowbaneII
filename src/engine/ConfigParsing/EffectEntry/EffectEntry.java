package engine.ConfigParsing.EffectEntry;

import java.util.ArrayList;
import java.util.HashSet;

public class EffectEntry {
    public String id;
    public String name;
    public int icon;
    public HashSet<String> sources = new HashSet<>();
    public ArrayList<EffectModifier> mods;
    public HashSet<String> conditions;
}
