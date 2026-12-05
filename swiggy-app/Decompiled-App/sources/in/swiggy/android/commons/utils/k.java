package in.swiggy.android.commons.utils;

import in.swiggy.android.tejas.api.BaseException;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32014a;
    public final Object b;

    public k(in.swiggy.android.tejas.api.models.d dVar, Object obj) {
        this.f32014a = dVar;
        this.b = obj;
    }

    public static k a(BaseException baseException) {
        return new k(null, baseException);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        Object obj2 = kVar.f32014a;
        Object obj3 = this.f32014a;
        if (obj2 != obj3 && (obj2 == null || !obj2.equals(obj3))) {
            return false;
        }
        Object obj4 = kVar.b;
        Object obj5 = this.b;
        if (obj4 != obj5) {
            return obj4 != null && obj4.equals(obj5);
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f32014a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Either{successValue=");
        sb.append(this.f32014a);
        sb.append(", failureValue=");
        return androidx.camera.camera2.internal.l.s(sb, this.b, '}');
    }
}
