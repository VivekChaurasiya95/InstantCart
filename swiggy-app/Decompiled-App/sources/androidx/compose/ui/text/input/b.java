package androidx.compose.ui.text.input;

import android.graphics.Matrix;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.text.x0;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.u f8477a;
    public final k b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y f8485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x0 f8486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r f8487l;
    public androidx.compose.ui.geometry.c n;
    public androidx.compose.ui.geometry.c o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8478c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Function1 f8488m = CursorAnchorInfoController$textFieldToRootTransform$1.b;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = n0.a();
    public final Matrix r = new Matrix();

    public b(androidx.compose.ui.platform.u uVar, k kVar) {
        this.f8477a = uVar;
        this.b = kVar;
    }

    public final void a() {
        k kVar = this.b;
        Lazy lazy = kVar.b;
        InputMethodManager inputMethodManager = (InputMethodManager) lazy.getF87262a();
        View view = kVar.f8520a;
        if (inputMethodManager.isActive(view)) {
            Function1 function1 = this.f8488m;
            float[] fArr = this.q;
            function1.invoke(new n0(fArr));
            this.f8477a.s(fArr);
            Matrix matrix = this.r;
            i0.m(matrix, fArr);
            y yVar = this.f8485j;
            yVar.getClass();
            r rVar = this.f8487l;
            rVar.getClass();
            x0 x0Var = this.f8486k;
            x0Var.getClass();
            androidx.compose.ui.geometry.c cVar = this.n;
            cVar.getClass();
            androidx.compose.ui.geometry.c cVar2 = this.o;
            cVar2.getClass();
            ((InputMethodManager) lazy.getF87262a()).updateCursorAnchorInfo(view, in.swiggy.android.menu.header.s.f(this.p, yVar, rVar, x0Var, matrix, cVar, cVar2, this.f8481f, this.f8482g, this.f8483h, this.f8484i));
            this.f8480e = false;
        }
    }
}
