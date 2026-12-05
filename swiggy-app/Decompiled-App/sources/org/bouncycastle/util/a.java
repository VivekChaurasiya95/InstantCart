package org.bouncycastle.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90038a;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Cloneable f90039c;

    public /* synthetic */ a(Cloneable cloneable, int i2) {
        this.f90038a = i2;
        this.f90039c = cloneable;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f90038a;
        Object obj = this.f90039c;
        switch (i2) {
            case 0:
                return this.b < ((Object[]) obj).length;
            default:
                org.jsoup.nodes.b bVar = (org.jsoup.nodes.b) obj;
                while (true) {
                    int i3 = this.b;
                    if (i3 < bVar.f90268a && org.jsoup.nodes.b.j(bVar.b[i3])) {
                        this.b++;
                    }
                }
                return this.b < bVar.f90268a;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f90038a;
        Object obj = this.f90039c;
        switch (i2) {
            case 0:
                int i3 = this.b;
                Object[] objArr = (Object[]) obj;
                if (i3 != objArr.length) {
                    this.b = i3 + 1;
                    return objArr[i3];
                }
                throw new NoSuchElementException("Out of elements: " + this.b);
            default:
                org.jsoup.nodes.b bVar = (org.jsoup.nodes.b) obj;
                String[] strArr = bVar.b;
                int i4 = this.b;
                org.jsoup.nodes.a aVar = new org.jsoup.nodes.a(strArr[i4], bVar.f90269c[i4], bVar);
                this.b++;
                return aVar;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f90038a) {
            case 0:
                throw new UnsupportedOperationException("Cannot remove element from an Array.");
            default:
                org.jsoup.nodes.b bVar = (org.jsoup.nodes.b) this.f90039c;
                int i2 = this.b - 1;
                this.b = i2;
                bVar.l(i2);
                return;
        }
    }
}
