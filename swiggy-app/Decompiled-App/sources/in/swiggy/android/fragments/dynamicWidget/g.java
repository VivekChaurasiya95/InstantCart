package in.swiggy.android.fragments.dynamicWidget;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.commonapp.databinding.u4;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.fragments.p004dynamicwidget.DynamicWidgetDismissType;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f51403a;
    public final /* synthetic */ DynamicWidgetFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f51404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f51405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f51406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StyledPlayerView f51407f;

    public g(boolean z, DynamicWidgetFragment dynamicWidgetFragment, z zVar, Ref$BooleanRef ref$BooleanRef, String str, StyledPlayerView styledPlayerView) {
        this.f51403a = z;
        this.b = dynamicWidgetFragment;
        this.f51404c = zVar;
        this.f51405d = ref$BooleanRef;
        this.f51406e = str;
        this.f51407f = styledPlayerView;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        v0 v0Var;
        Uri uri;
        playbackException.getClass();
        DynamicWidgetFragment dynamicWidgetFragment = this.b;
        in.swiggy.android.commonsui.exoplayer.f fVar = dynamicWidgetFragment.E2;
        if (fVar == null || !fVar.d(playbackException)) {
            e0 e0Var = dynamicWidgetFragment.D2;
            if (e0Var == null) {
                Intrinsics.l("videoPlayer");
                throw null;
            }
            x0 x0VarI = e0Var.i();
            String string = (x0VarI == null || (v0Var = x0VarI.b) == null || (uri = v0Var.f19772a) == null) ? null : uri.toString();
            if (string == null) {
                string = "";
            }
            String str = string;
            int i2 = playbackException.f16843a;
            String strA = playbackException.a();
            String strValueOf = String.valueOf(playbackException.getMessage());
            String strN1 = dynamicWidgetFragment.N1();
            in.swiggy.android.analytics.newrelic.b bVar = dynamicWidgetFragment.v2;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            in.swiggy.android.commonsFeature.utils.b.b(i2, strA, strValueOf, strN1, bVar, str);
            in.swiggy.android.commonsFeature.utils.b.a(playbackException.f16843a, playbackException.a(), String.valueOf(playbackException.getMessage()), dynamicWidgetFragment.N1(), str);
            if (this.f51405d.f87424a || dynamicWidgetFragment.F2) {
                return;
            }
            String strN2 = dynamicWidgetFragment.N1();
            String str2 = this.f51406e;
            if (Intrinsics.e(str2, strN2)) {
                return;
            }
            dynamicWidgetFragment.F2 = true;
            in.swiggy.android.analytics.newrelic.b bVar2 = dynamicWidgetFragment.v2;
            if (bVar2 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            bVar2.a("external_widget_video_transform_failed", p0.g(new Pair("original_url", dynamicWidgetFragment.N1()), new Pair("transformed_url", str2)));
            e0 e0Var2 = dynamicWidgetFragment.D2;
            if (e0Var2 == null) {
                Intrinsics.l("videoPlayer");
                throw null;
            }
            VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
            Context context = this.f51407f.getContext();
            context.getClass();
            e0Var2.k(VideoPlayerUtil.providesMediaSource$default(videoPlayerUtil, context, dynamicWidgetFragment.M1(), dynamicWidgetFragment.N1(), null, 8, null));
            e0 e0Var3 = dynamicWidgetFragment.D2;
            if (e0Var3 != null) {
                e0Var3.b();
            } else {
                Intrinsics.l("videoPlayer");
                throw null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerStateChanged(boolean z, int i2) {
        Integer numY1;
        Integer numY2;
        boolean z2 = false;
        DynamicWidgetFragment dynamicWidgetFragment = this.b;
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            in.swiggy.android.commonapp.navigator.d dVar = DynamicWidgetFragment.L2;
            if (dynamicWidgetFragment.y1() == null || (((numY1 = dynamicWidgetFragment.y1()) != null && numY1.intValue() < 0) || ((numY2 = dynamicWidgetFragment.y1()) != null && numY2.intValue() == 0))) {
                z2 = true;
            }
            if (dynamicWidgetFragment.z1() && z2) {
                dynamicWidgetFragment.x1(DynamicWidgetDismissType.AUTO_DISMISS);
                return;
            }
            return;
        }
        if (this.f51403a) {
            ObservableField observableField = dynamicWidgetFragment.O1().f58102k;
            e0 e0Var = dynamicWidgetFragment.D2;
            if (e0Var == null) {
                Intrinsics.l("videoPlayer");
                throw null;
            }
            observableField.f(Integer.valueOf((int) e0Var.getDuration()));
            z zVar = this.f51404c;
            ((u4) zVar).C.setVisibility(0);
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new f(dynamicWidgetFragment, zVar, handler));
        }
        in.swiggy.android.commonapp.navigator.d dVar2 = DynamicWidgetFragment.L2;
        Integer numY3 = dynamicWidgetFragment.y1();
        if (numY3 != null) {
            int iIntValue = numY3.intValue();
            if (iIntValue > 0 && dynamicWidgetFragment.z1()) {
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(dynamicWidgetFragment);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                n.w(lifecycleScope, m.f88127a, null, new DynamicWidgetFragment$initVideoBanner$4$onPlayerStateChanged$2$1(dynamicWidgetFragment, iIntValue, null), 2);
            }
            if (iIntValue > 0 || !dynamicWidgetFragment.z1()) {
                return;
            }
            e0 e0Var2 = dynamicWidgetFragment.D2;
            if (e0Var2 != null) {
                e0Var2.f0(0);
            } else {
                Intrinsics.l("videoPlayer");
                throw null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        this.f51405d.f87424a = true;
        in.swiggy.android.commonsui.exoplayer.f fVar = this.b.E2;
        if (fVar != null) {
            fVar.c();
        }
    }
}
