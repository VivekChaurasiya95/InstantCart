package in.swiggy.android.discovery.utils.cache;

import in.swiggy.android.apputils.x;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1", f = "HomeDiscoveryCacheManager.kt", l = {161, 181, 191}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43085a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f43086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f43088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f43089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.configs.a f43090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f43091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f43092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43093j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1(kotlin.coroutines.d dVar, i iVar, in.swiggy.koordinates.core.e eVar, Boolean bool, boolean z) {
        super(2, dVar);
        this.f43086c = iVar;
        this.f43087d = eVar;
        this.f43088e = bool;
        this.f43089f = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1 homeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1 = new HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1(dVar, this.f43086c, this.f43087d, this.f43088e, this.f43089f);
        homeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1.b = obj;
        return homeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryCacheManager$cacheHomeV2Response$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0138, code lost:
    
        if (kotlinx.coroutines.flow.i.h(r15, r5, r29) == r4) goto L49;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jA;
        boolean zBooleanValue;
        Object objB;
        int i2;
        in.swiggy.android.tejas.feature.home.model.configs.a aVar;
        long j2;
        Object objD;
        i iVar = this.f43086c;
        in.swiggy.android.mndutils.f fVar = iVar.f43154d;
        in.swiggy.android.tejas.feature.discovery.homev2.d dVar = iVar.f43158h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f43085a;
        in.swiggy.koordinates.core.e eVar = this.f43087d;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                jA = fVar.a();
                Boolean bool = fVar.f57125d;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    String string = fVar.f57123a.getString("android_home_v2_first_page_cache_force_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    if (string == null) {
                        string = "";
                    }
                    boolean zO = com.facebook.appevents.j.O(string, false);
                    fVar.f57125d = Boolean.valueOf(zO);
                    zBooleanValue = zO;
                }
                dVar.c(zBooleanValue);
                w.e("HomeDiscoverCacheManager", "cacheHomeV2Response : " + zBooleanValue);
                this.b = null;
                this.f43091h = 0;
                this.f43092i = jA;
                this.f43093j = zBooleanValue;
                this.f43085a = 1;
                objB = dVar.b(jA);
                if (objB != coroutineSingletons) {
                    i2 = 0;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                zBooleanValue = this.f43093j;
                jA = this.f43092i;
                int i4 = this.f43091h;
                kotlin.l.b(obj);
                i2 = i4;
                objB = obj;
            } else if (i3 == 2) {
                zBooleanValue = this.f43093j;
                j2 = this.f43092i;
                int i5 = this.f43091h;
                aVar = this.f43090g;
                kotlin.l.b(obj);
                i2 = i5;
                objD = obj;
                kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n((kotlinx.coroutines.flow.g) objD, in.swiggy.android.commons.utils.f.b().R0()), new HomeDiscoveryCacheManager$cacheHomeV2Response$1$1(iVar, null), 0), new HomeDiscoveryCacheManager$cacheHomeV2Response$1$2(iVar, null), 1);
                HomeDiscoveryCacheManager$cacheHomeV2Response$1$3 homeDiscoveryCacheManager$cacheHomeV2Response$1$3 = new HomeDiscoveryCacheManager$cacheHomeV2Response$1$3(iVar, eVar, aVar, null);
                this.b = null;
                this.f43090g = null;
                this.f43091h = i2;
                this.f43092i = j2;
                this.f43093j = zBooleanValue;
                this.f43085a = 3;
            } else {
                if (i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            long j3 = jA;
            if (((Boolean) objB).booleanValue()) {
                double d2 = eVar.f85061a;
                double d3 = eVar.b;
                boolean z = iVar.f43155e.b() || in.swiggy.android.network.interceptors.v.t(iVar.f43157g, "should_clear_homepage_cache", "true");
                String str = x.f30426a;
                aVar = new in.swiggy.android.tejas.feature.home.model.configs.a(d2, d3, null, j3, z, this.f43088e, null, null, this.f43089f ? "enabled" : "disabled");
                j2 = j3;
                this.b = null;
                this.f43090g = aVar;
                this.f43091h = i2;
                this.f43092i = j2;
                this.f43093j = zBooleanValue;
                this.f43085a = 2;
                objD = dVar.d(aVar, this);
                if (objD != coroutineSingletons) {
                    kotlinx.coroutines.flow.n nVar2 = new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n((kotlinx.coroutines.flow.g) objD, in.swiggy.android.commons.utils.f.b().R0()), new HomeDiscoveryCacheManager$cacheHomeV2Response$1$1(iVar, null), 0), new HomeDiscoveryCacheManager$cacheHomeV2Response$1$2(iVar, null), 1);
                    HomeDiscoveryCacheManager$cacheHomeV2Response$1$3 homeDiscoveryCacheManager$cacheHomeV2Response$1$4 = new HomeDiscoveryCacheManager$cacheHomeV2Response$1$3(iVar, eVar, aVar, null);
                    this.b = null;
                    this.f43090g = null;
                    this.f43091h = i2;
                    this.f43092i = j2;
                    this.f43093j = zBooleanValue;
                    this.f43085a = 3;
                }
                return coroutineSingletons;
            }
        } catch (Exception e2) {
            w.l("HomeDiscoverCacheManager", e2);
            dVar.c(false);
        }
        return Unit.f87273a;
    }
}
