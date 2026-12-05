package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import android.graphics.drawable.GradientDrawable;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.presentation.food.v2.BackgroundImageOverlayInfo;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBackgroundOverlay;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class w0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GradientDrawable.Orientation orientation;
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = (BackgroundImageOverlayInfo) obj;
        backgroundImageOverlayInfo.getClass();
        boolean add_overlay = backgroundImageOverlayInfo.getAdd_overlay();
        String hex_colour = backgroundImageOverlayInfo.getHex_colour();
        float translucent_percentage = backgroundImageOverlayInfo.getTranslucent_percentage();
        LinearGradient gradient = backgroundImageOverlayInfo.getGradient();
        if (gradient == null) {
            gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        GradientDirection gradient_direction = gradient.getGradient_direction();
        if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_LEFT_TO_RIGHT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_TO_TOP.INSTANCE)) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_RIGHT_TO_LEFT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.TL_BR;
        } else {
            orientation = (!Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_TO_BOTTOM.INSTANCE) && Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE)) ? GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.TOP_BOTTOM;
        }
        return new RestaurantBackgroundOverlay(add_overlay, hex_colour, translucent_percentage, new LinearGradientWithOrientation(CollectionsKt.E0(gradient.getColours()), orientation));
    }
}
