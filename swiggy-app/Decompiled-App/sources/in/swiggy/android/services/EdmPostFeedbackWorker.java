package in.swiggy.android.services;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.swiggy.android.tejas.feature.edm.IEdmApi;
import in.swiggy.android.tejas.rating.IRatingDismissApi;
import kotlin.Metadata;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/services/EdmPostFeedbackWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/tejas/feature/edm/IEdmApi;", "edmApi", "Lin/swiggy/android/commons/utils/gson/c;", "gson", "Lin/swiggy/android/tejas/rating/IRatingDismissApi;", "ratingDismissApi", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/tejas/feature/edm/IEdmApi;Lin/swiggy/android/commons/utils/gson/c;Lin/swiggy/android/tejas/rating/IRatingDismissApi;)V", "in/swiggy/android/dodineoutwidgets/di/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EdmPostFeedbackWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IEdmApi f64259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.gson.c f64260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IRatingDismissApi f64261i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdmPostFeedbackWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull IEdmApi iEdmApi, @NotNull in.swiggy.android.commons.utils.gson.c cVar, @NotNull IRatingDismissApi iRatingDismissApi) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        iEdmApi.getClass();
        cVar.getClass();
        iRatingDismissApi.getClass();
        this.f64259g = iEdmApi;
        this.f64260h = cVar;
        this.f64261i = iRatingDismissApi;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        return n.D(in.swiggy.android.commons.utils.f.b().R0(), new EdmPostFeedbackWorker$doWork$2(this, null), dVar);
    }
}
