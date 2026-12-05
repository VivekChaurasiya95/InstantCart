package in.swiggy.android.mxn.grid.nativemxn;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59482a;
    public final /* synthetic */ u b;

    public /* synthetic */ t(u uVar, int i2) {
        this.f59482a = i2;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iH1;
        int i2 = this.f59482a;
        u uVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.home.model.pageconfig.m mVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.m) obj;
                mVar.getClass();
                in.swiggy.android.mvvm.services.k kVar = uVar.f59352c;
                int i3 = uVar.P;
                ObservableField observableField = uVar.K2;
                ObservableField observableField2 = uVar.L2;
                CardGrid cardGrid = uVar.G;
                WidgetTheme widgetTheme = cardGrid.getLayout().getWidgetTheme();
                ThemeInfo defaultMode = widgetTheme != null ? widgetTheme.getDefaultMode() : null;
                ThemeType themeType = uVar.t;
                if (themeType == ThemeType.DINEOUT_LIGHT) {
                    iH1 = kVar.a(in.swiggy.android.commonsui.ui.f.transparent);
                } else {
                    iH1 = themeType == ThemeType.DINEOUT_DARK ? uVar.h1(kVar.a(in.swiggy.android.commonsui.ui.f.transparent), "canvas_secondary") : kVar.a(in.swiggy.android.commonsui.ui.f.pale_grey_two);
                }
                if (mVar.b()) {
                    String backgroundColor = defaultMode != null ? defaultMode.getBackgroundColor() : null;
                    if (backgroundColor == null || StringsKt.T(backgroundColor)) {
                        observableField.f(0);
                        observableField2.f(0);
                    } else {
                        observableField.f(Integer.valueOf(uVar.h1(iH1, backgroundColor)));
                        observableField2.f(Integer.valueOf(uVar.h1(i3, backgroundColor)));
                    }
                } else {
                    observableField.f(Integer.valueOf(uVar.h1(iH1, defaultMode != null ? defaultMode.getBackgroundColor() : null)));
                    observableField2.f(Integer.valueOf(uVar.h1(i3, defaultMode != null ? defaultMode.getBackgroundColor() : null)));
                }
                String containerColor = cardGrid.getLayout().getContainerStyle().getContainerColor();
                if (containerColor != null && !StringsKt.T(containerColor)) {
                    observableField2.f(Integer.valueOf(uVar.h1(i3, cardGrid.getLayout().getContainerStyle().getContainerColor())));
                }
                break;
            default:
                uVar.x1(((Integer) obj).intValue(), false);
                break;
        }
        return Unit.f87273a;
    }
}
