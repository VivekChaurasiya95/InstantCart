package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.PageScrollBar;
import com.swiggy.gandalf.widgets.v2.ScrollStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.GridPageIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements in.swiggy.android.tejas.commons.transformers.c {
    public static GridPageIndicator a(PageScrollBar pageScrollBar) {
        String text_color;
        ScrollStyling scroll_styling;
        Padding padding;
        pageScrollBar.getClass();
        ScrollBarStyling scrollBarStyling = null;
        if (pageScrollBar.equals(new PageScrollBar(0, null, 0, 0, false, null, false, null, 255, null)) || pageScrollBar.getPage_count() == 0 || (text_color = pageScrollBar.getText_color()) == null || StringsKt.T(text_color)) {
            return null;
        }
        if (!Intrinsics.e(pageScrollBar.getScroll_styling(), new ScrollStyling(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null)) && pageScrollBar.getScroll_styling() != null && (scroll_styling = pageScrollBar.getScroll_styling()) != null && (padding = scroll_styling.getPadding()) != null) {
            scrollBarStyling = new ScrollBarStyling(new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()));
        }
        return new GridPageIndicator(pageScrollBar.getPage_count(), pageScrollBar.getIndicator_width(), pageScrollBar.getIndicator_height(), pageScrollBar.getIndicator_animation_enabled(), scrollBarStyling, pageScrollBar.getHas_scroll_styling(), pageScrollBar.getText_color());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((PageScrollBar) obj);
    }
}
