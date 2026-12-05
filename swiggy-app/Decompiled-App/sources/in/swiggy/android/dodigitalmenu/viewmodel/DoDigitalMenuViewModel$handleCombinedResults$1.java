package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$handleCombinedResults$1", f = "DoDigitalMenuViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$handleCombinedResults$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f46333a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46334c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$handleCombinedResults$1(e0 e0Var, Object obj, Object obj2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46333a = e0Var;
        this.b = obj;
        this.f46334c = obj2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$handleCombinedResults$1(this.f46333a, this.b, this.f46334c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$handleCombinedResults$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        e0 e0Var = this.f46333a;
        e0Var.n.b((b0) e0Var.h2.getF87262a(), e0Var.n2, e0Var.o2, ViewModelKt.getViewModelScope(e0Var));
        kotlin.k kVar = Result.b;
        Object obj2 = this.b;
        boolean z = obj2 instanceof Result.Failure;
        boolean z2 = !z;
        Object obj3 = this.f46334c;
        boolean z3 = obj3 instanceof Result.Failure;
        boolean z4 = !z3;
        if (z || z3) {
            kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(e0Var);
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.internal.m.f88127a, null, new DoDigitalMenuViewModel$handleError$1(e0Var, null), 2);
            in.swiggy.android.analytics.newrelic.b bVarQ4 = e0Var.q4();
            Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, e0Var.n2);
            Pair pair2 = new Pair("table_id", e0Var.o2);
            Pair pair3 = new Pair("is_curtain_raiser_success", Boolean.valueOf(z2));
            Pair pair4 = new Pair("is_menu_success", Boolean.valueOf(z4));
            Throwable thA = Result.a(obj3);
            if (thA == null || (message = thA.getMessage()) == null) {
                Throwable thA2 = Result.a(obj2);
                String message2 = thA2 != null ? thA2.getMessage() : null;
                message = message2 == null ? "" : message2;
            }
            bVarQ4.a("dm_menu_load_failure", kotlin.collections.p0.i(pair, pair2, pair3, pair4, new Pair("error_message", message)));
        } else {
            if (z) {
                obj2 = null;
            }
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) obj2;
            if (lVar != null) {
                ObservableBoolean observableBoolean = e0Var.M;
                List listI = lVar.i();
                ObservableArrayList observableArrayList = e0Var.K;
                observableArrayList.clear();
                int i2 = 0;
                for (Object obj4 : listI) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) obj4;
                    dagger.a aVar = e0Var.e3;
                    if (aVar == null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    Object obj5 = aVar.get();
                    obj5.getClass();
                    int i4 = i2;
                    in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.l) obj5, i4, listingCardEntity, observableArrayList, null, e0Var.f46402l, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    if (aVarB == null) {
                        Object obj6 = e0Var.f46400j.get();
                        obj6.getClass();
                        aVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj6, i4, listingCardEntity, null, null, null, null, 60);
                    }
                    if (aVarB != null) {
                        if (aVarB instanceof m0) {
                            m0 m0Var = (m0) aVarB;
                            e0Var.a2 = m0Var;
                            String str = e0Var.n2;
                            String str2 = e0Var.o2;
                            m0Var.f46459j = str;
                            m0Var.f46460k = str2;
                            m0Var.f46456g = new v(e0Var, 0);
                            m0Var.f46457h = new s(e0Var, 2);
                            m0Var.f46458i = new t(e0Var, 1);
                        }
                        aVarB.init();
                        observableArrayList.add(aVarB);
                    }
                    i2 = i3;
                }
                e0Var.g5();
                if (!observableArrayList.isEmpty()) {
                    observableBoolean.f(true);
                    observableBoolean.b();
                }
                if (e0Var.f2) {
                    e0Var.j2.m();
                    e0Var.L4();
                }
            }
            if (z3) {
                obj3 = null;
            }
            in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) obj3;
            if (lVar2 != null) {
                e0Var.M4(lVar2);
            }
            l lVar3 = e0Var.h3;
            if (lVar3 != null) {
                lVar3.f46440h.f(false);
            }
            if (!e0Var.X1) {
                HashMap mapE = kotlin.collections.p0.e(new Pair("status", "success"));
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(e0Var.f46399i, (Map) mapE, false));
                e0Var.X1 = true;
            }
            e0Var.q4().a("dm_menu_load_success", kotlin.collections.p0.i(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, e0Var.n2), new Pair("table_id", e0Var.o2)));
        }
        return Unit.f87273a;
    }
}
