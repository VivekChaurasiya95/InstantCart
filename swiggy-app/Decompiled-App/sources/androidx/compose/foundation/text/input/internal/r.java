package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.x0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4813a;
    public final n b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y f4821j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x0 f4822k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.ui.text.input.r f4823l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.compose.ui.geometry.c f4824m;
    public androidx.compose.ui.geometry.c n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4814c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = n0.a();
    public final Matrix q = new Matrix();

    public r(Function1 function1, n nVar) {
        this.f4813a = function1;
        this.b = nVar;
    }

    public final void a() {
        n nVar = this.b;
        InputMethodManager inputMethodManagerB = nVar.b();
        View view = (View) nVar.b;
        if (!inputMethodManagerB.isActive(view) || this.f4821j == null || this.f4823l == null || this.f4822k == null || this.f4824m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        n0.d(fArr);
        c0 c0Var = (c0) ((w2) ((AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1) this.f4813a).b.r).getValue();
        if (c0Var != null) {
            if (!c0Var.f()) {
                c0Var = null;
            }
            if (c0Var != null) {
                c0Var.F(fArr);
            }
        }
        androidx.compose.ui.geometry.c cVar = this.n;
        cVar.getClass();
        float f2 = -cVar.f6993a;
        androidx.compose.ui.geometry.c cVar2 = this.n;
        cVar2.getClass();
        n0.f(fArr, f2, -cVar2.b);
        Matrix matrix = this.q;
        i0.m(matrix, fArr);
        y yVar = this.f4821j;
        yVar.getClass();
        long j2 = yVar.b;
        androidx.compose.ui.text.input.r rVar = this.f4823l;
        rVar.getClass();
        x0 x0Var = this.f4822k;
        x0Var.getClass();
        androidx.compose.ui.geometry.c cVar3 = this.f4824m;
        cVar3.getClass();
        androidx.compose.ui.geometry.c cVar4 = this.n;
        cVar4.getClass();
        boolean z = this.f4817f;
        boolean z2 = this.f4818g;
        boolean z3 = this.f4819h;
        boolean z4 = this.f4820i;
        CursorAnchorInfo.Builder builder = this.o;
        builder.reset();
        builder.setMatrix(matrix);
        a1 a1Var = yVar.f8541c;
        int iF = a1.f(j2);
        builder.setSelectionRange(iF, a1.e(j2));
        if (z && iF >= 0) {
            int iB = rVar.b(iF);
            androidx.compose.ui.geometry.c cVarC = x0Var.c(iB);
            float fC = kotlin.ranges.r.c(cVarC.f6993a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (x0Var.f8701c >> 32));
            boolean zT = com.google.android.gms.dynamite.f.T(cVar3, fC, cVarC.b);
            boolean zT2 = com.google.android.gms.dynamite.f.T(cVar3, fC, cVarC.f6995d);
            boolean z5 = x0Var.a(iB) == ResolvedTextDirection.Rtl;
            int i2 = (zT || zT2) ? 1 : 0;
            if (!zT || !zT2) {
                i2 |= 2;
            }
            if (z5) {
                i2 |= 4;
            }
            int i3 = i2;
            float f3 = cVarC.b;
            float f4 = cVarC.f6995d;
            builder.setInsertionMarkerLocation(fC, f3, f4, f4, i3);
        }
        if (z2) {
            int iF2 = a1Var != null ? a1.f(a1Var.f8309a) : -1;
            int iE = a1Var != null ? a1.e(a1Var.f8309a) : -1;
            if (iF2 >= 0 && iF2 < iE) {
                builder.setComposingText(iF2, yVar.f8540a.b.subSequence(iF2, iE));
                int iB2 = rVar.b(iF2);
                int iB3 = rVar.b(iE);
                float[] fArr2 = new float[(iB3 - iB2) * 4];
                x0Var.b.a(com.facebook.appevents.j.e(iB2, iB3), fArr2);
                int i4 = iF2;
                while (i4 < iE) {
                    int iB4 = rVar.b(i4);
                    int i5 = (iB4 - iB2) * 4;
                    float f5 = fArr2[i5];
                    int i6 = iE;
                    float f6 = fArr2[i5 + 1];
                    int i7 = iB2;
                    float f7 = fArr2[i5 + 2];
                    float f8 = fArr2[i5 + 3];
                    int i8 = i4;
                    int i9 = (cVar3.f6993a < f7 ? 1 : 0) & (f5 < cVar3.f6994c ? 1 : 0) & (cVar3.b < f8 ? 1 : 0) & (f6 < cVar3.f6995d ? 1 : 0);
                    if (!com.google.android.gms.dynamite.f.T(cVar3, f5, f6) || !com.google.android.gms.dynamite.f.T(cVar3, f7, f8)) {
                        i9 |= 2;
                    }
                    if (x0Var.a(iB4) == ResolvedTextDirection.Rtl) {
                        i9 |= 4;
                    }
                    builder.addCharacterBounds(i8, f5, f6, f7, f8, i9);
                    i4 = i8 + 1;
                    iE = i6;
                    iB2 = i7;
                }
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && z3) {
            h.d(builder, cVar4);
        }
        if (i10 >= 34 && z4) {
            i.a(builder, x0Var, cVar3);
        }
        nVar.b().updateCursorAnchorInfo(view, builder.build());
        this.f4816e = false;
    }
}
