package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.lifecycle.LiveData;
import com.google.android.exoplayer2.PlaybackException;
import in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements ExoPlayerVideoViewHandler.PlayerEvents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f67566a;

    public l(m mVar) {
        this.f67566a = mVar;
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void logMediaError(PlaybackException playbackException, String str) {
        playbackException.getClass();
        str.getClass();
        m mVar = this.f67566a;
        mVar.v.a(mVar.o.getVideoId(), playbackException, str);
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onCompletedEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onMuteEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onPauseEvent(long j2) {
        String strN;
        String context;
        m mVar = this.f67566a;
        n nVar = mVar.t;
        VideoCard videoCard = mVar.o;
        Long lValueOf = Long.valueOf(j2);
        int i2 = mVar.p;
        int i3 = mVar.r;
        LiveData liveData = mVar.u;
        String str = mVar.s;
        nVar.getClass();
        videoCard.getClass();
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) nVar.b;
        AnalyticsData analytics = videoCard.getAnalytics();
        if (analytics == null || (context = analytics.getContext()) == null) {
            strN = null;
        } else {
            strN = n.n(in.swiggy.android.feature.egregiouscart.d.f(in.swiggy.android.feature.egregiouscart.d.f(context, "banner_duration", String.valueOf(lValueOf)), CTAData.TYPE_TRANSITION, "manual"), Intrinsics.e(liveData != null ? (Boolean) liveData.getValue() : null, Boolean.TRUE));
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) nVar.b;
        AnalyticsData analytics2 = videoCard.getAnalytics();
        String screenName = analytics2 != null ? analytics2.getScreenName() : null;
        AnalyticsData analytics3 = videoCard.getAnalytics();
        String value = analytics3 != null ? analytics3.getValue() : null;
        AnalyticsData analytics4 = videoCard.getAnalytics();
        in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(screenName, "impression-immersive-banner", value, i2, strN, nVar.q(str, i3, n.g(videoCard), analytics4 != null ? analytics4.getExtraData() : null));
        cVarS.getClass();
        aVar.a(cVarS);
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void onPlayEvent() {
    }

    @Override // in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler.PlayerEvents
    public final void sendTimePlayedEvent(Long l2) {
    }
}
