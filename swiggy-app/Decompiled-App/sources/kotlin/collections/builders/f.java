package kotlin.collections.builders;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f87326a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f87329e;

    public f(MapBuilder mapBuilder, int i2) {
        this.f87329e = i2;
        mapBuilder.getClass();
        this.f87326a = mapBuilder;
        this.f87327c = -1;
        this.f87328d = mapBuilder.f87309h;
        b();
    }

    public final void a() {
        if (this.f87326a.f87309h == this.f87328d) {
            return;
        }
        defpackage.e.h();
    }

    public final void b() {
        while (true) {
            int i2 = this.b;
            MapBuilder mapBuilder = this.f87326a;
            if (i2 >= mapBuilder.f87307f || mapBuilder.f87304c[i2] >= 0) {
                return;
            } else {
                this.b = i2 + 1;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f87326a.f87307f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87329e;
        MapBuilder mapBuilder = this.f87326a;
        switch (i2) {
            case 0:
                a();
                int i3 = this.b;
                if (i3 >= mapBuilder.f87307f) {
                    retrofit2.b.a();
                    return null;
                }
                this.b = i3 + 1;
                this.f87327c = i3;
                g gVar = new g(mapBuilder, i3);
                b();
                return gVar;
            case 1:
                a();
                int i4 = this.b;
                if (i4 >= mapBuilder.f87307f) {
                    retrofit2.b.a();
                    return null;
                }
                this.b = i4 + 1;
                this.f87327c = i4;
                Object obj = mapBuilder.f87303a[i4];
                b();
                return obj;
            default:
                a();
                int i5 = this.b;
                if (i5 >= mapBuilder.f87307f) {
                    retrofit2.b.a();
                    return null;
                }
                this.b = i5 + 1;
                this.f87327c = i5;
                Object[] objArr = mapBuilder.b;
                objArr.getClass();
                Object obj2 = objArr[this.f87327c];
                b();
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        if (this.f87327c == -1) {
            defpackage.e.f("Call next() before removing element from the iterator.");
            return;
        }
        MapBuilder mapBuilder = this.f87326a;
        mapBuilder.c();
        mapBuilder.l(this.f87327c);
        this.f87327c = -1;
        this.f87328d = mapBuilder.f87309h;
    }
}
