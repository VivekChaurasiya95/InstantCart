package in.swiggy.android.instamart_base.store;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54238a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f54241e;

    public /* synthetic */ i(String str, String str2, int i2, String str3, String str4, boolean z) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, g.f54237a.getDescriptor());
            throw null;
        }
        this.f54238a = str;
        this.b = str2;
        this.f54239c = str3;
        this.f54240d = str4;
        this.f54241e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f54238a, iVar.f54238a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f54239c, iVar.f54239c) && Intrinsics.e(this.f54240d, iVar.f54240d) && this.f54241e == iVar.f54241e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f54241e) + w.b(w.b(w.b(this.f54238a.hashCode() * 31, 31, this.b), 31, this.f54239c), 31, this.f54240d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SlaDetails(slaWithUnit=", this.f54238a, ", backgroundColor=", this.b, ", textColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f54239c, ", icon=", this.f54240d, ", isServiceable=");
        return w.q(sbW, this.f54241e, ")");
    }

    public i(String str, String str2, String str3, boolean z, String str4) {
        androidx.compose.ui.unit.a.u(str2, str3, str4);
        this.f54238a = str;
        this.b = str2;
        this.f54239c = str3;
        this.f54240d = str4;
        this.f54241e = z;
    }
}
