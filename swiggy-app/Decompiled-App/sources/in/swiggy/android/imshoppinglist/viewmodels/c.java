package in.swiggy.android.imshoppinglist.viewmodels;

import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f53365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f53366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f53367f;

    public c(in.swiggy.android.analytics.interfaces.a aVar, k kVar) {
        aVar.getClass();
        kVar.getClass();
        this.f53365d = aVar;
        this.f53366e = kVar;
        this.f53367f = kotlinx.coroutines.flow.i.a(-1);
    }

    public final in.swiggy.android.analytics.gtm.c R3(int i2, String str, String str2, HashMap map) {
        str2.getClass();
        String strF = this.f53366e.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        HashMap mapE = p0.e(new Pair("storeId", strF), new Pair("bl", "IM"));
        mapE.putAll(map);
        in.swiggy.android.analytics.gtm.c cVarV = this.f53365d.v(i2, "easy-cart-halfcard", str, str2, mapE);
        cVarV.getClass();
        return cVarV;
    }
}
