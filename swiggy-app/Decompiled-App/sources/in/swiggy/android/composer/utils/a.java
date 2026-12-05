package in.swiggy.android.composer.utils;

import android.text.Spanned;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.style.k;
import androidx.compose.ui.unit.g;
import in.swiggy.android.compose.search.result.filters.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final void a(d0 d0Var, Function1 function1, m mVar, int i2) {
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-851145027);
        int i3 = (i0Var.g(d0Var) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            h1 h1VarW = t.w(function1, i0Var);
            boolean zG = i0Var.g(h1VarW) | ((i3 & 14) == 4);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new AnalyticsEventListenerKt$AnalyticsEventListener$1$1(d0Var, h1VarW, null);
                i0Var.t0(objU);
            }
            j.g(i0Var, d0Var, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(d0Var, function1, i2, 26);
        }
    }

    public static final float b(float f2) {
        float f3 = f2 - 3.0f;
        return g.b(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) >= 0 ? f3 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final q c(q qVar, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.ui.j.a(qVar, t1.a(), new e0(4, function0));
    }

    public static final q d(q qVar, String str) {
        qVar.getClass();
        return h2.g(r.b(qVar, false, new in.swiggy.android.composer.feature.remindNudge.c(24)), str);
    }

    public static final h e(boolean z, Spanned spanned) {
        spanned.getClass();
        androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
        dVar.c(spanned.toString());
        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
        spans.getClass();
        for (Object obj : spans) {
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (z) {
                dVar.a(new s0(0L, 0L, androidx.compose.ui.text.font.t.f8452f, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531), spanStart, spanEnd);
            }
            if (obj instanceof StrikethroughSpan) {
                dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, k.f8661d, null, 61439), spanStart, spanEnd);
            } else if (obj instanceof StyleSpan) {
                int style = ((StyleSpan) obj).getStyle();
                if (style == 1) {
                    dVar.a(new s0(0L, 0L, androidx.compose.ui.text.font.t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531), spanStart, spanEnd);
                } else if (style == 2) {
                    dVar.a(new s0(0L, 0L, null, new p(1), null, null, null, 0L, null, null, null, 0L, null, null, 65527), spanStart, spanEnd);
                } else if (style == 3) {
                    dVar.a(new s0(0L, 0L, androidx.compose.ui.text.font.t.f8456j, new p(1), null, null, null, 0L, null, null, null, 0L, null, null, 65523), spanStart, spanEnd);
                }
            } else if (obj instanceof UnderlineSpan) {
                dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, k.f8660c, null, 61439), spanStart, spanEnd);
            }
        }
        return dVar.j();
    }
}
