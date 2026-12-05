package in.swiggy.dls.im.componentkit.items;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83844a;
    public final CreativeAssetType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f83845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f83846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f83847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.f f83849g;

    public i(String str, CreativeAssetType creativeAssetType, j jVar, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, String str2, in.swiggy.android.commonsui.utils.f fVar) {
        ImageView.ScaleType.FIT_XY.getClass();
        this.f83844a = str;
        this.b = creativeAssetType;
        this.f83845c = jVar;
        this.f83846d = hVar;
        this.f83847e = gVar;
        this.f83848f = str2;
        this.f83849g = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!this.f83844a.equals(iVar.f83844a) || this.b != iVar.b) {
            return false;
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        return this.f83845c.equals(iVar.f83845c) && Intrinsics.e(this.f83846d, iVar.f83846d) && Intrinsics.e(this.f83847e, iVar.f83847e) && Intrinsics.e(this.f83848f, iVar.f83848f) && Intrinsics.e(this.f83849g, iVar.f83849g);
    }

    public final int hashCode() {
        int iHashCode = (this.f83845c.hashCode() + ((ImageView.ScaleType.FIT_XY.hashCode() + ((this.b.hashCode() + (this.f83844a.hashCode() * 31)) * 31)) * 31)) * 31;
        in.swiggy.android.dls.imageloading.h hVar = this.f83846d;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.g gVar = this.f83847e;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        String str = this.f83848f;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.commonsui.utils.f fVar = this.f83849g;
        return iHashCode4 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "CreativeImageDataModel(assetId=" + this.f83844a + ", assetMediaType=" + this.b + ", scaleType=" + ImageView.ScaleType.FIT_XY + ", lottieStyle=" + this.f83845c + ", imageUrlBuilder=" + this.f83846d + ", imageLoader=" + this.f83847e + ", defaultAssetId=" + this.f83848f + ", lottieFailureReporter=" + this.f83849g + ")";
    }
}
