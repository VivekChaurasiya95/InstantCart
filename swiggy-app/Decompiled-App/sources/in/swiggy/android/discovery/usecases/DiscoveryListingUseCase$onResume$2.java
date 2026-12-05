package in.swiggy.android.discovery.usecases;

import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import in.swiggy.android.tejas.im.cache.CacheEvaluatePageWPConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$onResume$2", f = "DiscoveryListingUseCase.kt", l = {1077, 1081}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$onResume$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CacheEvaluatePageWPConfig f42688a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f42689c;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$onResume$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$onResume$2$1", f = "DiscoveryListingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o0 f42690a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(o0 o0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f42690a = o0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f42690a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            o0.u5(this.f42690a);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$onResume$2(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42689c = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryListingUseCase$onResume$2(this.f42689c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$onResume$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b6, code lost:
    
        if (kotlinx.coroutines.n.D(r14, r0, r13) == r3) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CacheEvaluatePageWPConfig cacheEvaluatePageWPConfig;
        CacheEvaluateResponseInfo cacheEvaluateResponseInfoA4;
        CacheEvaluateResponseInfo cacheEvaluateResponseInfoA5;
        CacheEvaluateResponseInfo cacheEvaluateResponseInfoA6;
        o0 o0Var = this.f42689c;
        IFeatureFlags iFeatureFlags = o0Var.f42911g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                cacheEvaluatePageWPConfig = this.f42688a;
                kotlin.l.b(obj);
                AtomicBoolean atomicBoolean = o0.T4;
                cacheEvaluateResponseInfoA4 = o0Var.a4();
                if (cacheEvaluateResponseInfoA4 != null) {
                    cacheEvaluateResponseInfoA4.e(cacheEvaluatePageWPConfig.getIs_enabled());
                }
                cacheEvaluateResponseInfoA5 = o0Var.a4();
                if (cacheEvaluateResponseInfoA5 != null) {
                    cacheEvaluateResponseInfoA5.f(cacheEvaluatePageWPConfig.getIs_enabled());
                }
                cacheEvaluateResponseInfoA6 = o0Var.a4();
                if (cacheEvaluateResponseInfoA6 != null) {
                    cacheEvaluateResponseInfoA6.d(null);
                }
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(o0Var, null);
                this.f42688a = null;
                this.b = 2;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        String value = iFeatureFlags.getValue("android_im_category_tab_caching");
        if (value == null) {
            value = "{\"ttl_in_seconds\":604800,\"is_enabled\":false}";
        }
        dagger.a aVar = o0Var.P;
        if (aVar == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        String strD = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).d("android_im_category_tab_caching", value);
        try {
            CacheEvaluatePageWPConfig cacheEvaluatePageWPConfig2 = (CacheEvaluatePageWPConfig) in.swiggy.android.tejas.commons.utils.a.a().a(strD, CacheEvaluatePageWPConfig.class);
            CacheEvaluatePageWPConfig cacheEvaluatePageWPConfig3 = (CacheEvaluatePageWPConfig) in.swiggy.android.tejas.commons.utils.a.a().a(value, CacheEvaluatePageWPConfig.class);
            if (cacheEvaluatePageWPConfig2.getIs_enabled() != cacheEvaluatePageWPConfig3.getIs_enabled() || cacheEvaluatePageWPConfig2.getTtl_in_seconds() != cacheEvaluatePageWPConfig3.getTtl_in_seconds()) {
                cacheEvaluatePageWPConfig = (CacheEvaluatePageWPConfig) in.swiggy.android.tejas.commons.utils.a.a().a(strD, CacheEvaluatePageWPConfig.class);
                this.f42688a = cacheEvaluatePageWPConfig;
                this.b = 1;
                if (iFeatureFlags.setValue("android_im_category_tab_caching", strD, this) != coroutineSingletons) {
                    AtomicBoolean atomicBoolean2 = o0.T4;
                    cacheEvaluateResponseInfoA4 = o0Var.a4();
                    if (cacheEvaluateResponseInfoA4 != null) {
                        cacheEvaluateResponseInfoA4.e(cacheEvaluatePageWPConfig.getIs_enabled());
                    }
                    cacheEvaluateResponseInfoA5 = o0Var.a4();
                    if (cacheEvaluateResponseInfoA5 != null) {
                        cacheEvaluateResponseInfoA5.f(cacheEvaluatePageWPConfig.getIs_enabled());
                    }
                    cacheEvaluateResponseInfoA6 = o0Var.a4();
                    if (cacheEvaluateResponseInfoA6 != null) {
                        cacheEvaluateResponseInfoA6.d(null);
                    }
                    kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
                    kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass1 anonymousClass2 = new AnonymousClass1(o0Var, null);
                    this.f42688a = null;
                    this.b = 2;
                }
                return coroutineSingletons;
            }
        } catch (Exception unused) {
        }
        return Unit.f87273a;
    }
}
