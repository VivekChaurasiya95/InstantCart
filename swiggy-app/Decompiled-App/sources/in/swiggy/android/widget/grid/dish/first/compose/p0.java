package in.swiggy.android.widget.grid.dish.first.compose;

import androidx.compose.foundation.layout.n2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72312a = 0;
    public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f72313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f72314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f72315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f72316f;

    public /* synthetic */ p0(in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2) {
        this.b = c0Var;
        this.f72316f = qVar;
        this.f72313c = function0;
        this.f72314d = function1;
        this.f72315e = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f72312a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var = this.b;
                    boolean z = c0Var.s;
                    androidx.compose.ui.q qVar = this.f72316f;
                    if (z) {
                        i0Var.j0(1732541925);
                        androidx.compose.ui.q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 4.0f, 3), 96.0f), 32.0f);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
                        androidx.compose.ui.node.g.N0.getClass();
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
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.toing.componentkit.b.toing_ck_unavailable_button_background, i0Var, 0), null, n2.f3607c, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        String str = c0Var.t;
                        if (str == null) {
                            str = "";
                        }
                        com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_ADD_BUTTON, androidx.compose.foundation.layout.k.l(androidx.compose.ui.n.b, 4.0f, 2.0f), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8064);
                        i0Var.s(true);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1708039184);
                        i0Var.s(false);
                        in.swiggy.android.dish.dishviewmodels.s.c(((Number) FlowExtKt.collectAsStateWithLifecycle(c0Var.u, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()).intValue(), this.f72313c, this.f72314d, this.f72315e, androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 5.0f, 3), new in.swiggy.android.dls.addbutton.s(in.swiggy.android.dls.addbutton.t.f43984c), null, ThemeType.TOING, null, null, null, null, null, null, i0Var, 12582912, 16192);
                    }
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                s0.b(this.b, this.f72313c, this.f72314d, this.f72315e, this.f72316f, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ p0(in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, Function0 function0, Function0 function1, Function0 function2, androidx.compose.ui.q qVar, int i2) {
        this.b = c0Var;
        this.f72313c = function0;
        this.f72314d = function1;
        this.f72315e = function2;
        this.f72316f = qVar;
    }
}
