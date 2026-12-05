package in.swiggy.android.instamart_widgets.inlinebanner;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f54630h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54631a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f54634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f54635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f54636g;

    public b(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str3.getClass();
        this.f54631a = str;
        this.b = str2;
        this.f54632c = str3;
        this.f54633d = str4;
        this.f54634e = str5;
        this.f54635f = str6;
        this.f54636g = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f54631a.equals(bVar.f54631a) && this.b.equals(bVar.b) && Intrinsics.e(this.f54632c, bVar.f54632c) && this.f54633d.equals(bVar.f54633d) && this.f54634e.equals(bVar.f54634e) && this.f54635f.equals(bVar.f54635f) && this.f54636g.equals(bVar.f54636g);
    }

    public final int hashCode() {
        return this.f54636g.hashCode() + w.b(w.b(w.b(w.b(w.b(this.f54631a.hashCode() * 31, 31, this.b), 31, this.f54632c), 31, this.f54633d), 31, this.f54634e), 31, this.f54635f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InlineBannerAnchorData(itemId=", this.f54631a, ", imageId=", this.b, ", name=");
        androidx.compose.ui.unit.a.z(sbW, this.f54632c, ", uomTag=", this.f54633d, ", attribute=");
        androidx.compose.ui.unit.a.z(sbW, this.f54634e, ", price=", this.f54635f, ", mrp=");
        return l.v(sbW, this.f54636g, ")");
    }
}
