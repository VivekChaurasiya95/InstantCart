package in.swiggy.android.widget.restaurant.collection.header.compose.kit;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantCollectionHeaderBackground f77183a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f77186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RestaurantCollectionHeaderTitleTypography f77187f;

    public g(RestaurantCollectionHeaderBackground restaurantCollectionHeaderBackground, int i2, float f2, float f3, boolean z, RestaurantCollectionHeaderTitleTypography restaurantCollectionHeaderTitleTypography) {
        restaurantCollectionHeaderBackground.getClass();
        restaurantCollectionHeaderTitleTypography.getClass();
        this.f77183a = restaurantCollectionHeaderBackground;
        this.b = i2;
        this.f77184c = f2;
        this.f77185d = f3;
        this.f77186e = z;
        this.f77187f = restaurantCollectionHeaderTitleTypography;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f77183a == gVar.f77183a && this.b == gVar.b && Float.compare(this.f77184c, gVar.f77184c) == 0 && Float.compare(16.0f, 16.0f) == 0 && Float.compare(this.f77185d, gVar.f77185d) == 0 && Float.compare(4.0f, 4.0f) == 0 && this.f77186e == gVar.f77186e && this.f77187f == gVar.f77187f;
    }

    public final int hashCode() {
        return this.f77187f.hashCode() + w.c(a1.c(4.0f, a1.c(this.f77185d, a1.c(16.0f, a1.c(this.f77184c, l.b(this.b, this.f77183a.hashCode() * 31, 31), 31), 31), 31), 31), 31, this.f77186e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantCollectionHeaderV1ResolvedStyle(background=");
        sb.append(this.f77183a);
        sb.append(", topPaddingPx=");
        sb.append(this.b);
        sb.append(", bottomPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f77184c, ", horizontalPaddingDp=16.0, imageTitleSpacingDp=", this.f77185d, ", subtitleTopSpacingDp=4.0, showSubtitle=");
        sb.append(this.f77186e);
        sb.append(", titleTypography=");
        sb.append(this.f77187f);
        sb.append(")");
        return sb.toString();
    }
}
