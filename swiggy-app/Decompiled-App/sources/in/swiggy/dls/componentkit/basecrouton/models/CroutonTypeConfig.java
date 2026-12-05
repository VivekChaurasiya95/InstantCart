package in.swiggy.dls.componentkit.basecrouton.models;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'FOOD_CART' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BQ\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u0006/"}, d2 = {"Lin/swiggy/dls/componentkit/basecrouton/models/CroutonTypeConfig;", "", "", "Lin/swiggy/dls/componentkit/basecrouton/models/p0;", "titleSegmentStyles", "Lin/swiggy/android/dls/textview/TextStyleV2;", "subtitleTextStyle", "Lin/swiggy/android/dls/textview/TextColor;", "subtitleTextColor", "", "subtitleUnderline", "Lin/swiggy/dls/componentkit/basecrouton/models/h0;", "layoutConfig", "", "etaBackgroundDrawableRes", "<init>", "(Ljava/lang/String;ILjava/util/List;Lin/swiggy/android/dls/textview/TextStyleV2;Lin/swiggy/android/dls/textview/TextColor;ZLin/swiggy/dls/componentkit/basecrouton/models/h0;Ljava/lang/Integer;)V", "Ljava/util/List;", "getTitleSegmentStyles", "()Ljava/util/List;", "Lin/swiggy/android/dls/textview/TextStyleV2;", "getSubtitleTextStyle", "()Lin/swiggy/android/dls/textview/TextStyleV2;", "Lin/swiggy/android/dls/textview/TextColor;", "getSubtitleTextColor", "()Lin/swiggy/android/dls/textview/TextColor;", "Z", "getSubtitleUnderline", "()Z", "Lin/swiggy/dls/componentkit/basecrouton/models/h0;", "getLayoutConfig", "()Lin/swiggy/dls/componentkit/basecrouton/models/h0;", "Ljava/lang/Integer;", "getEtaBackgroundDrawableRes", "()Ljava/lang/Integer;", "FOOD_CART", "PAYMENT", "REFUND", "FOOD_RATING", "GROUP_CART", "GROUP_ORDER_CONFIRMATION", "BAD_FOOD_ORDER", "DINEOUT_PAYMENT_SUCCESS", "TRACK_NORMAL", "TRACK_CANCELLED", "TRACK_TOING", "TRACK_RETURN_OR_REPLACEMENT", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CroutonTypeConfig {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ CroutonTypeConfig[] $VALUES;
    public static final CroutonTypeConfig BAD_FOOD_ORDER;
    public static final CroutonTypeConfig DINEOUT_PAYMENT_SUCCESS;
    public static final CroutonTypeConfig FOOD_CART;
    public static final CroutonTypeConfig FOOD_RATING;
    public static final CroutonTypeConfig GROUP_CART;
    public static final CroutonTypeConfig GROUP_ORDER_CONFIRMATION;
    public static final CroutonTypeConfig PAYMENT;
    public static final CroutonTypeConfig REFUND;
    public static final CroutonTypeConfig TRACK_CANCELLED;
    public static final CroutonTypeConfig TRACK_NORMAL;
    public static final CroutonTypeConfig TRACK_RETURN_OR_REPLACEMENT;
    public static final CroutonTypeConfig TRACK_TOING;
    private final Integer etaBackgroundDrawableRes;
    private final h0 layoutConfig;
    private final TextColor subtitleTextColor;
    private final TextStyleV2 subtitleTextStyle;
    private final boolean subtitleUnderline;

    @NotNull
    private final List<p0> titleSegmentStyles;

    private static final /* synthetic */ CroutonTypeConfig[] $values() {
        return new CroutonTypeConfig[]{FOOD_CART, PAYMENT, REFUND, FOOD_RATING, GROUP_CART, GROUP_ORDER_CONFIRMATION, BAD_FOOD_ORDER, DINEOUT_PAYMENT_SUCCESS, TRACK_NORMAL, TRACK_CANCELLED, TRACK_TOING, TRACK_RETURN_OR_REPLACEMENT};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        List listC = kotlin.collections.z.c(new p0(textColor, textStyleV2, false, null, 28));
        TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        FOOD_CART = new CroutonTypeConfig("FOOD_CART", 0, listC, textStyleV3, textColor2, true, null, null, 48, null);
        List listC2 = kotlin.collections.z.c(new p0(textColor, textStyleV2, false, null, 28));
        TextStyleV2 textStyleV4 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
        PAYMENT = new CroutonTypeConfig("PAYMENT", 1, listC2, textStyleV4, textColor2, false, null, null, 56, null);
        TextColor textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        Integer num = null;
        REFUND = new CroutonTypeConfig("REFUND", 2, kotlin.collections.z.c(new p0(textColor3, textStyleV2, false, null, 28)), TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, z, null, num, 56, defaultConstructorMarker);
        int i2 = 56;
        boolean z2 = false;
        h0 h0Var = null;
        Integer num2 = null;
        FOOD_RATING = new CroutonTypeConfig("FOOD_RATING", 3, kotlin.collections.z.c(new p0(textColor, textStyleV2, false, null, 28)), TextStyleV2.OVERLINE_NEUTRAL_REGULAR, textColor2, z2, h0Var, num2, i2, null);
        TextColor textColor4 = TextColor.COLOR_RAIN;
        GROUP_CART = new CroutonTypeConfig("GROUP_CART", 4, kotlin.collections.a0.j(new p0(textColor4, textStyleV2, false, null, 28), new p0(textColor, textStyleV2, false, null, 28)), textStyleV3, textColor2, true, null, null, 48, null);
        GROUP_ORDER_CONFIRMATION = new CroutonTypeConfig("GROUP_ORDER_CONFIRMATION", 5, kotlin.collections.a0.j(new p0(textColor4, textStyleV2, false, null, 28), new p0(textColor, textStyleV2, false, null, 28)), textStyleV4, textColor2, z2, h0Var, num2, i2, 0 == true ? 1 : 0);
        BAD_FOOD_ORDER = new CroutonTypeConfig("BAD_FOOD_ORDER", 6, kotlin.collections.z.c(new p0(textColor, textStyleV2, false, null, 28)), textStyleV4, textColor2, z2, h0Var, num2, i2, 0 == true ? 1 : 0);
        Object[] objArr = 0 == true ? 1 : 0;
        DINEOUT_PAYMENT_SUCCESS = new CroutonTypeConfig("DINEOUT_PAYMENT_SUCCESS", 7, kotlin.collections.a0.j(new p0(textColor3, TextStyleV2.BODY2_NEUTRAL_MEDIUM, false, null, 28), new p0(textColor3, TextStyleV2.BODY2_NEUTRAL_BLACK, false, null, 28)), objArr, null, z, new h0(new e(in.swiggy.dls.componentkit.e.dls_ck_dimen_44dp)), num, 46, defaultConstructorMarker);
        int i3 = 24;
        boolean z3 = false;
        h0 h0Var2 = null;
        TRACK_NORMAL = new CroutonTypeConfig("TRACK_NORMAL", 8, kotlin.collections.z.c(new p0(textColor3, textStyleV2, false, null, 28)), textStyleV4, textColor2, z3, h0Var2, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_track_eta_pill_green_background), i3, 0 == true ? 1 : 0);
        TRACK_CANCELLED = new CroutonTypeConfig("TRACK_CANCELLED", 9, kotlin.collections.z.c(new p0(textColor3, textStyleV2, false, null, 28)), textStyleV4, textColor2, z3, h0Var2, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_track_eta_pill_red_background), i3, 0 == true ? 1 : 0);
        TRACK_TOING = new CroutonTypeConfig("TRACK_TOING", 10, kotlin.collections.z.c(new p0(textColor3, textStyleV2, false, null, 28)), textStyleV4, textColor2, z3, h0Var2, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_track_eta_pull_green_background_toing), i3, 0 == true ? 1 : 0);
        TRACK_RETURN_OR_REPLACEMENT = new CroutonTypeConfig("TRACK_RETURN_OR_REPLACEMENT", 11, kotlin.collections.z.c(new p0(textColor3, textStyleV2, false, null, 28)), textStyleV4, textColor2, z3, h0Var2, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_track_eta_pill_blue_background), i3, 0 == true ? 1 : 0);
        CroutonTypeConfig[] croutonTypeConfigArr$values = $values();
        $VALUES = croutonTypeConfigArr$values;
        $ENTRIES = kotlin.enums.b.a(croutonTypeConfigArr$values);
    }

    public /* synthetic */ CroutonTypeConfig(String str, int i2, List list, TextStyleV2 textStyleV2, TextColor textColor, boolean z, h0 h0Var, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, list, (i3 & 2) != 0 ? null : textStyleV2, (i3 & 4) != 0 ? null : textColor, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? null : h0Var, (i3 & 32) != 0 ? null : num);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static CroutonTypeConfig valueOf(String str) {
        return (CroutonTypeConfig) Enum.valueOf(CroutonTypeConfig.class, str);
    }

    public static CroutonTypeConfig[] values() {
        return (CroutonTypeConfig[]) $VALUES.clone();
    }

    public final Integer getEtaBackgroundDrawableRes() {
        return this.etaBackgroundDrawableRes;
    }

    public final h0 getLayoutConfig() {
        return this.layoutConfig;
    }

    public final TextColor getSubtitleTextColor() {
        return this.subtitleTextColor;
    }

    public final TextStyleV2 getSubtitleTextStyle() {
        return this.subtitleTextStyle;
    }

    public final boolean getSubtitleUnderline() {
        return this.subtitleUnderline;
    }

    @NotNull
    public final List<p0> getTitleSegmentStyles() {
        return this.titleSegmentStyles;
    }

    private CroutonTypeConfig(String str, int i2, List list, TextStyleV2 textStyleV2, TextColor textColor, boolean z, h0 h0Var, Integer num) {
        super(str, i2);
        this.titleSegmentStyles = list;
        this.subtitleTextStyle = textStyleV2;
        this.subtitleTextColor = textColor;
        this.subtitleUnderline = z;
        this.layoutConfig = h0Var;
        this.etaBackgroundDrawableRes = num;
    }
}
