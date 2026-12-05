package in.swiggy.android.feature.fullscreenvideo;

import android.os.Bundle;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.commonsui.view.video.VideoState;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.base.a {
    public final c D;
    public final in.swiggy.android.exoplayer.b E;
    public final in.swiggy.android.analytics.newrelic.b F;
    public String G;
    public String H;
    public String I;
    public String J;
    public float K;
    public long L;
    public boolean M;
    public boolean N;
    public ExoPlayerCustomVideoModel O;
    public final ObservableField P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, in.swiggy.android.exoplayer.b bVar, in.swiggy.android.analytics.newrelic.b bVar2) {
        super(cVar);
        cVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.D = cVar;
        this.E = bVar;
        this.F = bVar2;
        this.P = new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.z = false;
        this.P.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
    }

    @Override // in.swiggy.android.base.a, in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        super.P3();
        this.P.f(LifeCycleVideoViewConstants.ON_APPEARED);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String str = this.H;
        if (str == null || StringsKt.T(str)) {
            in.swiggy.android.analytics.newrelic.d.c(this.F, "full_screen_video", this.G, null, null, null, this.I);
        }
        String str2 = this.G;
        String str3 = this.H;
        float f2 = this.K;
        VideoState videoState = new VideoState(0, this.L);
        videoState.isVideoMuted = this.K == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z = this.M;
        boolean z2 = this.N;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = new ExoPlayerCustomVideoModel(str2, str3, false, false, false, false, 0L, false, f2, videoState, false, z, z2, false, 0, z2 ? BusinessLine.Dineout : BusinessLine.Food, 25852, null);
        this.O = exoPlayerCustomVideoModel;
        exoPlayerCustomVideoModel.setFullScreenClickAction(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 24));
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = this.O;
        if (exoPlayerCustomVideoModel2 != null) {
            exoPlayerCustomVideoModel2.setPlayerEvents(new d(this));
        } else {
            Intrinsics.l("exoPlayerCustomVideoModel");
            throw null;
        }
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        if (bundle != null) {
            this.G = bundle.getString("videoId", null);
            this.H = bundle.getString("thumbnailId", null);
            this.I = bundle.getString("cardId", null);
            this.J = bundle.getString("orderId", null);
            this.L = bundle.getLong("video_start_time", 0L);
            this.K = bundle.getFloat("video_volume", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.M = bundle.getBoolean("showFullScreenIcon", false);
            this.N = bundle.getBoolean("isFromDoGallery", false);
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        b4().p(b4().f(9999, "full-screen-video", "-", "-", "-"));
    }
}
