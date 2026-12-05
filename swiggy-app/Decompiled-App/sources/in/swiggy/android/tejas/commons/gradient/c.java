package in.swiggy.android.tejas.commons.gradient;

import android.graphics.drawable.GradientDrawable;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final GradientDrawable.Orientation a(GradientDirection gradientDirection) {
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_TOP_TO_BOTTOM.INSTANCE)) {
            return GradientDrawable.Orientation.TOP_BOTTOM;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_LEFT_TO_RIGHT.INSTANCE)) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_TO_TOP.INSTANCE)) {
            return GradientDrawable.Orientation.BOTTOM_TOP;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_RIGHT_TO_LEFT.INSTANCE)) {
            return GradientDrawable.Orientation.RIGHT_LEFT;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT.INSTANCE)) {
            return GradientDrawable.Orientation.BL_TR;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT.INSTANCE)) {
            return GradientDrawable.Orientation.TR_BL;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT.INSTANCE)) {
            return GradientDrawable.Orientation.TL_BR;
        }
        return Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE) ? GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.TOP_BOTTOM;
    }
}
