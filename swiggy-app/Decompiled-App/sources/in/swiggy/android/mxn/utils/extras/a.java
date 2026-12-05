package in.swiggy.android.mxn.utils.extras;

import defpackage.w;
import in.swiggy.android.commonsui.analytics.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60104a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60105c;

    public a(boolean z, g gVar, boolean z2) {
        this.f60104a = z;
        this.b = gVar;
        this.f60105c = z2;
    }

    public final g a() {
        return this.b;
    }

    public final boolean b() {
        return this.f60104a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f60104a == aVar.f60104a && Intrinsics.e(this.b, aVar.b) && this.f60105c == aVar.f60105c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f60104a) * 31;
        g gVar = this.b;
        return Boolean.hashCode(this.f60105c) + ((iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridExtraParams(shouldTriggerEventPerView=");
        sb.append(this.f60104a);
        sb.append(", percImpressionTrackerConfig=");
        sb.append(this.b);
        sb.append(", shouldUseDeviceDetailsForVisibilityImpressionTracker=");
        return w.q(sb, this.f60105c, ")");
    }
}
