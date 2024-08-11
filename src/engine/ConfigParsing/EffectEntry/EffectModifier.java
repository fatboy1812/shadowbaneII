package engine.ConfigParsing.EffectEntry;

import engine.mbEnums;

public class EffectModifier {
    public mbEnums.ModType type;
    public int min;
    public int max;
    public float scale;
    public mbEnums.CompoundCurveType slopeType;
    public String arg1; // ItemName "Masterwork" ""
    public String arg2; // ItemName "" "of the Defender"

}
