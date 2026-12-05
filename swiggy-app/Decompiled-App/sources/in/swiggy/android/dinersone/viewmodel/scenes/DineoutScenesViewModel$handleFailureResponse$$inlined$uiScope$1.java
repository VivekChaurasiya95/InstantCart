package in.swiggy.android.dinersone.viewmodel.scenes;

import in.swiggy.android.tejas.commons.error.s;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1", f = "DineoutScenesViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41582a;
    public final /* synthetic */ in.swiggy.android.tejas.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f41583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f41584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1(kotlin.coroutines.d dVar, in.swiggy.android.tejas.g gVar, LinkedHashMap linkedHashMap, i iVar) {
        super(2, dVar);
        this.b = gVar;
        this.f41583c = linkedHashMap;
        this.f41584d = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1 dineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1 = new DineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1(dVar, this.b, this.f41583c, this.f41584d);
        dineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1.f41582a = obj;
        return dineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$handleFailureResponse$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.tejas.g gVar = this.b;
        String strB = gVar.b();
        Integer numC = gVar.c();
        String strValueOf = String.valueOf(strB);
        LinkedHashMap linkedHashMap = this.f41583c;
        linkedHashMap.put("errorMessage", strValueOf);
        linkedHashMap.put("httpStatusCode", String.valueOf(numC));
        s sVarA = gVar.a();
        i iVar = this.f41584d;
        iVar.s4(sVarA, linkedHashMap);
        iVar.R2 = 0;
        iVar.S2 = null;
        iVar.T2.f(false);
        iVar.c4().f19746a = -1;
        return Unit.f87273a;
    }
}
