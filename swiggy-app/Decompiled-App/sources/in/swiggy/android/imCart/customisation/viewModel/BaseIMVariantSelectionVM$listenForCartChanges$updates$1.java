package in.swiggy.android.imCart.customisation.viewModel;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.customisation.viewModel.BaseIMVariantSelectionVM$listenForCartChanges$updates$1", f = "BaseIMVariantSelectionVM.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "updates", "", "maxSaver", "Lkotlin/Pair;", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;Z)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
final class BaseIMVariantSelectionVM$listenForCartChanges$updates$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ in.swiggy.android.imCart.operations.i f52175a;
    public /* synthetic */ boolean b;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BaseIMVariantSelectionVM$listenForCartChanges$updates$1 baseIMVariantSelectionVM$listenForCartChanges$updates$1 = new BaseIMVariantSelectionVM$listenForCartChanges$updates$1(3, (kotlin.coroutines.d) obj3);
        baseIMVariantSelectionVM$listenForCartChanges$updates$1.f52175a = (in.swiggy.android.imCart.operations.i) obj;
        baseIMVariantSelectionVM$listenForCartChanges$updates$1.b = zBooleanValue;
        return baseIMVariantSelectionVM$listenForCartChanges$updates$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.imCart.operations.i iVar = this.f52175a;
        boolean z = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return new Pair(iVar, Boolean.valueOf(z));
    }
}
