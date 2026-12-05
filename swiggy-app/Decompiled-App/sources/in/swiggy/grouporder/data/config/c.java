package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84405a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f84410g;

    public /* synthetic */ c(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, a.f84395a.getDescriptor());
            throw null;
        }
        this.f84405a = str;
        this.b = str2;
        this.f84406c = str3;
        this.f84407d = str4;
        this.f84408e = str5;
        this.f84409f = str6;
        this.f84410g = i3;
    }

    public final int a() {
        return this.f84410g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f84405a, cVar.f84405a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f84406c, cVar.f84406c) && Intrinsics.e(this.f84407d, cVar.f84407d) && Intrinsics.e(this.f84408e, cVar.f84408e) && Intrinsics.e(this.f84409f, cVar.f84409f) && this.f84410g == cVar.f84410g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84410g) + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f84405a.hashCode() * 31, 31, this.b), 31, this.f84406c), 31, this.f84407d), 31, this.f84408e), 31, this.f84409f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("CartNudgeConfig(image=", this.f84405a, ", primaryCta=", this.b, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f84406c, ", title=", this.f84407d, ", assetType=");
        androidx.compose.ui.unit.a.z(sbW, this.f84408e, ", videoId=", this.f84409f, ", nudgeFrequency=");
        return androidx.camera.camera2.internal.l.r(sbW, this.f84410g, ")");
    }
}
