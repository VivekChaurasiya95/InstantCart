package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60660a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60661c;

    public /* synthetic */ f(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, d.f60650a.getDescriptor());
            throw null;
        }
        this.f60660a = str;
        this.b = str2;
        this.f60661c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f60660a, fVar.f60660a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f60661c, fVar.f60661c);
    }

    public final int hashCode() {
        return this.f60661c.hashCode() + defpackage.w.b(this.f60660a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("LocationRationaleBottomSheet(title=", this.f60660a, ", positiveButton=", this.b, ", negativeButton="), this.f60661c, ")");
    }
}
