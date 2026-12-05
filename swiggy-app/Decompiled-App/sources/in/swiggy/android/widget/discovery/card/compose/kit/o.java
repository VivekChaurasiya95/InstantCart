package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70454a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f70457e;

    public o(String str, String str2, String str3, boolean z, String str4) {
        str3.getClass();
        this.f70454a = str;
        this.b = str2;
        this.f70455c = str3;
        this.f70456d = str4;
        this.f70457e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f70454a.equals(oVar.f70454a) && this.b.equals(oVar.b) && Intrinsics.e(this.f70455c, oVar.f70455c) && this.f70456d.equals(oVar.f70456d) && this.f70457e == oVar.f70457e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f70457e) + w.b(w.b(w.b(this.f70454a.hashCode() * 31, 31, this.b), 31, this.f70455c), 31, this.f70456d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryFooterOverlayUiModel(title=", this.f70454a, ", subtitle=", this.b, ", ctaLabel=");
        androidx.compose.ui.unit.a.z(sbW, this.f70455c, ", ctaLink=", this.f70456d, ", darkTheme=");
        return w.q(sbW, this.f70457e, ")");
    }
}
