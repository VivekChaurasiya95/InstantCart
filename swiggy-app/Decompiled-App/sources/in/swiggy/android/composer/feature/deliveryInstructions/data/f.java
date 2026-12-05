package in.swiggy.android.composer.feature.deliveryInstructions.data;

import com.appsflyer.internal.k;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37870a;
    public final String b;

    public f(boolean z, String str) {
        this.f37870a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f37870a == fVar.f37870a && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f37870a) * 31);
    }

    public final String toString() {
        return k.h("VoiceDirectionTooltipState(visible=", ", tooltipText=", this.b, this.f37870a, ")");
    }
}
