package in.swiggy.android.compose.instamart.giftcard.orders.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33391a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33395f;

    public g(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f33391a = str;
        this.b = str2;
        this.f33392c = str3;
        this.f33393d = str4;
        this.f33394e = str5;
        this.f33395f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f33391a.equals(gVar.f33391a) && this.b.equals(gVar.b) && this.f33392c.equals(gVar.f33392c) && this.f33393d.equals(gVar.f33393d) && this.f33394e.equals(gVar.f33394e) && this.f33395f.equals(gVar.f33395f);
    }

    public final int hashCode() {
        return this.f33395f.hashCode() + w.b(w.b(w.b(w.b(this.f33391a.hashCode() * 31, 31, this.b), 31, this.f33392c), 31, this.f33393d), 31, this.f33394e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OrderAction(text=", this.f33391a, ", type=", this.b, ", link=");
        androidx.compose.ui.unit.a.z(sbW, this.f33392c, ", dlsType=", this.f33393d, ", shareText=");
        return l.w(sbW, this.f33394e, ", shareImageUrl=", this.f33395f, ")");
    }
}
