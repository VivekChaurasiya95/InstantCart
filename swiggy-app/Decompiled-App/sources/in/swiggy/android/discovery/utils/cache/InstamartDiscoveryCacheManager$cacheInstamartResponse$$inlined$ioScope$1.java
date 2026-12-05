package in.swiggy.android.discovery.utils.cache;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart.models.InstamartMnDPage;
import in.swiggy.android.instamart.utils.InstamartPrecacheTriggerStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1", f = "InstamartDiscoveryCacheManager.kt", l = {178}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43099a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f43101d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1(kotlin.coroutines.d dVar, in.swiggy.koordinates.core.e eVar, j jVar) {
        super(2, dVar);
        this.f43100c = eVar;
        this.f43101d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1 instamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1 = new InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1(dVar, this.f43100c, this.f43101d);
        instamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1.b = obj;
        return instamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f43099a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                String pageName = InstamartMnDPage.IM_MND_PAGE_HOME.getPageName();
                in.swiggy.koordinates.core.e eVar = this.f43100c;
                in.swiggy.android.instamart.models.f fVar = new in.swiggy.android.instamart.models.f(pageName, eVar.f85061a, eVar.b, null, null, null, "store-menu-instamart", p0.c(), ((in.swiggy.android.mndutils.e) this.f43101d.f43161d.get()).b(), null, 6520);
                j0 j0VarE = kotlinx.coroutines.n.e(d0Var, null, null, new InstamartDiscoveryCacheManager$cacheInstamartResponse$1$apiResponseJob$1(this.f43101d, fVar, null), 3);
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.u("preload");
                j.f43160j = InstamartPrecacheTriggerStatus.TRIGGERED;
                in.swiggy.android.instamart.utils.f fVar2 = (in.swiggy.android.instamart.utils.f) this.f43101d.f43162e.get();
                Object obj2 = this.f43101d.f43164g.get();
                obj2.getClass();
                in.swiggy.koordinates.core.e eVar2 = this.f43100c;
                in.swiggy.android.instamart.store.m ttlSeconds = ((in.swiggy.android.instamart.store.i) ((in.swiggy.android.instamart.store.f) this.f43101d.f43163f.get()).f54137c.getF87262a()).getTtlSeconds();
                this.b = null;
                this.f43099a = 1;
                if (fVar2.c((in.swiggy.android.instamart.repository.e) obj2, j0VarE, eVar2, fVar, ttlSeconds, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            ((in.swiggy.android.mndutils.e) this.f43101d.f43161d.get()).a();
        } catch (Exception e2) {
            j.f43160j = InstamartPrecacheTriggerStatus.FAILED_EXCEPTION;
            w.l("InstamartDiscoveryCacheManager", e2);
        }
        return Unit.f87273a;
    }
}
