package in.swiggy.android.widget.compact.item.compose.kit;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69714a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69716d;

    public g(in.swiggy.android.dls.imageloading.a aVar, String str, String str2, boolean z) {
        this.f69714a = str;
        this.b = aVar;
        this.f69715c = str2;
        this.f69716d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f69714a.equals(gVar.f69714a) && this.b.equals(gVar.b) && Intrinsics.e(this.f69715c, gVar.f69715c) && this.f69716d == gVar.f69716d;
    }

    public final int hashCode() {
        int iB = x0.b(this.b, this.f69714a.hashCode() * 31, 31);
        String str = this.f69715c;
        return Boolean.hashCode(this.f69716d) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactItemImageUiModel(assetId=");
        sb.append(this.f69714a);
        sb.append(", imageBuilder=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return x0.n(sb, this.f69715c, ", useThemeDefaultPlaceholder=", this.f69716d, ")");
    }
}
