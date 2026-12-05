package in.swiggy.android.feature.fullscreenvideo;

import com.google.android.exoplayer2.PlaybackException;
import in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements ExoPlayerVideoViewHandler.PlayerEvents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f48852a;

    public d(e eVar) {
        this.f48852a = eVar;
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void logMediaError(PlaybackException playbackException, String str) {
        playbackException.getClass();
        str.getClass();
        e eVar = this.f48852a;
        in.swiggy.android.exoplayer.b bVar = eVar.E;
        String str2 = eVar.G;
        if (str2 == null) {
            str2 = "";
        }
        bVar.a(str2, playbackException, str);
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onCompletedEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onMuteEvent() {
        e eVar = this.f48852a;
        eVar.b4().d(eVar.b4().f(9999, "track_v3", "click-track-media-card-video-mute", eVar.I, eVar.J));
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onPauseEvent(long j2) {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onPlayEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void sendTimePlayedEvent(Long l2) {
        e eVar = this.f48852a;
        eVar.b4().a(eVar.b4().f(9999, "track_v3", "impression-track-media-card-video-time", eVar.I, String.valueOf(l2)));
    }
}
