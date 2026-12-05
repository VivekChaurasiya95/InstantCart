package in.swiggy.android.commonapp.search.compose.result.actions;

import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.actions.SearchCartErrorBridge$clearCart$2", f = "SearchCartErrorBridge.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/im/feature/h;", "Lin/swiggy/android/tejas/commons/api/models/a;", "", "", LoggingConstants.FAILURE, "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class SearchCartErrorBridge$clearCart$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f31431a;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SearchCartErrorBridge$clearCart$2 searchCartErrorBridge$clearCart$2 = new SearchCartErrorBridge$clearCart$2(3, (kotlin.coroutines.d) obj3);
        searchCartErrorBridge$clearCart$2.f31431a = (Throwable) obj2;
        return searchCartErrorBridge$clearCart$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th = this.f31431a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (th instanceof CancellationException) {
            throw th;
        }
        w.l("SearchCartErrorBridge", th);
        return Unit.f87273a;
    }
}
