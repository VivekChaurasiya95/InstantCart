package in.swiggy.android.commonsui.view.video;

import android.content.Context;
import com.google.android.exoplayer2.upstream.cache.n;
import com.google.android.exoplayer2.upstream.cache.p;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogCategory;
import java.io.File;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/commonsui/view/video/VideoCache;", "", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, "Lcom/google/android/exoplayer2/upstream/cache/p;", "getInstance", "(Landroid/content/Context;)Lcom/google/android/exoplayer2/upstream/cache/p;", "", PayU3DS2Constants.KEY, "", "removeResource", "(Ljava/lang/String;)V", "cache", "Lcom/google/android/exoplayer2/upstream/cache/p;", "", "CACHE_SIZE", "J", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoCache {
    private static final long CACHE_SIZE = 15728640;

    @NotNull
    public static final VideoCache INSTANCE = new VideoCache();
    private static p cache;

    private VideoCache() {
    }

    @NotNull
    public final p getInstance(@NotNull Context context) {
        context.getClass();
        if (cache == null) {
            cache = new p(new File(context.getCacheDir(), "swiggy-media"), new n(CACHE_SIZE), null, true);
        }
        p pVar = cache;
        pVar.getClass();
        return pVar;
    }

    public final void removeResource(@NotNull String key) {
        key.getClass();
        p pVar = cache;
        if (pVar != null) {
            pVar.m(key);
        }
    }
}
