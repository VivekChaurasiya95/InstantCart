package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.dinersone.v1.DineoutOffer;
import com.swiggy.presentation.dinersone.v1.Nudge;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridScrollDotIndicatorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeTransformer;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BA\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OffersInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridScrollDotIndicatorTransformer;", "gridScrollDotIndicatorTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "autoscrollTransformer", "Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DineoutOffer;", "dineoutOfferTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;", "nudgeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridScrollDotIndicatorTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/OffersInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridScrollDotIndicatorTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OffersInfoTransformer implements c {

    @NotNull
    private final c autoscrollTransformer;

    @NotNull
    private final c dineoutOfferTransformer;

    @NotNull
    private final GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer;

    @NotNull
    private final NudgeTransformer nudgeTransformer;

    public OffersInfoTransformer(@NotNull GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer, @NotNull c cVar, @NotNull c cVar2, @NotNull NudgeTransformer nudgeTransformer) {
        gridScrollDotIndicatorTransformer.getClass();
        cVar.getClass();
        cVar2.getClass();
        nudgeTransformer.getClass();
        this.gridScrollDotIndicatorTransformer = gridScrollDotIndicatorTransformer;
        this.autoscrollTransformer = cVar;
        this.dineoutOfferTransformer = cVar2;
        this.nudgeTransformer = nudgeTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public OffersInfo transform(@NotNull com.swiggy.presentation.dinersone.v1.OffersInfo t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.OffersInfo(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        List<DineoutOffer> offers = t.getOffers();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = offers.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer dineoutOffer = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer) this.dineoutOfferTransformer.transform((DineoutOffer) it.next());
            if (dineoutOffer != null) {
                arrayList.add(dineoutOffer);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        String title = t.getTitle();
        GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer = this.gridScrollDotIndicatorTransformer;
        DotScrollBar dot_scroll_bar = t.getDot_scroll_bar();
        if (dot_scroll_bar == null) {
            dot_scroll_bar = new DotScrollBar(null, null, 0, 0, 0, b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, null, false, null, 16383, null);
        }
        GridScrollDotIndicator gridScrollDotIndicatorTransform = gridScrollDotIndicatorTransformer.transform(dot_scroll_bar);
        c cVar = this.autoscrollTransformer;
        Layout.AutoScrollConfig auto_scroll_config = t.getAuto_scroll_config();
        if (auto_scroll_config == null) {
            auto_scroll_config = new Layout.AutoScrollConfig(false, 0, 0, null, null, 31, null);
        }
        AutoscrollConfig autoscrollConfig = (AutoscrollConfig) cVar.transform(auto_scroll_config);
        NudgeTransformer nudgeTransformer = this.nudgeTransformer;
        Nudge nudge = t.getNudge();
        if (nudge == null) {
            nudge = new Nudge(null, null, null, null, null, null, null, null, null, 511, null);
        }
        return new OffersInfo(title, arrayList, gridScrollDotIndicatorTransform, autoscrollConfig, nudgeTransformer.transform(nudge));
    }
}
