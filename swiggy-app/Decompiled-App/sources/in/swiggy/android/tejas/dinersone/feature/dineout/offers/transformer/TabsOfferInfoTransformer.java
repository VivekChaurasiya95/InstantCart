package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
import com.swiggy.presentation.dinersone.v1.OffersTab;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.TabsOfferInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B9\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/TabsOfferInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;", "Lcom/swiggy/presentation/dinersone/v1/OffersTab;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersTab;", "offersTabTransformer", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "toolTipInfoTransformer", "Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;", "tabEntityTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabsOfferInfoTransformer implements c {

    @NotNull
    private final c offersTabTransformer;

    @NotNull
    private final TabEntityTransformer tabEntityTransformer;

    @NotNull
    private final c toolTipInfoTransformer;

    public TabsOfferInfoTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull TabEntityTransformer tabEntityTransformer) {
        cVar.getClass();
        cVar2.getClass();
        tabEntityTransformer.getClass();
        this.offersTabTransformer = cVar;
        this.toolTipInfoTransformer = cVar2;
        this.tabEntityTransformer = tabEntityTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public TabsOfferInfo transform(@NotNull com.swiggy.presentation.dinersone.v1.TabsOfferInfo t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.TabsOfferInfo(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        List<OffersTab> offers_tab = t.getOffers_tab();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = offers_tab.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersTab offersTab = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersTab) this.offersTabTransformer.transform((OffersTab) it.next());
            if (offersTab != null) {
                arrayList.add(offersTab);
            }
        }
        c cVar = this.toolTipInfoTransformer;
        TooltipInfo tooltip = t.getTooltip();
        if (tooltip == null) {
            tooltip = new TooltipInfo(null, null, null, null, 0, 0, null, null, null, 511, null);
        }
        ToolTipInfoEntity toolTipInfoEntity = (ToolTipInfoEntity) cVar.transform(tooltip);
        Layout.CornerRadius corner_radius = t.getCorner_radius();
        float bottom_right = b.DEFAULT_ASPECT_RATIO;
        float top_left = corner_radius != null ? corner_radius.getTop_left() : 0.0f;
        Layout.CornerRadius corner_radius2 = t.getCorner_radius();
        float top_right = corner_radius2 != null ? corner_radius2.getTop_right() : 0.0f;
        Layout.CornerRadius corner_radius3 = t.getCorner_radius();
        float bottom_left = corner_radius3 != null ? corner_radius3.getBottom_left() : 0.0f;
        Layout.CornerRadius corner_radius4 = t.getCorner_radius();
        if (corner_radius4 != null) {
            bottom_right = corner_radius4.getBottom_right();
        }
        CornerRadius cornerRadius = new CornerRadius(top_left, top_right, bottom_left, bottom_right);
        if (arrayList.isEmpty()) {
            return null;
        }
        TabEntityTransformer tabEntityTransformer = this.tabEntityTransformer;
        Tab tab_style = t.getTab_style();
        if (tab_style == null) {
            tab_style = new Tab(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 4095, null);
        }
        return new TabsOfferInfo(arrayList, tabEntityTransformer.transform(tab_style), toolTipInfoEntity, cornerRadius, cornerRadius);
    }
}
