package in.swiggy.android.tejas.feature.listing.clusterwidget.transformer;

import android.graphics.drawable.GradientDrawable;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b a(BackgroundDetails backgroundDetails) {
        if (backgroundDetails.getImage() != null) {
            String image = backgroundDetails.getImage();
            return new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c(image != null ? image : "");
        }
        if (backgroundDetails.getColor() != null) {
            String color = backgroundDetails.getColor();
            return new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a(color != null ? color : "");
        }
        if (backgroundDetails.getLottie() != null) {
            String lottie = backgroundDetails.getLottie();
            return new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d(lottie != null ? lottie : "");
        }
        if (backgroundDetails.getRive() != null) {
            String rive = backgroundDetails.getRive();
            return new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e(rive != null ? rive : "", null, null, EmptyList.f87280a);
        }
        if (backgroundDetails.getLinear_gradient() == null) {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
            return (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.defaultBackgroundConfig$delegate.getF87262a();
        }
        LinearGradient linear_gradient = backgroundDetails.getLinear_gradient();
        if (linear_gradient == null) {
            linear_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        return b(linear_gradient);
    }

    public static final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b b(LinearGradient linearGradient) {
        GradientDrawable.Orientation orientation;
        String str = (String) CollectionsKt.W(0, linearGradient.getColours());
        String str2 = (String) CollectionsKt.W(1, linearGradient.getColours());
        String str3 = (String) CollectionsKt.W(2, linearGradient.getColours());
        GradientDirection gradient_direction = linearGradient.getGradient_direction();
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
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_TO_BOTTOM.INSTANCE)) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else {
            in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
            orientation = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.defaultLinearGradientDirection;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        return new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b(str, str2, str3, orientation);
    }
}
