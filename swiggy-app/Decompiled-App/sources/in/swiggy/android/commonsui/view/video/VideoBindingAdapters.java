package in.swiggy.android.commonsui.view.video;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u001c\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u001a\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/commonsui/view/video/VideoBindingAdapters;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setCustomVideoModelV2", "", "exoPlayerCustomVideoView", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoView;", "exoPlayerCustomVideoModel", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "setVideoViewStateChanged", "lifeCycleVideoViewConstants", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "isMuted", "", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoBindingAdapters {

    @NotNull
    public static final VideoBindingAdapters INSTANCE = new VideoBindingAdapters();

    @NotNull
    private static final String TAG = "VideoBindingAdapters";

    private VideoBindingAdapters() {
    }

    public static final void setCustomVideoModelV2(ExoPlayerCustomVideoView exoPlayerCustomVideoView, ExoPlayerCustomVideoModel exoPlayerCustomVideoModel) {
        if (exoPlayerCustomVideoView != null) {
            exoPlayerCustomVideoView.bindViewModelV2(exoPlayerCustomVideoModel);
        }
    }

    public static final void setVideoViewStateChanged(ExoPlayerCustomVideoView exoPlayerCustomVideoView, LifeCycleVideoViewConstants lifeCycleVideoViewConstants) {
        if (lifeCycleVideoViewConstants == null || exoPlayerCustomVideoView == null) {
            return;
        }
        exoPlayerCustomVideoView.onVideoViewStateChanged(lifeCycleVideoViewConstants);
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    public static final void setVideoViewStateChanged(ExoPlayerCustomVideoView exoPlayerCustomVideoView, boolean isMuted) {
        if (exoPlayerCustomVideoView != null) {
            exoPlayerCustomVideoView.setVideoMuted(isMuted);
        }
    }
}
