package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73315a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73317d;

    public h(String str, in.swiggy.android.dls.imageloading.a aVar, String str2, String str3) {
        str.getClass();
        this.f73315a = str;
        this.b = aVar;
        this.f73316c = str2;
        this.f73317d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f73315a, hVar.f73315a) && this.b.equals(hVar.b) && Intrinsics.e(this.f73316c, hVar.f73316c) && Intrinsics.e(this.f73317d, hVar.f73317d);
    }

    public final int hashCode() {
        int iB = x0.b(this.b, this.f73315a.hashCode() * 31, 31);
        String str = this.f73316c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f73317d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemV2ImageUiModel(assetId=");
        sb.append(this.f73315a);
        sb.append(", imageBuilder=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.w(sb, this.f73316c, ", cacheKey=", this.f73317d, ")");
    }
}
