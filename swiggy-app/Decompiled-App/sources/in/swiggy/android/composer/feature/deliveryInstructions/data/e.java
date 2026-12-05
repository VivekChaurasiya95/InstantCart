package in.swiggy.android.composer.feature.deliveryInstructions.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37864a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37869g;

    public e(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f37864a = str;
        this.b = str2;
        this.f37865c = str3;
        this.f37866d = str4;
        this.f37867e = str5;
        this.f37868f = z;
        this.f37869g = z2;
    }

    public static e a(e eVar, boolean z) {
        String str = eVar.f37864a;
        String str2 = eVar.b;
        String str3 = eVar.f37865c;
        String str4 = eVar.f37866d;
        String str5 = eVar.f37867e;
        boolean z2 = eVar.f37869g;
        eVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new e(str, str2, str3, str4, z, z2, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f37864a, eVar.f37864a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f37865c, eVar.f37865c) && Intrinsics.e(this.f37866d, eVar.f37866d) && Intrinsics.e(this.f37867e, eVar.f37867e) && this.f37868f == eVar.f37868f && this.f37869g == eVar.f37869g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37869g) + w.c(w.b(w.b(w.b(w.b(this.f37864a.hashCode() * 31, 31, this.b), 31, this.f37865c), 31, this.f37866d), 31, this.f37867e), 31, this.f37868f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InstructionUIState(id=", this.f37864a, ", title=", this.b, ", description=");
        androidx.compose.ui.unit.a.z(sbW, this.f37865c, ", selectedIconUrl=", this.f37866d, ", deselectedIconUrl=");
        androidx.compose.ui.unit.a.A(sbW, this.f37867e, ", selected=", this.f37868f, ", enabled=");
        return w.q(sbW, this.f37869g, ")");
    }
}
