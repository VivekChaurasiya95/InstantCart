package in.swiggy.address.formV2.statemanagers;

import in.swiggy.address.formV2.statemanagers.common.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.ReceiverDetailsStateManager$_isValidState$1", f = "ReceiverDetailsStateManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/address/formV2/statemanagers/common/a;", "receiverName", "receiverPhone", "", "<anonymous>", "(Lin/swiggy/address/formV2/statemanagers/common/a;Lin/swiggy/address/formV2/statemanagers/common/a;)Z"}, k = 3, mv = {2, 2, 0})
final class ReceiverDetailsStateManager$_isValidState$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ in.swiggy.address.formV2.statemanagers.common.a f27886a;
    public /* synthetic */ in.swiggy.address.formV2.statemanagers.common.a b;

    public ReceiverDetailsStateManager$_isValidState$1() {
        super(3, null);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ReceiverDetailsStateManager$_isValidState$1 receiverDetailsStateManager$_isValidState$1 = new ReceiverDetailsStateManager$_isValidState$1(3, (kotlin.coroutines.d) obj3);
        receiverDetailsStateManager$_isValidState$1.f27886a = (in.swiggy.address.formV2.statemanagers.common.a) obj;
        receiverDetailsStateManager$_isValidState$1.b = (in.swiggy.address.formV2.statemanagers.common.a) obj2;
        return receiverDetailsStateManager$_isValidState$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.address.formV2.statemanagers.common.a aVar = this.f27886a;
        in.swiggy.address.formV2.statemanagers.common.a aVar2 = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        return Boolean.valueOf(aVar.f27961a.length() > 0 && aVar2.f27961a.length() > 0 && (aVar.f27967h instanceof y) && (aVar2.f27967h instanceof y));
    }
}
