package in.swiggy.android.composer.feature.appBlocking.ui;

import android.content.Context;
import androidx.compose.animation.graphics.res.e;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.renderer.compose.view.k;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;
import in.swiggy.android.dls.bottomhalfcards.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f37809a = new f(new yf(10), false, 1167276678);

    static {
        new f(new e(4), false, -1999406600);
    }

    public static final void a(y2 y2Var, Function1 function1, Function1 function2, Function0 function0, Function0 function3, m mVar, int i2) {
        y2Var.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1162090655);
        int i3 = i2 | (i0Var.g(y2Var) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            h.a(null, 0.9f, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, false, com.facebook.appevents.c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)), g.d(1769015195, new a(y2Var, function0, function2, function1, function3), i0Var), i0Var, 100663344, 125);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(y2Var, function1, function2, function0, function3, i2, 7);
        }
    }

    public static final void b(ClonedAppScreenState clonedAppScreenState, Function0 function0, m mVar, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        boolean z;
        clonedAppScreenState.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1060019859);
        int i7 = i2 | (i0Var.e(clonedAppScreenState.ordinal()) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i7 & 1, (i7 & 19) != 18)) {
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(38.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i8 = d.f37810a[clonedAppScreenState.ordinal()];
            if (i8 == 1) {
                i4 = in.swiggy.android.composer.c.ic_app_block_submitted;
                i5 = in.swiggy.android.composer.d.response_submitted;
                i6 = in.swiggy.android.composer.d.response_submitted_message;
                str = "Request Submitted";
            } else if (i8 != 2) {
                i4 = in.swiggy.android.composer.c.ic_app_block_failed;
                i5 = in.swiggy.android.composer.d.response_failed;
                i6 = in.swiggy.android.composer.d.response_failed_message;
                str = "Failed to submit response";
            } else {
                i4 = in.swiggy.android.composer.c.ic_app_block_rejected;
                i5 = in.swiggy.android.composer.d.response_rejected;
                i6 = in.swiggy.android.composer.d.response_rejected_message;
                str = "Request Rejected";
            }
            p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var, 0), str, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 392, 120);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, i5), androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, 1, nVar), com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).f44734c, i0Var), false, i0Var, 48, 0, 196088);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, i6), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 36.0f, 7), com.google.android.gms.dynamite.f.b0(i0Var).M1(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).o, i0Var), false, i0Var, 48, 0, 196088);
            i0Var = i0Var;
            if (clonedAppScreenState == ClonedAppScreenState.SCREEN_RESPONSE_FAILED) {
                i0Var.j0(642969704);
                q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 25.0f, 7);
                boolean z2 = (i7 & 112) == 32;
                Object objU = i0Var.U();
                if (z2 || objU == l.f6605a) {
                    objU = new in.swiggy.android.accounts.components.ui.screen.d(22, function0);
                    i0Var.t0(objU);
                }
                i3 = 6;
                in.swiggy.android.instamart_widgets.di.a.b(6, i0Var, p.k(qVarO, false, null, null, null, (Function0) objU, 15), "Retry");
                z = false;
            } else {
                z = false;
                i3 = 6;
                i0Var.j0(639611071);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i3 = 6;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(clonedAppScreenState, function0, i2, i3);
        }
    }
}
