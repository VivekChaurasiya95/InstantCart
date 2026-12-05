package coil3.compose.internal;

import android.content.Context;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;
import androidx.lifecycle.Lifecycle;
import coil3.compose.l;
import coil3.compose.q;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f13504a = androidx.compose.ui.unit.c.b(0, 0, 0, 0, 5);
    public static final /* synthetic */ int b = 0;

    public static final l a(m mVar) {
        i0 i0Var = (i0) mVar;
        if (!((Boolean) i0Var.k(u1.f8147a)).booleanValue()) {
            i0Var.j0(2019088453);
            i0Var.s(false);
            return null;
        }
        i0Var.j0(2019030948);
        l lVar = (l) i0Var.k(q.f13520a);
        i0Var.s(false);
        return lVar;
    }

    public static final coil3.request.f b(String str, m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1319639034);
        i0Var.j0(1530915130);
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        boolean zG = i0Var.g(context) | i0Var.g(str);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            coil3.request.c cVar = new coil3.request.c(context);
            cVar.f13776c = str;
            objU = cVar.a();
            i0Var.t0(objU);
        }
        coil3.request.f fVar = (coil3.request.f) objU;
        i0Var.s(false);
        i0Var.s(false);
        return fVar;
    }

    public static final long c(long j2) {
        int iB = kotlin.math.c.b(Float.intBitsToFloat((int) (j2 >> 32)));
        return (((long) kotlin.math.c.b(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iB) << 32);
    }

    public static void d(String str) {
        throw new IllegalArgumentException(w.n("Unsupported type: ", str, ". ", w.D("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }

    public static final void e(coil3.request.f fVar) {
        Object obj = fVar.b;
        if (obj instanceof coil3.request.c) {
            com.google.gson.internal.c.t("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
            return;
        }
        if (obj instanceof androidx.compose.ui.graphics.i) {
            d("ImageBitmap");
            throw null;
        }
        if (obj instanceof androidx.compose.ui.graphics.vector.f) {
            d("ImageVector");
            throw null;
        }
        if (obj instanceof androidx.compose.ui.graphics.painter.c) {
            d(ComposeSessionReplayConstants.PainterClassNames.PAINTER);
            throw null;
        }
        if (fVar.f13808c != null) {
            com.google.gson.internal.c.t("request.target must be null.");
        } else {
            if (((Lifecycle) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.h.f13825e)) == null) {
                return;
            }
            com.google.gson.internal.c.t("request.lifecycle must be null.");
        }
    }
}
