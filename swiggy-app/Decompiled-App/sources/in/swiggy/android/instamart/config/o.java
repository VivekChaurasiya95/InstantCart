package in.swiggy.android.instamart.config;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53435a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f53437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f53438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f53439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f53440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f53441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f53442i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f53443j;

    public /* synthetic */ o(int i2, boolean z, double d2, String str, double d3, double d4, double d5, double d6, double d7, r rVar, r rVar2) {
        this.f53435a = (i2 & 1) == 0 ? true : z;
        if ((i2 & 2) == 0) {
            this.b = 84.0d;
        } else {
            this.b = d2;
        }
        if ((i2 & 4) == 0) {
            this.f53436c = "#000000";
        } else {
            this.f53436c = str;
        }
        if ((i2 & 8) == 0) {
            this.f53437d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f53437d = d3;
        }
        if ((i2 & 16) == 0) {
            this.f53438e = 0.6d;
        } else {
            this.f53438e = d4;
        }
        if ((i2 & 32) == 0) {
            this.f53439f = 1.0d;
        } else {
            this.f53439f = d5;
        }
        if ((i2 & 64) == 0) {
            this.f53440g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f53440g = d6;
        }
        this.f53441h = (i2 & 128) == 0 ? 0.3d : d7;
        this.f53442i = (i2 & 256) == 0 ? new r(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : rVar;
        this.f53443j = (i2 & 512) == 0 ? new r(1.0d) : rVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f53435a == oVar.f53435a && Double.compare(this.b, oVar.b) == 0 && Intrinsics.e(this.f53436c, oVar.f53436c) && Double.compare(this.f53437d, oVar.f53437d) == 0 && Double.compare(this.f53438e, oVar.f53438e) == 0 && Double.compare(this.f53439f, oVar.f53439f) == 0 && Double.compare(this.f53440g, oVar.f53440g) == 0 && Double.compare(this.f53441h, oVar.f53441h) == 0 && Intrinsics.e(this.f53442i, oVar.f53442i) && Intrinsics.e(this.f53443j, oVar.f53443j);
    }

    public final int hashCode() {
        return this.f53443j.hashCode() + ((this.f53442i.hashCode() + a1.b(this.f53441h, a1.b(this.f53440g, a1.b(this.f53439f, a1.b(this.f53438e, a1.b(this.f53437d, w.b(a1.b(this.b, Boolean.hashCode(this.f53435a) * 31, 31), 31, this.f53436c), 31), 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImReelSneakPeekOverlayConfig(isEnabled=");
        sb.append(this.f53435a);
        sb.append(", height=");
        sb.append(this.b);
        a1.B(sb, ", color=", this.f53436c, ", startAlpha=");
        sb.append(this.f53437d);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", midAlpha=", this.f53438e, ", endAlpha=");
        sb.append(this.f53439f);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", gradientStartLocation=", this.f53440g, ", midLocation=");
        sb.append(this.f53441h);
        sb.append(", startPoint=");
        sb.append(this.f53442i);
        sb.append(", endPoint=");
        sb.append(this.f53443j);
        sb.append(")");
        return sb.toString();
    }

    public o() {
        r rVar = new r(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        r rVar2 = new r(1.0d);
        this.f53435a = true;
        this.b = 84.0d;
        this.f53436c = "#000000";
        this.f53437d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f53438e = 0.6d;
        this.f53439f = 1.0d;
        this.f53440g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f53441h = 0.3d;
        this.f53442i = rVar;
        this.f53443j = rVar2;
    }
}
