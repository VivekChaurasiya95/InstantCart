package in.swiggy.android.splashcommon.viewmodels.location.base;

import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.common.MlKitException;
import in.swiggy.koordinates.core.e;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.viewmodels.location.base.BaseLocationSplashViewModel$getGpsLocationDetails$1", f = "BaseLocationSplashViewModel.kt", l = {187, 199, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseLocationSplashViewModel$getGpsLocationDetails$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f64574a;
    public j0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.koordinates.core.c f64575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f64577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f64578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f64579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f64580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f64581i;

    /* JADX INFO: renamed from: in.swiggy.android.splashcommon.viewmodels.location.base.BaseLocationSplashViewModel$getGpsLocationDetails$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.viewmodels.location.base.BaseLocationSplashViewModel$getGpsLocationDetails$1$1", f = "BaseLocationSplashViewModel.kt", l = {MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64582a;
        public final /* synthetic */ b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LatLng f64583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.koordinates.core.c f64584d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ double f64585e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, LatLng latLng, in.swiggy.koordinates.core.c cVar, double d2, d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f64583c = latLng;
            this.f64584d = cVar;
            this.f64585e = d2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, this.f64583c, this.f64584d, this.f64585e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f64582a;
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.splashcommon.usecase.b bVar = (in.swiggy.android.splashcommon.usecase.b) this.b.C.getF87262a();
                this.f64582a = 1;
                if (bVar.e(this.f64583c, this.f64584d, this.f64585e, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.splashcommon.viewmodels.location.base.BaseLocationSplashViewModel$getGpsLocationDetails$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.viewmodels.location.base.BaseLocationSplashViewModel$getGpsLocationDetails$1$2", f = "BaseLocationSplashViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f64586a;
        public final /* synthetic */ in.swiggy.koordinates.core.c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, in.swiggy.koordinates.core.c cVar, d dVar) {
            super(2, dVar);
            this.f64586a = function1;
            this.b = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass2(this.f64586a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f64586a.invoke(this.b);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLocationSplashViewModel$getGpsLocationDetails$1(e eVar, b bVar, double d2, Function1 function1, d dVar) {
        super(2, dVar);
        this.f64578f = eVar;
        this.f64579g = bVar;
        this.f64580h = d2;
        this.f64581i = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        BaseLocationSplashViewModel$getGpsLocationDetails$1 baseLocationSplashViewModel$getGpsLocationDetails$1 = new BaseLocationSplashViewModel$getGpsLocationDetails$1(this.f64578f, this.f64579g, this.f64580h, this.f64581i, dVar);
        baseLocationSplashViewModel$getGpsLocationDetails$1.f64577e = obj;
        return baseLocationSplashViewModel$getGpsLocationDetails$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseLocationSplashViewModel$getGpsLocationDetails$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0119, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r3, r16) == r2) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        j0 j0VarE;
        Object objW;
        LatLng latLng;
        in.swiggy.koordinates.core.c cVar;
        LatLng latLng2;
        in.swiggy.koordinates.core.c cVar2;
        Object objS;
        LatLng latLng3;
        in.swiggy.android.analytics.newrelic.b bVar;
        d0 d0Var = (d0) this.f64577e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64576d;
        b bVar2 = this.f64579g;
        if (i2 == 0) {
            l.b(obj);
            e eVar = this.f64578f;
            LatLng latLng4 = new LatLng(eVar.f85061a, eVar.b);
            j0 j0VarE2 = n.e(d0Var, null, null, new BaseLocationSplashViewModel$getGpsLocationDetails$1$localDeferred$1(bVar2, latLng4, this.f64580h, null), 3);
            j0VarE = n.e(d0Var, null, null, new BaseLocationSplashViewModel$getGpsLocationDetails$1$apiDeferred$1(bVar2, latLng4, null), 3);
            this.f64577e = d0Var;
            this.f64574a = latLng4;
            this.b = j0VarE;
            this.f64576d = 1;
            objW = j0VarE2.w(this);
            if (objW != coroutineSingletons) {
                latLng = latLng4;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            j0 j0Var = this.b;
            latLng = this.f64574a;
            l.b(obj);
            j0VarE = j0Var;
            objW = obj;
        } else if (i2 == 2) {
            in.swiggy.koordinates.core.c cVar3 = this.f64575c;
            latLng3 = this.f64574a;
            l.b(obj);
            cVar = cVar3;
            objS = obj;
            in.swiggy.koordinates.core.c cVar4 = cVar;
            cVar = (in.swiggy.koordinates.core.c) objS;
            cVar2 = cVar4;
            latLng2 = latLng3;
            if (cVar2 == null) {
                n.w(d0Var, null, null, new AnonymousClass1(bVar2, latLng2, cVar, this.f64580h, null), 3);
            }
            if (cVar.f85049d.length() == 0) {
                in.swiggy.android.analytics.interfaces.a aVarS3 = bVar2.S3();
                aVarS3.a(aVarS3.t("location-splash", "SPLASH_GEOCODE_FAILURE", "", 9999));
                bVar = bVar2.u;
                if (bVar == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                bVar.h("SPLASH_GEOCODE_FAILURE", new LinkedHashMap());
            }
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f64581i, cVar, null);
            this.f64577e = null;
            this.f64574a = null;
            this.b = null;
            this.f64575c = null;
            this.f64576d = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.splashcommon.usecase.c cVar5 = (in.swiggy.android.splashcommon.usecase.c) objW;
        boolean z = cVar5.f64570c;
        cVar = cVar5.f64569a;
        if (z) {
            in.swiggy.android.analytics.newrelic.b bVar3 = bVar2.u;
            if (bVar3 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            bVar3.a("reverse_geocode_cache", p0.g(new Pair("reverse_geocode_cache_result", cVar != null ? "hit" : "miss"), new Pair("reverse_geocode_cache_entry_count", new Integer(cVar5.b))));
        }
        if (cVar == null) {
            this.f64577e = d0Var;
            this.f64574a = latLng;
            this.b = null;
            this.f64575c = cVar;
            this.f64576d = 2;
            objS = j0VarE.s(this);
            if (objS != coroutineSingletons) {
                latLng3 = latLng;
                in.swiggy.koordinates.core.c cVar6 = cVar;
                cVar = (in.swiggy.koordinates.core.c) objS;
                cVar2 = cVar6;
                latLng2 = latLng3;
                if (cVar2 == null) {
                    n.w(d0Var, null, null, new AnonymousClass1(bVar2, latLng2, cVar, this.f64580h, null), 3);
                }
                if (cVar.f85049d.length() == 0) {
                    in.swiggy.android.analytics.interfaces.a aVarS4 = bVar2.S3();
                    aVarS4.a(aVarS4.t("location-splash", "SPLASH_GEOCODE_FAILURE", "", 9999));
                    bVar = bVar2.u;
                    if (bVar == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    bVar.h("SPLASH_GEOCODE_FAILURE", new LinkedHashMap());
                }
                kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                kotlinx.coroutines.android.d dVar2 = m.f88127a;
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(this.f64581i, cVar, null);
                this.f64577e = null;
                this.f64574a = null;
                this.b = null;
                this.f64575c = null;
                this.f64576d = 3;
            }
        } else {
            latLng2 = latLng;
            cVar2 = cVar;
            if (cVar2 == null) {
                n.w(d0Var, null, null, new AnonymousClass1(bVar2, latLng2, cVar, this.f64580h, null), 3);
            }
            if (cVar.f85049d.length() == 0) {
                in.swiggy.android.analytics.interfaces.a aVarS5 = bVar2.S3();
                aVarS5.a(aVarS5.t("location-splash", "SPLASH_GEOCODE_FAILURE", "", 9999));
                bVar = bVar2.u;
                if (bVar == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                bVar.h("SPLASH_GEOCODE_FAILURE", new LinkedHashMap());
            }
            kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
            kotlinx.coroutines.android.d dVar3 = m.f88127a;
            AnonymousClass2 anonymousClass4 = new AnonymousClass2(this.f64581i, cVar, null);
            this.f64577e = null;
            this.f64574a = null;
            this.b = null;
            this.f64575c = null;
            this.f64576d = 3;
        }
        return coroutineSingletons;
    }
}
