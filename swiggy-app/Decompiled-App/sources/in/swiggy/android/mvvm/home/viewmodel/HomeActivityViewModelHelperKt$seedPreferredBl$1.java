package in.swiggy.android.mvvm.home.viewmodel;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModelHelperKt$seedPreferredBl$1", f = "HomeActivityViewModelHelper.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModelHelperKt$seedPreferredBl$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57810a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.discovery.pageskeleton.model.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f57811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f57812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModelHelperKt$seedPreferredBl$1(w wVar, in.swiggy.android.tejas.feature.discovery.pageskeleton.model.j jVar, String str, in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57810a = wVar;
        this.b = jVar;
        this.f57811c = str;
        this.f57812d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModelHelperKt$seedPreferredBl$1(this.f57810a, this.b, this.f57811c, this.f57812d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModelHelperKt$seedPreferredBl$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVarA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        dagger.a aVar = this.f57810a.g2;
        if (aVar == null) {
            Intrinsics.l("discoveryPreloadAggregateSeeder");
            throw null;
        }
        in.swiggy.android.aggregate.seeders.a aVar2 = (in.swiggy.android.aggregate.seeders.a) aVar.get();
        in.swiggy.android.tejas.f data = this.b.getData();
        Map map = aVar2.b;
        data.getClass();
        in.swiggy.koordinates.core.e eVar = this.f57812d;
        eVar.getClass();
        if (data instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.feature.discovery.utils.a aVar3 = in.swiggy.android.tejas.feature.discovery.utils.a.INSTANCE;
            Response responseSuccess = Response.success(((in.swiggy.android.tejas.h) data).c());
            responseSuccess.getClass();
            in.swiggy.android.tejas.feature.listing.error.a aVar4 = aVar2.f29948a;
            Object obj2 = map.get("ListingTransformer");
            obj2.getClass();
            Object obj3 = map.get(in.swiggy.android.tejas.feature.listing.error.b.TAG);
            obj3.getClass();
            Object obj4 = map.get(in.swiggy.android.tejas.e.TAG);
            obj4.getClass();
            aVar3.getClass();
            fVarA = in.swiggy.android.tejas.feature.discovery.utils.a.b(responseSuccess, aVar4, (in.swiggy.android.tejas.commons.transformers.c) obj2, (in.swiggy.android.tejas.commons.transformers.c) obj3, (in.swiggy.android.tejas.commons.transformers.c) obj4);
        } else {
            if (!(data instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            fVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, ((in.swiggy.android.tejas.g) data).a(), null, 500, 22);
        }
        in.swiggy.android.apputils.discovery.a.b = fVarA;
        in.swiggy.android.apputils.discovery.a.f30318a = true;
        in.swiggy.android.apputils.discovery.a.f30319c = this.f57811c;
        in.swiggy.android.apputils.discovery.a.f30320d = eVar;
        return Unit.f87273a;
    }
}
