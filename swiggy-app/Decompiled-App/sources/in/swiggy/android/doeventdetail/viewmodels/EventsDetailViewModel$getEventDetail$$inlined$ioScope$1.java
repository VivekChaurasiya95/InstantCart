package in.swiggy.android.doeventdetail.viewmodels;

import androidx.camera.camera2.internal.f2;
import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.doeventdetail.viewmodels.EventsDetailViewModel$getEventDetail$$inlined$ioScope$1", f = "EventsDetailViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class EventsDetailViewModel$getEventDetail$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47062a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f47063c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsDetailViewModel$getEventDetail$$inlined$ioScope$1(d dVar, b bVar) {
        super(2, dVar);
        this.f47063c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        EventsDetailViewModel$getEventDetail$$inlined$ioScope$1 eventsDetailViewModel$getEventDetail$$inlined$ioScope$1 = new EventsDetailViewModel$getEventDetail$$inlined$ioScope$1(dVar, this.f47063c);
        eventsDetailViewModel$getEventDetail$$inlined$ioScope$1.b = obj;
        return eventsDetailViewModel$getEventDetail$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EventsDetailViewModel$getEventDetail$$inlined$ioScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47062a;
        b bVar = this.f47063c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.doeventdetail.usecases.a aVar = bVar.A;
            String str = bVar.c1;
            String str2 = bVar.C0;
            aVar.getClass();
            str.getClass();
            str2.getClass();
            f2 f2Var = (f2) aVar.f47061g;
            f2Var.getClass();
            boolean zG = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f2Var.b)).g();
            in.swiggy.android.doeventdetail.api.a aVar2 = (in.swiggy.android.doeventdetail.api.a) f2Var.f1067a;
            n nVarD = r.d(r.INSTANCE, zG ? aVar2.a(str, str2) : aVar2.b(str, str2), (in.swiggy.android.tejas.api.c) f2Var.f1069d, (in.swiggy.android.donetwork.transformers.c) f2Var.f1068c, (in.swiggy.android.donetwork.transformers.a) f2Var.f1070e, (in.swiggy.android.dodigitalmenu.transformers.c) f2Var.f1071f, null, 66);
            this.b = null;
            this.f47062a = 1;
            obj = i.k(nVarD, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(bVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new EventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1(null, (in.swiggy.android.tejas.f) obj, bVar), 2);
        return Unit.f87273a;
    }
}
