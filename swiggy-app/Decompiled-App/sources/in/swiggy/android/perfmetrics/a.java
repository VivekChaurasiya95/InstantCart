package in.swiggy.android.perfmetrics;

import defpackage.w;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class a extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62110a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f62111c;

    public a(String str, boolean z, LinkedHashMap linkedHashMap) {
        this.f62110a = str;
        this.b = z;
        this.f62111c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f62110a.equals(aVar.f62110a) && this.b == aVar.b && this.f62111c.equals(aVar.f62111c);
    }

    public final int hashCode() {
        return this.f62111c.hashCode() + w.c(this.f62110a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("AppLaunchEnd(screenName=", this.f62110a, ", isGPSOn=", this.b, ", attrMap=");
        sbR.append(this.f62111c);
        sbR.append(")");
        return sbR.toString();
    }
}
