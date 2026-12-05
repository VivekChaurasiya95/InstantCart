package in.swiggy.android.perfmetrics;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class f extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62117a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f62118c;

    public f(String str, Map map, boolean z) {
        str.getClass();
        map.getClass();
        this.f62117a = str;
        this.b = z;
        this.f62118c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f62117a, fVar.f62117a) && this.b == fVar.b && Intrinsics.e(this.f62118c, fVar.f62118c);
    }

    public final int hashCode() {
        return this.f62118c.hashCode() + w.c(this.f62117a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a1.n(com.airbnb.lottie.compose.a.r("PageLoadEnd(screenName=", this.f62117a, ", isUnique=", this.b, ", attrMap="), this.f62118c, ")");
    }

    public /* synthetic */ f(int i2, String str, LinkedHashMap linkedHashMap) {
        this(str, (Map) ((i2 & 4) != 0 ? new LinkedHashMap() : linkedHashMap), false);
    }
}
