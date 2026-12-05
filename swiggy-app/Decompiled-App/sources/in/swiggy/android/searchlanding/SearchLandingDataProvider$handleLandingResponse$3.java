package in.swiggy.android.searchlanding;

import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$handleLandingResponse$3", f = "SearchLandingDataProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$handleLandingResponse$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchEntryPoint f63649a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f63650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f63651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f63652e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$handleLandingResponse$3(SearchEntryPoint searchEntryPoint, u uVar, boolean z, boolean z2, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63649a = searchEntryPoint;
        this.b = uVar;
        this.f63650c = z;
        this.f63651d = z2;
        this.f63652e = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$handleLandingResponse$3(this.f63649a, this.b, this.f63650c, this.f63651d, this.f63652e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$handleLandingResponse$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        SearchEntryPoint searchEntryPoint = SearchEntryPoint.INSTAMART;
        u uVar = this.b;
        SearchEntryPoint searchEntryPoint2 = this.f63649a;
        if (searchEntryPoint2 == searchEntryPoint) {
            Function1 function2 = uVar.f63763i;
            if (function2 != null) {
                function2.invoke(new Integer(0));
            }
        } else if (searchEntryPoint2 == SearchEntryPoint.GIFTING && (function1 = uVar.f63765k) != null) {
            function1.invoke(new Integer(8));
        }
        if (searchEntryPoint2 == searchEntryPoint && this.f63650c) {
            uVar.f63766l.invoke(Boolean.valueOf(this.f63651d));
        }
        ((SearchLandingViewModel$init$1) uVar.b).invoke(this.f63652e, Boolean.FALSE);
        uVar.f63758d.invoke(uVar.A);
        in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b bVar = uVar.B;
        if (bVar == null) {
            return null;
        }
        ((SearchLandingViewModel$init$3) uVar.f63759e).invoke(bVar);
        return Unit.f87273a;
    }
}
