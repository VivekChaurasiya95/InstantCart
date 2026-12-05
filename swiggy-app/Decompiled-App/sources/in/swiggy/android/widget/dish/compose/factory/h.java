package in.swiggy.android.widget.dish.compose.factory;

import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.tejas.commons.model.InlineSeparatorType;
import in.swiggy.android.widget.dish.compose.kit.DishPresentation;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f70774a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f70775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f70776d;

    static {
        int[] iArr = new int[DishComposeViewModel$HostCartTransition.values().length];
        try {
            iArr[DishComposeViewModel$HostCartTransition.Added.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DishComposeViewModel$HostCartTransition.Increased.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DishComposeViewModel$HostCartTransition.Removed.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f70774a = iArr;
        int[] iArr2 = new int[DishPresentation.values().length];
        try {
            iArr2[DishPresentation.ENLARGED.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[DishPresentation.TAB_SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[DishPresentation.TAB.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[GradientDrawable.Orientation.values().length];
        try {
            iArr3[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        f70775c = iArr3;
        int[] iArr4 = new int[InlineSeparatorType.values().length];
        try {
            iArr4[InlineSeparatorType.SEPARATOR_TYPE_TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        f70776d = iArr4;
    }
}
