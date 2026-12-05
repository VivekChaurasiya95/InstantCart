package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f3872a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f3878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3879i;

    public x(h hVar) {
        this.f3872a = hVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u(0, 0));
        this.b = arrayList;
        this.f3876f = -1;
        this.f3877g = new ArrayList();
        this.f3878h = EmptyList.f87280a;
    }

    public final int a() {
        return ((int) Math.sqrt((((double) d()) * 1.0d) / ((double) this.f3879i))) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    public final w b(int i2) {
        int i3;
        boolean z;
        int i4;
        int i5;
        List list;
        if (!this.f3872a.f3813c) {
            int i6 = this.f3879i;
            int i7 = i2 * i6;
            int iD = d() - i7;
            if (i6 > iD) {
                i6 = iD;
            }
            if (i6 < 0) {
                i6 = 0;
            }
            if (i6 == this.f3878h.size()) {
                list = this.f3878h;
            } else {
                ArrayList arrayList = new ArrayList(i6);
                for (int i8 = 0; i8 < i6; i8++) {
                    arrayList.add(new b(n.a(1)));
                }
                this.f3878h = arrayList;
                list = arrayList;
            }
            return new w(i7, list);
        }
        int iA = i2 / a();
        ArrayList arrayList2 = this.b;
        int iMin = Math.min(iA, arrayList2.size() - 1);
        int iA2 = a() * iMin;
        int iIntValue = ((u) arrayList2.get(iMin)).f3869a;
        int iE = ((u) arrayList2.get(iMin)).b;
        int i9 = this.f3873c;
        ArrayList arrayList3 = this.f3877g;
        if (iA2 <= i9 && i9 <= i2) {
            iIntValue = this.f3874d;
            iE = this.f3875e;
            iA2 = i9;
        } else if (iMin == this.f3876f && (i3 = i2 - iA2) < arrayList3.size()) {
            iIntValue = ((Number) arrayList3.get(i3)).intValue();
            iA2 = i2;
            iE = 0;
        }
        if (iA2 % a() == 0) {
            int i10 = i2 - iA2;
            z = 2 <= i10 && i10 < a();
        }
        if (z) {
            this.f3876f = iMin;
            arrayList3.clear();
        }
        if (iA2 > i2) {
            androidx.compose.foundation.internal.a.c("currentLine (" + iA2 + ") > lineIndex (" + i2 + ')');
        }
        while (iA2 < i2 && iIntValue < d()) {
            if (z) {
                arrayList3.add(Integer.valueOf(iIntValue));
            }
            int i11 = 0;
            while (i11 < this.f3879i && iIntValue < d()) {
                if (iE == 0) {
                    i5 = iE;
                    iE = e(iIntValue);
                } else {
                    i5 = 0;
                }
                i11 += iE;
                if (i11 > this.f3879i) {
                    break;
                }
                iIntValue++;
                iE = i5;
            }
            iA2++;
            if (iA2 % a() == 0 && iIntValue < d()) {
                if (arrayList2.size() != iA2 / a()) {
                    androidx.compose.foundation.internal.a.c("invalid starting point");
                }
                arrayList2.add(new u(iIntValue, iE));
            }
        }
        this.f3873c = i2;
        this.f3874d = iIntValue;
        this.f3875e = iE;
        ArrayList arrayList4 = new ArrayList();
        int i12 = 0;
        int i13 = iIntValue;
        while (i12 < this.f3879i && i13 < d()) {
            if (iE == 0) {
                int i14 = iE;
                iE = e(i13);
                i4 = i14;
            } else {
                i4 = 0;
            }
            i12 += iE;
            if (i12 > this.f3879i) {
                break;
            }
            i13++;
            arrayList4.add(new b(n.a(iE)));
            iE = i4;
        }
        return new w(iIntValue, arrayList4);
    }

    public final int c(int i2) {
        int i3;
        if (d() <= 0) {
            return 0;
        }
        if (i2 >= d()) {
            androidx.compose.foundation.internal.a.a("ItemIndex > total count");
        }
        if (!this.f3872a.f3813c) {
            return i2 / this.f3879i;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        kotlin.collections.a0.n(arrayList.size(), size);
        int i4 = size - 1;
        int i5 = 0;
        while (true) {
            if (i5 > i4) {
                i3 = -(i5 + 1);
                break;
            }
            i3 = (i5 + i4) >>> 1;
            int i6 = ((u) arrayList.get(i3)).f3869a - i2;
            if (i6 >= 0) {
                if (i6 <= 0) {
                    break;
                }
                i4 = i3 - 1;
            } else {
                i5 = i3 + 1;
            }
        }
        if (i3 < 0) {
            i3 = (-i3) - 2;
        }
        int iA = a() * i3;
        int i7 = ((u) arrayList.get(i3)).f3869a;
        if (i7 > i2) {
            androidx.compose.foundation.internal.a.a("currentItemIndex > itemIndex");
        }
        int i8 = 0;
        while (i7 < i2) {
            int i9 = i7 + 1;
            int iE = e(i7);
            i8 += iE;
            int i10 = this.f3879i;
            if (i8 >= i10) {
                if (i8 == i10) {
                    iA++;
                    i8 = 0;
                } else {
                    iA++;
                    i8 = iE;
                }
            }
            if (iA % a() == 0 && iA / a() >= arrayList.size()) {
                arrayList.add(new u(i9 - (i8 > 0 ? 1 : 0), 0));
            }
            i7 = i9;
        }
        return e(i2) + i8 > this.f3879i ? iA + 1 : iA;
    }

    public final int d() {
        return this.f3872a.b.f4037a;
    }

    public final int e(int i2) {
        androidx.compose.foundation.lazy.layout.m mVarB = this.f3872a.b.b(i2);
        int i3 = i2 - mVarB.f4024a;
        return (int) ((b) ((g) mVarB.f4025c).b.invoke(v.f3870a, Integer.valueOf(i3))).f3789a;
    }
}
