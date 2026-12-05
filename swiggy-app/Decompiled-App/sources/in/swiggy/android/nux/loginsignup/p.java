package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class p {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60754a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60755c;

    public /* synthetic */ p(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, n.f60732a.getDescriptor());
            throw null;
        }
        this.f60754a = str;
        this.b = str2;
        this.f60755c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f60754a, pVar.f60754a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f60755c, pVar.f60755c);
    }

    public final int hashCode() {
        return this.f60755c.hashCode() + defpackage.w.b(this.f60754a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("OtpScreenErrorMessages(verificationLimitExceeded=", this.f60754a, ", invalidMobileNumber=", this.b, ", somethingWentWrong="), this.f60755c, ")");
    }
}
