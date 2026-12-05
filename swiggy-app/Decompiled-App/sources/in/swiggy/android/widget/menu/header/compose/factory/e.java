package in.swiggy.android.widget.menu.header.compose.factory;

import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.tejas.commons.listing.grid.model.TextDecoration;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarkerType;
import in.swiggy.android.tejas.feature.menu.header.model.TokenType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75416a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f75417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f75418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int[] f75419e;

    static {
        int[] iArr = new int[FastestOutletViewType.values().length];
        try {
            iArr[FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HALF_CARD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f75416a = iArr;
        int[] iArr2 = new int[RxPersonalisationMarkerType.values().length];
        try {
            iArr2[RxPersonalisationMarkerType.MARKER_TYPE_HIGHLY_RATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[RxPersonalisationMarkerType.MARKER_TYPE_EARN_BENEFIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
        int[] iArr3 = new int[TokenType.values().length];
        try {
            iArr3[TokenType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[TokenType.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[TokenType.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        f75417c = iArr3;
        int[] iArr4 = new int[TextDecoration.values().length];
        try {
            iArr4[TextDecoration.STRIKE_THROUGH.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[TextDecoration.UNDERLINE.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        f75418d = iArr4;
        int[] iArr5 = new int[GradientDrawable.Orientation.values().length];
        try {
            iArr5[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr5[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr5[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr5[GradientDrawable.Orientation.BL_TR.ordinal()] = 4;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr5[GradientDrawable.Orientation.TR_BL.ordinal()] = 5;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr5[GradientDrawable.Orientation.TL_BR.ordinal()] = 6;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr5[GradientDrawable.Orientation.BR_TL.ordinal()] = 7;
        } catch (NoSuchFieldError unused19) {
        }
        f75419e = iArr5;
    }
}
