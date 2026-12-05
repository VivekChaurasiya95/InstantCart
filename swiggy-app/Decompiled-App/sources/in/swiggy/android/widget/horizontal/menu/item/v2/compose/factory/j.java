package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73287a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73291f;

    public j(String str, String str2, String str3, String str4, boolean z, String str5) {
        this.f73287a = str;
        this.b = str2;
        this.f73288c = z;
        this.f73289d = str3;
        this.f73290e = str4;
        this.f73291f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f73287a.equals(jVar.f73287a) && this.b.equals(jVar.b) && this.f73288c == jVar.f73288c && this.f73289d.equals(jVar.f73289d) && this.f73290e.equals(jVar.f73290e) && this.f73291f.equals(jVar.f73291f);
    }

    public final int hashCode() {
        return this.f73291f.hashCode() + w.b(w.b(w.c(w.b(this.f73287a.hashCode() * 31, 31, this.b), 31, this.f73288c), 31, this.f73289d), 31, this.f73290e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HorizontalMenuItemV2OfferVisibilityMetadata(restaurantId=", this.f73287a, ", restaurantName=", this.b, ", isPromoted=");
        androidx.compose.ui.unit.a.B(sbW, this.f73288c, ", dishId=", this.f73289d, ", dishName=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f73290e, ", screenName=", this.f73291f, ")");
    }
}
