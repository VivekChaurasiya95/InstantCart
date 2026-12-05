package in.swiggy.android.dodigitalmenu.ui.state;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46201a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f46205f;

    public a(boolean z, List list, String str, String str2, String str3, b bVar) {
        list.getClass();
        this.f46201a = z;
        this.b = list;
        this.f46202c = str;
        this.f46203d = str2;
        this.f46204e = str3;
        this.f46205f = bVar;
    }

    public static a a(a aVar, boolean z, String str, String str2, int i2) {
        if ((i2 & 1) != 0) {
            z = aVar.f46201a;
        }
        boolean z2 = z;
        List list = aVar.b;
        if ((i2 & 4) != 0) {
            str = aVar.f46202c;
        }
        String str3 = str;
        if ((i2 & 8) != 0) {
            str2 = aVar.f46203d;
        }
        String str4 = aVar.f46204e;
        b bVar = aVar.f46205f;
        list.getClass();
        str3.getClass();
        return new a(z2, list, str3, str2, str4, bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f46201a == aVar.f46201a && Intrinsics.e(this.b, aVar.b) && this.f46202c.equals(aVar.f46202c) && Intrinsics.e(this.f46203d, aVar.f46203d) && this.f46204e.equals(aVar.f46204e) && this.f46205f.equals(aVar.f46205f);
    }

    public final int hashCode() {
        int iB = w.b(l.d(Boolean.hashCode(this.f46201a) * 31, 31, this.b), 31, this.f46202c);
        String str = this.f46203d;
        return this.f46205f.hashCode() + w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f46204e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FabButtonUiState(isMenuOpen=");
        sb.append(this.f46201a);
        sb.append(", categories=");
        sb.append(this.b);
        sb.append(", selectedCategoryText=");
        androidx.compose.ui.unit.a.z(sb, this.f46202c, ", selectedCategoryId=", this.f46203d, ", closeIconUrl=");
        sb.append(this.f46204e);
        sb.append(", stylingColors=");
        sb.append(this.f46205f);
        sb.append(")");
        return sb.toString();
    }
}
