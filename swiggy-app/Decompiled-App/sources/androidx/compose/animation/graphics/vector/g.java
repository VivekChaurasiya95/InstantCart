package androidx.compose.animation.graphics.vector;

import androidx.collection.p0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2759a;
    public final Ordering b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2760c;

    public g(ArrayList arrayList, Ordering ordering) {
        this.f2759a = arrayList;
        this.b = ordering;
        int i2 = f.f2758a[ordering.ordinal()];
        Object obj = null;
        int iC = 0;
        int i3 = 1;
        if (i2 == 1) {
            if (!arrayList.isEmpty()) {
                Object obj2 = arrayList.get(0);
                int iC2 = ((e) obj2).c();
                int size = arrayList.size() - 1;
                if (1 <= size) {
                    while (true) {
                        Object obj3 = arrayList.get(i3);
                        int iC3 = ((e) obj3).c();
                        if (iC2 < iC3) {
                            obj2 = obj3;
                            iC2 = iC3;
                        }
                        if (i3 == size) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                obj = obj2;
            }
            e eVar = (e) obj;
            if (eVar != null) {
                iC = eVar.c();
            }
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                throw null;
            }
            int size2 = arrayList.size();
            int iC4 = 0;
            while (iC < size2) {
                iC4 += ((e) arrayList.get(iC)).c();
                iC++;
            }
            iC = iC4;
        }
        this.f2760c = iC;
    }

    @Override // androidx.compose.animation.graphics.vector.e
    public final void b(p0 p0Var, int i2, int i3) {
        int i4 = f.f2758a[this.b.ordinal()];
        int i5 = 0;
        ArrayList arrayList = this.f2759a;
        if (i4 == 1) {
            int size = arrayList.size();
            while (i5 < size) {
                ((e) arrayList.get(i5)).b(p0Var, i2, i3);
                i5++;
            }
            return;
        }
        if (i4 != 2) {
            androidx.work.impl.model.p.j();
            return;
        }
        int size2 = arrayList.size();
        while (i5 < size2) {
            e eVar = (e) arrayList.get(i5);
            eVar.b(p0Var, i2, i3);
            i3 += eVar.c();
            i5++;
        }
    }

    @Override // androidx.compose.animation.graphics.vector.e
    public final int c() {
        return this.f2760c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f2759a.equals(gVar.f2759a) && this.b == gVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2759a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimatorSet(animators=" + this.f2759a + ", ordering=" + this.b + ')';
    }
}
