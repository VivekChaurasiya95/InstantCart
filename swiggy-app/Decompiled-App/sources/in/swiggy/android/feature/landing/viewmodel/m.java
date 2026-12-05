package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.commons.utils.AppType;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public class m extends in.swiggy.android.viewmodelfactoryutils.f {
    public final Lazy u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, AppType appType) {
        super(in.swiggy.android.foodcommons.d.sort_facets_no_results, null);
        kVar.getClass();
        appType.getClass();
        this.u = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.b(7, cVar, kVar, appType));
    }
}
