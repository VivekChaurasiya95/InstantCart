package in.swiggy.android.application;

import android.content.Context;
import androidx.work.impl.model.z;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.utils.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.application.BackgroundThreadInitialisation$initPerfProfilingAndLiteListingConfig$1", f = "BackgroundThreadInitialisation.kt", l = {685, 732}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BackgroundThreadInitialisation$initPerfProfilingAndLiteListingConfig$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30167a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppType f30168c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundThreadInitialisation$initPerfProfilingAndLiteListingConfig$1(b bVar, AppType appType, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f30168c = appType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BackgroundThreadInitialisation$initPerfProfilingAndLiteListingConfig$1(this.b, this.f30168c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundThreadInitialisation$initPerfProfilingAndLiteListingConfig$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0150, code lost:
    
        if (((in.swiggy.android.services.perfprofiling.b) r2).a(kotlin.collections.p0.c(), r19) == r1) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30167a;
        if (i2 == 0) {
            l.b(obj);
            this.f30167a = 1;
            if (n.l(3000L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        b bVar = this.b;
        String value = ((IFeatureFlags) bVar.f().get()).getValue("android_enable_perf_profiling");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean zO = j.O(value, false);
        AppType appType = this.f30168c;
        if (!zO) {
            Object obj2 = bVar.f().get();
            obj2.getClass();
            IFeatureFlags iFeatureFlags = (IFeatureFlags) obj2;
            dagger.a aVar = bVar.f30176f;
            if (aVar == null) {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
            Object obj3 = aVar.get();
            obj3.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj3;
            dagger.a aVar3 = bVar.B;
            if (aVar3 == null) {
                Intrinsics.l("connectionQualityService");
                throw null;
            }
            k.k(iFeatureFlags, aVar2, "app_launch", "app_launch", ((in.swiggy.android.mndutils.b) aVar3.get()).a(), ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) bVar.e().get())).D(), ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) bVar.e().get())).J(), Boolean.FALSE);
            b.a(bVar, appType, false);
            return Unit.f87273a;
        }
        try {
            Context applicationContext = bVar.f30172a.getApplicationContext();
            applicationContext.getClass();
            ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) bVar.e().get())).u();
            String strS = z.s();
            strS.getClass();
            k.h(applicationContext, bVar.i(), strS);
            Object obj4 = bVar.f().get();
            obj4.getClass();
            IFeatureFlags iFeatureFlags2 = (IFeatureFlags) obj4;
            dagger.a aVar4 = bVar.f30176f;
            if (aVar4 == null) {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
            Object obj5 = aVar4.get();
            obj5.getClass();
            in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) obj5;
            dagger.a aVar6 = bVar.B;
            if (aVar6 == null) {
                Intrinsics.l("connectionQualityService");
                throw null;
            }
            k.k(iFeatureFlags2, aVar5, "app_launch", "app_launch", ((in.swiggy.android.mndutils.b) aVar6.get()).a(), ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) bVar.e().get())).D(), ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) bVar.e().get())).J(), Boolean.TRUE);
            in.swiggy.android.perfkit.perfprofiling.a aVar7 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
            b.a(bVar, appType, in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            dagger.a aVar8 = bVar.C;
            if (aVar8 == null) {
                Intrinsics.l("perfProfilingPerformanceLogApi");
                throw null;
            }
            Object obj6 = aVar8.get();
            obj6.getClass();
            this.f30167a = 2;
        } catch (Exception unused) {
            b.a(bVar, appType, false);
            return Unit.f87273a;
        }
    }
}
