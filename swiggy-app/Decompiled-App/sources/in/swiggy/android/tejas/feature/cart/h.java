package in.swiggy.android.tejas.feature.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class h {
    public static final String DATA_TYPE_STRING = "string";
    public static final String FONT_WEIGHT_BOLD = "bold";
    public static final String FONT_WEIGHT_LIGHT = "light";
    public static final String FONT_WEIGHT_NORMAL = "normal";
    public static final String WIDTH_LARGE = "L";
    public static final String WIDTH_XL = "XL";
    public static final String WIDTH_XXL = "XXL";

    @SerializedName("infoTextColor")
    public String infoTextColor;

    @SerializedName("intermediateTextColor")
    public String intermediateTextColor;

    @SerializedName("intermediateTextStriked")
    public boolean intermediateTextStriked;

    @SerializedName("align")
    public String mAlign;

    @SerializedName("bold")
    public boolean mBold;

    @SerializedName("color")
    public String mColor;

    @SerializedName("dataType")
    public String mDataType;

    @SerializedName("fontweight")
    public String mFontWeight;

    @SerializedName("valueTextColor")
    public String valueTextColor;

    @SerializedName("valueTextStriked")
    public boolean valueTextStriked;

    @SerializedName("windowWidth")
    public String windowWidth;

    public final String toString() {
        return m.t().c(this);
    }
}
