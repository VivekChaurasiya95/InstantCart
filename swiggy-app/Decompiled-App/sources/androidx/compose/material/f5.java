package androidx.compose.material;

import android.view.View;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f5 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5596a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5601g;

    public /* synthetic */ f5(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f5596a = i2;
        this.f5597c = obj;
        this.b = z;
        this.f5598d = obj2;
        this.f5599e = obj3;
        this.f5600f = obj4;
        this.f5601g = obj5;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f5596a;
        Object obj4 = this.f5601g;
        Object obj5 = this.f5600f;
        Object obj6 = this.f5599e;
        Object obj7 = this.f5598d;
        Object obj8 = this.f5597c;
        switch (i2) {
            case 0:
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj8;
                androidx.compose.ui.graphics.a aVar = (androidx.compose.ui.graphics.a) obj7;
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj6;
                androidx.compose.ui.graphics.z0 z0Var = (androidx.compose.ui.graphics.z0) obj5;
                r0 r0Var = (r0) obj4;
                Function2 function2 = (Function2) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).i(function2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    x4.f6075a.c(yVar.f8540a.b, function2, this.b, aVar, lVar, z0Var, r0Var, null, i0Var, (iIntValue << 3) & 112);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                View view = (View) obj8;
                ArrayList arrayList = (ArrayList) obj7;
                kotlinx.coroutines.flow.c0 c0Var = (kotlinx.coroutines.flow.c0) obj6;
                Function0 function0 = (Function0) obj5;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.g(androidx.compose.ui.n.b, 36.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(mVar2, in.swiggy.android.composer.a.fab_account_bpo), androidx.compose.foundation.shape.g.b(32.0f));
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                boolean zI = i0Var2.i(view);
                boolean z = this.b;
                boolean zH = i0Var2.h(z) | zI | i0Var2.i(arrayList) | i0Var2.i(c0Var) | i0Var2.g(function0);
                Object objU = i0Var2.U();
                if (zH || objU == androidx.compose.runtime.l.f6605a) {
                    in.swiggy.android.commonsui.view.video.a aVar2 = new in.swiggy.android.commonsui.view.video.a(view, z, arrayList, c0Var, function0, h1Var);
                    i0Var2.t0(aVar2);
                    objU = aVar2;
                }
                androidx.compose.ui.q qVarF = in.swiggy.android.widgetlist.menufooter.di.a.F(qVarD, (Function0) objU);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarF);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                com.facebook.appevents.internal.e.e(ThemeColorMode.Light, in.swiggy.android.accounts.components.ui.screen.v.f29574a, i0Var2, 54);
                i0Var2.s(true);
                break;
        }
        return Unit.f87273a;
    }
}
