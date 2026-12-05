package in.swiggy.android.services;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.swiggy.android.tejas.rating.IRatingSubmitApi;
import kotlin.Metadata;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lin/swiggy/android/services/ImRatingSubmitWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/commons/utils/gson/c;", "gson", "Lin/swiggy/android/tejas/rating/IRatingSubmitApi;", "ratingSubmitApi", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/commons/utils/gson/c;Lin/swiggy/android/tejas/rating/IRatingSubmitApi;)V", "in/swiggy/android/dovoucher/di/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImRatingSubmitWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.gson.c f64282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IRatingSubmitApi f64283h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImRatingSubmitWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.commons.utils.gson.c cVar, @NotNull IRatingSubmitApi iRatingSubmitApi) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        cVar.getClass();
        iRatingSubmitApi.getClass();
        this.f64282g = cVar;
        this.f64283h = iRatingSubmitApi;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        return n.D(in.swiggy.android.commons.utils.f.b().R0(), new ImRatingSubmitWorker$doWork$2(this, null), dVar);
    }
}
