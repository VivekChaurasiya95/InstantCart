package in.swiggy.android.dogallery.viewmodel;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.g;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dogallery.viewmodel.DineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1", f = "DineoutMenuViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47136a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f47137c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1(kotlin.coroutines.d dVar, g gVar, d dVar2) {
        super(2, dVar);
        this.b = gVar;
        this.f47137c = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1 dineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1 = new DineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1(dVar, this.b, this.f47137c);
        dineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1.f47136a = obj;
        return dineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Integer numC = this.b.c();
        Pair pair = new Pair("screen_name", "DO-Menu");
        d dVar = this.f47137c;
        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, dVar.t));
        linkedHashMapI.put("httpStatusCode", String.valueOf(numC));
        dagger.a aVar = dVar.q;
        if (aVar != null) {
            ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("dineout_menu_page_load_error", linkedHashMapI);
            return Unit.f87273a;
        }
        Intrinsics.l("newrelicUtils");
        throw null;
    }
}
