package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class v {

    @NotNull
    public static final u Companion = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60858a;

    public /* synthetic */ v(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f60858a = str;
        } else {
            a2.b(i2, 1, t.f60821a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.e(this.f60858a, ((v) obj).f60858a);
    }

    public final int hashCode() {
        return this.f60858a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("PhoneNumberScreenError(invalidMobileNumber=", this.f60858a, ")");
    }
}
