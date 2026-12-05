package in.swiggy.dls.componentkit.basecrouton.models;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'POCKET_HERO' uses external variables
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BM\b\u0002\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/dls/componentkit/basecrouton/models/NudgeVariant;", "", "iconRes", "", "iconWidthPx", "iconHeightPx", "iconDirection", "Lin/swiggy/dls/componentkit/basecrouton/models/NudgeIconDirection;", "textColor", "Lin/swiggy/android/dls/textview/TextColor;", "backgroundRes", "spanFlag", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lin/swiggy/dls/componentkit/basecrouton/models/NudgeIconDirection;Lin/swiggy/android/dls/textview/TextColor;II)V", "getIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconWidthPx", "getIconHeightPx", "getIconDirection", "()Lin/swiggy/dls/componentkit/basecrouton/models/NudgeIconDirection;", "getTextColor", "()Lin/swiggy/android/dls/textview/TextColor;", "getBackgroundRes", "()I", "getSpanFlag", "POCKET_HERO", "DINEOUT_HEADER", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeVariant {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ NudgeVariant[] $VALUES;
    public static final NudgeVariant DINEOUT_HEADER;
    public static final NudgeVariant POCKET_HERO;
    private final int backgroundRes;
    private final NudgeIconDirection iconDirection;
    private final Integer iconHeightPx;
    private final Integer iconRes;
    private final Integer iconWidthPx;
    private final int spanFlag;

    @NotNull
    private final TextColor textColor;

    private static final /* synthetic */ NudgeVariant[] $values() {
        return new NudgeVariant[]{POCKET_HERO, DINEOUT_HEADER};
    }

    static {
        Integer numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.f.pocket_hero_black);
        NudgeIconDirection nudgeIconDirection = NudgeIconDirection.START;
        TextColor textColor = TextColor.COLOR_RAIN;
        POCKET_HERO = new NudgeVariant("POCKET_HERO", 0, numValueOf, 77, 15, nudgeIconDirection, textColor, in.swiggy.dls.componentkit.f.dls_ck_pocket_hero_offer_bg_gradient, 17);
        DINEOUT_HEADER = new NudgeVariant("DINEOUT_HEADER", 1, Integer.valueOf(in.swiggy.dls.componentkit.f.pocket_hero_black), 14, 14, nudgeIconDirection, textColor, in.swiggy.dls.componentkit.f.dls_ck_dine_cash_offer_bg, 17);
        NudgeVariant[] nudgeVariantArr$values = $values();
        $VALUES = nudgeVariantArr$values;
        $ENTRIES = kotlin.enums.b.a(nudgeVariantArr$values);
    }

    private NudgeVariant(String str, int i2, Integer num, Integer num2, Integer num3, NudgeIconDirection nudgeIconDirection, TextColor textColor, int i3, int i4) {
        super(str, i2);
        this.iconRes = num;
        this.iconWidthPx = num2;
        this.iconHeightPx = num3;
        this.iconDirection = nudgeIconDirection;
        this.textColor = textColor;
        this.backgroundRes = i3;
        this.spanFlag = i4;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static NudgeVariant valueOf(String str) {
        return (NudgeVariant) Enum.valueOf(NudgeVariant.class, str);
    }

    public static NudgeVariant[] values() {
        return (NudgeVariant[]) $VALUES.clone();
    }

    public final int getBackgroundRes() {
        return this.backgroundRes;
    }

    public final NudgeIconDirection getIconDirection() {
        return this.iconDirection;
    }

    public final Integer getIconHeightPx() {
        return this.iconHeightPx;
    }

    public final Integer getIconRes() {
        return this.iconRes;
    }

    public final Integer getIconWidthPx() {
        return this.iconWidthPx;
    }

    public final int getSpanFlag() {
        return this.spanFlag;
    }

    @NotNull
    public final TextColor getTextColor() {
        return this.textColor;
    }
}
