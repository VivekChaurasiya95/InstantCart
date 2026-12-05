package in.swiggy.android.instamart.repository;

import android.net.Uri;
import in.swiggy.android.instamart_base.store.StoreType;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f54064a;
    public final dagger.a b;

    public b(k kVar, dagger.a aVar) {
        kVar.getClass();
        aVar.getClass();
        this.f54064a = kVar;
        this.b = aVar;
    }

    public final String a(String str) {
        str.getClass();
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        StoreType storeType = StoreType.PRIMARY;
        k kVar = this.f54064a;
        String strF = kVar.f(storeType);
        String strF2 = kVar.f(StoreType.SECONDARY);
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.b.get())).f85010f.getValue()).f84864a;
        if (eVar != null) {
            builderBuildUpon.getClass();
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "lat", String.valueOf(eVar.f85061a));
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "lng", String.valueOf(eVar.b));
        }
        if (strF != null) {
            builderBuildUpon.getClass();
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "pod_id", strF);
        }
        if (strF2 != null) {
            builderBuildUpon.getClass();
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "sec_pod_id", strF2);
        }
        String string = builderBuildUpon.build().toString();
        string.getClass();
        return string;
    }
}
