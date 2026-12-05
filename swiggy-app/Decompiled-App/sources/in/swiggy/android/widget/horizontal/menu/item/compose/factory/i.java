package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73155a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73159f;

    public i(String str, String str2, String str3, String str4, boolean z, String str5) {
        this.f73155a = str;
        this.b = str2;
        this.f73156c = z;
        this.f73157d = str3;
        this.f73158e = str4;
        this.f73159f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f73155a.equals(iVar.f73155a) && this.b.equals(iVar.b) && this.f73156c == iVar.f73156c && this.f73157d.equals(iVar.f73157d) && this.f73158e.equals(iVar.f73158e) && this.f73159f.equals(iVar.f73159f);
    }

    public final int hashCode() {
        return this.f73159f.hashCode() + w.b(w.b(w.c(w.b(this.f73155a.hashCode() * 31, 31, this.b), 31, this.f73156c), 31, this.f73157d), 31, this.f73158e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HorizontalMenuItemOfferVisibilityMetadata(restaurantId=", this.f73155a, ", restaurantName=", this.b, ", isPromoted=");
        androidx.compose.ui.unit.a.B(sbW, this.f73156c, ", dishId=", this.f73157d, ", dishName=");
        return l.w(sbW, this.f73158e, ", screenName=", this.f73159f, ")");
    }
}
