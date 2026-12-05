package in.swiggy.android.widget.clustercard.itemwidget.usecase;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.usecase.FetchItemsCollectionTabUseCase$invoke$2", f = "FetchItemsCollectionTabUseCase.kt", l = {78}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/widget/clustercard/itemwidget/usecase/e;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/widget/clustercard/itemwidget/usecase/e;"}, k = 3, mv = {2, 2, 0})
final class FetchItemsCollectionTabUseCase$invoke$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69412a;
    public final /* synthetic */ CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f69413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchItemsCollectionTabUseCase$invoke$2(CTA cta, a aVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cta;
        this.f69413c = aVar;
        this.f69414d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FetchItemsCollectionTabUseCase$invoke$2(this.b, this.f69413c, this.f69414d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FetchItemsCollectionTabUseCase$invoke$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        a aVar = this.f69413c;
        in.swiggy.android.analytics.newrelic.b bVar = aVar.f69417d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69412a;
        String str = this.f69414d;
        try {
            if (i2 == 0) {
                l.b(obj);
                String link = this.b.getLink();
                if (link == null || StringsKt.T(link)) {
                    return new c(null, new IllegalArgumentException("ItemsCollection tab CTA link is empty"), null, 5);
                }
                f fVarA = a.a(aVar, link);
                this.f69412a = 1;
                obj = a.b(aVar, fVarA, str, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
            if (fVar instanceof h) {
                return a.c(aVar, (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c());
            }
            if (!(fVar instanceof g)) {
                throw new NoWhenBranchMatchedException();
            }
            Integer numC = ((g) fVar).c();
            bVar.h("rupee_x_multiprice_tab_api_failure", p0.g(new Pair("http_status_code", new Integer(numC != null ? numC.intValue() : -1)), new Pair("error", ((g) fVar).a().toString()), new Pair("screen_name", str)));
            return new c(((g) fVar).a(), null, ((g) fVar).c(), 2);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            bVar.h("rupee_x_multiprice_tab_api_failure", p0.g(new Pair("error", e3.toString()), new Pair("screen_name", str)));
            return new c(null, e3, null, 5);
        }
    }
}
