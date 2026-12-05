package in.swiggy.android.mvvm.viewmodels.address;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.DirectionsToReachBottomDialogViewModel$findIfContentChanged$1", f = "DirectionsToReachBottomDialogViewModel.kt", l = {296}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DirectionsToReachBottomDialogViewModel$findIfContentChanged$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58013a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58014c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsToReachBottomDialogViewModel$findIfContentChanged$1(g gVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f58014c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DirectionsToReachBottomDialogViewModel$findIfContentChanged$1(this.b, this.f58014c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DirectionsToReachBottomDialogViewModel$findIfContentChanged$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58013a;
        if (i2 == 0) {
            l.b(obj);
            this.f58013a = 1;
            if (n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        g gVar = this.b;
        String str = gVar.J;
        gVar.p = !Intrinsics.e(str != null ? StringsKt.u0(str).toString() : null, StringsKt.u0(this.f58014c).toString());
        return Unit.f87273a;
    }
}
