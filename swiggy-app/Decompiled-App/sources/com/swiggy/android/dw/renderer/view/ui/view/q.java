package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.properties.Icon;
import java.util.Formatter;
import java.util.Locale;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25765a;
    public final g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f25766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StyledPlayerView f25767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f25768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.utils.video.c f25769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f25770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f25771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f25772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f25773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinearLayout f25774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DefaultTimeBar f25775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AppCompatTextView f25776m;
    public final FrameLayout n;
    public boolean o;
    public final q0 p;
    public u1 q;
    public final o r;
    public final m s;
    public final m t;
    public final m u;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.swiggy.android.dw.renderer.view.ui.view.m] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.swiggy.android.dw.renderer.view.ui.view.m] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.swiggy.android.dw.renderer.view.ui.view.m] */
    public q(com.swiggy.android.dw.renderer.view.h hVar, g1 g1Var, q0 q0Var, StyledPlayerView styledPlayerView, androidx.concurrent.futures.q qVar, com.swiggy.android.dw.renderer.view.utils.video.c cVar) {
        hVar.getClass();
        q0Var.getClass();
        qVar.getClass();
        cVar.getClass();
        Context context = hVar.f25691a;
        super(context);
        this.f25765a = hVar;
        this.b = g1Var;
        this.f25766c = q0Var;
        this.f25767d = styledPlayerView;
        this.f25768e = qVar;
        this.f25769f = cVar;
        this.o = true;
        this.p = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        p pVar = new p(this);
        this.r = new o(this);
        final int i2 = 0;
        this.s = new View.OnClickListener(this) { // from class: com.swiggy.android.dw.renderer.view.ui.view.m
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                q qVar2 = this.b;
                switch (i3) {
                    case 0:
                        q0 q0Var2 = qVar2.p;
                        q0Var2.l(null, Boolean.valueOf(!((Boolean) q0Var2.getValue()).booleanValue()));
                        break;
                    case 1:
                        q.a(qVar2);
                        break;
                    default:
                        q.b(qVar2);
                        break;
                }
            }
        };
        final char c2 = 1 == true ? 1 : 0;
        this.t = new View.OnClickListener(this) { // from class: com.swiggy.android.dw.renderer.view.ui.view.m
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = c2;
                q qVar2 = this.b;
                switch (i3) {
                    case 0:
                        q0 q0Var2 = qVar2.p;
                        q0Var2.l(null, Boolean.valueOf(!((Boolean) q0Var2.getValue()).booleanValue()));
                        break;
                    case 1:
                        q.a(qVar2);
                        break;
                    default:
                        q.b(qVar2);
                        break;
                }
            }
        };
        final int i3 = 2;
        this.u = new View.OnClickListener(this) { // from class: com.swiggy.android.dw.renderer.view.ui.view.m
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                q qVar2 = this.b;
                switch (i4) {
                    case 0:
                        q0 q0Var2 = qVar2.p;
                        q0Var2.l(null, Boolean.valueOf(!((Boolean) q0Var2.getValue()).booleanValue()));
                        break;
                    case 1:
                        q.a(qVar2);
                        break;
                    default:
                        q.b(qVar2);
                        break;
                }
            }
        };
        View viewInflate = View.inflate(context, com.swiggy.android.dw.renderer.view.f.video_player_controls_view, this);
        this.f25770g = viewInflate;
        if (viewInflate != null) {
            this.f25771h = (FrameLayout) viewInflate.findViewById(com.swiggy.android.dw.renderer.view.e.overlay_layout);
            this.f25772i = (ImageView) viewInflate.findViewById(com.swiggy.android.dw.renderer.view.e.mute_unmute_button);
            this.f25773j = (ImageView) viewInflate.findViewById(com.swiggy.android.dw.renderer.view.e.play_pause_button);
            this.f25774k = (LinearLayout) viewInflate.findViewById(com.swiggy.android.dw.renderer.view.e.video_seekbar_and_timer_layout);
            this.f25775l = (DefaultTimeBar) viewInflate.findViewById(com.swiggy.android.dw.renderer.view.e.timebar_progress);
            this.f25776m = (AppCompatTextView) viewInflate.findViewById(com.swiggy.android.dw.renderer.view.e.remaining_duration);
            this.n = (FrameLayout) viewInflate.findViewById(com.swiggy.android.dw.renderer.view.e.buffering_loader);
        }
        this.o = cVar.b == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        h();
        setVideoPlayerControlViews(false);
        kotlinx.coroutines.n.w(qVar, null, null, new VideoPlayerControlViews$observeOverlayVisibility$1(this, null), 3);
        FrameLayout frameLayout = this.f25771h;
        if (frameLayout != null) {
            frameLayout.setAccessibilityDelegate(pVar);
        }
    }

    public static void a(q qVar) {
        boolean z = !qVar.o;
        qVar.o = z;
        qVar.setMuteUnmuteResource(z);
        c0 c0Var = qVar.f25766c;
        com.swiggy.android.dw.renderer.view.utils.analytics.c cVar = new com.swiggy.android.dw.renderer.view.utils.analytics.c(qVar.o);
        q0 q0Var = (q0) c0Var;
        q0Var.getClass();
        q0Var.l(null, cVar);
    }

    public static void b(q qVar) {
        o1 player;
        StyledPlayerView styledPlayerView = qVar.f25767d;
        if (styledPlayerView == null || (player = styledPlayerView.getPlayer()) == null) {
            return;
        }
        player.v(!player.H());
        qVar.setPlayPauseResource(player.H());
        c0 c0Var = qVar.f25766c;
        com.swiggy.android.dw.renderer.view.utils.analytics.g gVar = new com.swiggy.android.dw.renderer.view.utils.analytics.g(player.H());
        q0 q0Var = (q0) c0Var;
        q0Var.getClass();
        q0Var.l(null, gVar);
    }

    private final void setMuteUnmuteResource(boolean z) {
        o1 player;
        o1 player2;
        StyledPlayerView styledPlayerView = this.f25767d;
        ImageView imageView = this.f25772i;
        if (z) {
            if (imageView != null) {
                imageView.setImageResource(in.swiggy.android.utils.toolargetool.d.J(Icon.UNMUTE_16).getResId());
            }
            if (styledPlayerView != null && (player2 = styledPlayerView.getPlayer()) != null) {
                player2.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            if (imageView != null) {
                imageView.setContentDescription("Unmute");
                return;
            }
            return;
        }
        if (imageView != null) {
            imageView.setImageResource(in.swiggy.android.utils.toolargetool.d.J(Icon.MUTE_16).getResId());
        }
        if (styledPlayerView != null && (player = styledPlayerView.getPlayer()) != null) {
            player.T(1.0f);
        }
        if (imageView != null) {
            imageView.setContentDescription("Mute");
        }
    }

    private final void setPlayPauseResource(boolean z) {
        ImageView imageView = this.f25773j;
        if (z) {
            if (imageView != null) {
                imageView.setImageResource(in.swiggy.android.utils.toolargetool.d.J(Icon.PAUSE_20).getResId());
            }
            if (imageView != null) {
                imageView.setContentDescription("Pause");
                return;
            }
            return;
        }
        if (imageView != null) {
            imageView.setImageResource(in.swiggy.android.utils.toolargetool.d.J(Icon.PLAY_20).getResId());
        }
        if (imageView != null) {
            imageView.setContentDescription("Play");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVideoPlayerControlViews(boolean z) {
        FrameLayout frameLayout;
        g1 g1Var = this.b;
        e(in.swiggy.android.widget.instamart.item.kit.marker.c.p(g1Var.f26034k, z));
        boolean zP = in.swiggy.android.widget.instamart.item.kit.marker.c.p(g1Var.f26033j, z);
        ImageView imageView = this.f25772i;
        if (zP) {
            if (imageView != null) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.H(imageView, true);
            }
            if (imageView != null) {
                imageView.setOnClickListener(this.t);
            }
        } else {
            if (imageView != null) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.H(imageView, false);
            }
            if (imageView != null) {
                imageView.setOnClickListener(null);
            }
        }
        d(in.swiggy.android.widget.instamart.item.kit.marker.c.p(g1Var.f26032i, z));
        if (!g1Var.n || (frameLayout = this.f25771h) == null) {
            return;
        }
        frameLayout.setOnClickListener(this.s);
    }

    public final void d(boolean z) {
        ImageView imageView = this.f25773j;
        if (z) {
            if (imageView != null) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.H(imageView, true);
            }
            if (imageView != null) {
                imageView.setOnClickListener(this.u);
                return;
            }
            return;
        }
        if (imageView != null) {
            in.swiggy.android.widget.instamart.item.kit.marker.c.H(imageView, false);
        }
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
    }

    public final void e(boolean z) {
        o oVar = this.r;
        DefaultTimeBar defaultTimeBar = this.f25775l;
        LinearLayout linearLayout = this.f25774k;
        if (!z) {
            if (linearLayout != null) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.H(linearLayout, false);
            }
            if (defaultTimeBar != null) {
                defaultTimeBar.x.remove(oVar);
                return;
            }
            return;
        }
        if (linearLayout != null) {
            in.swiggy.android.widget.instamart.item.kit.marker.c.H(linearLayout, true);
        }
        if (defaultTimeBar != null) {
            oVar.getClass();
            defaultTimeBar.x.add(oVar);
        }
    }

    public final void f() {
        setPlayPauseResource(false);
    }

    public final void g() {
        o1 player;
        String string;
        StyledPlayerView styledPlayerView = this.f25767d;
        if (styledPlayerView == null || (player = styledPlayerView.getPlayer()) == null) {
            return;
        }
        DefaultTimeBar defaultTimeBar = this.f25775l;
        if (defaultTimeBar != null) {
            defaultTimeBar.setPosition(player.q0());
        }
        if (defaultTimeBar != null) {
            defaultTimeBar.setDuration(player.getDuration());
        }
        AppCompatTextView appCompatTextView = this.f25776m;
        if (appCompatTextView != null) {
            long jQ0 = player.q0();
            long duration = player.getDuration();
            StringBuilder sb = new StringBuilder();
            Formatter formatter = new Formatter(sb, Locale.getDefault());
            long j2 = duration - jQ0;
            if (j2 == -9223372036854775807L) {
                j2 = 0;
            }
            long j3 = (j2 + 500) / 1000;
            long j4 = j3 % 60;
            long j5 = (j3 / 60) % 60;
            long j6 = j3 / 3600;
            sb.setLength(0);
            if (j6 > 0) {
                string = formatter.format("%d:%02d:%02d", Long.valueOf(j6), Long.valueOf(j5), Long.valueOf(j4)).toString();
                string.getClass();
            } else {
                string = formatter.format("%02d:%02d", Long.valueOf(j5), Long.valueOf(j4)).toString();
                string.getClass();
            }
            appCompatTextView.setText(string);
        }
    }

    public final View getVideoPlayerControlsLayout() {
        return this.f25770g;
    }

    public final void h() {
        com.swiggy.android.dw.renderer.view.utils.video.c cVar = this.f25769f;
        setPlayPauseResource(cVar.f25838c);
        setMuteUnmuteResource(cVar.b == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        g();
    }

    public final void setVideoPlayerControlsLayout(View view) {
        this.f25770g = view;
    }

    public final void setVisibilityOfBufferingLoader$renderer_android_view(boolean z) {
        FrameLayout frameLayout = this.n;
        if (!z) {
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            d(in.swiggy.android.widget.instamart.item.kit.marker.c.p(this.b.f26032i, ((Boolean) this.p.getValue()).booleanValue()));
            return;
        }
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (frameLayout != null) {
            frameLayout.setContentDescription("Video progress");
        }
        ImageView imageView = this.f25773j;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }
}
