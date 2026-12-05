package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73183a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73185d;

    public h(String str, in.swiggy.android.dls.imageloading.a aVar, String str2, String str3) {
        str.getClass();
        this.f73183a = str;
        this.b = aVar;
        this.f73184c = str2;
        this.f73185d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f73183a, hVar.f73183a) && this.b.equals(hVar.b) && Intrinsics.e(this.f73184c, hVar.f73184c) && Intrinsics.e(this.f73185d, hVar.f73185d);
    }

    public final int hashCode() {
        int iB = x0.b(this.b, this.f73183a.hashCode() * 31, 31);
        String str = this.f73184c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f73185d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemImageUiModel(assetId=");
        sb.append(this.f73183a);
        sb.append(", imageBuilder=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.w(sb, this.f73184c, ", cacheKey=", this.f73185d, ")");
    }
}
