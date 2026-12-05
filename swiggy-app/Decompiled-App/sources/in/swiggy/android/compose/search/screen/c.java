package in.swiggy.android.compose.search.screen;

import java.util.LinkedHashMap;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37289a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f37290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f37291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37292e;

    public c(int i2, int i3, LinkedHashMap linkedHashMap, Object obj, boolean z) {
        this.f37289a = i2;
        this.b = i3;
        this.f37290c = linkedHashMap;
        this.f37291d = obj;
        this.f37292e = z;
    }

    public final Float a(c cVar) {
        Integer num;
        Integer num2;
        cVar.getClass();
        int i2 = cVar.f37289a;
        LinkedHashMap linkedHashMap = cVar.f37290c;
        if (this.f37289a == i2) {
            return Float.valueOf(this.b - cVar.b);
        }
        Object obj = cVar.f37291d;
        LinkedHashMap linkedHashMap2 = this.f37290c;
        if (obj != null && (num2 = (Integer) linkedHashMap2.get(obj)) != null) {
            return Float.valueOf(((Number) p0.d(linkedHashMap, obj)).intValue() - num2.intValue());
        }
        Object obj2 = this.f37291d;
        if (obj2 == null || (num = (Integer) linkedHashMap.get(obj2)) == null) {
            return null;
        }
        return Float.valueOf(num.intValue() - ((Number) p0.d(linkedHashMap2, obj2)).intValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f37289a == cVar.f37289a && this.b == cVar.b && this.f37290c.equals(cVar.f37290c) && Intrinsics.e(this.f37291d, cVar.f37291d) && this.f37292e == cVar.f37292e;
    }

    public final int hashCode() {
        int iHashCode = (this.f37290c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f37289a) * 31, 31)) * 31;
        Object obj = this.f37291d;
        return Boolean.hashCode(this.f37292e) + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("HeaderScrollPosition(index=", ", offset=", this.f37289a, this.b, ", visibleOffsets=");
        sbU.append(this.f37290c);
        sbU.append(", firstKey=");
        sbU.append(this.f37291d);
        sbU.append(", firstItemFullyVisible=");
        return defpackage.w.q(sbU, this.f37292e, ")");
    }
}
