package in.swiggy.android.services;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.tejas.feature.user.l;
import java.util.UUID;
import kotlin.Metadata;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013BK\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/services/FetchUserProfileWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/tejas/feature/user/l;", "refreshProfileUseCase", "Lin/swiggy/android/feature/logout/b;", "logoutUseCase", "Lin/swiggy/android/commons/ozone/a;", "ozoneTokenFetchAndRefreshManager", "Ldagger/a;", "Lin/swiggy/android/dataencryption/userdetails/g;", "userDetailsUseCase", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/tejas/feature/user/l;Lin/swiggy/android/feature/logout/b;Lin/swiggy/android/commons/ozone/a;Ldagger/a;)V", "androidx/camera/core/impl/utils/executor/i", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FetchUserProfileWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static UUID f64270l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f64271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f64272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.feature.logout.b f64273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.ozone.a f64274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f64275k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUserProfileWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull l lVar, @NotNull in.swiggy.android.feature.logout.b bVar, @NotNull in.swiggy.android.commons.ozone.a aVar2, @NotNull dagger.a aVar3) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        aVar.getClass();
        lVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f64271g = aVar;
        this.f64272h = lVar;
        this.f64273i = bVar;
        this.f64274j = aVar2;
        this.f64275k = aVar3;
    }

    public static final androidx.work.g d(FetchUserProfileWorker fetchUserProfileWorker, String str) {
        androidx.work.g gVar = new androidx.work.g(com.airbnb.lottie.compose.a.t("worker_error_msg", str));
        com.bumptech.glide.e.V(gVar);
        return gVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        return n.D(in.swiggy.android.commons.utils.f.b().R0(), new FetchUserProfileWorker$doWork$2(this, null), dVar);
    }
}
