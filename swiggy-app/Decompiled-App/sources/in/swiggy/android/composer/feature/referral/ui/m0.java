package in.swiggy.android.composer.feature.referral.ui;

import android.content.Context;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38469a = 1;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38471d;

    public /* synthetic */ m0(float f2, float f3, int i2, androidx.compose.ui.q qVar) {
        this.b = f2;
        this.f38470c = f3;
        this.f38471d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38469a;
        Object obj3 = this.f38471d;
        float f2 = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    float fC = androidx.compose.ui.unit.o.c(com.google.android.gms.dynamite.f.q0(i0Var).f44737f.b.f8385c) + f2 + 16.0f;
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(qVarE, fC + 16.0f + 24.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.contact_syn_mast_header), androidx.compose.ui.graphics.i0.b));
                    String string = context.getResources().getString(in.swiggy.android.commonsui.ui.n.refer_and_earn);
                    string.getClass();
                    TextStyle textStyle = TextStyle.HEADER5_BLACK;
                    TextColor textColor = TextColor.COLOR_BACKGROUND_PRIMARY;
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                    com.facebook.internal.x.f(string, textStyle, textColor, androidx.compose.foundation.layout.k.o(nVar, 52.0f, this.f38470c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 0, null, 0, false, null, false, i0Var, 432, 1008);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.rating.compose.screen.e.b(f2, this.f38470c, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(55));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m0(float f2, Context context, float f3) {
        this.b = f2;
        this.f38471d = context;
        this.f38470c = f3;
    }
}
