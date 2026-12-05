package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70460a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f70462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f70463e;

    public q(String str, String str2, boolean z, p pVar, n nVar) {
        this.f70460a = str;
        this.b = str2;
        this.f70461c = z;
        this.f70462d = pVar;
        this.f70463e = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f70460a.equals(qVar.f70460a) && this.b.equals(qVar.b) && this.f70461c == qVar.f70461c && Intrinsics.e(this.f70462d, qVar.f70462d) && Intrinsics.e(this.f70463e, qVar.f70463e);
    }

    public final int hashCode() {
        int iC = w.c(w.b(this.f70460a.hashCode() * 31, 31, this.b), 31, this.f70461c);
        p pVar = this.f70462d;
        int iHashCode = (iC + (pVar == null ? 0 : pVar.hashCode())) * 31;
        n nVar = this.f70463e;
        return iHashCode + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryMediaOverlayUiModel(title=", this.f70460a, ", subtitle=", this.b, ", titleAtBottom=");
        sbW.append(this.f70461c);
        sbW.append(", overlayGradient=");
        sbW.append(this.f70462d);
        sbW.append(", countdown=");
        sbW.append(this.f70463e);
        sbW.append(")");
        return sbW.toString();
    }
}
