package coil3.request;

import android.content.Context;
import coil3.size.Precision;
import coil3.size.Scale;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13807a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil3.target.a f13808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f13809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f13810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final coil3.decode.h f13811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CoroutineContext f13812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CoroutineContext f13813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CoroutineContext f13814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CachePolicy f13815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CachePolicy f13816k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CachePolicy f13817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f13818m;
    public final Function1 n;
    public final Function1 o;
    public final coil3.size.g p;
    public final Scale q;
    public final Precision r;
    public final coil3.i s;
    public final e t;
    public final d u;

    public f(Context context, Object obj, coil3.target.a aVar, Map map, o oVar, coil3.decode.h hVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Function1 function1, Function1 function2, Function1 function3, coil3.size.g gVar, Scale scale, Precision precision, coil3.i iVar, e eVar, d dVar) {
        this.f13807a = context;
        this.b = obj;
        this.f13808c = aVar;
        this.f13809d = map;
        this.f13810e = oVar;
        this.f13811f = hVar;
        this.f13812g = coroutineContext;
        this.f13813h = coroutineContext2;
        this.f13814i = coroutineContext3;
        this.f13815j = cachePolicy;
        this.f13816k = cachePolicy2;
        this.f13817l = cachePolicy3;
        this.f13818m = function1;
        this.n = function2;
        this.o = function3;
        this.p = gVar;
        this.q = scale;
        this.r = precision;
        this.s = iVar;
        this.t = eVar;
        this.u = dVar;
    }

    public static c a(f fVar) {
        Context context = fVar.f13807a;
        fVar.getClass();
        return new c(fVar, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f13807a, fVar.f13807a) && this.b.equals(fVar.b) && Intrinsics.e(this.f13808c, fVar.f13808c) && this.f13809d.equals(fVar.f13809d) && Intrinsics.e(this.f13810e, fVar.f13810e) && Intrinsics.e(this.f13811f, fVar.f13811f) && Intrinsics.e(this.f13812g, fVar.f13812g) && Intrinsics.e(this.f13813h, fVar.f13813h) && Intrinsics.e(this.f13814i, fVar.f13814i) && this.f13815j == fVar.f13815j && this.f13816k == fVar.f13816k && this.f13817l == fVar.f13817l && Intrinsics.e(this.f13818m, fVar.f13818m) && Intrinsics.e(this.n, fVar.n) && Intrinsics.e(this.o, fVar.o) && Intrinsics.e(this.p, fVar.p) && this.q == fVar.q && this.r == fVar.r && this.s.equals(fVar.s) && this.t.equals(fVar.t) && Intrinsics.e(this.u, fVar.u);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f13807a.hashCode() * 31)) * 31;
        coil3.target.a aVar = this.f13808c;
        int iHashCode2 = (this.f13810e.hashCode() + androidx.activity.a.d(this.f13809d, (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 29791, 961)) * 961;
        coil3.decode.h hVar = this.f13811f;
        return this.u.hashCode() + ((this.t.hashCode() + androidx.activity.a.d(this.s.f13608a, (this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + androidx.activity.a.b(androidx.activity.a.b(androidx.activity.a.b((this.f13817l.hashCode() + ((this.f13816k.hashCode() + ((this.f13815j.hashCode() + ((this.f13814i.hashCode() + ((this.f13813h.hashCode() + ((this.f13812g.hashCode() + ((iHashCode2 + (hVar != null ? hVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961, 31, this.f13818m), 31, this.n), 31, this.o)) * 31)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "ImageRequest(context=" + this.f13807a + ", data=" + this.b + ", target=" + this.f13808c + ", listener=null, memoryCacheKey=null, memoryCacheKeyExtras=" + this.f13809d + ", diskCacheKey=null, fileSystem=" + this.f13810e + ", fetcherFactory=null, decoderFactory=" + this.f13811f + ", interceptorCoroutineContext=" + this.f13812g + ", fetcherCoroutineContext=" + this.f13813h + ", decoderCoroutineContext=" + this.f13814i + ", memoryCachePolicy=" + this.f13815j + ", diskCachePolicy=" + this.f13816k + ", networkCachePolicy=" + this.f13817l + ", placeholderMemoryCacheKey=null, placeholderFactory=" + this.f13818m + ", errorFactory=" + this.n + ", fallbackFactory=" + this.o + ", sizeResolver=" + this.p + ", scale=" + this.q + ", precision=" + this.r + ", extras=" + this.s + ", defined=" + this.t + ", defaults=" + this.u + ")";
    }
}
