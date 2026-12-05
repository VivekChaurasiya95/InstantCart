package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class r {

    @NotNull
    public static final q Companion = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84452a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84457g;

    public /* synthetic */ r(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, p.f84447a.getDescriptor());
            throw null;
        }
        this.f84452a = str;
        this.b = str2;
        this.f84453c = str3;
        this.f84454d = str4;
        this.f84455e = str5;
        this.f84456f = str6;
        this.f84457g = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f84452a, rVar.f84452a) && Intrinsics.e(this.b, rVar.b) && Intrinsics.e(this.f84453c, rVar.f84453c) && Intrinsics.e(this.f84454d, rVar.f84454d) && Intrinsics.e(this.f84455e, rVar.f84455e) && Intrinsics.e(this.f84456f, rVar.f84456f) && Intrinsics.e(this.f84457g, rVar.f84457g);
    }

    public final int hashCode() {
        return this.f84457g.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f84452a.hashCode() * 31, 31, this.b), 31, this.f84453c), 31, this.f84454d), 31, this.f84455e), 31, this.f84456f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("FtueScreen(image=", this.f84452a, ", primaryCta=", this.b, ", secondaryCta=");
        androidx.compose.ui.unit.a.z(sbW, this.f84453c, ", subtitle=", this.f84454d, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f84455e, ", assetType=", this.f84456f, ", videoId=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f84457g, ")");
    }
}
