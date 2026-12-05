package coil3;

import android.content.Context;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class r {
    public static o a(Context context) {
        org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(context);
        h hVar = (h) eVar.f90187d;
        androidx.core.view.accessibility.d dVar = s.f13845a;
        Unit unit = Unit.f87273a;
        LinkedHashMap linkedHashMap = hVar.f13607a;
        if (unit != null) {
            linkedHashMap.put(dVar, unit);
        } else {
            linkedHashMap.remove(dVar);
        }
        Context context2 = (Context) eVar.b;
        coil3.request.d dVar2 = (coil3.request.d) eVar.f90186c;
        coil3.request.d dVar3 = new coil3.request.d(dVar2.f13787a, dVar2.b, dVar2.f13788c, dVar2.f13789d, dVar2.f13790e, dVar2.f13791f, dVar2.f13792g, dVar2.f13793h, dVar2.f13794i, dVar2.f13795j, dVar2.f13796k, dVar2.f13797l, dVar2.f13798m, new i(in.swiggy.android.orderdetails.utils.b.k0(hVar.f13607a)));
        Lazy lazy = LazyKt.lazy(new k(0));
        Lazy lazy2 = LazyKt.lazy(new androidx.activity.e(eVar, 26));
        Lazy lazy3 = LazyKt.lazy(new k(1));
        EmptyList emptyList = EmptyList.f87280a;
        return new o(new n(context2, dVar3, lazy, lazy2, lazy3, new d(emptyList, emptyList, emptyList, emptyList, emptyList)));
    }
}
