package com.google.android.exoplayer2.ui;

import android.view.View;
import android.widget.TextView;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.o1;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements m1, x0, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f19405a;

    public g(j jVar) {
        this.f19405a = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f19405a;
        o1 o1Var = jVar.G;
        if (o1Var == null) {
            return;
        }
        if (jVar.f19413d == view) {
            o1Var.D();
            return;
        }
        if (jVar.f19412c == view) {
            o1Var.t();
            return;
        }
        if (jVar.f19416g == view) {
            if (o1Var.Z() != 4) {
                o1Var.m0();
                return;
            }
            return;
        }
        if (jVar.f19417h == view) {
            o1Var.n0();
            return;
        }
        if (jVar.f19414e == view) {
            j.b(o1Var);
            return;
        }
        if (jVar.f19415f == view) {
            o1Var.pause();
        } else if (jVar.f19418i == view) {
            o1Var.f0(com.google.android.exoplayer2.util.c.o(o1Var.h0(), jVar.N));
        } else if (jVar.f19419j == view) {
            o1Var.I(!o1Var.j0());
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onEvents(o1 o1Var, l1 l1Var) {
        boolean zB = l1Var.b(4, 5);
        j jVar = this.f19405a;
        if (zB) {
            jVar.i();
        }
        if (l1Var.b(4, 5, 7)) {
            jVar.j();
        }
        if (l1Var.a(8)) {
            jVar.k();
        }
        if (l1Var.a(9)) {
            jVar.l();
        }
        if (l1Var.b(8, 9, 11, 0, 13)) {
            jVar.h();
        }
        if (l1Var.b(11, 0)) {
            jVar.m();
        }
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubMove(y0 y0Var, long j2) {
        j jVar = this.f19405a;
        TextView textView = jVar.f19422m;
        if (textView != null) {
            textView.setText(com.google.android.exoplayer2.util.x.x(jVar.o, jVar.p, j2));
        }
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubStart(y0 y0Var, long j2) {
        j jVar = this.f19405a;
        jVar.K = true;
        TextView textView = jVar.f19422m;
        if (textView != null) {
            textView.setText(com.google.android.exoplayer2.util.x.x(jVar.o, jVar.p, j2));
        }
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubStop(y0 y0Var, long j2, boolean z) {
        o1 o1Var;
        j jVar = this.f19405a;
        int iE0 = 0;
        jVar.K = false;
        if (z || (o1Var = jVar.G) == null) {
            return;
        }
        c2 c2VarA = o1Var.A();
        if (jVar.J && !c2VarA.p()) {
            int iO = c2VarA.o();
            while (true) {
                long jO = com.google.android.exoplayer2.util.x.O(c2VarA.m(iE0, jVar.r, 0L).n);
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
        jVar.j();
    }
}
