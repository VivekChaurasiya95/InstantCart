package in.swiggy.android.searchlanding.recents;

import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.recents.SearchRecentViewModel$insertOrUpdateQuery$1", f = "SearchRecentViewModel.kt", l = {137}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchRecentViewModel$insertOrUpdateQuery$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63718a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRecentViewModel$insertOrUpdateQuery$1(e eVar, String str, String str2, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f63719c = str;
        this.f63720d = str2;
        this.f63721e = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchRecentViewModel$insertOrUpdateQuery$1(this.b, this.f63719c, this.f63720d, this.f63721e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchRecentViewModel$insertOrUpdateQuery$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String businessLineId;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63718a;
        if (i2 == 0) {
            l.b(obj);
            e eVar = this.b;
            int i3 = d.f63740a[eVar.b.ordinal()];
            if (i3 == 1) {
                businessLineId = MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId();
            } else if (i3 != 2) {
                businessLineId = i3 != 3 ? MarketPlaces.FOOD.getMarketplace().getBusinessLineId() : MarketPlaces.INSTAMART.getMarketplace().getBusinessLineId();
            } else {
                businessLineId = MarketPlaces.EVENTS.getMarketplace().getBusinessLineId();
            }
            String str = businessLineId;
            in.swiggy.android.searchlandingkit.repository.a aVar = eVar.f63746g;
            if (aVar == null) {
                Intrinsics.l("repository");
                throw null;
            }
            this.f63718a = 1;
            if (aVar.c(this.f63719c, this.f63720d, str, this.f63721e, "", this) == coroutineSingletons) {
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
