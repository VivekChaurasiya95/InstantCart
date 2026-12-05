package in.swiggy.android.services;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import in.swiggy.android.utils.r;
import java.io.File;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/services/ImageCachingUtilWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/utils/r;", "imageCachingUtil", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/utils/r;)V", "com/facebook/appevents/iap/t", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageCachingUtilWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static File[] f64285h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f64286g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCachingUtilWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull r rVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        rVar.getClass();
        this.f64286g = rVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        File[] fileArr = f64285h;
        if (fileArr == null) {
            fileArr = new File[0];
        }
        return this.f64286g.a(fileArr) > 0 ? p.b() : new m();
    }
}
