package in.swiggy.android.dodigitalmenu.ui.bottomsheet;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import com.facebook.appevents.internal.e;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dodigitalmenu.viewmodel.s0;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46086a;
    public final /* synthetic */ TablePinBottomSheetFragment b;

    public /* synthetic */ a(TablePinBottomSheetFragment tablePinBottomSheetFragment, int i2) {
        this.f46086a = i2;
        this.b = tablePinBottomSheetFragment;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ThemeColorMode themeColorMode;
        int i2 = this.f46086a;
        int i3 = 2;
        Object[] objArr = 0;
        TablePinBottomSheetFragment tablePinBottomSheetFragment = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                c cVar = TablePinBottomSheetFragment.Companion;
                str.getClass();
                str2.getClass();
                in.swiggy.android.dodigitalmenu.ui.fragment.b bVar = tablePinBottomSheetFragment.U;
                if (bVar != null) {
                    bVar.invoke(str, str2);
                }
                break;
            case 1:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                c cVar2 = TablePinBottomSheetFragment.Companion;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String str3 = (String) tablePinBottomSheetFragment.R.getValue(tablePinBottomSheetFragment, TablePinBottomSheetFragment.X[3]);
                    if (str3 == null) {
                        str3 = "THEME_DEFAULT";
                    }
                    String upperCase = str3.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    switch (upperCase) {
                        case "THEME_DIGITAL_MENU_BRAND_BLACK":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandBlack;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_GREEN":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandGreen;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_BLUE":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandBlue;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_ORANGE":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandOrange;
                            break;
                        default:
                            themeColorMode = ThemeColorMode.Light;
                            break;
                    }
                    e.e(themeColorMode, g.d(-1769663775, new a(tablePinBottomSheetFragment, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                c cVar3 = TablePinBottomSheetFragment.Companion;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    h1 h1VarD = t.d(((s0) tablePinBottomSheetFragment.W.getF87262a()).f46492d, i0Var2, 0);
                    boolean zI = i0Var2.i(tablePinBottomSheetFragment);
                    Object objU = i0Var2.U();
                    if (zI || objU == l.f6605a) {
                        objU = new b(tablePinBottomSheetFragment, objArr == true ? 1 : 0);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.widget.list.expandable.cta.di.a.a(h1VarD, (Function0) objU, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
