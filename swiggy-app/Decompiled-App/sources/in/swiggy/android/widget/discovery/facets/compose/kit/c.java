package in.swiggy.android.widget.discovery.facets.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70653a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f70655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f70656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f70658g;

    public /* synthetic */ c(String str, String str2, boolean z, boolean z2, String str3, a aVar, int i2) {
        this(str, str2, z, true, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? str : str3, (i2 & 64) != 0 ? null : aVar);
    }

    public static c a(c cVar, boolean z) {
        String str = cVar.f70653a;
        String str2 = cVar.b;
        boolean z2 = cVar.f70655d;
        boolean z3 = cVar.f70656e;
        String str3 = cVar.f70657f;
        a aVar = cVar.f70658g;
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new c(str, str2, z, z2, z3, str3, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f70653a, cVar.f70653a) && Intrinsics.e(this.b, cVar.b) && this.f70654c == cVar.f70654c && this.f70655d == cVar.f70655d && this.f70656e == cVar.f70656e && Intrinsics.e(this.f70657f, cVar.f70657f) && Intrinsics.e(this.f70658g, cVar.f70658g);
    }

    public final int hashCode() {
        int iB = w.b(w.c(w.c(w.c(w.b(this.f70653a.hashCode() * 31, 31, this.b), 31, this.f70654c), 31, this.f70655d), 31, this.f70656e), 31, this.f70657f);
        a aVar = this.f70658g;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryFacetDropdownOptionUiModel(id=", this.f70653a, ", title=", this.b, ", selected=");
        com.airbnb.lottie.compose.a.A(sbW, this.f70654c, ", enabled=", this.f70655d, ", defaultSelection=");
        androidx.compose.ui.unit.a.B(sbW, this.f70656e, ", requestValue=", this.f70657f, ", analytics=");
        sbW.append(this.f70658g);
        sbW.append(")");
        return sbW.toString();
    }

    public c(String str, String str2, boolean z, boolean z2, boolean z3, String str3, a aVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f70653a = str;
        this.b = str2;
        this.f70654c = z;
        this.f70655d = z2;
        this.f70656e = z3;
        this.f70657f = str3;
        this.f70658g = aVar;
    }
}
