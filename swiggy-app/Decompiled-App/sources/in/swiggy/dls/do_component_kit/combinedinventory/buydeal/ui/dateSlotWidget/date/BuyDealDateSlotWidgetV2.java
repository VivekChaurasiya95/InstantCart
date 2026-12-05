package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date;

import android.content.Context;
import android.util.AttributeSet;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.f;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/BuyDealDateSlotWidgetV2;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/BuyDealDateSlotWidget;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/cardcontainer/a;", "getCardContainerDataModel", "()Lin/swiggy/android/dls/cardcontainer/a;", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BuyDealDateSlotWidgetV2 extends BuyDealDateSlotWidget {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealDateSlotWidgetV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget
    @NotNull
    public in.swiggy.android.dls.cardcontainer.a getCardContainerDataModel() {
        return new in.swiggy.android.dls.cardcontainer.a(l.b, f.f44052m, h.f44054a, CardThemeColor.CANVAS_SECONDARY, b.DEFAULT_ASPECT_RATIO, false, 48);
    }
}
