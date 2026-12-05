package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10403a = -1;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f10404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f10405d;

    public c1(a1 a1Var) {
        this.f10405d = a1Var;
    }

    public final Iterator a() {
        if (this.f10404c == null) {
            this.f10404c = this.f10405d.b.entrySet().iterator();
        }
        return this.f10404c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f10403a + 1;
        a1 a1Var = this.f10405d;
        return i2 < a1Var.f10394a.size() || (!a1Var.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i2 = this.f10403a + 1;
        this.f10403a = i2;
        a1 a1Var = this.f10405d;
        return i2 < a1Var.f10394a.size() ? (Map.Entry) a1Var.f10394a.get(this.f10403a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            defpackage.e.f("remove() was called before next()");
            return;
        }
        this.b = false;
        int i2 = a1.f10393f;
        a1 a1Var = this.f10405d;
        a1Var.b();
        if (this.f10403a >= a1Var.f10394a.size()) {
            a().remove();
            return;
        }
        int i3 = this.f10403a;
        this.f10403a = i3 - 1;
        a1Var.i(i3);
    }
}
