package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.z0;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44151a;
    public final /* synthetic */ ItemButtonSize b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextColor f44152c;

    public /* synthetic */ m(ItemButtonSize itemButtonSize, TextColor textColor, int i2) {
        this.f44151a = i2;
        this.b = itemButtonSize;
        this.f44152c = textColor;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objValueOf;
        Object objValueOf2;
        int i2 = this.f44151a;
        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
        ItemButtonSize itemButtonSize = this.b;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                ((Number) obj4).intValue();
                ((androidx.compose.animation.h) obj).getClass();
                i0 i0Var = (i0) mVar;
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0 i0Var2 = (i0) mVar;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(mVar, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar, kVarM, androidx.compose.ui.node.f.f7796f);
                Function2 function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode))) {
                    defpackage.w.A(iHashCode, i0Var2, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(mVar, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var2.j0(-1208879643);
                if (iIntValue == 0) {
                    objValueOf = in.swiggy.android.widget.instamart.grid.di.a.A(mVar, in.swiggy.android.dls.p.add_button_default_text).toUpperCase(Locale.ROOT);
                    objValueOf.getClass();
                } else {
                    objValueOf = Integer.valueOf(iIntValue);
                }
                i0Var2.s(false);
                com.facebook.internal.x.f(String.valueOf(objValueOf), itemButtonSize == ItemButtonSize.NORMAL ? TextStyle.BUTTON1 : TextStyle.BUTTON4, this.f44152c, wVar.a(nVar, androidx.compose.ui.b.f6882e), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, mVar, 0, 976);
                i0Var2.s(true);
                break;
            default:
                int iIntValue2 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                ((Number) obj4).intValue();
                ((androidx.compose.animation.h) obj).getClass();
                k0 k0Var = n2.f3607c;
                i0 i0Var3 = (i0) mVar2;
                i0Var3.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var3.s(false);
                d0Var2.getClass();
                androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k0Var);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(mVar2, qVarM2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0 i0Var4 = (i0) mVar2;
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function1);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(mVar2, z0VarD2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar2, kVarM2, androidx.compose.ui.node.f.f7796f);
                Function2 function3 = androidx.compose.ui.node.f.f7800j;
                if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iHashCode2))) {
                    defpackage.w.A(iHashCode2, i0Var4, iHashCode2, function3);
                }
                androidx.compose.runtime.j.r(mVar2, qVarD2, androidx.compose.ui.node.f.f7794d);
                i0Var4.j0(1218566661);
                if (iIntValue2 == 0) {
                    objValueOf2 = in.swiggy.android.widget.instamart.grid.di.a.A(mVar2, in.swiggy.android.dls.p.add_button_default_text).toUpperCase(Locale.ROOT);
                    objValueOf2.getClass();
                } else {
                    objValueOf2 = Integer.valueOf(iIntValue2);
                }
                i0Var4.s(false);
                String strValueOf = String.valueOf(objValueOf2);
                com.facebook.internal.x.g(strValueOf, itemButtonSize == ItemButtonSize.NORMAL ? TextStyleV2.SUBHEADING1_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_BOLD, this.f44152c, n1.g(wVar.a(nVar, gVar), iIntValue2 > 0 ? -0.1f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -0.5f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, mVar2, 0, 0, 8144);
                i0Var4.s(true);
                break;
        }
        return Unit.f87273a;
    }
}
