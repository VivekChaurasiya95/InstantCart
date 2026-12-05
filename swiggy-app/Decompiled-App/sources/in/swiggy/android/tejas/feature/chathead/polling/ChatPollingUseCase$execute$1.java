package in.swiggy.android.tejas.feature.chathead.polling;

import defpackage.e;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.feature.chathead.f;
import java.net.ConnectException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.d;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.feature.chathead.polling.ChatPollingUseCase$execute$1", f = "ChatPollingUseCase.kt", l = {23, 26}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\t\u001a\u00020\b*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/feature/chathead/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/chathead/models/b;", "", "cause", "", "attempt", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 2, 0})
final class ChatPollingUseCase$execute$1 extends SuspendLambda implements d {
    final /* synthetic */ a $parameters;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatPollingUseCase$execute$1(a aVar, kotlin.coroutines.d dVar) {
        super(4, dVar);
        this.$parameters = aVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj3).longValue();
        ChatPollingUseCase$execute$1 chatPollingUseCase$execute$1 = new ChatPollingUseCase$execute$1(this.$parameters, (kotlin.coroutines.d) obj4);
        chatPollingUseCase$execute$1.L$0 = (h) obj;
        chatPollingUseCase$execute$1.L$1 = (Throwable) obj2;
        return chatPollingUseCase$execute$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r0.emit(r8, r7) == r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (kotlinx.coroutines.n.l(r0, r7) == r2) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.L$0;
        Throwable th = (Throwable) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return Boolean.TRUE;
            }
            if (i2 == 2) {
                l.b(obj);
                return Boolean.FALSE;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        if ((th instanceof NetworkConnectionException) || (th instanceof ConnectException)) {
            long jA = this.$parameters.a();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
        } else {
            f.a aVar = f.Companion;
            g gVar = new g(6, null, "", null);
            aVar.getClass();
            in.swiggy.android.tejas.feature.chathead.g gVar2 = new in.swiggy.android.tejas.feature.chathead.g(gVar);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
        }
        return coroutineSingletons;
    }
}
