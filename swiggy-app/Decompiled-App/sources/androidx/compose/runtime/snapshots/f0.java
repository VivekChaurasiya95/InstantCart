package androidx.compose.runtime.snapshots;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SnapshotStateSet f6719a;
    public final Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6722e;

    public f0(SnapshotStateSet snapshotStateSet, Iterator it) {
        this.f6719a = snapshotStateSet;
        this.b = it;
        g0 g0Var = snapshotStateSet.f6692a;
        g0Var.getClass();
        this.f6722e = ((g0) m.h(g0Var)).f6725d;
        this.f6720c = this.f6721d;
        this.f6721d = it.hasNext() ? it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6721d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        g0 g0Var = this.f6719a.f6692a;
        g0Var.getClass();
        if (((g0) m.h(g0Var)).f6725d != this.f6722e) {
            defpackage.e.h();
            return null;
        }
        this.f6720c = this.f6721d;
        Iterator it = this.b;
        this.f6721d = it.hasNext() ? it.next() : null;
        Object obj = this.f6720c;
        if (obj != null) {
            return obj;
        }
        kotlinx.io.a.z();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        SnapshotStateSet snapshotStateSet = this.f6719a;
        g0 g0Var = snapshotStateSet.f6692a;
        g0Var.getClass();
        if (((g0) m.h(g0Var)).f6725d != this.f6722e) {
            defpackage.e.h();
            return;
        }
        Object obj = this.f6720c;
        if (obj == null) {
            kotlinx.io.a.z();
            return;
        }
        snapshotStateSet.remove(obj);
        this.f6720c = null;
        g0 g0Var2 = snapshotStateSet.f6692a;
        g0Var2.getClass();
        this.f6722e = ((g0) m.h(g0Var2)).f6725d;
    }
}
