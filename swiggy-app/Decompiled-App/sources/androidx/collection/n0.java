package androidx.collection;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2173a = 0;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.sequences.m f2174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2175d;

    public n0(r0 r0Var) {
        this.f2175d = r0Var;
        this.f2174c = kotlin.sequences.o.a(new MutableSetWrapper$iterator$1$iterator$1(r0Var, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2173a) {
            case 0:
                break;
        }
        return this.f2174c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2173a) {
            case 0:
                break;
        }
        return this.f2174c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.f2173a;
        Object obj = this.f2175d;
        switch (i2) {
            case 0:
                int i3 = this.b;
                if (i3 != -1) {
                    ((o0) obj).b.i(i3);
                    this.b = -1;
                }
                break;
            default:
                int i4 = this.b;
                if (i4 != -1) {
                    ((r0) obj).b.m(i4);
                    this.b = -1;
                }
                break;
        }
    }

    public n0(o0 o0Var) {
        this.f2175d = o0Var;
        this.f2174c = kotlin.sequences.o.a(new MutableOrderedSetWrapper$iterator$1$iterator$1(o0Var, this, null));
    }
}
