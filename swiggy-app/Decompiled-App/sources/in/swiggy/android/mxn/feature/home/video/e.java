package in.swiggy.android.mxn.feature.home.video;

import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.commonsui.view.video.VideoCache;
import in.swiggy.dls.im.componentkit.items.d1;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.viewholder.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59073a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f59073a = i2;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onIsPlayingChanged(boolean z) {
        int i2 = this.f59073a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj;
                fVar.E.f(z ? in.swiggy.dls.im.componentkit.c.ic_reel_pause_button : in.swiggy.dls.im.componentkit.c.ic_reel_play_button);
                if (z) {
                    in.swiggy.android.discovery.b.x(fVar.e1, true);
                }
                break;
            case 1:
                in.swiggy.android.mxn.feature.reels.b bVar = (in.swiggy.android.mxn.feature.reels.b) obj;
                if (z) {
                    in.swiggy.android.discovery.b.x(bVar.f59119e, false);
                    in.swiggy.android.discovery.b.x(bVar.Y, true);
                }
                break;
            default:
                ((g) obj).T(z);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        d1 d1Var;
        d1 d1Var2;
        int i3 = this.f59073a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                f fVar = (f) obj;
                if (i2 == 4 && !fVar.G) {
                    if (!fVar.f59080h) {
                        fVar.G = true;
                        fVar.f59079g.invoke();
                        in.swiggy.android.discovery.b.x(fVar.C, true);
                    } else {
                        fVar.o.invoke();
                        fVar.G = false;
                        in.swiggy.android.widget.commons.helpers.a aVar = fVar.A;
                        if (aVar != null) {
                            r rVar = aVar.f69579a;
                            rVar.F(rVar.s(), 0L);
                        }
                        in.swiggy.android.widget.commons.helpers.a aVar2 = fVar.A;
                        if (aVar2 != null) {
                            aVar2.a(true);
                        }
                    }
                    break;
                }
                break;
            case 1:
                in.swiggy.android.mxn.feature.reels.b bVar = (in.swiggy.android.mxn.feature.reels.b) obj;
                ObservableBoolean observableBoolean = bVar.f59119e;
                if (i2 == 3) {
                    in.swiggy.android.discovery.b.x(observableBoolean, false);
                } else if (i2 == 4 && !bVar.C0) {
                    if (!bVar.M) {
                        bVar.C0 = true;
                        bVar.N.getClass();
                        in.swiggy.android.discovery.b.x(observableBoolean, true);
                    } else {
                        bVar.C0 = false;
                        in.swiggy.android.widget.commons.helpers.a aVar3 = bVar.U;
                        if (aVar3 != null) {
                            r rVar2 = aVar3.f69579a;
                            rVar2.F(rVar2.s(), 0L);
                        }
                        in.swiggy.android.widget.commons.helpers.a aVar4 = bVar.U;
                        if (aVar4 != null) {
                            aVar4.a(true);
                        }
                    }
                }
                break;
            default:
                g gVar = (g) obj;
                if (g.Q(gVar)) {
                    if (i2 == 3) {
                        r rVar3 = gVar.w;
                        if (rVar3 != null && rVar3.a0()) {
                            ((in.swiggy.android.blpathways.databinding.g) gVar.u.f44996e).f30562c.setVisibility(4);
                            if (!gVar.C) {
                                e0 e0Var = gVar.x;
                                if (e0Var != null && (d1Var = e0Var.f83820f) != null) {
                                    d1Var.k();
                                }
                                gVar.C = true;
                            }
                            break;
                        }
                    } else if (i2 == 4) {
                        if (!gVar.D) {
                            e0 e0Var2 = gVar.x;
                            if (e0Var2 != null && (d1Var2 = e0Var2.f83820f) != null) {
                                d1Var2.o();
                            }
                            gVar.D = true;
                        }
                        r rVar4 = gVar.w;
                        if (rVar4 != null) {
                            rVar4.seekTo(0L);
                            rVar4.d0();
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        in.swiggy.android.commonsui.exoplayer.f fVar;
        in.swiggy.android.commonsui.exoplayer.f fVar2;
        e0 e0Var;
        Function2 function2;
        x0 x0VarI;
        v0 v0Var;
        Uri uri;
        int i2 = this.f59073a;
        String string = null;
        Object obj = this.b;
        playbackException.getClass();
        switch (i2) {
            case 0:
                f fVar3 = (f) obj;
                in.swiggy.android.widget.commons.helpers.a aVar = fVar3.A;
                if (aVar == null || (fVar = aVar.f69580c) == null || !fVar.d(playbackException)) {
                    in.swiggy.android.discovery.b.x(fVar3.C, true);
                    in.swiggy.android.discovery.b.x(fVar3.e1, false);
                    int i3 = playbackException.f16843a;
                    String strA = playbackException.a();
                    String strValueOf = String.valueOf(playbackException.getMessage());
                    String str = fVar3.y1;
                    in.swiggy.android.analytics.newrelic.b bVar = fVar3.r;
                    in.swiggy.android.widget.commons.helpers.a aVar2 = fVar3.A;
                    String str2 = aVar2 != null ? aVar2.b : null;
                    in.swiggy.android.commonsFeature.utils.b.b(i3, strA, strValueOf, str, bVar, str2 == null ? "" : str2);
                    int i4 = playbackException.f16843a;
                    String strA2 = playbackException.a();
                    String strValueOf2 = String.valueOf(playbackException.getMessage());
                    String str3 = fVar3.y1;
                    in.swiggy.android.widget.commons.helpers.a aVar3 = fVar3.A;
                    String str4 = aVar3 != null ? aVar3.b : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    in.swiggy.android.commonsFeature.utils.b.a(i4, strA2, strValueOf2, str3, str4);
                    VideoCache videoCache = VideoCache.INSTANCE;
                    in.swiggy.android.widget.commons.helpers.a aVar4 = fVar3.A;
                    string = aVar4 != null ? aVar4.b : null;
                    videoCache.removeResource(string != null ? string : "");
                    fVar3.p1.f(false);
                    fVar3.i();
                }
                break;
            case 1:
                in.swiggy.android.mxn.feature.reels.b bVar2 = (in.swiggy.android.mxn.feature.reels.b) obj;
                in.swiggy.android.widget.commons.helpers.a aVar5 = bVar2.U;
                if (aVar5 == null || (fVar2 = aVar5.f69580c) == null || !fVar2.d(playbackException)) {
                    in.swiggy.android.discovery.b.x(bVar2.f59119e, true);
                    in.swiggy.android.discovery.b.x(bVar2.Y, false);
                    int i5 = playbackException.f16843a;
                    String strA3 = playbackException.a();
                    String strValueOf3 = String.valueOf(playbackException.getMessage());
                    String str5 = bVar2.c1;
                    in.swiggy.android.analytics.newrelic.b bVar3 = bVar2.Q;
                    in.swiggy.android.widget.commons.helpers.a aVar6 = bVar2.U;
                    String str6 = aVar6 != null ? aVar6.b : null;
                    in.swiggy.android.commonsFeature.utils.b.b(i5, strA3, strValueOf3, str5, bVar3, str6 == null ? "" : str6);
                    int i6 = playbackException.f16843a;
                    String strA4 = playbackException.a();
                    String strValueOf4 = String.valueOf(playbackException.getMessage());
                    String str7 = bVar2.c1;
                    in.swiggy.android.widget.commons.helpers.a aVar7 = bVar2.U;
                    String str8 = aVar7 != null ? aVar7.b : null;
                    in.swiggy.android.commonsFeature.utils.b.a(i6, strA4, strValueOf4, str7, str8 != null ? str8 : "");
                    VideoCache videoCache2 = VideoCache.INSTANCE;
                    in.swiggy.android.widget.commons.helpers.a aVar8 = bVar2.U;
                    videoCache2.removeResource(String.valueOf(aVar8 != null ? aVar8.b : null));
                    bVar2.c0.f(false);
                    bVar2.w(bVar2.X);
                }
                break;
            default:
                g gVar = (g) obj;
                if (g.Q(gVar)) {
                    in.swiggy.android.commonsui.exoplayer.f fVar4 = gVar.A;
                    if ((fVar4 == null || !fVar4.d(playbackException)) && (e0Var = gVar.x) != null && (function2 = e0Var.f83821g) != null) {
                        r rVar = gVar.w;
                        if (rVar != null && (x0VarI = rVar.i()) != null && (v0Var = x0VarI.b) != null && (uri = v0Var.f19772a) != null) {
                            string = uri.toString();
                        }
                        function2.invoke(playbackException, string != null ? string : "");
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        in.swiggy.android.commonsui.exoplayer.f fVar;
        in.swiggy.android.commonsui.exoplayer.f fVar2;
        in.swiggy.android.commonsui.exoplayer.f fVar3;
        int i2 = this.f59073a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                f fVar4 = (f) obj;
                in.swiggy.android.widget.commons.helpers.a aVar = fVar4.A;
                if (aVar != null && (fVar = aVar.f69580c) != null) {
                    fVar.c();
                }
                in.swiggy.android.discovery.b.x(fVar4.C, false);
                Function1 function1 = fVar4.f59085m;
                r rVar = fVar4.f59077e;
                function1.invoke(Long.valueOf(rVar != null ? rVar.getDuration() : 0L));
                break;
            case 1:
                in.swiggy.android.widget.commons.helpers.a aVar2 = ((in.swiggy.android.mxn.feature.reels.b) obj).U;
                if (aVar2 != null && (fVar2 = aVar2.f69580c) != null) {
                    fVar2.c();
                    break;
                }
                break;
            default:
                g gVar = (g) obj;
                if (g.Q(gVar) && (fVar3 = gVar.A) != null) {
                    fVar3.c();
                }
                break;
        }
    }
}
