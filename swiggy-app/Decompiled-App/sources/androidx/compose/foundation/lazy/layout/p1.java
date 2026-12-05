package androidx.compose.foundation.lazy.layout;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 implements com.google.android.exoplayer2.upstream.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4043a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4047f;

    public p1(q1 q1Var, List list) {
        this.f4047f = q1Var;
        this.f4045d = list;
        this.f4046e = new List[list.size()];
        if (list.isEmpty()) {
            androidx.compose.foundation.internal.a.a("NestedPrefetchController shouldn't be created with no states");
        }
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public com.google.android.exoplayer2.upstream.j createDataSource() {
        com.google.android.exoplayer2.upstream.v vVar = new com.google.android.exoplayer2.upstream.v((String) this.f4047f, this.f4043a, this.b, this.f4044c, (in.swiggy.android.widget.compact.item.compose.factory.j) this.f4045d);
        com.google.android.exoplayer2.upstream.q qVar = (com.google.android.exoplayer2.upstream.q) this.f4046e;
        if (qVar != null) {
            vVar.C(qVar);
        }
        return vVar;
    }

    public p1() {
        this.f4045d = new in.swiggy.android.widget.compact.item.compose.factory.j((byte) 0, 8);
        this.f4043a = 8000;
        this.b = 8000;
    }
}
