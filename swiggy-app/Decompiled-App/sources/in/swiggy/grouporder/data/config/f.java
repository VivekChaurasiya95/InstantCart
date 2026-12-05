package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84418a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f84421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f84422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84423g;

    public /* synthetic */ f(String str, String str2, int i2, int i3, int i4, int i5, int i6, String str3) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, d.f84411a.getDescriptor());
            throw null;
        }
        this.f84418a = i3;
        this.b = str;
        this.f84419c = str2;
        this.f84420d = i4;
        this.f84421e = i5;
        this.f84422f = i6;
        this.f84423g = str3;
    }

    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f84418a == fVar.f84418a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f84419c, fVar.f84419c) && this.f84420d == fVar.f84420d && this.f84421e == fVar.f84421e && this.f84422f == fVar.f84422f && Intrinsics.e(this.f84423g, fVar.f84423g);
    }

    public final int hashCode() {
        return this.f84423g.hashCode() + androidx.camera.camera2.internal.l.b(this.f84422f, androidx.camera.camera2.internal.l.b(this.f84421e, androidx.camera.camera2.internal.l.b(this.f84420d, defpackage.w.b(defpackage.w.b(Integer.hashCode(this.f84418a) * 31, 31, this.b), 31, this.f84419c), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f84418a, "Config(debounceInterval=", ", intermediateCartHomeDeeplink=", this.b, ", intermediateCartMenuDeeplink=");
        androidx.compose.ui.unit.a.y(sbN, this.f84419c, ", pollInterval=", this.f84420d, ", successAutoDismiss=");
        androidx.camera.camera2.internal.l.B(this.f84421e, this.f84422f, ", toastDuration=", ", sharableLinkPretext=", sbN);
        return androidx.camera.camera2.internal.l.v(sbN, this.f84423g, ")");
    }
}
