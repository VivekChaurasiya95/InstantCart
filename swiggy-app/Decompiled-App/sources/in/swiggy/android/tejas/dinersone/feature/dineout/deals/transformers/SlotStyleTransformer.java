package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.presentation.dinersone.v1.SlotStyle;
import com.swiggy.presentation.dinersone.v1.Styles;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStyles;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStylesData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "<init>", "()V", "Lcom/swiggy/presentation/dinersone/v1/SlotStyle;", "slotStyle", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;", "convertSlotStyle", "(Lcom/swiggy/presentation/dinersone/v1/SlotStyle;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/Styles;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SlotStyleTransformer implements c {
    private final SlotStyles convertSlotStyle(SlotStyle slotStyle) {
        String border_color = slotStyle != null ? slotStyle.getBorder_color() : null;
        if (border_color == null) {
            border_color = "";
        }
        String background_color = slotStyle != null ? slotStyle.getBackground_color() : null;
        if (background_color == null) {
            background_color = "";
        }
        String text_color = slotStyle != null ? slotStyle.getText_color() : null;
        if (text_color == null) {
            text_color = "";
        }
        String secondary_text_color = slotStyle != null ? slotStyle.getSecondary_text_color() : null;
        if (secondary_text_color == null) {
            secondary_text_color = "";
        }
        String subtext_color = slotStyle != null ? slotStyle.getSubtext_color() : null;
        if (subtext_color == null) {
            subtext_color = "";
        }
        String subtext_background_color = slotStyle != null ? slotStyle.getSubtext_background_color() : null;
        if (subtext_background_color == null) {
            subtext_background_color = "";
        }
        String radio_button_color = slotStyle != null ? slotStyle.getRadio_button_color() : null;
        return new SlotStyles(border_color, background_color, text_color, secondary_text_color, subtext_color, subtext_background_color, radio_button_color != null ? radio_button_color : "", Float.valueOf(slotStyle != null ? slotStyle.getBackground_color_opacity() : b.DEFAULT_ASPECT_RATIO));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public SlotStylesData transform(@NotNull Styles t) {
        t.getClass();
        return new SlotStylesData(convertSlotStyle(t.getSelected()), convertSlotStyle(t.getDefault()), convertSlotStyle(t.getDisabled()));
    }
}
