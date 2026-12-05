package in.swiggy.android.compose.icontext;

import androidx.compose.foundation.text.t0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.h0;
import com.facebook.appevents.cloudbridge.c;
import com.facebook.appevents.internal.e;
import com.google.android.gms.dynamite.f;
import in.swiggy.android.commonsui.ui.i;
import in.swiggy.android.commonsui.view.IconTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f33133a = c.a(e.b(i.swiggy_icon_font, null, 14));

    public static final void a(final int i2, final long j2, final q qVar, long j3, androidx.compose.runtime.m mVar, final int i3) {
        final long j4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-769251127);
        int i4 = i3 | (i0Var.e(i2) ? 4 : 2) | 3072;
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            long jO0 = f.o0(14);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.commonsui.ui.arch.b(4);
                i0Var.t0(objU);
            }
            q qVarA = r.a(qVar, (Function1) objU);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarA);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            t0.b(IconTextView.r(i2), null, new b1(j2, jO0, null, null, f33133a, 0L, 0L, null, null, 3, jO0, new h0(false), null, 0, 16089052), null, 0, false, 0, 0, null, i0Var, 0, 1018);
            i0Var.s(true);
            j4 = jO0;
        } else {
            i0Var.c0();
            j4 = j3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i2, j2, qVar, j4, i3) { // from class: in.swiggy.android.compose.icontext.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f33130a;
                public final /* synthetic */ long b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q f33131c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f33132d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(25009);
                    b.a(this.f33130a, this.b, this.f33131c, this.f33132d, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
