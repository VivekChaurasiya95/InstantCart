package in.swiggy.android.screenshotcapture.internal.upload;

import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.e0;
import androidx.work.t;
import androidx.work.u;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.screenshotcapture.kit.FlushReason;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager$onAppBackgrounded$1", f = "ScreenshotFlushManager.kt", l = {99, 102}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ScreenshotFlushManager$onAppBackgrounded$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.kit.a f63241a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f63242c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$onAppBackgrounded$1(n nVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63242c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenshotFlushManager$onAppBackgrounded$1(this.f63242c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotFlushManager$onAppBackgrounded$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r0 == r3) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.screenshotcapture.kit.a aVarA;
        Object objG;
        Object failure;
        n nVar = this.f63242c;
        dagger.a aVar = nVar.f63303e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            FlushReason flushReason = FlushReason.APP_BACKGROUND;
            this.b = 1;
            if (nVar.c(flushReason, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            in.swiggy.android.screenshotcapture.kit.a aVar2 = this.f63241a;
            kotlin.l.b(obj);
            aVarA = aVar2;
            objG = obj;
        }
        int iIntValue = ((Number) objG).intValue();
        boolean z = aVarA.f63315a;
        if (z && iIntValue > 0) {
            q qVar = (q) aVar.get();
            qVar.getClass();
            NetworkType networkType = aVarA.p ? NetworkType.UNMETERED : NetworkType.CONNECTED;
            t tVar = new t(ScreenshotUploadWorker.class);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            networkType.getClass();
            tVar.f12388c.f12662j = new androidx.work.e(new androidx.work.impl.utils.k(null), networkType, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
            u uVar = (u) ((t) ((t) tVar.e(BackoffPolicy.EXPONENTIAL, 300000L, TimeUnit.MILLISECONDS)).a("swiggy-screenshot-upload")).b();
            try {
                kotlin.k kVar = Result.b;
                Object objB = qVar.b();
                ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.KEEP;
                existingWorkPolicy.getClass();
                if (objB instanceof androidx.work.multiprocess.p) {
                    ((androidx.work.multiprocess.p) objB).b("swiggy-screenshot-upload", existingWorkPolicy, uVar);
                } else if (objB instanceof e0) {
                    ((e0) objB).c("swiggy-screenshot-upload", existingWorkPolicy, uVar);
                }
                failure = Unit.f87273a;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (!(failure instanceof Result.Failure)) {
                LogInstrumentation.d("ScreenshotUpload", "scheduled background upload");
            }
            Throwable thA = Result.a(failure);
            if (thA != null) {
                LogInstrumentation.w("ScreenshotUpload", "could not schedule background upload", thA);
            }
        } else if (!z) {
            ((q) aVar.get()).a();
        }
        return Unit.f87273a;
        aVarA = nVar.f63301c.a();
        in.swiggy.android.screenshotcapture.internal.store.i iVar = nVar.f63300a;
        this.f63241a = aVarA;
        this.b = 2;
        objG = iVar.g(this);
    }
}
