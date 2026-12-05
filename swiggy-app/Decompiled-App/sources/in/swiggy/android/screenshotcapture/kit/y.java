package in.swiggy.android.screenshotcapture.kit;

import com.swiggy.assure.v1.x0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class y {

    @NotNull
    public static final x Companion = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63382a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63383c;

    public /* synthetic */ y(int i2, int i3, boolean z, boolean z2) {
        if ((i2 & 1) == 0) {
            this.f63382a = false;
        } else {
            this.f63382a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f63383c = 0;
        } else {
            this.f63383c = i3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f63382a == yVar.f63382a && this.b == yVar.b && this.f63383c == yVar.f63383c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63383c) + defpackage.w.c(Boolean.hashCode(this.f63382a) * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(x0.q("ScreenshotXpConfig(killSwitch=", ", enabled=", ", samplingPercent=", this.f63382a, this.b), this.f63383c, ")");
    }

    public y(boolean z, int i2) {
        this.f63382a = false;
        this.b = z;
        this.f63383c = i2;
    }
}
