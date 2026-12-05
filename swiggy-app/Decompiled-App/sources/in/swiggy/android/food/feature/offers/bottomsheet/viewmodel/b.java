package in.swiggy.android.food.feature.offers.bottomsheet.viewmodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.widget.primaryfilters.internal.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.actions.c f50804a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50807e;

    public b(in.swiggy.android.listingkit.actions.c cVar, e eVar, boolean z, String str, String str2) {
        cVar.getClass();
        eVar.getClass();
        str.getClass();
        str2.getClass();
        this.f50804a = cVar;
        this.b = eVar;
        this.f50805c = z;
        this.f50806d = str;
        this.f50807e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f50804a, bVar.f50804a) && Intrinsics.e(this.b, bVar.b) && this.f50805c == bVar.f50805c && Intrinsics.e(this.f50806d, bVar.f50806d) && Intrinsics.e(this.f50807e, bVar.f50807e);
    }

    public final int hashCode() {
        return this.f50807e.hashCode() + w.b(w.c((this.b.hashCode() + (this.f50804a.hashCode() * 31)) * 31, 31, this.f50805c), 31, this.f50806d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HalfCardSelectionData(action=");
        sb.append(this.f50804a);
        sb.append(", viewmodel=");
        sb.append(this.b);
        sb.append(", isWithinThreshold=");
        androidx.compose.ui.unit.a.B(sb, this.f50805c, ", selectionMode=", this.f50806d, ", position=");
        return l.v(sb, this.f50807e, ")");
    }
}
