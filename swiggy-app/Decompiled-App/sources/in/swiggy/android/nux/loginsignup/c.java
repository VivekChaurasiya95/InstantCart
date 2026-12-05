package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60647a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60648c;

    public /* synthetic */ c(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.f60642a.getDescriptor());
            throw null;
        }
        this.f60647a = str;
        this.b = str2;
        this.f60648c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f60647a, cVar.f60647a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f60648c, cVar.f60648c);
    }

    public final int hashCode() {
        return this.f60648c.hashCode() + defpackage.w.b(this.f60647a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("GenericErrorDialog(title=", this.f60647a, ", description=", this.b, ", button="), this.f60648c, ")");
    }
}
