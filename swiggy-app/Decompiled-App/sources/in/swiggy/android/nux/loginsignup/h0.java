package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h0 {

    @NotNull
    public static final g0 Companion = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60707a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f60710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f60711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f60712g;

    public /* synthetic */ h0(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, f0.f60662a.getDescriptor());
            throw null;
        }
        this.f60707a = str;
        this.b = str2;
        this.f60708c = str3;
        this.f60709d = str4;
        this.f60710e = i3;
        this.f60711f = str5;
        this.f60712g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.f60707a, h0Var.f60707a) && Intrinsics.e(this.b, h0Var.b) && Intrinsics.e(this.f60708c, h0Var.f60708c) && Intrinsics.e(this.f60709d, h0Var.f60709d) && this.f60710e == h0Var.f60710e && Intrinsics.e(this.f60711f, h0Var.f60711f) && Intrinsics.e(this.f60712g, h0Var.f60712g);
    }

    public final int hashCode() {
        return this.f60712g.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f60710e, defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f60707a.hashCode() * 31, 31, this.b), 31, this.f60708c), 31, this.f60709d), 31), 31, this.f60711f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("UserNameScreen(progressText=", this.f60707a, ", title=", this.b, ", nameHint=");
        androidx.compose.ui.unit.a.z(sbW, this.f60708c, ", buttonText=", this.f60709d, ", nameCharacterLimit=");
        androidx.compose.ui.unit.a.x(sbW, this.f60710e, ", trailingSpaceError=", this.f60711f, ", characterLimitError=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f60712g, ")");
    }
}
