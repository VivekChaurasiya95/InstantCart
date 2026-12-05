package androidx.arch.core.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f879a;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f880c;

    public d(f fVar) {
        this.f880c = fVar;
    }

    @Override // androidx.arch.core.internal.e
    public final void a(c cVar) {
        c cVar2 = this.f879a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f878d;
            this.f879a = cVar3;
            this.b = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.f880c.f881a != null;
        }
        c cVar = this.f879a;
        return (cVar == null || cVar.f877c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            this.f879a = this.f880c.f881a;
        } else {
            c cVar = this.f879a;
            this.f879a = cVar != null ? cVar.f877c : null;
        }
        return this.f879a;
    }
}
