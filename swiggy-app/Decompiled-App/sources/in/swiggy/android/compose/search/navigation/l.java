package in.swiggy.android.compose.search.navigation;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements in.swiggy.android.listingkit.interfaces.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f36399a;
    public final k0 b;

    public l(in.swiggy.android.listingkit.interfaces.k kVar, m mVar, k0 k0Var) {
        kVar.getClass();
        k0Var.getClass();
        this.f36399a = kVar;
        this.b = k0Var;
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void c(HashMap map, String str, String str2) {
        str.getClass();
        this.f36399a.c(map, str, m.a(str2, this.b.f36398a));
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void h(String str, String str2, ArrayList arrayList, HashMap map) {
        str.getClass();
        this.f36399a.h(str, m.a(str2, this.b.f36398a), arrayList, map);
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2) {
        str.getClass();
        this.f36399a.r(str, m.a(str2, this.b.f36398a), map, arrayList, map2);
    }
}
