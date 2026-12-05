package in.swiggy.android.bottombar;

import defpackage.w;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30799a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f30800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f30801d;

    public e(List list, boolean z, f fVar, k kVar) {
        list.getClass();
        this.f30799a = list;
        this.b = z;
        this.f30800c = fVar;
        this.f30801d = kVar;
    }

    public final boolean equals(Object obj) {
        int i2 = 0;
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        List list = ((e) obj).f30799a;
        int size = list.size();
        List list2 = this.f30799a;
        if (size != list2.size()) {
            return false;
        }
        boolean zEquals = true;
        for (Object obj2 : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            j jVar = (j) obj2;
            if (zEquals) {
                zEquals = jVar.equals(CollectionsKt.W(i2, list));
            }
            i2 = i3;
        }
        return zEquals;
    }

    public final int hashCode() {
        int iC = w.c(this.f30799a.hashCode() * 31, 31, this.b);
        f fVar = this.f30800c;
        int iHashCode = (iC + (fVar == null ? 0 : fVar.hashCode())) * 31;
        k kVar = this.f30801d;
        return iHashCode + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        return "BottomBarDataModel(items=" + this.f30799a + ", scaleIconOnClick=" + this.b + ", eventListener=" + this.f30800c + ", bottomBarSwitchDecider=" + this.f30801d + ")";
    }
}
