package in.swiggy.android.track.v4.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67405a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f67406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f67407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.data.mapwidget.model.d f67408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1(kotlin.coroutines.d dVar, p pVar, String str, in.swiggy.android.track.v4.data.mapwidget.model.d dVar2) {
        super(2, dVar);
        this.f67406c = pVar;
        this.f67407d = str;
        this.f67408e = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1 trackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1 = new TrackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1(dVar, this.f67406c, this.f67407d, this.f67408e);
        trackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1.b = obj;
        return trackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67405a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f67405a = 1;
            if (kotlinx.coroutines.n.l(200L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        p pVar = this.f67406c;
        if (Intrinsics.e(pVar.f67600e.f66964a, this.f67407d)) {
            pVar.v4(this.f67408e.f66500a, true, false);
        }
        return Unit.f87273a;
    }
}
