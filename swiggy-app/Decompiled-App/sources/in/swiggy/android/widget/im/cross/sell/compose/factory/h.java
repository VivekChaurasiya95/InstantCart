package in.swiggy.android.widget.im.cross.sell.compose.factory;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f73493a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c f73495d;

    public h(boolean z, boolean z2, boolean z3, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar) {
        this.f73493a = z;
        this.b = z2;
        this.f73494c = z3;
        this.f73495d = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f73493a == hVar.f73493a && this.b == hVar.b && this.f73494c == hVar.f73494c && Intrinsics.e(this.f73495d, hVar.f73495d);
    }

    public final int hashCode() {
        int iC = w.c(w.c(Boolean.hashCode(this.f73493a) * 31, 31, this.b), 31, this.f73494c);
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.f73495d;
        return iC + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("IMCrossSellPlacement(isItemAtFirstPlace=", ", isItemAtSecondPlace=", ", suppressParentScrollOnReveal=", this.f73493a, this.b);
        sbQ.append(this.f73494c);
        sbQ.append(", switchAnimationCompletionToken=");
        sbQ.append(this.f73495d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
