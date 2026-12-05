package in.swiggy.android.compose.search.result;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f36869a;
    public final c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f36870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.t f36871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f36873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f36874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.q f36875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f36879l;

    public h(b0 b0Var, c0 c0Var, List list, androidx.compose.foundation.lazy.staggeredgrid.t tVar, boolean z, Map map, List list2, in.swiggy.android.commonapp.search.compose.result.overlays.q qVar) {
        list.getClass();
        list2.getClass();
        this.f36869a = b0Var;
        this.b = c0Var;
        this.f36870c = list;
        this.f36871d = tVar;
        this.f36872e = z;
        this.f36873f = map;
        this.f36874g = list2;
        this.f36875h = qVar;
        this.f36876i = 0;
        this.f36877j = 0;
        this.f36878k = 0;
        this.f36879l = new LinkedHashMap();
    }

    public final void a() {
        c0 c0Var = this.b;
        in.swiggy.android.compose.search.result.filters.i0 i0Var = c0Var.f36578f;
        if (i0Var != null) {
            i0Var.a();
        }
        in.swiggy.android.compose.search.result.filters.i0 i0Var2 = c0Var.f36579g;
        if (i0Var2 != null) {
            i0Var2.a();
        }
    }

    public final ArrayList b() {
        List list = this.f36870c;
        Collection collectionValues = this.f36879l.values();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((j) it.next()).f36891a);
        }
        return CollectionsKt.j0(arrayList, list);
    }
}
