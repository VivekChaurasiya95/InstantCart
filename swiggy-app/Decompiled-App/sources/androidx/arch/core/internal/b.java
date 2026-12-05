package androidx.arch.core.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f874a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f875c;

    public b(c cVar, c cVar2, int i2) {
        this.f875c = i2;
        this.f874a = cVar2;
        this.b = cVar;
    }

    @Override // androidx.arch.core.internal.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f874a == cVar && cVar == this.b) {
            this.b = null;
            this.f874a = null;
        }
        c cVar3 = this.f874a;
        if (cVar3 == cVar) {
            switch (this.f875c) {
                case 0:
                    cVar2 = cVar3.f878d;
                    break;
                default:
                    cVar2 = cVar3.f877c;
                    break;
            }
            this.f874a = cVar2;
        }
        c cVar4 = this.b;
        if (cVar4 == cVar) {
            c cVar5 = this.f874a;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.b = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f875c) {
            case 0:
                return cVar.f877c;
            default:
                return cVar.f878d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.b;
        c cVar2 = this.f874a;
        this.b = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
