package in.swiggy.android.discovery.utils.cache;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.HomeDiscoveryCacheManager$cacheHomeV2Response$1$3", f = "HomeDiscoveryCacheManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeDiscoveryCacheManager$cacheHomeV2Response$1$3 extends SuspendLambda implements Function2<Response<com.swiggy.gandalf.widgets.v2.Response>, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43096a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a f43098d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryCacheManager$cacheHomeV2Response$1$3(i iVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.home.model.configs.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f43097c = eVar;
        this.f43098d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryCacheManager$cacheHomeV2Response$1$3 homeDiscoveryCacheManager$cacheHomeV2Response$1$3 = new HomeDiscoveryCacheManager$cacheHomeV2Response$1$3(this.b, this.f43097c, this.f43098d, dVar);
        homeDiscoveryCacheManager$cacheHomeV2Response$1$3.f43096a = obj;
        return homeDiscoveryCacheManager$cacheHomeV2Response$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryCacheManager$cacheHomeV2Response$1$3) create((Response) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Response response = (Response) this.f43096a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean zIsSuccessful = response.isSuccessful();
        i iVar = this.b;
        if (zIsSuccessful) {
            in.swiggy.android.mndutils.g gVar = iVar.f43156f;
            gVar.getClass();
            in.swiggy.koordinates.core.e eVar = this.f43097c;
            eVar.getClass();
            in.swiggy.android.tejas.feature.home.model.configs.a aVar = this.f43098d;
            aVar.getClass();
            gVar.b = response;
            gVar.f57128c = eVar;
            gVar.f57129d = aVar;
        } else {
            iVar.f43158h.c(false);
        }
        return Unit.f87273a;
    }
}
