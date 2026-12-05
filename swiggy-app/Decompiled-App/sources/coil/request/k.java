package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import coil.memory.MemoryCache$Key;
import coil.size.Precision;
import coil.size.Scale;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.z;
import okhttp3.Headers;

/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public final q A;
    public final MemoryCache$Key B;
    public final Integer C;
    public final Integer D;
    public final c E;
    public final b F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13351a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil.target.b f13352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f13353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MemoryCache$Key f13354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f13355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f13356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Precision f13357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f13358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final coil.transition.e f13359j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Headers f13360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t f13361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f13362m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final CachePolicy q;
    public final CachePolicy r;
    public final CachePolicy s;
    public final z t;
    public final z u;
    public final z v;
    public final z w;
    public final Lifecycle x;
    public final coil.size.g y;
    public final Scale z;

    public k(Context context, Object obj, coil.target.b bVar, j jVar, MemoryCache$Key memoryCache$Key, String str, Bitmap.Config config, Precision precision, List list, coil.transition.e eVar, Headers headers, t tVar, boolean z, boolean z2, boolean z3, boolean z4, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, z zVar, z zVar2, z zVar3, z zVar4, Lifecycle lifecycle, coil.size.g gVar, Scale scale, q qVar, MemoryCache$Key memoryCache$Key2, Integer num, Integer num2, c cVar, b bVar2) {
        this.f13351a = context;
        this.b = obj;
        this.f13352c = bVar;
        this.f13353d = jVar;
        this.f13354e = memoryCache$Key;
        this.f13355f = str;
        this.f13356g = config;
        this.f13357h = precision;
        this.f13358i = list;
        this.f13359j = eVar;
        this.f13360k = headers;
        this.f13361l = tVar;
        this.f13362m = z;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = cachePolicy;
        this.r = cachePolicy2;
        this.s = cachePolicy3;
        this.t = zVar;
        this.u = zVar2;
        this.v = zVar3;
        this.w = zVar4;
        this.x = lifecycle;
        this.y = gVar;
        this.z = scale;
        this.A = qVar;
        this.B = memoryCache$Key2;
        this.C = num;
        this.D = num2;
        this.E = cVar;
        this.F = bVar2;
    }

    public static i a(k kVar) {
        Context context = kVar.f13351a;
        kVar.getClass();
        return new i(kVar, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f13351a, kVar.f13351a) && this.b.equals(kVar.b) && Intrinsics.e(this.f13352c, kVar.f13352c) && Intrinsics.e(this.f13353d, kVar.f13353d) && Intrinsics.e(this.f13354e, kVar.f13354e) && Intrinsics.e(this.f13355f, kVar.f13355f) && this.f13356g == kVar.f13356g && this.f13357h == kVar.f13357h && Intrinsics.e(this.f13358i, kVar.f13358i) && Intrinsics.e(this.f13359j, kVar.f13359j) && Intrinsics.e(this.f13360k, kVar.f13360k) && Intrinsics.e(this.f13361l, kVar.f13361l) && this.f13362m == kVar.f13362m && this.n == kVar.n && this.o == kVar.o && this.p == kVar.p && this.q == kVar.q && this.r == kVar.r && this.s == kVar.s && Intrinsics.e(this.t, kVar.t) && Intrinsics.e(this.u, kVar.u) && Intrinsics.e(this.v, kVar.v) && Intrinsics.e(this.w, kVar.w) && Intrinsics.e(this.B, kVar.B) && Intrinsics.e(this.C, kVar.C) && Intrinsics.e(this.D, kVar.D) && Intrinsics.e(this.x, kVar.x) && this.y.equals(kVar.y) && this.z == kVar.z && Intrinsics.e(this.A, kVar.A) && this.E.equals(kVar.E) && Intrinsics.e(this.F, kVar.F);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f13351a.hashCode() * 31)) * 31;
        coil.target.b bVar = this.f13352c;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        j jVar = this.f13353d;
        int iHashCode3 = (iHashCode2 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        MemoryCache$Key memoryCache$Key = this.f13354e;
        int iHashCode4 = (iHashCode3 + (memoryCache$Key == null ? 0 : memoryCache$Key.hashCode())) * 31;
        String str = this.f13355f;
        int iD = androidx.activity.a.d(this.A.f13378a, (this.z.hashCode() + ((this.y.hashCode() + ((this.x.hashCode() + ((this.w.hashCode() + ((this.v.hashCode() + ((this.u.hashCode() + ((this.t.hashCode() + ((this.s.hashCode() + ((this.r.hashCode() + ((this.q.hashCode() + defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.activity.a.d(this.f13361l.f13385a, (this.f13360k.hashCode() + ((this.f13359j.hashCode() + androidx.camera.camera2.internal.l.d((this.f13357h.hashCode() + ((this.f13356g.hashCode() + ((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31)) * 961)) * 29791, 31, this.f13358i)) * 31)) * 31, 31), 31, this.f13362m), 31, this.n), 31, this.o), 31, this.p)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31);
        MemoryCache$Key memoryCache$Key2 = this.B;
        int iHashCode5 = (iD + (memoryCache$Key2 == null ? 0 : memoryCache$Key2.hashCode())) * 31;
        Integer num = this.C;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 961;
        Integer num2 = this.D;
        return this.F.hashCode() + ((this.E.hashCode() + ((iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 923521)) * 31);
    }
}
