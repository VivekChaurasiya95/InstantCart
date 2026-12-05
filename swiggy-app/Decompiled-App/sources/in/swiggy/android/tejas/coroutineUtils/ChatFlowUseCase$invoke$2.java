package in.swiggy.android.tejas.coroutineUtils;

import in.swiggy.android.tejas.commons.error.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.coroutineUtils.ChatFlowUseCase$invoke$2", f = "ChatFlowUseCase.kt", l = {18}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "R", "Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/feature/chathead/f;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class ChatFlowUseCase$invoke$2 extends SuspendLambda implements kotlin.jvm.functions.c {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public ChatFlowUseCase$invoke$2() {
        super(3, null);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ChatFlowUseCase$invoke$2 chatFlowUseCase$invoke$2 = new ChatFlowUseCase$invoke$2(3, (kotlin.coroutines.d) obj3);
        chatFlowUseCase$invoke$2.L$0 = (h) obj;
        chatFlowUseCase$invoke$2.L$1 = (Throwable) obj2;
        return chatFlowUseCase$invoke$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.L$0;
        Throwable th = (Throwable) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.feature.chathead.e eVar = new in.swiggy.android.tejas.feature.chathead.e(new r(2, null, th));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (hVar.emit(eVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
