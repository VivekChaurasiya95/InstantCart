package in.swiggy.android.instamart.crosssell.core;

import defpackage.w;
import in.swiggy.android.tejas.feature.listing.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f53493a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c f53496e;

    public c(l lVar, a aVar, String str, boolean z, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar) {
        aVar.getClass();
        str.getClass();
        this.f53493a = lVar;
        this.b = aVar;
        this.f53494c = str;
        this.f53495d = z;
        this.f53496e = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f53493a == cVar.f53493a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f53494c, cVar.f53494c) && this.f53495d == cVar.f53495d && Intrinsics.e(this.f53496e, cVar.f53496e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = w.c(w.b((this.b.hashCode() + (this.f53493a.hashCode() * 31)) * 31, 31, this.f53494c), 31, this.f53495d);
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.f53496e;
        return iC + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Show(response=");
        sb.append(this.f53493a);
        sb.append(", anchor=");
        sb.append(this.b);
        sb.append(", uniqueItemId=");
        androidx.compose.ui.unit.a.A(sb, this.f53494c, ", suppressParentScrollOnReveal=", this.f53495d, ", switchAnimationCompletionToken=");
        sb.append(this.f53496e);
        sb.append(")");
        return sb.toString();
    }
}
