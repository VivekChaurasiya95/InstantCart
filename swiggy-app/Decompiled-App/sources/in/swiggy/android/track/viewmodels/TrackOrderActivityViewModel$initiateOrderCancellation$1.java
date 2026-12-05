package in.swiggy.android.track.viewmodels;

import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.viewmodels.TrackOrderActivityViewModel$initiateOrderCancellation$1", f = "TrackOrderActivityViewModel.kt", l = {152}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderActivityViewModel$initiateOrderCancellation$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67824a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f67825c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderActivityViewModel$initiateOrderCancellation$1(b bVar, String str, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f67825c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new TrackOrderActivityViewModel$initiateOrderCancellation$1(this.b, this.f67825c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderActivityViewModel$initiateOrderCancellation$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67824a;
        b bVar = this.b;
        try {
            try {
                if (i2 == 0) {
                    l.b(obj);
                    n.w(ViewModelKt.getViewModelScope(bVar), f.c().plus(f.b().w2()), null, new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$1(null, bVar), 2);
                    dagger.a aVar = bVar.f67849j;
                    if (aVar == null) {
                        Intrinsics.l("cancelOnlyManager");
                        throw null;
                    }
                    in.swiggy.android.tejas.feature.cancellation.a aVar2 = (in.swiggy.android.tejas.feature.cancellation.a) aVar.get();
                    String str = this.f67825c;
                    this.f67824a = 1;
                    obj = aVar2.a(str, this);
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
                n.w(ViewModelKt.getViewModelScope(bVar), f.c().plus(f.b().w2()), null, new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2(null, (in.swiggy.android.tejas.f) obj, bVar), 2);
                n.w(ViewModelKt.getViewModelScope(bVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$3(null, bVar), 2);
            } catch (Exception e2) {
                n.w(ViewModelKt.getViewModelScope(bVar), f.c().plus(f.b().w2()), null, new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4(null, e2, bVar), 2);
                n.w(ViewModelKt.getViewModelScope(bVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$5(null, bVar), 2);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            n.w(ViewModelKt.getViewModelScope(bVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6(null, bVar), 2);
            throw th;
        }
    }
}
