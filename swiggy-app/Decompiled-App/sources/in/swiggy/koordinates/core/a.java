package in.swiggy.koordinates.core;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85041a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f85042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AddressAnnotations f85045f;

    public a(String str, e eVar, Float f2, long j2, long j3, AddressAnnotations addressAnnotations) {
        addressAnnotations.getClass();
        this.f85041a = str;
        this.b = eVar;
        this.f85042c = f2;
        this.f85043d = j2;
        this.f85044e = j3;
        this.f85045f = addressAnnotations;
    }

    public final AddressAnnotations a() {
        return this.f85045f;
    }

    public final long b() {
        return this.f85044e;
    }

    public final String c() {
        return this.f85041a;
    }

    public final e d() {
        return this.b;
    }

    public final Float e() {
        return this.f85042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f85041a.equals(aVar.f85041a) && this.b.equals(aVar.b) && Intrinsics.e(this.f85042c, aVar.f85042c) && this.f85043d == aVar.f85043d && this.f85044e == aVar.f85044e && this.f85045f == aVar.f85045f;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f85041a.hashCode() * 31)) * 31;
        Float f2 = this.f85042c;
        return this.f85045f.hashCode() + l.c(l.c((iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31, 31, this.f85043d), 31, this.f85044e);
    }

    public final String toString() {
        return "AddressMetaData(id=" + this.f85041a + ", latLng=" + this.b + ", recencyScore=" + this.f85042c + ", lastUpdatedAt=" + this.f85043d + ", createdAt=" + this.f85044e + ", annotation=" + this.f85045f + ')';
    }
}
