package in.swiggy.android.feature.homevideopopup.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FloatingVideoFragment f49173a;

    public g(FloatingVideoFragment floatingVideoFragment) {
        this.f49173a = floatingVideoFragment;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onIsPlayingChanged(boolean z) {
        this.f49173a.V1();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        Map<String, String> extraData;
        FloatingVideoFragment floatingVideoFragment = this.f49173a;
        boolean z = floatingVideoFragment.j2 == 0 && i2 == 2;
        if (z) {
            ConstraintLayout constraintLayout = ((w1) floatingVideoFragment.t1()).G;
            constraintLayout.getClass();
            if (constraintLayout.getVisibility() == 0) {
                floatingVideoFragment.I1().h4();
            }
        }
        floatingVideoFragment.I1().q.f(z);
        if (i2 == 4) {
            int i3 = floatingVideoFragment.j2 + 1;
            floatingVideoFragment.j2 = i3;
            if (i3 >= ((Number) floatingVideoFragment.k2.getF87262a()).intValue()) {
                floatingVideoFragment.z1(true, VideoEndReason.VIDEO_ENDED);
                return;
            }
            r rVar = floatingVideoFragment.P;
            if (rVar == null) {
                Intrinsics.l("player");
                throw null;
            }
            rVar.seekTo(0L);
            r rVar2 = floatingVideoFragment.P;
            if (rVar2 != null) {
                rVar2.d0();
                return;
            } else {
                Intrinsics.l("player");
                throw null;
            }
        }
        if (i2 == 3) {
            if (floatingVideoFragment.j2 > 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - floatingVideoFragment.I1().s;
            in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = floatingVideoFragment.Y1;
            if (hVar != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String requestId = hVar.getRequestId();
                String strJ1 = floatingVideoFragment.J1();
                aVar.getClass();
                Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
                if (floatingVideoFragment.f2 == BusinessLine.Instamart) {
                    mapC = p0.l(mapC, new Pair("bl", "IM"));
                }
                AnalyticsData analyticsDataC1 = floatingVideoFragment.C1();
                if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                    p0.k(mapC, extraData);
                }
            }
            if (floatingVideoFragment.L1() && jCurrentTimeMillis < ((Number) floatingVideoFragment.i2.getF87262a()).longValue()) {
                FloatingVideoFragment.y1(floatingVideoFragment);
            }
            if (!floatingVideoFragment.W1) {
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment.H1();
                String strE1 = floatingVideoFragment.E1();
                in.swiggy.android.feature.homevideopopup.d dVar = floatingVideoFragment.g1;
                if (dVar == null) {
                    Intrinsics.l("mediaPlayerWrapper");
                    throw null;
                }
                String strConcat = "scaled_resolution_succeed~".concat(dVar.f49134f);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String requestId2 = floatingVideoFragment.I1().b4().getRequestId();
                String strJ2 = floatingVideoFragment.J1();
                aVar2.getClass();
                HashMap mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, strJ2);
                strE1.getClass();
                aVarH1.f39206a.p(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH1, strE1, "-", strConcat, null, mapC2, 16));
            }
        }
        floatingVideoFragment.V1();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        v0 v0Var;
        boolean zContains;
        List listSplit$default;
        v0 v0Var2;
        Uri uri;
        v0 v0Var3;
        Uri uri2;
        playbackException.getClass();
        FloatingVideoFragment floatingVideoFragment = this.f49173a;
        in.swiggy.android.feature.homevideopopup.d dVar = floatingVideoFragment.g1;
        if (dVar == null) {
            Intrinsics.l("mediaPlayerWrapper");
            throw null;
        }
        in.swiggy.android.commonsui.exoplayer.f fVar = dVar.f49132d;
        if (fVar == null || !fVar.d(playbackException)) {
            int i2 = playbackException.f16843a;
            String strA = playbackException.a();
            String strValueOf = String.valueOf(playbackException.getMessage());
            in.swiggy.android.feature.homevideopopup.d dVar2 = floatingVideoFragment.g1;
            if (dVar2 == null) {
                Intrinsics.l("mediaPlayerWrapper");
                throw null;
            }
            String strValueOf2 = String.valueOf(dVar2.a());
            dagger.a aVar = floatingVideoFragment.Z;
            if (aVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj;
            r rVar = floatingVideoFragment.P;
            if (rVar == null) {
                Intrinsics.l("player");
                throw null;
            }
            x0 x0VarI = rVar.i();
            String string = (x0VarI == null || (v0Var3 = x0VarI.b) == null || (uri2 = v0Var3.f19772a) == null) ? null : uri2.toString();
            in.swiggy.android.commonsFeature.utils.b.b(i2, strA, strValueOf, strValueOf2, bVar, string == null ? "" : string);
            int i3 = playbackException.f16843a;
            String strA2 = playbackException.a();
            String strValueOf3 = String.valueOf(playbackException.getMessage());
            in.swiggy.android.feature.homevideopopup.d dVar3 = floatingVideoFragment.g1;
            if (dVar3 == null) {
                Intrinsics.l("mediaPlayerWrapper");
                throw null;
            }
            String strValueOf4 = String.valueOf(dVar3.a());
            r rVar2 = floatingVideoFragment.P;
            if (rVar2 == null) {
                Intrinsics.l("player");
                throw null;
            }
            x0 x0VarI2 = rVar2.i();
            String string2 = (x0VarI2 == null || (v0Var2 = x0VarI2.b) == null || (uri = v0Var2.f19772a) == null) ? null : uri.toString();
            in.swiggy.android.commonsFeature.utils.b.a(i3, strA2, strValueOf3, strValueOf4, string2 != null ? string2 : "");
            Throwable cause = playbackException.getCause();
            if (cause != null) {
                if (cause instanceof MediaCodecRenderer$DecoderInitializationException) {
                    in.swiggy.android.widget.compact.item.compose.factory.j jVar = floatingVideoFragment.X;
                    if (jVar == null) {
                        Intrinsics.l("videoScaleDownHelper");
                        throw null;
                    }
                    String str = (String) ((Lazy) jVar.f69688c).getF87262a();
                    List listE0 = (str == null || (listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null)) == null) ? null : CollectionsKt.E0(listSplit$default);
                    if (listE0 != null) {
                        String str2 = Build.MANUFACTURER;
                        str2.getClass();
                        Locale locale = Locale.getDefault();
                        locale.getClass();
                        String lowerCase = str2.toLowerCase(locale);
                        lowerCase.getClass();
                        zContains = listE0.contains(lowerCase);
                    } else {
                        zContains = false;
                    }
                    if (zContains && floatingVideoFragment.W1) {
                        floatingVideoFragment.W1 = false;
                        in.swiggy.android.feature.homevideopopup.d dVar4 = floatingVideoFragment.g1;
                        if (dVar4 == null) {
                            Intrinsics.l("mediaPlayerWrapper");
                            throw null;
                        }
                        StyledPlayerView styledPlayerView = ((w1) floatingVideoFragment.t1()).L;
                        styledPlayerView.getClass();
                        SharedPreferences sharedPreferencesF1 = floatingVideoFragment.F1();
                        List listV3 = floatingVideoFragment.I1().V3();
                        BusinessLine businessLine = floatingVideoFragment.f2;
                        businessLine.getClass();
                        styledPlayerView.setResizeMode(4);
                        e0 e0Var = dVar4.f49131c;
                        if (e0Var == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        e0Var.v(true);
                        List<in.swiggy.android.tejas.feature.home.model.pageconfig.g> list = listV3;
                        ArrayList arrayList = new ArrayList(b0.q(list, 10));
                        for (in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar : list) {
                            String strH = gVar.h();
                            Context context = styledPlayerView.getContext();
                            context.getClass();
                            BusinessLine businessLine2 = businessLine;
                            dVar4.f49134f = in.swiggy.android.commons.utils.imageutil.g.s(strH, context, 0, 0, true, businessLine2, false, 76);
                            VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                            Context context2 = styledPlayerView.getContext();
                            context2.getClass();
                            arrayList.add(videoPlayerUtil.providesMediaSource(context2, sharedPreferencesF1, dVar4.f49134f, gVar.e()));
                            businessLine = businessLine2;
                        }
                        j0[] j0VarArr = (j0[]) arrayList.toArray(new j0[0]);
                        e0 e0Var2 = dVar4.f49131c;
                        if (e0Var2 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        e0Var2.P0(x.S(j0VarArr));
                        e0 e0Var3 = dVar4.f49131c;
                        if (e0Var3 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        e0Var3.b();
                        w.l("FloatingVideoFragment", new Throwable("DecoderInitializationException~triggeredScaledDownVideoResolutionFlow"));
                        return;
                    }
                }
                if (cause instanceof HttpDataSource$InvalidResponseCodeException) {
                    w.l("FloatingVideoFragment", new Throwable("Invalid URL"));
                }
            }
            if (!floatingVideoFragment.W1) {
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment.H1();
                String strE1 = floatingVideoFragment.E1();
                in.swiggy.android.feature.homevideopopup.d dVar5 = floatingVideoFragment.g1;
                if (dVar5 == null) {
                    Intrinsics.l("mediaPlayerWrapper");
                    throw null;
                }
                String strConcat = "scaled_resolution_failed~".concat(dVar5.f49134f);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String requestId = floatingVideoFragment.I1().b4().getRequestId();
                String strJ1 = floatingVideoFragment.J1();
                aVar2.getClass();
                HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
                strE1.getClass();
                aVarH1.f39206a.p(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH1, strE1, "-", strConcat, null, mapC, 16));
            }
            r rVar3 = floatingVideoFragment.P;
            if (rVar3 == null) {
                Intrinsics.l("player");
                throw null;
            }
            x0 x0VarI3 = rVar3.i();
            Object obj2 = (x0VarI3 == null || (v0Var = x0VarI3.b) == null) ? null : v0Var.f19776f;
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            if (str3 != null) {
                in.swiggy.android.feature.homevideopopup.c cVarC4 = floatingVideoFragment.I1().c4();
                LinkedHashMap linkedHashMapB = cVarC4.b();
                Integer num = (Integer) linkedHashMapB.get(str3);
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue > 0) {
                    iIntValue--;
                }
                linkedHashMapB.put(str3, Integer.valueOf(iIntValue));
                com.facebook.appevents.internal.e.P(cVarC4.f49129a, "video_popup_count", m.t().c(linkedHashMapB));
            }
            floatingVideoFragment.z1(true, VideoEndReason.VIDEO_ERROR);
            if (floatingVideoFragment.L1()) {
                return;
            }
            w.l("FloatingVideoFragment", new Exception(defpackage.w.k("playback error occurred for url :", str3), playbackException));
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPositionDiscontinuity(int i2) {
        v0 v0Var;
        FloatingVideoFragment floatingVideoFragment = this.f49173a;
        r rVar = floatingVideoFragment.P;
        if (rVar == null) {
            Intrinsics.l("player");
            throw null;
        }
        x0 x0VarI = rVar.i();
        Object obj = (x0VarI == null || (v0Var = x0VarI.b) == null) ? null : v0Var.f19776f;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            floatingVideoFragment.S1(str);
            if (floatingVideoFragment.I1().f49123h.b && i2 == 0) {
                w.e("FloatingVideoFragment", String.valueOf(i2));
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment.H1();
                r rVar2 = floatingVideoFragment.P;
                if (rVar2 == null) {
                    Intrinsics.l("player");
                    throw null;
                }
                int iE0 = rVar2.e0();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String requestId = floatingVideoFragment.I1().b4().getRequestId();
                String strJ1 = floatingVideoFragment.J1();
                aVar.getClass();
                aVarH1.d(iE0, str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1));
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        in.swiggy.android.feature.homevideopopup.d dVar = this.f49173a.g1;
        if (dVar == null) {
            Intrinsics.l("mediaPlayerWrapper");
            throw null;
        }
        in.swiggy.android.commonsui.exoplayer.f fVar = dVar.f49132d;
        if (fVar != null) {
            fVar.c();
        }
    }
}
