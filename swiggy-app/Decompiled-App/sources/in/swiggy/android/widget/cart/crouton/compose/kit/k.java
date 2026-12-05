package in.swiggy.android.widget.cart.crouton.compose.kit;

import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f69191a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f69192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.h f69193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f69194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f69195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f69196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f69197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f69198i;

    public k(ArrayList arrayList, String str, boolean z, androidx.compose.ui.text.h hVar, i iVar, c cVar, boolean z2, Long l2, h hVar2) {
        this.f69191a = arrayList;
        this.b = str;
        this.f69192c = z;
        this.f69193d = hVar;
        this.f69194e = iVar;
        this.f69195f = cVar;
        this.f69196g = z2;
        this.f69197h = l2;
        this.f69198i = hVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f69191a.equals(kVar.f69191a) && this.b.equals(kVar.b) && this.f69192c == kVar.f69192c && this.f69193d.equals(kVar.f69193d) && Intrinsics.e(this.f69194e, kVar.f69194e) && Intrinsics.e(this.f69195f, kVar.f69195f) && this.f69196g == kVar.f69196g && this.f69197h.equals(kVar.f69197h) && Intrinsics.e(this.f69198i, kVar.f69198i);
    }

    public final int hashCode() {
        int iHashCode = (this.f69193d.hashCode() + w.c(w.b(androidx.activity.a.c(this.f69191a, 370212406, 31), 31, this.b), 31, this.f69192c)) * 31;
        i iVar = this.f69194e;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        c cVar = this.f69195f;
        int iHashCode3 = (this.f69197h.hashCode() + w.c((iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.f69196g)) * 31;
        h hVar = this.f69198i;
        return iHashCode3 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        return "CartCroutonState(id=instamart-discovery-cart-crouton, items=" + this.f69191a + ", quantityText=" + this.b + ", expanded=" + this.f69192c + ", nudgeText=" + ((Object) this.f69193d) + ", progressBar=" + this.f69194e + ", animationIntent=" + this.f69195f + ", isAppearAnimation=" + this.f69196g + ", expandedTimeoutMs=" + this.f69197h + ", postNudge=" + this.f69198i + ")";
    }
}
