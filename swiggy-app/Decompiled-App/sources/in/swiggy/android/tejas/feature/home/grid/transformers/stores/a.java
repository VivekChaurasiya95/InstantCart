package in.swiggy.android.tejas.feature.home.grid.transformers.stores;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.stores.v1.Store;
import com.swiggy.presentation.stores.v1.StoreInfo;
import com.swiggy.presentation.stores.v1.StoresInfoWithStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.grid.model.stores.g;
import in.swiggy.android.tejas.feature.home.grid.model.stores.h;
import java.util.ArrayList;
import kotlin.collections.a0;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analytics;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c storeInfoTransformer;

    public a(d dVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.storeInfoTransformer = dVar;
        this.analytics = cVar;
        this.ctaTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StoresInfoWithStyle storesInfoWithStyle = (StoresInfoWithStyle) obj;
        storesInfoWithStyle.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj2 : storesInfoWithStyle.getStores()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            Store store = (Store) obj2;
            in.swiggy.android.tejas.commons.transformers.c cVar = this.storeInfoTransformer;
            StoreInfo info = store.getInfo();
            if (info == null) {
                info = new StoreInfo(null, 0L, null, null, null, null, null, null, null, false, false, false, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
            }
            g gVar = (g) cVar.transform(info);
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analytics;
            Analytics analytics = store.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
            Cta cta = store.getCta();
            if (cta == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta2 = (CTA) cVar3.transform(cta);
            if (gVar != null) {
                arrayList.add(new h(gVar, analyticsData, cta2, gVar.c()));
            }
            i2 = i3;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.stores.c(arrayList);
    }
}
