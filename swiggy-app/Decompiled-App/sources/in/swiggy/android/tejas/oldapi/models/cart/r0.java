package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class r0 {
    public static final String DATA_TYPE_STRING = "string";
    public static final String FONT_WEIGHT_BOLD = "bold";
    public static final String FONT_WEIGHT_LIGHT = "light";
    public static final String FONT_WEIGHT_NORMAL = "normal";
    public static final String WIDTH_LARGE = "L";
    public static final String WIDTH_XL = "XL";
    public static final String WIDTH_XXL = "XXL";

    @SerializedName("cta")
    public b cta;

    @SerializedName("highlightColor")
    public String highlightColor;

    @SerializedName("infoTextColor")
    public String infoTextColor;

    @SerializedName("intermediateTextColor")
    public String intermediateTextColor;

    @SerializedName("intermediateTextStriked")
    public boolean intermediateTextStriked;

    @SerializedName("is_selected")
    public boolean isSelected;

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

    @SerializedName("refresh_required")
    public boolean refreshRequired;

    @SerializedName("valueTextColor")
    public String valueTextColor;

    @SerializedName("valueTextStriked")
    public boolean valueTextStriked;

    @SerializedName("valueTextStyle")
    public String valueTextStyle;

    @SerializedName("windowWidth")
    public String windowWidth;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
