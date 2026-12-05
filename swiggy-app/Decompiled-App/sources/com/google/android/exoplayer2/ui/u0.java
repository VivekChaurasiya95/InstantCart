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
public final class u0 implements m1, View.OnLayoutChangeListener, View.OnClickListener, n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2 f19463a = new a2();
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StyledPlayerView f19464c;

    public u0(StyledPlayerView styledPlayerView) {
        this.f19464c = styledPlayerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = StyledPlayerView.A;
        this.f19464c.g();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onCues(List list) {
        SubtitleView subtitleView = this.f19464c.f19357g;
        if (subtitleView != null) {
            subtitleView.setCues(list);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        StyledPlayerView.a((TextureView) view, this.f19464c.y);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayWhenReadyChanged(boolean z, int i2) {
        int i3 = StyledPlayerView.A;
        StyledPlayerView styledPlayerView = this.f19464c;
        styledPlayerView.i();
        if (!styledPlayerView.b() || !styledPlayerView.w) {
            styledPlayerView.c(false);
            return;
        }
        o0 o0Var = styledPlayerView.f19360j;
        if (o0Var != null) {
            o0Var.e();
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        int i3 = StyledPlayerView.A;
        StyledPlayerView styledPlayerView = this.f19464c;
        styledPlayerView.i();
        styledPlayerView.k();
        if (!styledPlayerView.b() || !styledPlayerView.w) {
            styledPlayerView.c(false);
            return;
        }
        o0 o0Var = styledPlayerView.f19360j;
        if (o0Var != null) {
            o0Var.e();
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPositionDiscontinuity(n1 n1Var, n1 n1Var2, int i2) {
        o0 o0Var;
        int i3 = StyledPlayerView.A;
        StyledPlayerView styledPlayerView = this.f19464c;
        if (styledPlayerView.b() && styledPlayerView.w && (o0Var = styledPlayerView.f19360j) != null) {
            o0Var.e();
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        View view = this.f19464c.f19353c;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onTracksInfoChanged(e2 e2Var) {
        StyledPlayerView styledPlayerView = this.f19464c;
        o1 o1Var = styledPlayerView.f19363m;
        o1Var.getClass();
        c2 c2VarA = o1Var.A();
        if (c2VarA.p()) {
            this.b = null;
        } else {
            boolean zIsEmpty = o1Var.z().f17202a.isEmpty();
            a2 a2Var = this.f19463a;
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
        styledPlayerView.l(false);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onVideoSizeChanged(com.google.android.exoplayer2.video.u uVar) {
        int i2 = StyledPlayerView.A;
        this.f19464c.h();
    }
}
