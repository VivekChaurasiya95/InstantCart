package in.swiggy.android.widget.instamart.item.grid.viewModel.reels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commonsui.exoplayer.f;
import in.swiggy.android.commonsui.view.video.VideoCache;
import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f74297a;

    public c(d dVar) {
        this.f74297a = dVar;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onIsPlayingChanged(boolean z) {
        if (z) {
            d dVar = this.f74297a;
            if (dVar.I) {
                return;
            }
            Long l2 = dVar.H;
            if (l2 == null || l2.longValue() == 0) {
                in.swiggy.android.discovery.b.x(dVar.y, false);
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        d dVar = this.f74297a;
        ObservableBoolean observableBoolean = dVar.z;
        if (i2 != 3) {
            if (i2 == 4 && !dVar.O) {
                dVar.O = true;
                in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b bVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b) dVar.P.getF87262a();
                r rVar = dVar.G;
                long duration = rVar != null ? rVar.getDuration() : -1L;
                if (!bVar.f74294i) {
                    bVar.f74294i = true;
                    bVar.a(duration, "impression-banner-video-complete");
                }
                dVar.f74301e.invoke(Integer.valueOf(dVar.b));
                return;
            }
            return;
        }
        Long l2 = dVar.H;
        if (l2 != null) {
            if (l2.longValue() <= 0) {
                l2 = null;
            }
            if (l2 != null) {
                long jLongValue = l2.longValue();
                dVar.I = true;
                dVar.J = true;
                observableBoolean.f(true);
                r rVar2 = dVar.G;
                if (rVar2 != null) {
                    boolean zH = rVar2.H();
                    rVar2.v(false);
                    rVar2.seekTo(jLongValue);
                    rVar2.v(zH);
                }
            }
        }
        dVar.H = null;
        if (dVar.I) {
            return;
        }
        observableBoolean.f(false);
        in.swiggy.android.discovery.b.x(dVar.y, false);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        f fVar;
        playbackException.getClass();
        d dVar = this.f74297a;
        ObservableField observableField = dVar.D;
        in.swiggy.android.widget.instamart.item.component.reels.a aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.b;
        if (aVar == null || (fVar = aVar.f74028c) == null || !fVar.d(playbackException)) {
            dVar.J = false;
            dVar.I = false;
            dVar.z.f(false);
            in.swiggy.android.discovery.b.x(dVar.y, true);
            in.swiggy.android.widget.instamart.item.component.reels.a aVar2 = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.b;
            String str = aVar2 != null ? aVar2.b : null;
            if (str != null && !StringsKt.T(str)) {
                try {
                    k kVar = Result.b;
                    VideoCache.INSTANCE.removeResource(str);
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    new Result.Failure(th);
                }
            }
            if (dVar.O) {
                return;
            }
            dVar.O = true;
            dVar.f74302f.invoke(Integer.valueOf(dVar.b));
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPositionDiscontinuity(n1 n1Var, n1 n1Var2, int i2) {
        if (i2 == 1) {
            d dVar = this.f74297a;
            if (dVar.J) {
                return;
            }
            dVar.I = false;
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        f fVar;
        d dVar = this.f74297a;
        in.swiggy.android.widget.instamart.item.component.reels.a aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) dVar.D.b;
        if (aVar != null && (fVar = aVar.f74028c) != null) {
            fVar.c();
        }
        if (dVar.J) {
            dVar.J = false;
            dVar.I = false;
            dVar.z.f(false);
            in.swiggy.android.discovery.b.x(dVar.y, false);
            return;
        }
        if (dVar.N) {
            dVar.N = false;
            in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b bVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b) dVar.P.getF87262a();
            if (bVar.f74293h) {
                return;
            }
            bVar.f74293h = true;
            bVar.a(-1L, "impression-banner-video-start");
        }
    }
}
