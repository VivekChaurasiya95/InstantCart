package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class y {

    @NotNull
    public static final x Companion = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60860a;
    public final String b;

    public /* synthetic */ y(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, w.f60859a.getDescriptor());
            throw null;
        }
        this.f60860a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f60860a, yVar.f60860a) && Intrinsics.e(this.b, yVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f60860a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ProgressDialog(mainText=", this.f60860a, ", subText=", this.b, ")");
    }
}
