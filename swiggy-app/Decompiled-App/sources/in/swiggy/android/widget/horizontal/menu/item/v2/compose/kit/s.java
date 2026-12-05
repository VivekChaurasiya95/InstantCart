package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f73352a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73353c;

    public s(h hVar, String str, int i2) {
        this.f73352a = hVar;
        this.b = str;
        this.f73353c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f73352a.equals(sVar.f73352a) && Intrinsics.e(this.b, sVar.b) && this.f73353c == sVar.f73353c && Float.compare(12.0f, 12.0f) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.f73352a.hashCode() * 31;
        String str = this.b;
        return Float.hashCode(12.0f) + androidx.camera.camera2.internal.l.b(0, androidx.camera.camera2.internal.l.b(this.f73353c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteAsset(image=");
        sb.append(this.f73352a);
        sb.append(", builtUrl=");
        sb.append(this.b);
        sb.append(", requestHeightPx=");
        return androidx.camera.camera2.internal.l.r(sb, this.f73353c, ", requestWidthPx=0, widthDp=null, heightDp=12.0)");
    }
}
