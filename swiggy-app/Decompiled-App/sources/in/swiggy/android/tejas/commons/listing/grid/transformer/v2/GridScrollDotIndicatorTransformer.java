package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.ScrollStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridScrollDotIndicatorTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "<init>", "()V", "t", "", "isInvalid", "(Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;)Z", "transform", "(Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;)Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridScrollDotIndicatorTransformer implements c {
    private final boolean isInvalid(DotScrollBar t) {
        return Intrinsics.e(t, new DotScrollBar(null, null, 0, 0, 0, b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, null, false, null, 16383, null)) || StringsKt.T(t.getActive_color()) || StringsKt.T(t.getInactive_color()) || t.getActive_size() == 0 || t.getInactive_medium_size() == 0 || t.getInactive_small_size() == 0;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GridScrollDotIndicator transform(@NotNull DotScrollBar t) {
        ScrollStyling scroll_styling;
        Padding padding;
        t.getClass();
        if (isInvalid(t)) {
            return null;
        }
        ScrollBarStyling scrollBarStyling = (Intrinsics.e(t.getScroll_styling(), new ScrollStyling(null, b.DEFAULT_ASPECT_RATIO, null, 7, null)) || t.getScroll_styling() == null || (scroll_styling = t.getScroll_styling()) == null || (padding = scroll_styling.getPadding()) == null) ? null : new ScrollBarStyling(new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()));
        String active_color = t.getActive_color();
        String inactive_color = t.getInactive_color();
        float active_size = t.getActive_size();
        float inactive_medium_size = t.getInactive_medium_size();
        float inactive_small_size = t.getInactive_small_size();
        int window_size = t.getWindow_size();
        float dot_spacing = t.getDot_spacing();
        boolean show_count = t.getShow_count();
        String text_color = t.getText_color();
        return new GridScrollDotIndicator(active_color, inactive_color, active_size, inactive_medium_size, inactive_small_size, window_size, dot_spacing, show_count, StringsKt.T(text_color) ? null : text_color, scrollBarStyling);
    }
}
