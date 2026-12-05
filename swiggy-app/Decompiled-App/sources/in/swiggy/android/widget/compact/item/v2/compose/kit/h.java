package in.swiggy.android.widget.compact.item.v2.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69817a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69818c;

    public h(String str, in.swiggy.android.dls.imageloading.a aVar, String str2) {
        this.f69817a = str;
        this.b = aVar;
        this.f69818c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69817a.equals(hVar.f69817a) && this.b.equals(hVar.b) && Intrinsics.e(this.f69818c, hVar.f69818c);
    }

    public final int hashCode() {
        int iB = x0.b(this.b, this.f69817a.hashCode() * 31, 31);
        String str = this.f69818c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactItemV2ImageUiModel(assetId=");
        sb.append(this.f69817a);
        sb.append(", imageBuilder=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return l.v(sb, this.f69818c, ")");
    }
}
