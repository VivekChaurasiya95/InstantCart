package in.swiggy.android.apputils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class k {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30339a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30341d;

    public /* synthetic */ k(int i2, long j2, int i3, String str, String str2) {
        this.f30339a = (i2 & 1) == 0 ? 5L : j2;
        if ((i2 & 2) == 0) {
            this.b = 5;
        } else {
            this.b = i3;
        }
        if ((i2 & 4) == 0) {
            this.f30340c = "Like Instamart?";
        } else {
            this.f30340c = str;
        }
        if ((i2 & 8) == 0) {
            this.f30341d = "Mind giving us some feedback!";
        } else {
            this.f30341d = str2;
        }
    }

    public final String a() {
        return this.f30341d;
    }

    public final String b() {
        return this.f30340c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f30339a == kVar.f30339a && this.b == kVar.b && Intrinsics.e(this.f30340c, kVar.f30340c) && Intrinsics.e(this.f30341d, kVar.f30341d);
    }

    public final int hashCode() {
        return this.f30341d.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.b, Long.hashCode(this.f30339a) * 31, 31), 31, this.f30340c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IMRatingConfig(trackDelay=");
        sb.append(this.f30339a);
        sb.append(", eligibleOrdersInterval=");
        sb.append(this.b);
        androidx.compose.ui.unit.a.z(sb, ", title=", this.f30340c, ", subtitle=", this.f30341d);
        sb.append(")");
        return sb.toString();
    }

    public k() {
        this.f30339a = 5L;
        this.b = 5;
        this.f30340c = "Like Instamart?";
        this.f30341d = "Mind giving us some feedback!";
    }
}
