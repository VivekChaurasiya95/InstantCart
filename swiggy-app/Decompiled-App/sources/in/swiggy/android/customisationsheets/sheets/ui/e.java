package in.swiggy.android.customisationsheets.sheets.ui;

import android.os.Bundle;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39220a;
    public final /* synthetic */ IndividualItemsBottomSheet b;

    public /* synthetic */ e(IndividualItemsBottomSheet individualItemsBottomSheet, int i2) {
        this.f39220a = i2;
        this.b = individualItemsBottomSheet;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f39220a;
        IndividualItemsBottomSheet individualItemsBottomSheet = this.b;
        switch (i2) {
            case 0:
                return IndividualItemsBottomSheet.D1(individualItemsBottomSheet);
            default:
                in.swiggy.android.commonapp.navigator.e eVar = IndividualItemsBottomSheet.f2;
                Bundle arguments = individualItemsBottomSheet.getArguments();
                if (Intrinsics.e(arguments != null ? arguments.getString("IndividualItemsBottomSheet.resThemeId") : null, "GOURMET_DARK")) {
                    return ThemeType.GOURMET_DARK;
                }
                Object f30397e = individualItemsBottomSheet.getF30397e();
                in.swiggy.android.mxn_common.interfaces.c cVar = f30397e instanceof in.swiggy.android.mxn_common.interfaces.c ? (in.swiggy.android.mxn_common.interfaces.c) f30397e : null;
                String strH0 = cVar != null ? ((DoDigitalMenuActivity) cVar).H0() : null;
                if (individualItemsBottomSheet.Y1 == null) {
                    Intrinsics.l("differentialAppExperienceProvider");
                    throw null;
                }
                ThemeType themeType = ThemeType.DEFAULT;
                themeType.getClass();
                if (strH0 == null || strH0.length() == 0) {
                    return themeType;
                }
                String upperCase = strH0.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                switch (upperCase.hashCode()) {
                    case -1646729372:
                        return !upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLACK") ? themeType : ThemeType.DO_DIGITAL_MENU_BRAND_BLACK;
                    case -1641929112:
                        return !upperCase.equals("THEME_DIGITAL_MENU_BRAND_GREEN") ? themeType : ThemeType.DO_DIGITAL_MENU_BRAND_GREEN;
                    case -330214347:
                        return !upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLUE") ? themeType : ThemeType.DO_DIGITAL_MENU_BRAND_BLUE;
                    case 868727625:
                        return !upperCase.equals("THEME_DIGITAL_MENU_BRAND_ORANGE") ? themeType : ThemeType.DO_DIGITAL_MENU_BRAND_ORANGE;
                    default:
                        return themeType;
                }
        }
    }
}
