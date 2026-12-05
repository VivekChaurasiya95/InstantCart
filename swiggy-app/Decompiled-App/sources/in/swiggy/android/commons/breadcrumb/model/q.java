package in.swiggy.android.commons.breadcrumb.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class q extends b {

    @NotNull
    public static final p Companion = new p();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31872d;

    public /* synthetic */ q(long j2, String str, int i2, int i3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, o.f31870a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f31871c = i3;
        this.f31872d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.b, qVar.b) && this.f31871c == qVar.f31871c && this.f31872d == qVar.f31872d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31872d) + androidx.camera.camera2.internal.l.b(this.f31871c, this.b.hashCode() * 31, 31);
    }

    @Override // in.swiggy.android.commons.breadcrumb.model.b
    public final String toString() {
        return w.i(this.f31872d, "ms", androidx.activity.a.r(this.f31871c, "BC -> Api endpoint: ", this.b, ", StatusCode: ", ", ResponseTime: "));
    }

    public q(String str, int i2, long j2) {
        str.getClass();
        this.b = str;
        this.f31871c = i2;
        this.f31872d = j2;
    }
}
