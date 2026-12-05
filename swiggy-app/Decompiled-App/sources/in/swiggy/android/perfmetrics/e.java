package in.swiggy.android.perfmetrics;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class e extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62115a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f62116c;

    public e(String str, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        str.getClass();
        this.f62115a = str;
        this.b = z;
        this.f62116c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f62115a, eVar.f62115a) && this.b == eVar.b && Intrinsics.e(this.f62116c, eVar.f62116c);
    }

    public final int hashCode() {
        return this.f62116c.hashCode() + w.c(this.f62115a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a1.n(com.airbnb.lottie.compose.a.r("L0PageRenderEnd(screenName=", this.f62115a, ", splashShown=", this.b, ", attrMap="), this.f62116c, ")");
    }
}
