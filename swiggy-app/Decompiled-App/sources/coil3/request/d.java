package coil3.request;

import coil3.size.Precision;
import coil3.size.Scale;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f13787a;
    public final CoroutineContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineContext f13788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CoroutineContext f13789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CachePolicy f13790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CachePolicy f13791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CachePolicy f13792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f13793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f13794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f13795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final coil3.size.g f13796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Scale f13797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Precision f13798m;
    public final coil3.i n;

    static {
        o oVar = o.SYSTEM;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        CachePolicy cachePolicy = CachePolicy.ENABLED;
        coil3.size.d dVar2 = coil3.size.g.f13850a;
        Scale scale = Scale.FIT;
        Precision precision = Precision.EXACT;
        coil3.i iVar = coil3.i.b;
        coil3.util.k kVar = coil3.util.k.f13890a;
        o = new d(oVar, emptyCoroutineContext, dVar, dVar, cachePolicy, cachePolicy, cachePolicy, kVar, kVar, kVar, dVar2, scale, precision, iVar);
    }

    public d(o oVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Function1 function1, Function1 function2, Function1 function3, coil3.size.g gVar, Scale scale, Precision precision, coil3.i iVar) {
        this.f13787a = oVar;
        this.b = coroutineContext;
        this.f13788c = coroutineContext2;
        this.f13789d = coroutineContext3;
        this.f13790e = cachePolicy;
        this.f13791f = cachePolicy2;
        this.f13792g = cachePolicy3;
        this.f13793h = function1;
        this.f13794i = function2;
        this.f13795j = function3;
        this.f13796k = gVar;
        this.f13797l = scale;
        this.f13798m = precision;
        this.n = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f13787a, dVar.f13787a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f13788c, dVar.f13788c) && Intrinsics.e(this.f13789d, dVar.f13789d) && this.f13790e == dVar.f13790e && this.f13791f == dVar.f13791f && this.f13792g == dVar.f13792g && Intrinsics.e(this.f13793h, dVar.f13793h) && Intrinsics.e(this.f13794i, dVar.f13794i) && Intrinsics.e(this.f13795j, dVar.f13795j) && Intrinsics.e(this.f13796k, dVar.f13796k) && this.f13797l == dVar.f13797l && this.f13798m == dVar.f13798m && Intrinsics.e(this.n, dVar.n);
    }

    public final int hashCode() {
        return this.n.f13608a.hashCode() + ((this.f13798m.hashCode() + ((this.f13797l.hashCode() + ((this.f13796k.hashCode() + androidx.activity.a.b(androidx.activity.a.b(androidx.activity.a.b((this.f13792g.hashCode() + ((this.f13791f.hashCode() + ((this.f13790e.hashCode() + ((this.f13789d.hashCode() + ((this.f13788c.hashCode() + ((this.b.hashCode() + (this.f13787a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f13793h), 31, this.f13794i), 31, this.f13795j)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Defaults(fileSystem=" + this.f13787a + ", interceptorCoroutineContext=" + this.b + ", fetcherCoroutineContext=" + this.f13788c + ", decoderCoroutineContext=" + this.f13789d + ", memoryCachePolicy=" + this.f13790e + ", diskCachePolicy=" + this.f13791f + ", networkCachePolicy=" + this.f13792g + ", placeholderFactory=" + this.f13793h + ", errorFactory=" + this.f13794i + ", fallbackFactory=" + this.f13795j + ", sizeResolver=" + this.f13796k + ", scale=" + this.f13797l + ", precision=" + this.f13798m + ", extras=" + this.n + ")";
    }
}
