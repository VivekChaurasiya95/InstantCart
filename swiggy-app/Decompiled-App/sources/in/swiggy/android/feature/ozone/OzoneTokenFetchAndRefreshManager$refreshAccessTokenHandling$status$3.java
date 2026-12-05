package in.swiggy.android.feature.ozone;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3", f = "OzoneTokenFetchAndRefreshManager.kt", l = {142}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/ozone/a;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49665a;
    public /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Throwable f49666c;

    public OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3() {
        super(3, null);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3 ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3 = new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3(3, (d) obj3);
        ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3.b = (h) obj;
        ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3.f49666c = (Throwable) obj2;
        return ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = this.b;
        Throwable th = this.f49666c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49665a;
        if (i2 == 0) {
            l.b(obj);
            String message = th.getMessage();
            if (message == null) {
                message = j4.l(e.MESSAGE_HTTP_EXCEPTION, th);
            }
            g gVar = new g(new r(message, th), null, null, 30);
            this.b = null;
            this.f49666c = null;
            this.f49665a = 1;
            if (hVar.emit(gVar, this) == coroutineSingletons) {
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
