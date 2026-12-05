package in.swiggy.android.feature.home;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/feature/home/SyncAdIdWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Landroid/content/SharedPreferences;)V", "in/swiggy/android/menupage/fragment/g", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SyncAdIdWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f48976g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncAdIdWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull SharedPreferences sharedPreferences) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        sharedPreferences.getClass();
        this.f48976g = sharedPreferences;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) throws Throwable {
        SyncAdIdWorker$doWork$1 syncAdIdWorker$doWork$1;
        if (dVar instanceof SyncAdIdWorker$doWork$1) {
            syncAdIdWorker$doWork$1 = (SyncAdIdWorker$doWork$1) dVar;
            int i2 = syncAdIdWorker$doWork$1.f48978c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                syncAdIdWorker$doWork$1.f48978c = i2 - Integer.MIN_VALUE;
            } else {
                syncAdIdWorker$doWork$1 = new SyncAdIdWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            syncAdIdWorker$doWork$1 = new SyncAdIdWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = syncAdIdWorker$doWork$1.f48977a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = syncAdIdWorker$doWork$1.f48978c;
        if (i3 == 0) {
            l.b(objD);
            z zVarR0 = f.b().R0();
            SyncAdIdWorker$doWork$2 syncAdIdWorker$doWork$2 = new SyncAdIdWorker$doWork$2(this, null);
            syncAdIdWorker$doWork$1.f48978c = 1;
            objD = n.D(zVarR0, syncAdIdWorker$doWork$2, syncAdIdWorker$doWork$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        objD.getClass();
        return objD;
    }
}
