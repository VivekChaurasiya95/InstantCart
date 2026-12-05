package com.google.android.exoplayer2.ui;

import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.o1;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements m1, x0, View.OnClickListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f19401a;

    public d0(o0 o0Var) {
        this.f19401a = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o0 o0Var = this.f19401a;
        t0 t0Var = o0Var.c0;
        o1 o1Var = o0Var.K;
        if (o1Var == null) {
            return;
        }
        t0Var.g();
        if (o0Var.f19436d == view) {
            o1Var.D();
            return;
        }
        if (o0Var.f19435c == view) {
            o1Var.t();
            return;
        }
        if (o0Var.f19438f == view) {
            if (o1Var.Z() != 4) {
                o1Var.m0();
                return;
            }
            return;
        }
        if (o0Var.f19439g == view) {
            o1Var.n0();
            return;
        }
        if (o0Var.f19437e == view) {
            int iZ = o1Var.Z();
            if (iZ != 1 && iZ != 4 && o1Var.H()) {
                o1Var.pause();
                return;
            }
            int iZ2 = o1Var.Z();
            if (iZ2 == 1) {
                o1Var.b();
            } else if (iZ2 == 4) {
                o1Var.F(o1Var.e0(), -9223372036854775807L);
            }
            o1Var.d0();
            return;
        }
        if (o0Var.f19442j == view) {
            o1Var.f0(com.google.android.exoplayer2.util.c.o(o1Var.h0(), o0Var.R));
            return;
        }
        if (o0Var.f19443k == view) {
            o1Var.I(!o1Var.j0());
            return;
        }
        if (o0Var.V1 == view) {
            t0Var.f();
            o0Var.c(o0Var.C0);
            return;
        }
        if (o0Var.W1 == view) {
            t0Var.f();
            o0Var.c(o0Var.c1);
        } else if (o0Var.X1 == view) {
            t0Var.f();
            o0Var.c(o0Var.y1);
        } else if (o0Var.C1 == view) {
            t0Var.f();
            o0Var.c(o0Var.x1);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        o0 o0Var = this.f19401a;
        if (o0Var.g1) {
            o0Var.c0.g();
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onEvents(o1 o1Var, l1 l1Var) {
        boolean zB = l1Var.b(4, 5);
        o0 o0Var = this.f19401a;
        if (zB) {
            o0Var.k();
        }
        if (l1Var.b(4, 5, 7)) {
            o0Var.m();
        }
        if (l1Var.a(8)) {
            o0Var.n();
        }
        if (l1Var.a(9)) {
            o0Var.p();
        }
        if (l1Var.b(8, 9, 11, 0, 16, 17, 13)) {
            o0Var.j();
        }
        if (l1Var.b(11, 0)) {
            o0Var.q();
        }
        if (l1Var.a(12)) {
            o0Var.l();
        }
        if (l1Var.a(2)) {
            o0Var.r();
        }
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubMove(y0 y0Var, long j2) {
        o0 o0Var = this.f19401a;
        TextView textView = o0Var.n;
        if (textView != null) {
            textView.setText(com.google.android.exoplayer2.util.x.x(o0Var.p, o0Var.q, j2));
        }
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubStart(y0 y0Var, long j2) {
        o0 o0Var = this.f19401a;
        o0Var.O = true;
        TextView textView = o0Var.n;
        if (textView != null) {
            textView.setText(com.google.android.exoplayer2.util.x.x(o0Var.p, o0Var.q, j2));
        }
        o0Var.c0.f();
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubStop(y0 y0Var, long j2, boolean z) {
        o1 o1Var;
        o0 o0Var = this.f19401a;
        int iE0 = 0;
        o0Var.O = false;
        if (!z && (o1Var = o0Var.K) != null) {
            c2 c2VarA = o1Var.A();
            if (o0Var.N && !c2VarA.p()) {
                int iO = c2VarA.o();
                while (true) {
                    long jO = com.google.android.exoplayer2.util.x.O(c2VarA.m(iE0, o0Var.s, 0L).n);
                    if (j2 < jO) {
                        break;
                    }
                    if (iE0 == iO - 1) {
                        j2 = jO;
                        break;
                    } else {
                        j2 -= jO;
                        iE0++;
                    }
                }
            } else {
                iE0 = o1Var.e0();
            }
            o1Var.F(iE0, j2);
            o0Var.m();
        }
        o0Var.c0.g();
    }
}
