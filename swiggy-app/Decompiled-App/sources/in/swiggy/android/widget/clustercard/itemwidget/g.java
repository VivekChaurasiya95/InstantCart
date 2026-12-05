package in.swiggy.android.widget.clustercard.itemwidget;

import android.content.res.Resources;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69370a;
    public final /* synthetic */ ItemWidgetListItemComponent b;

    public /* synthetic */ g(ItemWidgetListItemComponent itemWidgetListItemComponent, int i2) {
        this.f69370a = i2;
        this.b = itemWidgetListItemComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f69370a;
        ItemWidgetListItemComponent itemWidgetListItemComponent = this.b;
        switch (i2) {
            case 0:
                int i3 = ItemWidgetListItemComponent.f69320e;
                Resources resources = itemWidgetListItemComponent.getResources();
                resources.getClass();
                int i4 = resources.getConfiguration().smallestScreenWidthDp;
                TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                TextStyleV2 textStyleV3 = i4 > 370 ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2;
                TextStyleV2 textStyleV4 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM;
                return new a0(textStyleV3, i4 > 370 ? textStyleV2 : textStyleV4, i4 > 370 ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : textStyleV2, i4 > 370 ? textStyleV2 : textStyleV4, kotlin.ranges.r.d((resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_1dp) * i4) / 10, resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_34dp), resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_38dp)));
            case 1:
                return itemWidgetListItemComponent.b.f69278h.getSpotlightAnchorView();
            default:
                return itemWidgetListItemComponent.b.f69278h.getSpotlightAnchorView();
        }
    }
}
