package in.swiggy.android.searchlanding.recents;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.recents.SearchRecentViewModel$insertOrUpdateQuery$2", f = "SearchRecentViewModel.kt", l = {152}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchRecentViewModel$insertOrUpdateQuery$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63722a;
    public final /* synthetic */ BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f63723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63727g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRecentViewModel$insertOrUpdateQuery$2(BusinessLine businessLine, e eVar, String str, String str2, String str3, String str4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = businessLine;
        this.f63723c = eVar;
        this.f63724d = str;
        this.f63725e = str2;
        this.f63726f = str3;
        this.f63727g = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchRecentViewModel$insertOrUpdateQuery$2(this.b, this.f63723c, this.f63724d, this.f63725e, this.f63726f, this.f63727g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchRecentViewModel$insertOrUpdateQuery$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MarketPlaces marketPlaces;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63722a;
        if (i2 == 0) {
            l.b(obj);
            BusinessLine businessLine = this.b;
            businessLine.getClass();
            int i3 = in.swiggy.android.searchlanding.utils.a.f63768a[businessLine.ordinal()];
            if (i3 == 1) {
                marketPlaces = MarketPlaces.FOOD;
            } else if (i3 == 2) {
                marketPlaces = MarketPlaces.INSTAMART;
            } else if (i3 == 3) {
                marketPlaces = MarketPlaces.DINEOUT;
            } else if (i3 != 4) {
                marketPlaces = i3 != 5 ? MarketPlaces.FOOD : MarketPlaces.GIFTING;
            } else {
                marketPlaces = MarketPlaces.EVENTS;
            }
            String businessLineId = marketPlaces.getMarketplace().getBusinessLineId();
            in.swiggy.android.searchlandingkit.repository.a aVar = this.f63723c.f63746g;
            if (aVar == null) {
                Intrinsics.l("repository");
                throw null;
            }
            this.f63722a = 1;
            if (aVar.c(this.f63724d, this.f63725e, businessLineId, this.f63726f, this.f63727g, this) == coroutineSingletons) {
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
