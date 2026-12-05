package in.swiggy.android.overlays.imRatingCrouton.ui;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61408a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f61410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61411e;

    public c(String str, String str2, String str3, float f2, String str4) {
        this.f61408a = str;
        this.b = str2;
        this.f61409c = str3;
        this.f61410d = f2;
        this.f61411e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f61408a.equals(cVar.f61408a) && this.b.equals(cVar.b) && this.f61409c.equals(cVar.f61409c) && Float.compare(this.f61410d, cVar.f61410d) == 0 && this.f61411e.equals(cVar.f61411e);
    }

    public final int hashCode() {
        return this.f61411e.hashCode() + a1.c(this.f61410d, w.b(w.b(this.f61408a.hashCode() * 31, 31, this.b), 31, this.f61409c), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ImRatingCroutonItemMeta(id=", this.f61408a, ", name=", this.b, ", ratingImg=");
        sbW.append(this.f61409c);
        sbW.append(", rating=");
        sbW.append(this.f61410d);
        sbW.append(", orderId=");
        return l.v(sbW, this.f61411e, ")");
    }
}
