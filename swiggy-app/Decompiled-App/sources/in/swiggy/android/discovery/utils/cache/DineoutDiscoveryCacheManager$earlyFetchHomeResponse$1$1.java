package in.swiggy.android.discovery.utils.cache;

import in.swiggy.android.doutils.DineoutMnDPage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.DineoutDiscoveryCacheManager$earlyFetchHomeResponse$1$1", f = "DineoutDiscoveryCacheManager.kt", l = {125}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class DineoutDiscoveryCacheManager$earlyFetchHomeResponse$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43060a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.restaurant.model.d f43062d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutDiscoveryCacheManager$earlyFetchHomeResponse$1$1(b bVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.restaurant.model.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = bVar;
        this.f43061c = eVar;
        this.f43062d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutDiscoveryCacheManager$earlyFetchHomeResponse$1$1(this.b, this.f43061c, this.f43062d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutDiscoveryCacheManager$earlyFetchHomeResponse$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f43060a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        b bVar = this.b;
        in.swiggy.android.dosceneshome.repository.a aVar = bVar.f43119e;
        String pageName = DineoutMnDPage.DINEOUT_MND_PAGE_HOME.getPageName();
        in.swiggy.koordinates.core.e eVar = this.f43061c;
        kotlinx.coroutines.flow.n nVarA = aVar.a(pageName, null, eVar.f85061a, eVar.b, this.f43062d, ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) bVar.f43120f.get())).u(), null);
        this.f43060a = 1;
        Object objK = kotlinx.coroutines.flow.i.k(nVarA, this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}
