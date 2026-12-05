package in.swiggy.android.commonsui.view.illustration;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r {

    @NotNull
    public static final q Companion = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32859a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32860c;

    public /* synthetic */ r(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, p.f32858a.getDescriptor());
            throw null;
        }
        this.f32859a = str;
        this.b = str2;
        this.f32860c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f32859a, rVar.f32859a) && Intrinsics.e(this.b, rVar.b) && Intrinsics.e(this.f32860c, rVar.f32860c);
    }

    public final int hashCode() {
        String str = this.f32859a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f32860c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(w.w("Message(context=", this.f32859a, ", loggedInStateDataKey=", this.b, ", loggedOutStateDataKey="), this.f32860c, ")");
    }
}
