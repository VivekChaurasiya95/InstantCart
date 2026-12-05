package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4037a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4038c;

    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    public o1(IntRange intRange, r rVar) {
        Object defaultLazyKey;
        o1 o1VarH = rVar.h();
        int i2 = intRange.f87487a;
        if (i2 < 0) {
            androidx.compose.foundation.internal.a.c("negative nearestRange.first");
        }
        int iMin = Math.min(intRange.b, o1VarH.f4037a - 1);
        if (iMin < i2) {
            androidx.collection.h0 h0Var = androidx.collection.t0.f2197a;
            h0Var.getClass();
            this.b = h0Var;
            this.f4038c = new Object[0];
            this.f4037a = 0;
            return;
        }
        int i3 = (iMin - i2) + 1;
        this.f4038c = new Object[i3];
        this.f4037a = i2;
        androidx.collection.h0 h0Var2 = new androidx.collection.h0(i3);
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) o1VarH.b;
        if (i2 < 0 || i2 >= o1VarH.f4037a) {
            StringBuilder sbR = defpackage.w.r(i2, "Index ", ", size ");
            sbR.append(o1VarH.f4037a);
            androidx.compose.foundation.internal.a.e(sbR.toString());
        }
        if (iMin < 0 || iMin >= o1VarH.f4037a) {
            StringBuilder sbR2 = defpackage.w.r(iMin, "Index ", ", size ");
            sbR2.append(o1VarH.f4037a);
            androidx.compose.foundation.internal.a.e(sbR2.toString());
        }
        if (iMin < i2) {
            androidx.compose.foundation.internal.a.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i2 + ')');
        }
        int iC = l0.c(i2, cVar);
        int i4 = ((m) cVar.f6310a[iC]).f4024a;
        while (i4 <= iMin) {
            m mVar = (m) cVar.f6310a[iC];
            Function1 key = mVar.f4025c.getKey();
            int i5 = mVar.f4024a;
            int iMax = Math.max(i2, i5);
            int iMin2 = Math.min(iMin, (mVar.b + i5) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        defaultLazyKey = key.invoke(Integer.valueOf(iMax - i5));
                        defaultLazyKey = defaultLazyKey == null ? new DefaultLazyKey(iMax) : defaultLazyKey;
                    }
                    h0Var2.h(iMax, defaultLazyKey);
                    ((Object[]) this.f4038c)[iMax - this.f4037a] = defaultLazyKey;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i4 += mVar.b;
            iC++;
        }
        this.b = h0Var2;
    }

    public void a(int i2, a0 a0Var) {
        if (i2 < 0) {
            androidx.compose.foundation.internal.a.a("size should be >=0");
        }
        if (i2 == 0) {
            return;
        }
        m mVar = new m(this.f4037a, i2, a0Var);
        this.f4037a += i2;
        ((androidx.compose.runtime.collection.c) this.b).b(mVar);
    }

    public m b(int i2) {
        if (i2 < 0 || i2 >= this.f4037a) {
            StringBuilder sbR = defpackage.w.r(i2, "Index ", ", size ");
            sbR.append(this.f4037a);
            androidx.compose.foundation.internal.a.e(sbR.toString());
        }
        m mVar = (m) this.f4038c;
        if (mVar != null) {
            int i3 = mVar.f4024a;
            if (i2 < mVar.b + i3 && i3 <= i2) {
                return mVar;
            }
        }
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) this.b;
        m mVar2 = (m) cVar.f6310a[l0.c(i2, cVar)];
        this.f4038c = mVar2;
        return mVar2;
    }

    public int c(Object obj) {
        androidx.collection.h0 h0Var = (androidx.collection.h0) this.b;
        int iD = h0Var.d(obj);
        if (iD >= 0) {
            return h0Var.f2141c[iD];
        }
        return -1;
    }

    public Object d(int i2) {
        Object[] objArr = (Object[]) this.f4038c;
        int i3 = i2 - this.f4037a;
        if (i3 < 0 || i3 >= objArr.length) {
            return null;
        }
        return objArr[i3];
    }

    public o1() {
        this.b = new androidx.compose.runtime.collection.c(new m[16]);
    }
}
