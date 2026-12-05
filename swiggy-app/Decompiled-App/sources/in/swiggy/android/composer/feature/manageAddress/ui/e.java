package in.swiggy.android.composer.feature.manageAddress.ui;

import androidx.compose.foundation.layout.j2;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import in.swiggy.android.dls.compose.theme.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38007a;
    public final /* synthetic */ in.swiggy.android.composer.feature.manageAddress.state.c b;

    public /* synthetic */ e(in.swiggy.android.composer.feature.manageAddress.state.c cVar, int i2) {
        this.f38007a = 4;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38007a;
        w0 w0Var = l.f6605a;
        n nVar = n.b;
        boolean z = false;
        final in.swiggy.android.composer.feature.manageAddress.state.c cVar = this.b;
        final int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q qVarG = f0.g(nVar, "delete_adrress_dialog_postive_button");
                    boolean zG = i0Var.g(cVar);
                    Object objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = new d(cVar, 2);
                        i0Var.t0(objU);
                    }
                    androidx.compose.material.l.i((Function0) objU, qVarG, null, androidx.compose.runtime.internal.g.d(-363858236, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.manageAddress.ui.f
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            int i4 = i3;
                            in.swiggy.android.composer.feature.manageAddress.state.c cVar2 = cVar;
                            switch (i4) {
                                case 0:
                                    m mVar2 = (m) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    ((j2) obj3).getClass();
                                    i0 i0Var2 = (i0) mVar2;
                                    if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        String str = cVar2.f37981d;
                                        i0Var2.j0(468356887);
                                        w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var2.s(false);
                                        in.swiggy.android.commons.utils.c.p(str, null, wVar.T0(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var2.k(s5.b)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var2), false, i0Var2, 0, 0, 196602);
                                    } else {
                                        i0Var2.c0();
                                    }
                                    break;
                                default:
                                    m mVar3 = (m) obj4;
                                    int iIntValue3 = ((Integer) obj5).intValue();
                                    ((j2) obj3).getClass();
                                    i0 i0Var3 = (i0) mVar3;
                                    if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                        String str2 = cVar2.f37980c;
                                        i0Var3.j0(468356887);
                                        w wVar2 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var3.s(false);
                                        in.swiggy.android.commons.utils.c.p(str2, null, wVar2.T0(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var3.k(s5.b)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var3), false, i0Var3, 0, 0, 196602);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 805306416, 508);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    q qVarG2 = f0.g(nVar, "delete_adrress_dialog_negative_button");
                    boolean zG2 = i0Var2.g(cVar);
                    Object objU2 = i0Var2.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new d(cVar, 1);
                        i0Var2.t0(objU2);
                    }
                    final int i4 = z ? 1 : 0;
                    androidx.compose.material.l.i((Function0) objU2, qVarG2, null, androidx.compose.runtime.internal.g.d(617096578, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.manageAddress.ui.f
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            int i5 = i4;
                            in.swiggy.android.composer.feature.manageAddress.state.c cVar2 = cVar;
                            switch (i5) {
                                case 0:
                                    m mVar3 = (m) obj4;
                                    int iIntValue3 = ((Integer) obj5).intValue();
                                    ((j2) obj3).getClass();
                                    i0 i0Var3 = (i0) mVar3;
                                    if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                        String str = cVar2.f37981d;
                                        i0Var3.j0(468356887);
                                        w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var3.s(false);
                                        in.swiggy.android.commons.utils.c.p(str, null, wVar.T0(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var3.k(s5.b)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var3), false, i0Var3, 0, 0, 196602);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    break;
                                default:
                                    m mVar4 = (m) obj4;
                                    int iIntValue4 = ((Integer) obj5).intValue();
                                    ((j2) obj3).getClass();
                                    i0 i0Var4 = (i0) mVar4;
                                    if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                        String str2 = cVar2.f37980c;
                                        i0Var4.j0(468356887);
                                        w wVar2 = (w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var4.s(false);
                                        in.swiggy.android.commons.utils.c.p(str2, null, wVar2.T0(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var4.k(s5.b)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var4), false, i0Var4, 0, 0, 196602);
                                    } else {
                                        i0Var4.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var2, 805306416, 508);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.android.commons.utils.c.p(cVar.f37979a, f0.g(nVar, "delete_adrress_dialog_title"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.blackGrape100), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(((r5) i0Var3.k(s5.b)).f5929f, i0Var3), false, i0Var3, 48, 0, 196600);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.commons.utils.c.p(cVar.b, f0.g(nVar, "delete_adrress_dialog_text"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var4, in.swiggy.android.commonsui.ui.f.blackGrape70), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var4.k(s5.b)).b, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var4), false, i0Var4, 48, 0, 196600);
                } else {
                    i0Var4.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart_widgets.di.a.c(cVar, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(in.swiggy.android.composer.feature.manageAddress.state.c cVar, int i2, byte b) {
        this.f38007a = i2;
        this.b = cVar;
    }
}
