package in.swiggy.android.widget.restaurant.address.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76769a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76773f;

    public a(int i2, int i3, String str, String str2, String str3, boolean z) {
        this.f76769a = z;
        this.b = i2;
        this.f76770c = i3;
        this.f76771d = str;
        this.f76772e = str2;
        this.f76773f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f76769a == aVar.f76769a && this.b == aVar.b && this.f76770c == aVar.f76770c && this.f76771d.equals(aVar.f76771d) && this.f76772e.equals(aVar.f76772e) && this.f76773f.equals(aVar.f76773f);
    }

    public final int hashCode() {
        return this.f76773f.hashCode() + w.b(w.b(l.b(this.f76770c, l.b(this.b, w.c(Boolean.hashCode(this.f76769a) * 31, 31, true), 31), 31), 31, this.f76771d), 31, this.f76772e);
    }

    public final String toString() {
        StringBuilder sbI = com.google.android.gms.internal.ads.a.i("RestaurantAddressUiData(showFooter=", ", showRestaurantDetails=true, backgroundColor=", this.b, ", bottomPaddingPx=", this.f76769a);
        androidx.compose.ui.unit.a.x(sbI, this.f76770c, ", restaurantName=", this.f76771d, ", areaName=");
        return l.w(sbI, this.f76772e, ", completeAddress=", this.f76773f, ")");
    }
}
