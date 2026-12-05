package in.swiggy.android.widget.commons.mediapolicy;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69597a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f69598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69599d;

    public /* synthetic */ g(int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i2 & 1) == 0) {
            this.f69597a = false;
        } else {
            this.f69597a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f69598c = false;
        } else {
            this.f69598c = z3;
        }
        if ((i2 & 8) == 0) {
            this.f69599d = false;
        } else {
            this.f69599d = z4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f69597a == gVar.f69597a && this.b == gVar.b && this.f69598c == gVar.f69598c && this.f69599d == gVar.f69599d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f69599d) + w.c(w.c(Boolean.hashCode(this.f69597a) * 31, 31, this.b), 31, this.f69598c);
    }

    public final String toString() {
        return k.k(x0.q("VideoAutoplayPolicyFeatureConfig(imHomeInlineReelsEnabled=", ", imPdpEnabled=", ", oicListingEnabled=", this.f69597a, this.b), this.f69598c, ", mxnHomeEnabled=", this.f69599d, ")");
    }

    public g() {
        this.f69597a = false;
        this.b = false;
        this.f69598c = false;
        this.f69599d = false;
    }
}
