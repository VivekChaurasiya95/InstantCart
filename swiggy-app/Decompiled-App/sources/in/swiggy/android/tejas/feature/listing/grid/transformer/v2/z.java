package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.ScrollBar;
import com.swiggy.gandalf.widgets.v2.ScrollStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollBarInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements in.swiggy.android.tejas.commons.transformers.c {
    public static GridScrollBarInfo a(ScrollBar scrollBar) {
        ScrollStyling scroll_styling;
        Padding padding;
        scrollBar.getClass();
        if (scrollBar.equals(new ScrollBar(null, null, 0, 0, false, null, null, 127, null)) || (StringsKt.T(scrollBar.getScroll_thumb_color()) && StringsKt.T(scrollBar.getScroll_track_color()) && scrollBar.getWidth() == 0 && scrollBar.getHeight() == 0)) {
            return null;
        }
        ScrollBarStyling scrollBarStyling = (Intrinsics.e(scrollBar.getScroll_styling(), new ScrollStyling(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null)) || scrollBar.getScroll_styling() == null || (scroll_styling = scrollBar.getScroll_styling()) == null || (padding = scroll_styling.getPadding()) == null) ? null : new ScrollBarStyling(new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()));
        String scroll_thumb_color = scrollBar.getScroll_thumb_color();
        String str = StringsKt.T(scroll_thumb_color) ? null : scroll_thumb_color;
        String scroll_track_color = scrollBar.getScroll_track_color();
        return new GridScrollBarInfo(str, StringsKt.T(scroll_track_color) ? null : scroll_track_color, scrollBar.getWidth(), scrollBar.getHeight(), scrollBarStyling);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((ScrollBar) obj);
    }
}
