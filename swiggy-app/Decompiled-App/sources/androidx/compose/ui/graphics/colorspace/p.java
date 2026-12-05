package androidx.compose.ui.graphics.colorspace;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f7071a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f7072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f7073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f7074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f7075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f7076g;

    public p(double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.f7071a = d2;
        this.b = d3;
        this.f7072c = d4;
        this.f7073d = d5;
        this.f7074e = d6;
        this.f7075f = d7;
        this.f7076g = d8;
        if (Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d2)) {
            com.google.gson.internal.c.t("Parameters cannot be NaN");
            throw null;
        }
        if (d2 == -2.0d || d2 == -3.0d) {
            return;
        }
        if (d6 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d6 > 1.0d) {
            com.facebook.appevents.h.i("Parameter d must be in the range [0..1], was ", d6);
            throw null;
        }
        if (d6 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && (d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            com.google.gson.internal.c.t("Parameter a or g is zero, the transfer function is constant");
            throw null;
        }
        if (d6 >= 1.0d && d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            com.google.gson.internal.c.t("Parameter c is zero, the transfer function is constant");
            throw null;
        }
        if ((d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) && d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            com.google.gson.internal.c.t("Parameter a or g is zero, and c is zero, the transfer function is constant");
            throw null;
        }
        if (d5 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            com.google.gson.internal.c.t("The transfer function must be increasing");
            throw null;
        }
        if (d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            com.google.gson.internal.c.t("The transfer function must be positive or increasing");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Double.compare(this.f7071a, pVar.f7071a) == 0 && Double.compare(this.b, pVar.b) == 0 && Double.compare(this.f7072c, pVar.f7072c) == 0 && Double.compare(this.f7073d, pVar.f7073d) == 0 && Double.compare(this.f7074e, pVar.f7074e) == 0 && Double.compare(this.f7075f, pVar.f7075f) == 0 && Double.compare(this.f7076g, pVar.f7076g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f7076g) + a1.b(this.f7075f, a1.b(this.f7074e, a1.b(this.f7073d, a1.b(this.f7072c, a1.b(this.b, Double.hashCode(this.f7071a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f7071a + ", a=" + this.b + ", b=" + this.f7072c + ", c=" + this.f7073d + ", d=" + this.f7074e + ", e=" + this.f7075f + ", f=" + this.f7076g + ')';
    }

    public /* synthetic */ p(double d2, double d3, double d4, double d5, double d6) {
        this(d2, d3, d4, d5, d6, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }
}
