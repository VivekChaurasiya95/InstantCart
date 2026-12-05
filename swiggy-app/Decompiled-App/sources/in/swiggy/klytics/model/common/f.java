package in.swiggy.klytics.model.common;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84611a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f84614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.klytics.model.input.e f84616g;

    public /* synthetic */ f(int i2, String str, String str2, String str3, String str4, long j2, String str5, in.swiggy.klytics.model.input.e eVar) {
        if (78 != (i2 & 78)) {
            a2.b(i2, 78, d.f84610a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f84611a = "-";
        } else {
            this.f84611a = str;
        }
        this.b = str2;
        this.f84612c = str3;
        this.f84613d = str4;
        this.f84614e = (i2 & 16) == 0 ? 9999L : j2;
        if ((i2 & 32) == 0) {
            this.f84615f = "-";
        } else {
            this.f84615f = str5;
        }
        this.f84616g = eVar;
        if (str3.length() <= 0) {
            com.google.gson.internal.c.t("object name cannot be empty");
            throw null;
        }
        if (str2.length() <= 0) {
            com.google.gson.internal.c.t("screen name cannot be empty");
            throw null;
        }
        this.b = x.t(str2, " ", "-", false);
        this.f84612c = x.t(str3, " ", "-", false);
        this.f84613d = x.t(str4, " ", "-", false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f84611a, fVar.f84611a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f84612c, fVar.f84612c) && Intrinsics.e(this.f84613d, fVar.f84613d) && this.f84614e == fVar.f84614e && Intrinsics.e(this.f84615f, fVar.f84615f) && Intrinsics.e(this.f84616g, fVar.f84616g);
    }

    public final int hashCode() {
        int iB = w.b(l.c(w.b(w.b(w.b(this.f84611a.hashCode() * 31, 31, this.b), 31, this.f84612c), 31, this.f84613d), 31, this.f84614e), 31, this.f84615f);
        this.f84616g.hashCode();
        return iB;
    }

    public final String toString() {
        return "AnalyticsObject(eventName=" + this.f84611a + ", screenName=" + this.b + ", objectName=" + this.f84612c + ", objectValue=" + this.f84613d + ", objectPosition=" + this.f84614e + ", context=" + this.f84615f + ", extraParams=" + this.f84616g + ')';
    }

    public f(String str, String str2, String str3, String str4, long j2, String str5, in.swiggy.klytics.model.input.e eVar) {
        androidx.compose.ui.unit.a.u(str2, str4, str5);
        this.f84611a = str;
        this.b = str2;
        this.f84612c = str3;
        this.f84613d = str4;
        this.f84614e = j2;
        this.f84615f = str5;
        this.f84616g = eVar;
        if (str3.length() > 0) {
            if (str2.length() > 0) {
                this.b = x.t(str2, " ", "-", false);
                this.f84612c = x.t(str3, " ", "-", false);
                this.f84613d = x.t(str4, " ", "-", false);
                return;
            }
            com.google.gson.internal.c.t("screen name cannot be empty");
            throw null;
        }
        com.google.gson.internal.c.t("object name cannot be empty");
        throw null;
    }

    public /* synthetic */ f(String str, String str2, String str3, String str4, in.swiggy.klytics.model.input.e eVar, int i2) {
        this(str, CLConstants.LABEL_ACCOUNT, str2, str3, 9999L, (i2 & 32) != 0 ? "-" : str4, eVar);
    }
}
