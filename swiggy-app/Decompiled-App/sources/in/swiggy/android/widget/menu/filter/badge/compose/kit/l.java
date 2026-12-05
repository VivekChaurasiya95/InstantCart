package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75269a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MenuFilterChipKind f75274g;

    public l(String str, String str2, String str3, boolean z, String str4, String str5, MenuFilterChipKind menuFilterChipKind) {
        this.f75269a = str;
        this.b = str2;
        this.f75270c = str3;
        this.f75271d = z;
        this.f75272e = str4;
        this.f75273f = str5;
        this.f75274g = menuFilterChipKind;
    }

    public static l a(l lVar, String str, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            str = lVar.f75269a;
        }
        String str2 = str;
        String str3 = lVar.b;
        String str4 = lVar.f75270c;
        String str5 = lVar.f75272e;
        String str6 = lVar.f75273f;
        MenuFilterChipKind menuFilterChipKind = lVar.f75274g;
        str2.getClass();
        return new l(str2, str3, str4, z, str5, str6, menuFilterChipKind);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f75269a.equals(lVar.f75269a) && this.b.equals(lVar.b) && Intrinsics.e(this.f75270c, lVar.f75270c) && this.f75271d == lVar.f75271d && Intrinsics.e(this.f75272e, lVar.f75272e) && Intrinsics.e(this.f75273f, lVar.f75273f) && this.f75274g == lVar.f75274g;
    }

    public final int hashCode() {
        int iB = w.b(this.f75269a.hashCode() * 31, 31, this.b);
        String str = this.f75270c;
        int iC = w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f75271d);
        String str2 = this.f75272e;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f75273f;
        return this.f75274g.hashCode() + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuFilterChipUiData(id=", this.f75269a, ", title=", this.b, ", description=");
        androidx.compose.ui.unit.a.A(sbW, this.f75270c, ", isSelected=", this.f75271d, ", selectedImageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f75272e, ", unselectedImageId=", this.f75273f, ", kind=");
        sbW.append(this.f75274g);
        sbW.append(")");
        return sbW.toString();
    }
}
