package in.swiggy.android.dodineoutwidgets.viewmodels;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodineoutwidgets.viewmodels.EntityDetailViewModel$handleFailureResponse$$inlined$uiScope$1", f = "EntityDetailViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class EntityDetailViewModel$handleFailureResponse$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46671a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f46672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.g f46673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityDetailViewModel$handleFailureResponse$$inlined$uiScope$1(kotlin.coroutines.d dVar, e eVar, LinkedHashMap linkedHashMap, in.swiggy.android.tejas.g gVar) {
        super(2, dVar);
        this.b = eVar;
        this.f46672c = linkedHashMap;
        this.f46673d = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        EntityDetailViewModel$handleFailureResponse$$inlined$uiScope$1 entityDetailViewModel$handleFailureResponse$$inlined$uiScope$1 = new EntityDetailViewModel$handleFailureResponse$$inlined$uiScope$1(dVar, this.b, this.f46672c, this.f46673d);
        entityDetailViewModel$handleFailureResponse$$inlined$uiScope$1.f46671a = obj;
        return entityDetailViewModel$handleFailureResponse$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EntityDetailViewModel$handleFailureResponse$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        LinkedHashMap linkedHashMap = this.f46672c;
        this.b.X3(this.f46673d, linkedHashMap);
        return Unit.f87273a;
    }
}
