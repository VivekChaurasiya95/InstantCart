package in.swiggy.android.instamart_widgets.inlinebanner.usecase;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54667a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54669d;

    public f(String str, String str2, String str3, String str4) {
        this.f54667a = str;
        this.b = str2;
        this.f54668c = str3;
        this.f54669d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f54667a.equals(fVar.f54667a) && this.b.equals(fVar.b) && this.f54668c.equals(fVar.f54668c) && this.f54669d.equals(fVar.f54669d);
    }

    public final int hashCode() {
        return this.f54669d.hashCode() + w.b(w.b(this.f54667a.hashCode() * 31, 31, this.b), 31, this.f54668c);
    }

    public final String toString() {
        return l.w(w.w("InlineBannerSponsoredHeaderData(backgroundImageId=", this.f54667a, ", logoId=", this.b, ", title="), this.f54668c, ", adTag=", this.f54669d, ")");
    }
}
