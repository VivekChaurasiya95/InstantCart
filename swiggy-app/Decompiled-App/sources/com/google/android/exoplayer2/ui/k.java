package com.google.android.exoplayer2.ui;

import android.view.TextureView;
import android.view.View;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.o1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements m1, View.OnLayoutChangeListener, View.OnClickListener, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2 f19427a = new a2();
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerView f19428c;

    public k(PlayerView playerView) {
        this.f19428c = playerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = PlayerView.A;
        this.f19428c.g();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onCues(List list) {
        SubtitleView subtitleView = this.f19428c.f19345g;
        if (subtitleView != null) {
            subtitleView.setCues(list);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        PlayerView.a((TextureView) view, this.f19428c.y);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayWhenReadyChanged(boolean z, int i2) {
        int i3 = PlayerView.A;
        PlayerView playerView = this.f19428c;
        playerView.i();
        if (!playerView.b() || !playerView.w) {
            playerView.c(false);
            return;
        }
        j jVar = playerView.f19348j;
        if (jVar != null) {
            jVar.c();
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        int i3 = PlayerView.A;
        PlayerView playerView = this.f19428c;
        playerView.i();
        playerView.k();
        if (!playerView.b() || !playerView.w) {
            playerView.c(false);
            return;
        }
        j jVar = playerView.f19348j;
        if (jVar != null) {
            jVar.c();
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPositionDiscontinuity(n1 n1Var, n1 n1Var2, int i2) {
        j jVar;
        int i3 = PlayerView.A;
        PlayerView playerView = this.f19428c;
        if (playerView.b() && playerView.w && (jVar = playerView.f19348j) != null) {
            jVar.c();
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        View view = this.f19428c.f19341c;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onTracksInfoChanged(e2 e2Var) {
        PlayerView playerView = this.f19428c;
        o1 o1Var = playerView.f19351m;
        o1Var.getClass();
        c2 c2VarA = o1Var.A();
        if (c2VarA.p()) {
            this.b = null;
        } else {
            boolean zIsEmpty = o1Var.z().f17202a.isEmpty();
            a2 a2Var = this.f19427a;
            if (zIsEmpty) {
                Object obj = this.b;
                if (obj != null) {
                    int iB = c2VarA.b(obj);
                    if (iB != -1) {
                        if (o1Var.e0() == c2VarA.f(iB, a2Var, false).f16859c) {
                            return;
                        }
                    }
                    this.b = null;
                }
            } else {
                this.b = c2VarA.f(o1Var.L(), a2Var, true).b;
            }
        }
        playerView.l(false);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onVideoSizeChanged(com.google.android.exoplayer2.video.u uVar) {
        int i2 = PlayerView.A;
        this.f19428c.h();
    }
}
