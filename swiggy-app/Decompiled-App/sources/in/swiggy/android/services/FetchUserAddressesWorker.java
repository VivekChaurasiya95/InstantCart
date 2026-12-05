package in.swiggy.android.services;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.juspay.hyper.constants.LogSubCategory;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/services/FetchUserAddressesWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/tejas/feature/address/v2/usecase/e;", "addressUseCase", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/tejas/feature/address/v2/usecase/e;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FetchUserAddressesWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f64265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.e f64266h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUserAddressesWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull in.swiggy.android.tejas.feature.address.v2.usecase.e eVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        aVar.getClass();
        eVar.getClass();
        this.f64265g = aVar;
        this.f64266h = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        FetchUserAddressesWorker$doWork$1 fetchUserAddressesWorker$doWork$1;
        if (dVar instanceof FetchUserAddressesWorker$doWork$1) {
            fetchUserAddressesWorker$doWork$1 = (FetchUserAddressesWorker$doWork$1) dVar;
            int i2 = fetchUserAddressesWorker$doWork$1.f64268c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fetchUserAddressesWorker$doWork$1.f64268c = i2 - Integer.MIN_VALUE;
            } else {
                fetchUserAddressesWorker$doWork$1 = new FetchUserAddressesWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            fetchUserAddressesWorker$doWork$1 = new FetchUserAddressesWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = fetchUserAddressesWorker$doWork$1.f64267a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = fetchUserAddressesWorker$doWork$1.f64268c;
        if (i3 == 0) {
            l.b(objD);
            z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
            FetchUserAddressesWorker$doWork$2 fetchUserAddressesWorker$doWork$2 = new FetchUserAddressesWorker$doWork$2(this, null);
            fetchUserAddressesWorker$doWork$1.f64268c = 1;
            objD = n.D(zVarR0, fetchUserAddressesWorker$doWork$2, fetchUserAddressesWorker$doWork$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        objD.getClass();
        return objD;
    }
}
