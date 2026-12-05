package in.swiggy.android.utils.media;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.u0;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import in.swiggy.android.analytics.newrelic.b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/utils/media/MediaCodecLoggerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/analytics/newrelic/b;", "newRelic", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/analytics/newrelic/b;)V", "_COROUTINE/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaCodecLoggerWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f68078g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCodecLoggerWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull b bVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        this.f68078g = bVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) {
        this.f68078g.a("media_codec_details", p0.i(new Pair("supported_media_types", String.valueOf(u0.d())), new Pair("hw_ax_media_types", Build.VERSION.SDK_INT >= 29 ? String.valueOf(u0.a()) : "unknown")));
        return p.b();
    }
}
