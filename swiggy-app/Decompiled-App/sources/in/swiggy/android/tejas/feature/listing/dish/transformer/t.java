package in.swiggy.android.tejas.feature.listing.dish.transformer;

import android.graphics.drawable.GradientDrawable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.presentation.food.v2.BrandLabelPresentationConfig;
import com.swiggy.presentation.food.v2.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    public t(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    public static LinearGradientWithOrientation a(LinearGradient linearGradient) {
        GradientDrawable.Orientation orientation;
        List listE0;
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
        } else {
            orientation = (!Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_TO_BOTTOM.INSTANCE) && Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE)) ? GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.TOP_BOTTOM;
        }
        try {
            listE0 = CollectionsKt.E0(linearGradient.getColours());
            List listE1 = CollectionsKt.E0(linearGradient.getOpacities());
            if (!listE1.isEmpty()) {
                ArrayList<Pair> arrayListM0 = CollectionsKt.M0(listE0, listE1);
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListM0, 10));
                for (Pair pair : arrayListM0) {
                    String str = (String) pair.f87263a;
                    float fFloatValue = ((Number) pair.b).floatValue();
                    String strX = StringsKt.X(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
                    arrayList.add(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(kotlin.ranges.r.d((int) (fFloatValue * 255.0f), 0, 255))}, 1)) + strX);
                }
                listE0 = arrayList;
            }
        } catch (Exception unused) {
            listE0 = CollectionsKt.E0(linearGradient.getColours());
        }
        return new LinearGradientWithOrientation(listE0, orientation);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) obj;
        ratingsPresentationConfig.getClass();
        LinearGradient bg_gradient = ratingsPresentationConfig.getBg_gradient();
        if (bg_gradient == null) {
            bg_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        LinearGradientWithOrientation linearGradientWithOrientationA = a(bg_gradient);
        String rating_icon_color = ratingsPresentationConfig.getRating_icon_color();
        String rating_text_color = ratingsPresentationConfig.getRating_text_color();
        String rating_count_text_color = ratingsPresentationConfig.getRating_count_text_color();
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(ratingsPresentationConfig.getRating_font_name());
        LabelFont labelFont2 = (LabelFont) this.fontTransformer.transform(ratingsPresentationConfig.getRating_count_font_name());
        BrandLabelPresentationConfig brand_label_presentation_config = ratingsPresentationConfig.getBrand_label_presentation_config();
        if (brand_label_presentation_config == null) {
            brand_label_presentation_config = new BrandLabelPresentationConfig(null, null, null, null, null, 31, null);
        }
        String text_color = brand_label_presentation_config.getText_color();
        LinearGradient stroke_gradient = brand_label_presentation_config.getStroke_gradient();
        if (stroke_gradient == null) {
            stroke_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        LinearGradientWithOrientation linearGradientWithOrientationA2 = a(stroke_gradient);
        String brand_label_text = brand_label_presentation_config.getBrand_label_text();
        LinearGradient bg_gradient2 = brand_label_presentation_config.getBg_gradient();
        if (bg_gradient2 == null) {
            bg_gradient2 = new LinearGradient(null, null, null, null, 15, null);
        }
        return new in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig(linearGradientWithOrientationA, rating_icon_color, rating_text_color, rating_count_text_color, labelFont, labelFont2, new in.swiggy.android.tejas.commons.feature.listing.dish.model.BrandLabelPresentationConfig(text_color, linearGradientWithOrientationA2, brand_label_text, a(bg_gradient2)));
    }
}
