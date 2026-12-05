package in.swiggy.android.dls.compose.textview;

import androidx.compose.material.q5;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.text.b1;
import com.facebook.internal.x;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f44623a;
    public final /* synthetic */ TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f44624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f44625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f44626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f44627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.style.k f44628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.style.j f44629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f44630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f44631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f44632k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f44633l;

    public l(androidx.compose.ui.q qVar, TextStyleV2 textStyleV2, boolean z, b1 b1Var, boolean z2, String str, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.text.style.j jVar, int i2, int i3, Function1 function1, h1 h1Var) {
        this.f44623a = qVar;
        this.b = textStyleV2;
        this.f44624c = z;
        this.f44625d = b1Var;
        this.f44626e = z2;
        this.f44627f = str;
        this.f44628g = kVar;
        this.f44629h = jVar;
        this.f44630i = i2;
        this.f44631j = i3;
        this.f44632k = function1;
        this.f44633l = h1Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        i0 i0Var;
        Object objU;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var2 = (i0) mVar;
            if (i0Var2.I()) {
                i0Var2.c0();
            } else {
                androidx.compose.ui.q qVar = this.f44623a;
                TextStyleV2 textStyleV2 = this.b;
                boolean z = this.f44624c;
                androidx.compose.ui.q qVarM = x.m(qVar, textStyleV2, z);
                i0Var = (i0) mVar;
                i0Var.j0(5004770);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.dls.compose.filterchip.dropdown.k(2, this.f44633l);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                q5.b(this.f44627f, f0.h(qVarM, (Function1) objU), 0L, 0L, null, null, 0L, this.f44628g, this.f44629h, 0L, this.f44630i, false, this.f44631j, 0, this.f44632k, x.P(this.f44625d, this.f44626e, z, i0Var, 0), i0Var, 0, 0, 21756);
            }
        } else {
            androidx.compose.ui.q qVar2 = this.f44623a;
            TextStyleV2 textStyleV3 = this.b;
            boolean z2 = this.f44624c;
            androidx.compose.ui.q qVarM2 = x.m(qVar2, textStyleV3, z2);
            i0Var = (i0) mVar;
            i0Var.j0(5004770);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.dls.compose.filterchip.dropdown.k(2, this.f44633l);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            q5.b(this.f44627f, f0.h(qVarM2, (Function1) objU), 0L, 0L, null, null, 0L, this.f44628g, this.f44629h, 0L, this.f44630i, false, this.f44631j, 0, this.f44632k, x.P(this.f44625d, this.f44626e, z2, i0Var, 0), i0Var, 0, 0, 21756);
        }
        return Unit.f87273a;
    }
}
