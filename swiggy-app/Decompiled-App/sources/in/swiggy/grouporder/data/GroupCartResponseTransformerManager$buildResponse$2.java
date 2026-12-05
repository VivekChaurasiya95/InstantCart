package in.swiggy.grouporder.data;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.grouporder.data.GroupCartResponseTransformerManager$buildResponse$2", f = "GroupCartResponseTransformerManager.kt", l = {74, 75}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "M", "Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartResponseTransformerManager$buildResponse$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84392a;
    public /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Throwable f84393c;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        GroupCartResponseTransformerManager$buildResponse$2 groupCartResponseTransformerManager$buildResponse$2 = new GroupCartResponseTransformerManager$buildResponse$2(3, (d) obj3);
        groupCartResponseTransformerManager$buildResponse$2.b = (h) obj;
        groupCartResponseTransformerManager$buildResponse$2.f84393c = (Throwable) obj2;
        return groupCartResponseTransformerManager$buildResponse$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = this.b;
        Throwable th = this.f84393c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84392a;
        if (i2 == 0) {
            l.b(obj);
            String message = th.getMessage();
            if (message == null) {
                message = j4.l(e.MESSAGE_HTTP_EXCEPTION, th);
            }
            g gVar = new g(new r(message, th), null, null, 30);
            this.b = null;
            this.f84393c = null;
            this.f84392a = 2;
            if (hVar.emit(gVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
