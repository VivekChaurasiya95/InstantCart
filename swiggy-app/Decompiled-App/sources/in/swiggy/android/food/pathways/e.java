package in.swiggy.android.food.pathways;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.l;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.k;
import androidx.compose.ui.unit.m;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.material.snackbar.g;
import in.swiggy.android.blpathways.j;
import in.swiggy.android.blpathways.view.AdaptiveBlPathwaysTabRow;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f50982a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f50983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f50984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f50986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f50987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.food.fragment.b f50988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ComposeView f50989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h1 f50990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h1 f50991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h1 f50992l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f50993m;
    public int n;
    public long o;
    public boolean p;
    public final androidx.databinding.b q;
    public final d r;
    public final d s;
    public final g t;

    /* JADX WARN: Type inference failed for: r1v2, types: [in.swiggy.android.food.pathways.d] */
    /* JADX WARN: Type inference failed for: r1v3, types: [in.swiggy.android.food.pathways.d] */
    public e(FrameLayout frameLayout, View view, ObservableBoolean observableBoolean, ObservableField observableField, String str, long j2, int i2, in.swiggy.android.food.fragment.b bVar) {
        frameLayout.getClass();
        view.getClass();
        observableBoolean.getClass();
        observableField.getClass();
        str.getClass();
        this.f50982a = frameLayout;
        this.b = view;
        this.f50983c = observableBoolean;
        this.f50984d = observableField;
        this.f50985e = str;
        this.f50986f = j2;
        this.f50987g = i2;
        this.f50988h = bVar;
        this.q = new androidx.databinding.b(this, 22);
        final int i3 = 0;
        this.r = new Runnable(this) { // from class: in.swiggy.android.food.pathways.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        eVar.c(true);
                        break;
                    default:
                        ObservableBoolean observableBoolean2 = eVar.f50983c;
                        ViewGroup viewGroup = eVar.f50982a;
                        if (observableBoolean2.b && !eVar.f50993m) {
                            View view2 = eVar.b;
                            int i5 = eVar.f50987g;
                            view2.getClass();
                            View viewFindViewById = view2.findViewById(j.row_pathways);
                            AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = viewFindViewById instanceof AdaptiveBlPathwaysTabRow ? (AdaptiveBlPathwaysTabRow) viewFindViewById : null;
                            View viewJ = adaptiveBlPathwaysTabRow != null ? adaptiveBlPathwaysTabRow.j(i5) : null;
                            if (viewJ != null && viewJ.isShown() && viewJ.getWidth() != 0 && viewJ.getHeight() != 0) {
                                eVar.n = 0;
                                if (eVar.f50989i != null) {
                                    eVar.e(viewJ);
                                } else {
                                    eVar.f50990j = t.p(new k(eVar.b(viewJ)));
                                    int width = viewJ.getWidth();
                                    eVar.f50991k = t.p(new m((((long) viewJ.getHeight()) & 4294967295L) | (((long) width) << 32)));
                                    eVar.f50992l = t.p(Boolean.valueOf(Intrinsics.e(eVar.f50984d.e(), Boolean.TRUE)));
                                    Context context = viewGroup.getContext();
                                    context.getClass();
                                    ComposeView composeView = new ComposeView(context, null, 0, 6, null);
                                    composeView.setViewCompositionStrategy(n2.f8101a);
                                    composeView.setContent(new f(new in.swiggy.android.dls.compose.filterchip.c(eVar, 19), true, -1801795604));
                                    eVar.f50989i = composeView;
                                    viewGroup.setVisibility(0);
                                    viewGroup.addView(eVar.f50989i, new ViewGroup.LayoutParams(-1, -1));
                                    eVar.o = SystemClock.elapsedRealtime();
                                    d dVar = eVar.r;
                                    viewGroup.removeCallbacks(dVar);
                                    viewGroup.postDelayed(dVar, eVar.f50986f);
                                    viewGroup.postOnAnimation(eVar.t);
                                }
                                break;
                            } else {
                                int i6 = eVar.n;
                                if (i6 < 5) {
                                    eVar.n = i6 + 1;
                                    viewGroup.postDelayed(eVar.s, 16L);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        final int i4 = 1;
        this.s = new Runnable(this) { // from class: in.swiggy.android.food.pathways.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        eVar.c(true);
                        break;
                    default:
                        ObservableBoolean observableBoolean2 = eVar.f50983c;
                        ViewGroup viewGroup = eVar.f50982a;
                        if (observableBoolean2.b && !eVar.f50993m) {
                            View view2 = eVar.b;
                            int i6 = eVar.f50987g;
                            view2.getClass();
                            View viewFindViewById = view2.findViewById(j.row_pathways);
                            AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = viewFindViewById instanceof AdaptiveBlPathwaysTabRow ? (AdaptiveBlPathwaysTabRow) viewFindViewById : null;
                            View viewJ = adaptiveBlPathwaysTabRow != null ? adaptiveBlPathwaysTabRow.j(i6) : null;
                            if (viewJ != null && viewJ.isShown() && viewJ.getWidth() != 0 && viewJ.getHeight() != 0) {
                                eVar.n = 0;
                                if (eVar.f50989i != null) {
                                    eVar.e(viewJ);
                                } else {
                                    eVar.f50990j = t.p(new k(eVar.b(viewJ)));
                                    int width = viewJ.getWidth();
                                    eVar.f50991k = t.p(new m((((long) viewJ.getHeight()) & 4294967295L) | (((long) width) << 32)));
                                    eVar.f50992l = t.p(Boolean.valueOf(Intrinsics.e(eVar.f50984d.e(), Boolean.TRUE)));
                                    Context context = viewGroup.getContext();
                                    context.getClass();
                                    ComposeView composeView = new ComposeView(context, null, 0, 6, null);
                                    composeView.setViewCompositionStrategy(n2.f8101a);
                                    composeView.setContent(new f(new in.swiggy.android.dls.compose.filterchip.c(eVar, 19), true, -1801795604));
                                    eVar.f50989i = composeView;
                                    viewGroup.setVisibility(0);
                                    viewGroup.addView(eVar.f50989i, new ViewGroup.LayoutParams(-1, -1));
                                    eVar.o = SystemClock.elapsedRealtime();
                                    d dVar = eVar.r;
                                    viewGroup.removeCallbacks(dVar);
                                    viewGroup.postDelayed(dVar, eVar.f50986f);
                                    viewGroup.postOnAnimation(eVar.t);
                                }
                                break;
                            } else {
                                int i7 = eVar.n;
                                if (i7 < 5) {
                                    eVar.n = i7 + 1;
                                    viewGroup.postDelayed(eVar.s, 16L);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.t = new g(this, 8);
    }

    public final void a(long j2, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1993717168);
        int i3 = (i0Var.f(j2) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new androidx.compose.foundation.text.c(j2, 15);
                i0Var.t0(objU);
            }
            r.a(h.b(qVar, (Function1) objU), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.b(this, j2, qVar, i2, 5);
        }
    }

    public final long b(View view) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        this.f50982a.getLocationInWindow(iArr);
        view.getLocationInWindow(iArr2);
        return (((long) (iArr2[0] - iArr[0])) << 32) | (((long) (iArr2[1] - iArr[1])) & 4294967295L);
    }

    public final void c(boolean z) {
        if (!this.p && this.f50989i != null) {
            this.p = true;
            this.f50988h.invoke(Boolean.valueOf(z), Long.valueOf(SystemClock.elapsedRealtime() - this.o));
        }
        this.f50993m = true;
        d dVar = this.s;
        ViewGroup viewGroup = this.f50982a;
        viewGroup.removeCallbacks(dVar);
        viewGroup.removeCallbacks(this.t);
        viewGroup.removeCallbacks(this.r);
        ComposeView composeView = this.f50989i;
        if (composeView != null) {
            composeView.e();
            viewGroup.removeView(composeView);
        }
        this.f50989i = null;
        this.f50990j = null;
        this.f50991k = null;
        this.f50992l = null;
        viewGroup.setVisibility(8);
    }

    public final void d() {
        this.f50993m = true;
        ObservableBoolean observableBoolean = this.f50983c;
        androidx.databinding.b bVar = this.q;
        observableBoolean.y3(bVar);
        this.f50984d.y3(bVar);
        d dVar = this.s;
        ViewGroup viewGroup = this.f50982a;
        viewGroup.removeCallbacks(dVar);
        viewGroup.removeCallbacks(this.t);
        viewGroup.removeCallbacks(this.r);
        ComposeView composeView = this.f50989i;
        if (composeView != null) {
            composeView.e();
            viewGroup.removeView(composeView);
        }
        this.f50989i = null;
        this.f50990j = null;
        this.f50991k = null;
        this.f50992l = null;
        viewGroup.setVisibility(8);
    }

    public final void e(View view) {
        if (this.f50989i == null || view == null || !view.isShown()) {
            return;
        }
        long jB = b(view);
        h1 h1Var = this.f50990j;
        if (h1Var != null) {
            ((w2) h1Var).setValue(new k(jB));
        }
        h1 h1Var2 = this.f50991k;
        if (h1Var2 != null) {
            w2 w2Var = (w2) h1Var2;
            w2Var.setValue(new m((((long) view.getWidth()) << 32) | (((long) view.getHeight()) & 4294967295L)));
        }
    }
}
