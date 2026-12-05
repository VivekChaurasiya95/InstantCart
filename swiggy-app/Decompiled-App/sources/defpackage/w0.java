package defpackage;

import android.content.Context;
import com.bureau.devicefingerprint.models.devicedataholder.AppSetId;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.android.gms.appset.b;
import com.google.android.gms.internal.appset.zzr;
import com.google.android.gms.tasks.Task;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f91165a;

    public w0(Context context) {
        context.getClass();
        this.f91165a = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(ContinuationImpl continuationImpl) {
        finally$LPT9 finally_lpt9;
        if (continuationImpl instanceof finally$LPT9) {
            finally_lpt9 = (finally$LPT9) continuationImpl;
            int i2 = finally_lpt9.f27446d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                finally_lpt9.f27446d = i2 - Integer.MIN_VALUE;
            } else {
                finally_lpt9 = new finally$LPT9(this, continuationImpl);
            }
        } else {
            finally_lpt9 = new finally$LPT9(this, continuationImpl);
        }
        Object objB = finally_lpt9.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = finally_lpt9.f27446d;
        try {
            if (i3 == 0) {
                l.b(objB);
                zzr zzrVar = new zzr(this.f91165a);
                AppSetId appSetId = new AppSetId(null, null, 3, null);
                Task appSetIdInfo = zzrVar.getAppSetIdInfo();
                appSetIdInfo.getClass();
                finally_lpt9.f27444a = appSetId;
                finally_lpt9.f27446d = 1;
                objB = s.b(appSetIdInfo, finally_lpt9);
                this = appSetId;
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AppSetId appSetId2 = finally_lpt9.f27444a;
                l.b(objB);
                this = appSetId2;
            }
            b bVar = (b) objB;
            return new AppSetId(bVar.f20325a, new Integer(bVar.b));
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return this;
        }
    }
}
