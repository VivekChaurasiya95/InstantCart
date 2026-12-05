package in.swiggy.android.dls.filterchip.dropdown;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45052a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45053c;

    public e(String str, boolean z, int i2) {
        str.getClass();
        this.f45052a = str;
        this.b = z;
        this.f45053c = i2;
    }

    public static e a(e eVar, boolean z) {
        String str = eVar.f45052a;
        eVar.getClass();
        int i2 = eVar.f45053c;
        eVar.getClass();
        str.getClass();
        return new e(str, z, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f45052a, eVar.f45052a) && this.b == eVar.b && this.f45053c == eVar.f45053c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f45053c) + w.c(w.c(this.f45052a.hashCode() * 31, 31, true), 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(com.airbnb.lottie.compose.a.r("CheckboxItem(label=", this.f45052a, ", isEnabled=true, isChecked=", this.b, ", position="), this.f45053c, ")");
    }
}
