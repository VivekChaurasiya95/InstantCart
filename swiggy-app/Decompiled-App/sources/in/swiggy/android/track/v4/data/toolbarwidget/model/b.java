package in.swiggy.android.track.v4.data.toolbarwidget.model;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66674a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66677e;

    public b(List list, String str, String str2, String str3, String str4) {
        list.getClass();
        this.f66674a = list;
        this.b = str;
        this.f66675c = str2;
        this.f66676d = str3;
        this.f66677e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f66674a, bVar.f66674a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f66675c, bVar.f66675c) && Intrinsics.e(this.f66676d, bVar.f66676d) && Intrinsics.e(this.f66677e, bVar.f66677e);
    }

    public final int hashCode() {
        int iHashCode = this.f66674a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66675c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66676d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66677e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("ToolbarHamburgerMenu(hamburgerMenuList=", ", separatorColor=", this.b, this.f66674a, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbK, this.f66675c, ", imageId=", this.f66676d, ", darkModeImageId=");
        return l.v(sbK, this.f66677e, ")");
    }
}
