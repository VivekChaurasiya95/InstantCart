package in.swiggy.android.dagger;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class o9 implements in.swiggy.android.listingkit.interfaces.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.b2 f40085a;

    public o9(in.swiggy.android.widget.compose.kit.b2 b2Var) {
        this.f40085a = b2Var;
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void c(HashMap map, String str, String str2) {
        str.getClass();
        if (str2 != null) {
            this.f40085a.f69854a.a(new in.swiggy.android.widget.compose.kit.n1(str2));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void h(String str, String str2, ArrayList arrayList, HashMap map) {
        str.getClass();
        c(map, str, str2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2) {
        str.getClass();
        c(map, str, str2);
    }
}
