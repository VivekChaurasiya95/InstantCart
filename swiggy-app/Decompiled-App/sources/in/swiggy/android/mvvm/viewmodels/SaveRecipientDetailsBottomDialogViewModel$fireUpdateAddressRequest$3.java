package in.swiggy.android.mvvm.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$3", f = "SaveRecipientDetailsBottomDialogViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/a;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f57987a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$3(f0 f0Var, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f57987a = f0Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$3(this.f57987a, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        f0 f0Var = this.f57987a;
        f0Var.C.setValue(new Integer(8));
        f0Var.A = false;
        return Unit.f87273a;
    }
}
