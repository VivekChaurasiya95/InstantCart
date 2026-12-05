package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import com.swiggy.presentation.dinersone.v1.OffersInfo;
import com.swiggy.presentation.dinersone.v1.SegmentInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersTab;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OffersTabTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/OffersTab;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersTab;", "Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "segmentInfoTransformer", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "offersInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/OffersTab;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersTab;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OffersTabTransformer implements c {

    @NotNull
    private final c offersInfoTransformer;

    @NotNull
    private final c segmentInfoTransformer;

    public OffersTabTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.segmentInfoTransformer = cVar;
        this.offersInfoTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public OffersTab transform(@NotNull com.swiggy.presentation.dinersone.v1.OffersTab t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.OffersTab(null, null, null, 7, null))) {
            return null;
        }
        c cVar = this.offersInfoTransformer;
        OffersInfo tab_offers = t.getTab_offers();
        if (tab_offers == null) {
            tab_offers = new OffersInfo(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo offersInfo = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo) cVar.transform(tab_offers);
        c cVar2 = this.segmentInfoTransformer;
        SegmentInfo tab_info = t.getTab_info();
        if (tab_info == null) {
            tab_info = new SegmentInfo(null, null, false, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.offers.model.SegmentInfo segmentInfo = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.SegmentInfo) cVar2.transform(tab_info);
        if (offersInfo == null || segmentInfo == null) {
            return null;
        }
        return new OffersTab(segmentInfo, offersInfo);
    }
}
