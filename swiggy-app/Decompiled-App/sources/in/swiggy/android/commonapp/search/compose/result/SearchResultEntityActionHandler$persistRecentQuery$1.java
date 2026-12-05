package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.SearchResultEntityActionHandler$persistRecentQuery$1", f = "SearchResultEntityActionHandler.kt", l = {192}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultEntityActionHandler$persistRecentQuery$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31417a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f31418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f31419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f31420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RestaurantEntity f31421f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultEntityActionHandler$persistRecentQuery$1(p pVar, kotlinx.coroutines.d0 d0Var, n nVar, Function0 function0, RestaurantEntity restaurantEntity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f31418c = d0Var;
        this.f31419d = nVar;
        this.f31420e = function0;
        this.f31421f = restaurantEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultEntityActionHandler$persistRecentQuery$1(this.b, this.f31418c, this.f31419d, this.f31420e, this.f31421f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultEntityActionHandler$persistRecentQuery$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RestaurantEntity restaurantEntity = this.f31421f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31417a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                n nVar = this.f31419d;
                Function0 function0 = this.f31420e;
                p pVar = this.b;
                if (!p.a(pVar, this.f31418c, nVar, function0)) {
                    return Unit.f87273a;
                }
                in.swiggy.android.searchlandingkit.repository.a aVar = pVar.f31671f;
                String str = restaurantEntity.getData().mName;
                str.getClass();
                String str2 = restaurantEntity.getData().mId;
                str2.getClass();
                String businessLineId = MarketPlaces.FOOD.getMarketplace().getBusinessLineId();
                this.f31417a = 1;
                if (aVar.c(str, str2, businessLineId, null, "", this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("SearchResultEntityActionHandler", e3);
        }
        return Unit.f87273a;
    }
}
