package in.swiggy.android.analytics;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30066a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30069e;

    public /* synthetic */ l(int i2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, j.f30065a.getDescriptor());
            throw null;
        }
        this.f30066a = str;
        this.b = str2;
        this.f30067c = str3;
        this.f30068d = str4;
        this.f30069e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f30066a, lVar.f30066a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f30067c, lVar.f30067c) && Intrinsics.e(this.f30068d, lVar.f30068d) && Intrinsics.e(this.f30069e, lVar.f30069e);
    }

    public final int hashCode() {
        return this.f30069e.hashCode() + w.b(w.b(w.b(this.f30066a.hashCode() * 31, 31, this.b), 31, this.f30067c), 31, this.f30068d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SwiggylyticsSchemaConfig(clickStreamSchemaVersion=", this.f30066a, ", menuAttributionSchemaVersion=", this.b, ", cartAttributionSchemaVersion=");
        androidx.compose.ui.unit.a.z(sbW, this.f30067c, ", adsSchemaVersion=", this.f30068d, ", dpLaunchSchemaVersion=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f30069e, ")");
    }

    public l() {
        this.f30066a = "1.0.1";
        this.b = "1.0.4";
        this.f30067c = "1.0.4";
        this.f30068d = "1.0.3";
        this.f30069e = "1.0.3";
    }
}
