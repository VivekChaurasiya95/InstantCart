package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class xe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35908a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuPreSearchDietaryType f35912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35913g;

    public xe(String str, String str2, String str3, String str4, String str5, MenuPreSearchDietaryType menuPreSearchDietaryType, int i2) {
        menuPreSearchDietaryType.getClass();
        this.f35908a = str;
        this.b = str2;
        this.f35909c = str3;
        this.f35910d = str4;
        this.f35911e = str5;
        this.f35912f = menuPreSearchDietaryType;
        this.f35913g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe)) {
            return false;
        }
        xe xeVar = (xe) obj;
        return this.f35908a.equals(xeVar.f35908a) && this.b.equals(xeVar.b) && this.f35909c.equals(xeVar.f35909c) && this.f35910d.equals(xeVar.f35910d) && Intrinsics.e(this.f35911e, xeVar.f35911e) && this.f35912f == xeVar.f35912f && this.f35913g == xeVar.f35913g;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f35908a.hashCode() * 31, 31, this.b), 31, this.f35909c), 31, this.f35910d);
        String str = this.f35911e;
        return Integer.hashCode(this.f35913g) + ((this.f35912f.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuPreSearchItemUiData(key=", this.f35908a, ", itemId=", this.b, ", name=");
        androidx.compose.ui.unit.a.z(sbW, this.f35909c, ", imageId=", this.f35910d, ", badgeImageId=");
        sbW.append(this.f35911e);
        sbW.append(", dietaryType=");
        sbW.append(this.f35912f);
        sbW.append(", quantity=");
        return androidx.camera.camera2.internal.l.r(sbW, this.f35913g, ")");
    }
}
