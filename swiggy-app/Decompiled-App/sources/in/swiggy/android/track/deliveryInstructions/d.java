package in.swiggy.android.track.deliveryInstructions;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66295a;
    public final /* synthetic */ DeliveryInstructionsFragment b;

    public /* synthetic */ d(DeliveryInstructionsFragment deliveryInstructionsFragment, int i2) {
        this.f66295a = i2;
        this.b = deliveryInstructionsFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ThemeType themeType;
        ThemeType themeType2;
        int i2 = this.f66295a;
        int i3 = 2;
        DeliveryInstructionsFragment deliveryInstructionsFragment = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj).getClass();
                String str = (String) obj2;
                str.getClass();
                c cVarU1 = deliveryInstructionsFragment.u1();
                cVarU1.getClass();
                cVarU1.N3(null, new b(cVarU1, str, 1), new in.swiggy.android.orderdetails.viewmodel.account.c(23, cVarU1, str), true);
                return Unit.f87273a;
            case 1:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.menupage.fragment.g.c(androidx.compose.runtime.internal.g.d(-879550771, new d(deliveryInstructionsFragment, i3), i0Var), i0Var, 6);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    h1 h1VarN = coil3.network.g.N(deliveryInstructionsFragment.u1().H, i0Var2);
                    h1 h1VarN2 = coil3.network.g.N(deliveryInstructionsFragment.u1().q, i0Var2);
                    h1 h1VarN3 = coil3.network.g.N(deliveryInstructionsFragment.u1().y, i0Var2);
                    h1 h1VarN4 = coil3.network.g.N(deliveryInstructionsFragment.u1().f66291j, i0Var2);
                    h1 h1VarN5 = coil3.network.g.N(deliveryInstructionsFragment.u1().w, i0Var2);
                    h1 h1VarN6 = coil3.network.g.N(deliveryInstructionsFragment.u1().f66293l, i0Var2);
                    in.swiggy.android.composer.feature.deliveryInstructions.data.f fVar = deliveryInstructionsFragment.u1().u;
                    a aVar = deliveryInstructionsFragment.u1().r;
                    in.swiggy.android.swiggylynx.webchromeclient.a aVar2 = deliveryInstructionsFragment.u1().D;
                    in.swiggy.android.mvvm.viewmodels.address.e eVar = deliveryInstructionsFragment.u1().I;
                    a aVar3 = deliveryInstructionsFragment.u1().s;
                    in.swiggy.android.track.v4.repository.e eVar2 = deliveryInstructionsFragment.U;
                    if (eVar2 == null) {
                        Intrinsics.l("trackOrderRepository");
                        throw null;
                    }
                    if (eVar2.b == TrackOrderType.INSTAMART) {
                        themeType = ThemeType.INSTAMART_LIGHT;
                    } else {
                        if (deliveryInstructionsFragment.T == null) {
                            Intrinsics.l("differentialAppExperienceProvider");
                            throw null;
                        }
                        themeType = ThemeType.DEFAULT;
                        ThemeType themeType3 = ThemeType.TOING;
                        if (themeType == themeType3) {
                            themeType2 = themeType3;
                        }
                        in.swiggy.android.composer.feature.deliveryInstructions.ui.a.a(h1VarN2, h1VarN, h1VarN3, h1VarN6, h1VarN4, h1VarN5, fVar, aVar, aVar2, eVar, aVar3, themeType2, i0Var2, 0);
                    }
                    themeType2 = themeType;
                    in.swiggy.android.composer.feature.deliveryInstructions.ui.a.a(h1VarN2, h1VarN, h1VarN3, h1VarN6, h1VarN4, h1VarN5, fVar, aVar, aVar2, eVar, aVar3, themeType2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
