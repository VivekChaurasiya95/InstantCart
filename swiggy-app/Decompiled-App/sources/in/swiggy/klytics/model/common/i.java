package in.swiggy.klytics.model.common;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84618a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84621e;

    public /* synthetic */ i(String str, String str2, int i2, String str3, String str4, boolean z) {
        if ((i2 & 1) == 0) {
            this.f84618a = "-";
        } else {
            this.f84618a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "-";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f84619c = false;
        } else {
            this.f84619c = z;
        }
        if ((i2 & 8) == 0) {
            this.f84620d = "-";
        } else {
            this.f84620d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f84621e = "-";
        } else {
            this.f84621e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f84618a, iVar.f84618a) && Intrinsics.e(this.b, iVar.b) && this.f84619c == iVar.f84619c && Intrinsics.e(this.f84620d, iVar.f84620d) && Intrinsics.e(this.f84621e, iVar.f84621e);
    }

    public final int hashCode() {
        return this.f84621e.hashCode() + w.b(w.c(w.b(this.f84618a.hashCode() * 31, 31, this.b), 31, this.f84619c), 31, this.f84620d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceDetails(deviceManufacturer=");
        sb.append(this.f84618a);
        sb.append(", deviceModel=");
        sb.append(this.b);
        sb.append(", isDeviceRooted=");
        sb.append(this.f84619c);
        sb.append(", networkType=");
        sb.append(this.f84620d);
        sb.append(", playServicesVersion=");
        return l.t(sb, this.f84621e, ')');
    }

    public i(String str, String str2, String str3, boolean z, String str4) {
        str.getClass();
        str2.getClass();
        this.f84618a = str;
        this.b = str2;
        this.f84619c = z;
        this.f84620d = str3;
        this.f84621e = str4;
    }
}
