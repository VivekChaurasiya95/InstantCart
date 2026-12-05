package in.swiggy.android.cappingsdk.data.models;

import androidx.camera.camera2.internal.l;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30891a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30894e;

    public /* synthetic */ d(long j2, long j3, int i2, int i3, int i4, int i5) {
        this.f30891a = (i2 & 1) == 0 ? 30 : i3;
        this.b = (i2 & 2) == 0 ? 10080L : j2;
        if ((i2 & 4) == 0) {
            this.f30892c = 30L;
        } else {
            this.f30892c = j3;
        }
        if ((i2 & 8) == 0) {
            this.f30893d = 3;
        } else {
            this.f30893d = i4;
        }
        if ((i2 & 16) == 0) {
            this.f30894e = 2;
        } else {
            this.f30894e = i5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f30891a == dVar.f30891a && this.b == dVar.b && this.f30892c == dVar.f30892c && this.f30893d == dVar.f30893d && this.f30894e == dVar.f30894e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30894e) + l.b(this.f30893d, l.c(l.c(Integer.hashCode(this.f30891a) * 31, 31, this.b), 31, this.f30892c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CappingConfiguration(batchLimit=");
        sb.append(this.f30891a);
        sb.append(", cleanupIntervalInMinutes=");
        sb.append(this.b);
        l.C(this.f30892c, ", repeatIntervalInMinutes=", ", maxRetryCount=", sb);
        return androidx.compose.ui.unit.a.h(this.f30893d, this.f30894e, ", retryIncrementFactor=", ")", sb);
    }

    public d() {
        this.f30891a = 30;
        this.b = 10080L;
        this.f30892c = 30L;
        this.f30893d = 3;
        this.f30894e = 2;
    }
}
