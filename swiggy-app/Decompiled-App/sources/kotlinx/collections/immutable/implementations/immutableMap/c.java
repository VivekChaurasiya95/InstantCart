package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k[] f87635a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f87636c;

    public c(j jVar, k[] kVarArr) {
        jVar.getClass();
        this.f87635a = kVarArr;
        this.f87636c = true;
        k kVar = kVarArr[0];
        Object[] objArr = jVar.f87651d;
        int iBitCount = Integer.bitCount(jVar.f87649a) * 2;
        kVar.getClass();
        objArr.getClass();
        kVar.f87652a = objArr;
        kVar.b = iBitCount;
        kVar.f87653c = 0;
        this.b = 0;
        a();
    }

    public final void a() {
        int i2 = this.b;
        k[] kVarArr = this.f87635a;
        k kVar = kVarArr[i2];
        if (kVar.f87653c < kVar.b) {
            return;
        }
        while (-1 < i2) {
            int iB = b(i2);
            if (iB == -1) {
                k kVar2 = kVarArr[i2];
                int i3 = kVar2.f87653c;
                Object[] objArr = kVar2.f87652a;
                if (i3 < objArr.length) {
                    int length = objArr.length;
                    kVar2.f87653c = i3 + 1;
                    iB = b(i2);
                }
            }
            if (iB != -1) {
                this.b = iB;
                return;
            }
            if (i2 > 0) {
                k kVar3 = kVarArr[i2 - 1];
                int i4 = kVar3.f87653c;
                int length2 = kVar3.f87652a.length;
                kVar3.f87653c = i4 + 1;
            }
            k kVar4 = kVarArr[i2];
            Object[] objArr2 = j.f87648e.f87651d;
            kVar4.getClass();
            objArr2.getClass();
            kVar4.f87652a = objArr2;
            kVar4.b = 0;
            kVar4.f87653c = 0;
            i2--;
        }
        this.f87636c = false;
    }

    public final int b(int i2) {
        k[] kVarArr = this.f87635a;
        k kVar = kVarArr[i2];
        int i3 = kVar.f87653c;
        if (i3 < kVar.b) {
            return i2;
        }
        Object[] objArr = kVar.f87652a;
        if (i3 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i3];
        obj.getClass();
        j jVar = (j) obj;
        if (i2 == 6) {
            k kVar2 = kVarArr[i2 + 1];
            Object[] objArr2 = jVar.f87651d;
            int length2 = objArr2.length;
            kVar2.getClass();
            kVar2.f87652a = objArr2;
            kVar2.b = length2;
            kVar2.f87653c = 0;
        } else {
            k kVar3 = kVarArr[i2 + 1];
            Object[] objArr3 = jVar.f87651d;
            int iBitCount = Integer.bitCount(jVar.f87649a) * 2;
            kVar3.getClass();
            objArr3.getClass();
            kVar3.f87652a = objArr3;
            kVar3.b = iBitCount;
            kVar3.f87653c = 0;
        }
        return b(i2 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87636c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f87636c) {
            retrofit2.b.a();
            return null;
        }
        Object next = this.f87635a[this.b].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
