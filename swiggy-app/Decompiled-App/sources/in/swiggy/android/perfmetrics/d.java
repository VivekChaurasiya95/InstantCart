package in.swiggy.android.perfmetrics;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class d extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62114a;
    public final Map b;

    public d(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f62114a = str;
        this.b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f62114a, dVar.f62114a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f62114a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomEventStart(eventName=" + this.f62114a + ", attrMap=" + this.b + ")";
    }
}
