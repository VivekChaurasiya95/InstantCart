package coil3.request;

import android.content.Context;
import coil3.size.Precision;
import coil3.size.Scale;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13775a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public coil3.target.a f13777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f13778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public coil3.decode.h f13779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CoroutineContext f13780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CoroutineContext f13781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CoroutineContext f13782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f13783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f13784k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f13785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public coil3.size.g f13786m;
    public Scale n;
    public Precision o;
    public Object p;

    public c(f fVar, Context context) {
        this.f13775a = context;
        this.b = fVar.u;
        this.f13776c = fVar.b;
        this.f13777d = fVar.f13808c;
        this.f13778e = fVar.f13809d;
        e eVar = fVar.t;
        this.f13779f = fVar.f13811f;
        this.f13780g = eVar.f13799a;
        this.f13781h = eVar.b;
        this.f13782i = eVar.f13800c;
        this.f13783j = eVar.f13801d;
        this.f13784k = eVar.f13802e;
        this.f13785l = eVar.f13803f;
        this.f13786m = eVar.f13804g;
        this.n = eVar.f13805h;
        this.o = eVar.f13806i;
        this.p = fVar.s;
    }

    public final f a() {
        Map mapK0;
        coil3.i iVar;
        Object obj = this.f13776c;
        if (obj == null) {
            obj = k.f13829a;
        }
        Object obj2 = obj;
        coil3.target.a aVar = this.f13777d;
        Boolean bool = Boolean.FALSE;
        Map map = this.f13778e;
        if (Intrinsics.e(map, bool)) {
            map.getClass();
            mapK0 = in.swiggy.android.orderdetails.utils.b.k0(u.k(map));
        } else {
            if (!(map instanceof Map)) {
                kotlinx.io.a.a();
                return null;
            }
            mapK0 = map;
        }
        Map map2 = mapK0;
        map2.getClass();
        d dVar = this.b;
        o oVar = dVar.f13787a;
        coil3.decode.h hVar = this.f13779f;
        CachePolicy cachePolicy = dVar.f13790e;
        CachePolicy cachePolicy2 = dVar.f13791f;
        CachePolicy cachePolicy3 = dVar.f13792g;
        CoroutineContext coroutineContext = this.f13780g;
        if (coroutineContext == null) {
            coroutineContext = dVar.b;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        CoroutineContext coroutineContext3 = this.f13781h;
        if (coroutineContext3 == null) {
            coroutineContext3 = dVar.f13788c;
        }
        CoroutineContext coroutineContext4 = coroutineContext3;
        CoroutineContext coroutineContext5 = this.f13782i;
        if (coroutineContext5 == null) {
            coroutineContext5 = dVar.f13789d;
        }
        CoroutineContext coroutineContext6 = coroutineContext5;
        Function1 function1 = this.f13783j;
        if (function1 == null) {
            function1 = dVar.f13793h;
        }
        Function1 function2 = function1;
        Function1 function3 = this.f13784k;
        if (function3 == null) {
            function3 = dVar.f13794i;
        }
        Function1 function4 = function3;
        Function1 function5 = this.f13785l;
        if (function5 == null) {
            function5 = dVar.f13795j;
        }
        Function1 function6 = function5;
        coil3.size.g gVar = this.f13786m;
        if (gVar == null) {
            gVar = dVar.f13796k;
        }
        coil3.size.g gVar2 = gVar;
        Scale scale = this.n;
        if (scale == null) {
            scale = dVar.f13797l;
        }
        Scale scale2 = scale;
        Precision precision = this.o;
        if (precision == null) {
            precision = dVar.f13798m;
        }
        Precision precision2 = precision;
        Object obj3 = this.p;
        if (obj3 instanceof coil3.h) {
            iVar = new coil3.i(in.swiggy.android.orderdetails.utils.b.k0(((coil3.h) obj3).f13607a));
        } else {
            if (!(obj3 instanceof coil3.i)) {
                kotlinx.io.a.a();
                return null;
            }
            iVar = (coil3.i) obj3;
        }
        return new f(this.f13775a, obj2, aVar, map2, oVar, hVar, coroutineContext2, coroutineContext4, coroutineContext6, cachePolicy, cachePolicy2, cachePolicy3, function2, function4, function6, gVar2, scale2, precision2, iVar, new e(this.f13780g, this.f13781h, this.f13782i, this.f13783j, this.f13784k, this.f13785l, this.f13786m, this.n, this.o), this.b);
    }

    public c(Context context) {
        this.f13775a = context;
        this.b = d.o;
        this.f13776c = null;
        this.f13777d = null;
        this.f13778e = p0.c();
        this.f13779f = null;
        this.f13780g = null;
        this.f13781h = null;
        this.f13782i = null;
        coil3.util.k kVar = coil3.util.k.f13890a;
        this.f13783j = kVar;
        this.f13784k = kVar;
        this.f13785l = kVar;
        this.f13786m = null;
        this.n = null;
        this.o = null;
        this.p = coil3.i.b;
    }
}
