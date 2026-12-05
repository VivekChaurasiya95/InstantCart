package in.swiggy.android.widget_item_dinersone_restaurant;

import com.google.android.exoplayer2.PlaybackException;
import in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements ExoPlayerVideoViewHandler.PlayerEvents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f79296a;

    public b(c cVar) {
        this.f79296a = cVar;
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void logMediaError(PlaybackException playbackException, String str) {
        playbackException.getClass();
        str.getClass();
        c cVar = this.f79296a;
        in.swiggy.android.exoplayer.b bVar = cVar.n;
        Media mediaU0 = cVar.U0();
        String id = mediaU0 != null ? mediaU0.getId() : null;
        if (id == null) {
            id = "";
        }
        bVar.a(id, playbackException, str);
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onCompletedEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onMuteEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onPauseEvent(long j2) {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onPlayEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void sendTimePlayedEvent(Long l2) {
    }
}
