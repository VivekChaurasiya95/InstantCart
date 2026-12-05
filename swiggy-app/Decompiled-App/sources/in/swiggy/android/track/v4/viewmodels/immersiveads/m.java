package in.swiggy.android.track.v4.viewmodels.immersiveads;

import android.content.Context;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.commonsui.view.video.VideoState;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends e {
    public final ObservableField A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final ExoPlayerCustomVideoModel I;
    public final VideoCard o;
    public final int p;
    public final in.swiggy.android.mvvm.services.k q;
    public final int r;
    public final String s;
    public final n t;
    public final LiveData u;
    public final in.swiggy.android.exoplayer.b v;
    public final boolean w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(VideoCard videoCard, int i2, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, int i3, String str, in.swiggy.android.mxn_common.helpers.d dVar, n nVar, MutableLiveData mutableLiveData, in.swiggy.android.exoplayer.b bVar, boolean z, int i4, in.swiggy.android.track.v4.viewmodels.immersiveads.player.a aVar2, boolean z2) {
        String thumbnail;
        super(i2, videoCard, aVar, kVar, i3, str, dVar, nVar, mutableLiveData, z, i4);
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        nVar.getClass();
        bVar.getClass();
        this.o = videoCard;
        this.p = i2;
        this.q = kVar;
        this.r = i3;
        this.s = str;
        this.t = nVar;
        this.u = mutableLiveData;
        this.v = bVar;
        this.w = z2;
        this.x = new ObservableField(Boolean.valueOf(videoCard.getThemeType() == ThemeType.THEME_TYPE_DARK));
        this.y = new ObservableField(videoCard.getTitle());
        this.z = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.a(cVar, videoCard.getTitleIcon(), p0.e(new Pair("id", videoCard.getId()))));
        this.A = new ObservableField(videoCard.getThumbnail());
        CTA cta = videoCard.getCta();
        this.B = new ObservableField(cta != null ? cta.getText() : null);
        int iP = kVar.p();
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        in.swiggy.android.commons.utils.j jVar = bVar2.b;
        Context context = bVar2.f31949a;
        this.C = new ObservableField(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(12.0f, context) + com.google.android.play.core.appupdate.b.Q(34.0f, context) + iP));
        this.D = new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
        this.E = new ObservableField(Boolean.TRUE);
        this.F = new ObservableField(Integer.valueOf(in.swiggy.android.track.i.ic_mute));
        this.G = new ObservableField(Boolean.FALSE);
        this.H = new ObservableField(Integer.valueOf(in.swiggy.android.track.i.ic_pause));
        if (aVar2 != null) {
            thumbnail = videoCard.getThumbnail();
            String videoId = videoCard.getVideoId();
            if (StringsKt.T(thumbnail) && !StringsKt.T(videoId)) {
                thumbnail = in.swiggy.android.commons.utils.contextservice.c.m(cVar, jVar.c(), jVar.d(), x.p(videoId, ".mp4", false) ? videoId.concat("/ik-thumbnail.jpg") : videoId.concat(".mp4/ik-thumbnail.jpg"), p0.e(new Pair("bannerId", videoCard.getId())));
            }
        } else {
            thumbnail = videoCard.getThumbnail();
        }
        String str2 = thumbnail;
        l lVar = new l(this);
        String videoId2 = videoCard.getVideoId();
        long j2 = aVar2 != null ? 0L : 300L;
        VideoState videoState = new VideoState(0, 0L);
        videoState.isVideoMuted = true;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = new ExoPlayerCustomVideoModel(videoId2, str2, false, true, true, true, j2, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, null, 54404, null);
        exoPlayerCustomVideoModel.setReusablePlayerProvider(aVar2);
        this.I = exoPlayerCustomVideoModel;
        exoPlayerCustomVideoModel.setPlayerEvents(lVar);
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final Integer a() {
        return this.o.getAutoScrollTimer();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String b() {
        return this.o.getId();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String c() {
        return this.o.getTitleIcon();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final boolean d() {
        Boolean bool = (Boolean) this.x.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final void j(int i2) {
        super.j(i2);
        this.C.f(Integer.valueOf(this.q.p() + i2));
    }

    public final void k() {
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.I;
        in.swiggy.android.commonsui.exoplayerpool.c reusablePlayerProvider = exoPlayerCustomVideoModel.getReusablePlayerProvider();
        ObservableField observableField = this.D;
        ObservableField observableField2 = this.G;
        if (reusablePlayerProvider != null) {
            if (Intrinsics.e((Boolean) observableField2.b, Boolean.TRUE)) {
                exoPlayerCustomVideoModel.setPauseEventPending(true);
                m(false);
            }
            observableField.f(LifeCycleVideoViewConstants.ON_DISAPPEARING);
            return;
        }
        if (Intrinsics.e((Boolean) observableField2.b, Boolean.TRUE)) {
            m(false);
            observableField.f(LifeCycleVideoViewConstants.ON_HIDDEN);
        }
    }

    public final void m(boolean z) {
        this.G.f(Boolean.valueOf(z));
        ObservableField observableField = this.H;
        if (z) {
            observableField.f(Integer.valueOf(in.swiggy.android.track.i.ic_pause));
        } else {
            observableField.f(Integer.valueOf(in.swiggy.android.track.i.ic_play));
        }
    }

    public final void n() {
        String strF;
        String context;
        ObservableField observableField = this.G;
        Boolean bool = (Boolean) observableField.b;
        Boolean bool2 = Boolean.TRUE;
        m(!Intrinsics.e(bool, bool2));
        AnalyticsData analytics = this.o.getAnalytics();
        Boolean bool3 = (Boolean) observableField.b;
        n nVar = this.t;
        nVar.getClass();
        String str = this.s;
        str.getClass();
        if (analytics == null || (context = analytics.getContext()) == null) {
            strF = null;
        } else {
            strF = in.swiggy.android.feature.egregiouscart.d.f(context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, Intrinsics.e(bool3, bool2) ? "play" : CLConstants.CRED_SUB_TYPE_MANDATE_PAUSE);
        }
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) nVar.b;
        aVar.d(aVar.s(analytics != null ? analytics.getScreenName() : null, "click-immersive-banner", analytics != null ? analytics.getValue() : null, this.p, strF, nVar.q(str, this.r, CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, analytics != null ? analytics.getExtraData() : null)));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.D.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
    }
}
