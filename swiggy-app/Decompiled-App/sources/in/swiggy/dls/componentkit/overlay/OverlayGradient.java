package in.swiggy.dls.componentkit.overlay;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SpecialLarge' uses external variables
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/dls/componentkit/overlay/OverlayGradient;", "", "startColor", "", "centerColor", "endColor", "ignoreCenterColor", "", "<init>", "(Ljava/lang/String;IIIIZ)V", "getStartColor", "()I", "getCenterColor", "getEndColor", "getIgnoreCenterColor", "()Z", "Regular", "RegularLarge", "RegularSmall", "Special", "SpecialLarge", "Inactive", "InactiveLarge", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OverlayGradient {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ OverlayGradient[] $VALUES;
    public static final OverlayGradient Inactive;
    public static final OverlayGradient InactiveLarge;
    public static final OverlayGradient Regular = new OverlayGradient("Regular", 0, in.swiggy.android.dls.f.colorOverlayGradientRegularStart, in.swiggy.android.dls.f.colorOverlayGradientRegularCentre, in.swiggy.android.dls.f.colorOverlayGradientEnd, false, 8, null);
    public static final OverlayGradient RegularLarge = new OverlayGradient("RegularLarge", 1, in.swiggy.android.dls.f.colorOverlayGradientLargeActiveStart, in.swiggy.android.dls.f.colorOverlayGradientLargeActiveCenter, in.swiggy.android.dls.f.colorOverlayGradientLargeActiveEnd, false, 8, null);
    public static final OverlayGradient RegularSmall = new OverlayGradient("RegularSmall", 2, in.swiggy.android.dls.f.colorOverlayGradientSmallRegularStart, 0, in.swiggy.android.dls.f.colorOverlayGradientEnd, false, 8, null);
    public static final OverlayGradient Special = new OverlayGradient("Special", 3, in.swiggy.android.dls.f.colorOverlayGradientSpecialStart, in.swiggy.android.dls.f.colorOverlayGradientSpecialCenter, in.swiggy.android.dls.f.colorOverlayGradientEnd, false, 8, null);
    public static final OverlayGradient SpecialLarge;
    private final int centerColor;
    private final int endColor;
    private final boolean ignoreCenterColor;
    private final int startColor;

    private static final /* synthetic */ OverlayGradient[] $values() {
        return new OverlayGradient[]{Regular, RegularLarge, RegularSmall, Special, SpecialLarge, Inactive, InactiveLarge};
    }

    static {
        int i2 = in.swiggy.android.dls.f.colorOverlayGradientSpecialCenter;
        SpecialLarge = new OverlayGradient("SpecialLarge", 4, i2, i2, in.swiggy.android.dls.f.colorOverlayGradientEnd, true);
        Inactive = new OverlayGradient("Inactive", 5, in.swiggy.android.dls.f.colorOverlayGradientInactiveStart, in.swiggy.android.dls.f.colorOverlayGradientInactiveCentre, in.swiggy.android.dls.f.colorOverlayGradientEnd, false, 8, null);
        int i3 = in.swiggy.android.dls.f.colorOverlayGradientInactiveCentre;
        InactiveLarge = new OverlayGradient("InactiveLarge", 6, i3, i3, in.swiggy.android.dls.f.colorOverlayGradientEnd, true);
        OverlayGradient[] overlayGradientArr$values = $values();
        $VALUES = overlayGradientArr$values;
        $ENTRIES = kotlin.enums.b.a(overlayGradientArr$values);
    }

    public /* synthetic */ OverlayGradient(String str, int i2, int i3, int i4, int i5, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, i4, i5, (i6 & 8) != 0 ? false : z);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static OverlayGradient valueOf(String str) {
        return (OverlayGradient) Enum.valueOf(OverlayGradient.class, str);
    }

    public static OverlayGradient[] values() {
        return (OverlayGradient[]) $VALUES.clone();
    }

    public final int getCenterColor() {
        return this.centerColor;
    }

    public final int getEndColor() {
        return this.endColor;
    }

    public final boolean getIgnoreCenterColor() {
        return this.ignoreCenterColor;
    }

    public final int getStartColor() {
        return this.startColor;
    }

    private OverlayGradient(String str, int i2, int i3, int i4, int i5, boolean z) {
        super(str, i2);
        this.startColor = i3;
        this.centerColor = i4;
        this.endColor = i5;
        this.ignoreCenterColor = z;
    }
}
