package in.swiggy.android.dodigitalmenu.manager;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45939a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45940c;

    public i(boolean z, String str, String str2) {
        this.f45939a = z;
        this.b = str;
        this.f45940c = str2;
    }

    public static i a(i iVar, boolean z, String str, String str2, int i2) {
        if ((i2 & 1) != 0) {
            z = iVar.f45939a;
        }
        if ((i2 & 2) != 0) {
            str = iVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = iVar.f45940c;
        }
        iVar.getClass();
        return new i(z, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f45939a == iVar.f45939a && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f45940c, iVar.f45940c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f45939a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f45940c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.v(com.google.android.gms.internal.mlkit_genai_prompt.a.h("MenuState(isMenuOpen=", ", selectedCategoryId=", this.b, this.f45939a, ", selectedCategoryName="), this.f45940c, ")");
    }

    public /* synthetic */ i() {
        this(false, null, null);
    }
}
