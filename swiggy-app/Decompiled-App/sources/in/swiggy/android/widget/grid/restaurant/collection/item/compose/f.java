package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.u;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72865a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f72866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f72867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f72868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f72870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f72872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f72873j;

    public f(String str, String str2, e0 e0Var, u uVar, d0 d0Var, String str3, e eVar, in.swiggy.android.dls.imageloading.a aVar, boolean z, boolean z2) {
        str.getClass();
        str3.getClass();
        this.f72865a = str;
        this.b = str2;
        this.f72866c = e0Var;
        this.f72867d = uVar;
        this.f72868e = d0Var;
        this.f72869f = str3;
        this.f72870g = eVar;
        this.f72871h = aVar;
        this.f72872i = z;
        this.f72873j = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f72865a, fVar.f72865a) && Intrinsics.e(this.b, fVar.b) && this.f72866c.equals(fVar.f72866c) && this.f72867d.equals(fVar.f72867d) && this.f72868e.equals(fVar.f72868e) && Intrinsics.e(this.f72869f, fVar.f72869f) && this.f72870g.equals(fVar.f72870g) && this.f72871h.equals(fVar.f72871h) && this.f72872i == fVar.f72872i && this.f72873j == fVar.f72873j;
    }

    public final int hashCode() {
        int iHashCode = this.f72865a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f72873j) + w.c(x0.b(this.f72871h, (this.f72870g.hashCode() + w.b((this.f72868e.hashCode() + ((this.f72867d.hashCode() + ((this.f72866c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31, 31, this.f72869f)) * 31, 31), 31, this.f72872i);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RestaurantCollectionComposeModel(title=", this.f72865a, ", description=", this.b, ", subtext1=");
        sbW.append(this.f72866c);
        sbW.append(", subtext2=");
        sbW.append(this.f72867d);
        sbW.append(", slaInfo=");
        sbW.append(this.f72868e);
        sbW.append(", assetId=");
        sbW.append(this.f72869f);
        sbW.append(", offerOverlayDetails=");
        sbW.append(this.f72870g);
        sbW.append(", drawableImageBuilder=");
        sbW.append(this.f72871h);
        sbW.append(", showFavouriteIcon=");
        return com.appsflyer.internal.k.k(sbW, this.f72872i, ", isFavorite=", this.f72873j, ")");
    }
}
