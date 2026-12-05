package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r[] f6479a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6480c = true;

    public d(q qVar, r[] rVarArr) {
        this.f6479a = rVarArr;
        rVarArr[0].a(qVar.f6498d, Integer.bitCount(qVar.f6496a) * 2, 0);
        this.b = 0;
        a();
    }

    public final void a() {
        int i2 = this.b;
        r[] rVarArr = this.f6479a;
        r rVar = rVarArr[i2];
        if (rVar.f6500c < rVar.b) {
            return;
        }
        while (-1 < i2) {
            int iB = b(i2);
            if (iB == -1) {
                r rVar2 = rVarArr[i2];
                int i3 = rVar2.f6500c;
                Object[] objArr = rVar2.f6499a;
                if (i3 < objArr.length) {
                    int length = objArr.length;
                    rVar2.f6500c = i3 + 1;
                    iB = b(i2);
                }
            }
            if (iB != -1) {
                this.b = iB;
                return;
            }
            if (i2 > 0) {
                r rVar3 = rVarArr[i2 - 1];
                int i4 = rVar3.f6500c;
                int length2 = rVar3.f6499a.length;
                rVar3.f6500c = i4 + 1;
            }
            rVarArr[i2].a(q.f6495e.f6498d, 0, 0);
            i2--;
        }
        this.f6480c = false;
    }

    public final int b(int i2) {
        r[] rVarArr = this.f6479a;
        r rVar = rVarArr[i2];
        int i3 = rVar.f6500c;
        if (i3 < rVar.b) {
            return i2;
        }
        Object[] objArr = rVar.f6499a;
        if (i3 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i3];
        obj.getClass();
        q qVar = (q) obj;
        if (i2 == 6) {
            r rVar2 = rVarArr[i2 + 1];
            Object[] objArr2 = qVar.f6498d;
            rVar2.a(objArr2, objArr2.length, 0);
        } else {
            rVarArr[i2 + 1].a(qVar.f6498d, Integer.bitCount(qVar.f6496a) * 2, 0);
        }
        return b(i2 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6480c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f6480c) {
            retrofit2.b.a();
            return null;
        }
        Object next = this.f6479a[this.b].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
