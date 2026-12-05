package in.swiggy.matchhours.utils;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f85309a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f85310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f85312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f85314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f85315h;

    public /* synthetic */ f(int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        if ((i2 & 1) == 0) {
            this.f85309a = false;
        } else {
            this.f85309a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f85310c = false;
        } else {
            this.f85310c = z3;
        }
        if ((i2 & 8) == 0) {
            this.f85311d = false;
        } else {
            this.f85311d = z4;
        }
        if ((i2 & 16) == 0) {
            this.f85312e = false;
        } else {
            this.f85312e = z5;
        }
        if ((i2 & 32) == 0) {
            this.f85313f = false;
        } else {
            this.f85313f = z6;
        }
        if ((i2 & 64) == 0) {
            this.f85314g = false;
        } else {
            this.f85314g = z7;
        }
        if ((i2 & 128) == 0) {
            this.f85315h = true;
        } else {
            this.f85315h = z8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f85309a == fVar.f85309a && this.b == fVar.b && this.f85310c == fVar.f85310c && this.f85311d == fVar.f85311d && this.f85312e == fVar.f85312e && this.f85313f == fVar.f85313f && this.f85314g == fVar.f85314g && this.f85315h == fVar.f85315h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f85315h) + w.c(w.c(w.c(w.c(w.c(w.c(Boolean.hashCode(this.f85309a) * 31, 31, this.b), 31, this.f85310c), 31, this.f85311d), 31, this.f85312e), 31, this.f85313f), 31, this.f85314g);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("IplWPConfig(pollingKillSwitch=", ", menuFloatyKillSwitch=", ", cartPollingKillSwitch=", this.f85309a, this.b);
        com.airbnb.lottie.compose.a.A(sbQ, this.f85310c, ", homePageIplFloaty=", this.f85311d, ", foodPageIplFloaty=");
        com.airbnb.lottie.compose.a.A(sbQ, this.f85312e, ", collectionPageIplFloaty=", this.f85313f, ", landingCollectionPageIplFloaty=");
        return k.k(sbQ, this.f85314g, ", multiEventPollingEnabled=", this.f85315h, ")");
    }
}
