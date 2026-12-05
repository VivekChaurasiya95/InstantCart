package in.swiggy.android.dinersone.viewmodel.scenes;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.discovery.models.ApiSource;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1", f = "DineoutScenesViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41597a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f41598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f41599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ApiSource f41600e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, i iVar, in.swiggy.android.tejas.f fVar, Ref$BooleanRef ref$BooleanRef, ApiSource apiSource) {
        super(2, dVar);
        this.b = iVar;
        this.f41598c = fVar;
        this.f41599d = ref$BooleanRef;
        this.f41600e = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 dineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 = new DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f41598c, this.f41599d, this.f41600e);
        dineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1.f41597a = obj;
        return dineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$makeApiCall$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        i iVar = this.b;
        ObservableBoolean observableBoolean = iVar.Z2;
        String str2 = iVar.f41619d;
        iVar.q2 = false;
        iVar.w2.f(false);
        if (iVar.r2) {
            dagger.a aVar = iVar.K;
            if (aVar == null) {
                Intrinsics.l("interactivityTimeLogger");
                throw null;
            }
            ((in.swiggy.android.feature.launch.b) aVar.get()).a(str2);
        }
        observableBoolean.f(false);
        observableBoolean.b();
        iVar.x2.remove(iVar.f2);
        in.swiggy.android.tejas.f fVar = this.f41598c;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            LinkedHashMap linkedHashMapI = p0.i(new Pair("screen_name", str2));
            in.swiggy.address.requestAddress.ui.h hVar2 = new in.swiggy.address.requestAddress.ui.h(3, iVar, fVar, this.f41600e);
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            if (lVar.i().isEmpty()) {
                linkedHashMapI.put("httpStatusCode", String.valueOf(hVar.b()));
                linkedHashMapI.put("dataCount", String.valueOf(lVar.i().size()));
                iVar.s4(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), linkedHashMapI);
            } else {
                iVar.s2.f(false);
                hVar2.invoke();
            }
            str = "success";
        } else {
            if (fVar instanceof in.swiggy.android.tejas.g) {
                n.w(ViewModelKt.getViewModelScope(iVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1(null, (in.swiggy.android.tejas.g) fVar, p0.i(new Pair("screen_name", str2)), iVar), 2);
            }
            str = LoggingConstants.FAILURE;
        }
        boolean z = this.f41599d.f87424a;
        str2.getClass();
        if (!iVar.A2) {
            HashMap mapE = p0.e(new Pair("status", str));
            mapE.put("cache_call_triggered_type", z ? "aggregated" : "NONE");
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(str2, (Map) mapE, false));
            in.swiggy.android.perfmetrics.h.c("event-time-to-interactive", p0.e(new Pair("screen_name", "new_scenes")));
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(str2, iVar.p4().f64512d));
            iVar.A2 = true;
        }
        return Unit.f87273a;
    }
}
