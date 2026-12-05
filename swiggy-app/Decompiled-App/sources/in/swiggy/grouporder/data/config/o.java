package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84443a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84446e;

    public /* synthetic */ o(int i2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, m.f84440a.getDescriptor());
            throw null;
        }
        this.f84443a = str;
        this.b = str2;
        this.f84444c = str3;
        this.f84445d = str4;
        this.f84446e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f84443a, oVar.f84443a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f84444c, oVar.f84444c) && Intrinsics.e(this.f84445d, oVar.f84445d) && Intrinsics.e(this.f84446e, oVar.f84446e);
    }

    public final int hashCode() {
        return this.f84446e.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f84443a.hashCode() * 31, 31, this.b), 31, this.f84444c), 31, this.f84445d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Errors(dismiss=", this.f84443a, ", genericError=", this.b, ", loginError=");
        androidx.compose.ui.unit.a.z(sbW, this.f84444c, ", retry=", this.f84445d, ", genericTitle=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f84446e, ")");
    }
}
