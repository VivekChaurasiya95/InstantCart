package androidx.constraintlayout.compose;

import androidx.compose.ui.layout.b1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8952a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f8953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.constraintlayout.core.state.b f8954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f8956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LayoutDirection f8958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f8959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f8961k;

    public x(b1 b1Var) {
        b1Var.getClass();
        HashMap map = new HashMap();
        this.f8952a = map;
        this.b = new HashMap();
        this.f8953c = new HashMap();
        androidx.constraintlayout.core.state.b bVar = new androidx.constraintlayout.core.state.b(this);
        this.f8954d = bVar;
        this.f8955e = new ArrayList();
        new ArrayList();
        bVar.f9072a = 0;
        map.put(0, bVar);
        this.f8956f = b1Var;
        this.f8957g = androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
        this.f8959i = new ArrayList();
        this.f8960j = true;
        this.f8961k = new LinkedHashSet();
    }

    public final androidx.constraintlayout.core.state.b a(Object obj) {
        HashMap map = this.f8952a;
        androidx.constraintlayout.core.state.d dVar = (androidx.constraintlayout.core.state.d) map.get(obj);
        Object obj2 = dVar;
        if (dVar == null) {
            androidx.constraintlayout.core.state.b bVar = new androidx.constraintlayout.core.state.b(this);
            map.put(obj, bVar);
            bVar.f9072a = obj;
            obj2 = bVar;
        }
        if (obj2 instanceof androidx.constraintlayout.core.state.b) {
            return (androidx.constraintlayout.core.state.b) obj2;
        }
        return null;
    }

    public final int b(androidx.compose.ui.unit.g gVar) {
        return this.f8956f.S(gVar.f8729a);
    }
}
