package androidx.work;

import android.net.NetworkRequest;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f12377j = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NetworkType f12378a;
    public final androidx.work.impl.utils.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f12385i;

    public e(e eVar) {
        eVar.getClass();
        this.f12379c = eVar.f12379c;
        this.f12380d = eVar.f12380d;
        this.b = eVar.b;
        this.f12378a = eVar.f12378a;
        this.f12381e = eVar.f12381e;
        this.f12382f = eVar.f12382f;
        this.f12385i = eVar.f12385i;
        this.f12383g = eVar.f12383g;
        this.f12384h = eVar.f12384h;
    }

    public final NetworkRequest a() {
        return (NetworkRequest) this.b.f12762a;
    }

    public final boolean b() {
        return !this.f12385i.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !e.class.equals(obj.getClass())) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f12379c == eVar.f12379c && this.f12380d == eVar.f12380d && this.f12381e == eVar.f12381e && this.f12382f == eVar.f12382f && this.f12383g == eVar.f12383g && this.f12384h == eVar.f12384h && Intrinsics.e(a(), eVar.a()) && this.f12378a == eVar.f12378a) {
            return Intrinsics.e(this.f12385i, eVar.f12385i);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.f12378a.hashCode() * 31) + (this.f12379c ? 1 : 0)) * 31) + (this.f12380d ? 1 : 0)) * 31) + (this.f12381e ? 1 : 0)) * 31) + (this.f12382f ? 1 : 0)) * 31;
        long j2 = this.f12383g;
        int i2 = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f12384h;
        int iC = androidx.compose.ui.unit.a.c(this.f12385i, (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31, 31);
        NetworkRequest networkRequestA = a();
        return iC + (networkRequestA != null ? networkRequestA.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f12378a + ", requiresCharging=" + this.f12379c + ", requiresDeviceIdle=" + this.f12380d + ", requiresBatteryNotLow=" + this.f12381e + ", requiresStorageNotLow=" + this.f12382f + ", contentTriggerUpdateDelayMillis=" + this.f12383g + ", contentTriggerMaxDelayMillis=" + this.f12384h + ", contentUriTriggers=" + this.f12385i + ", }";
    }

    public e(androidx.work.impl.utils.k kVar, NetworkType networkType, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        kVar.getClass();
        networkType.getClass();
        set.getClass();
        this.b = kVar;
        this.f12378a = networkType;
        this.f12379c = z;
        this.f12380d = z2;
        this.f12381e = z3;
        this.f12382f = z4;
        this.f12383g = j2;
        this.f12384h = j3;
        this.f12385i = set;
    }

    public e() {
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        networkType.getClass();
        EmptySet emptySet = EmptySet.f87282a;
        emptySet.getClass();
        this.b = new androidx.work.impl.utils.k(null);
        this.f12378a = networkType;
        this.f12379c = false;
        this.f12380d = false;
        this.f12381e = false;
        this.f12382f = false;
        this.f12383g = -1L;
        this.f12384h = -1L;
        this.f12385i = emptySet;
    }
}
