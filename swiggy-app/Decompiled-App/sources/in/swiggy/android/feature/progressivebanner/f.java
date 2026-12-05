package in.swiggy.android.feature.progressivebanner;

import androidx.databinding.ObservableField;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.Params;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.QuizProgressUpdatePayload;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.tejas.feature.home.model.pageconfig.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49887a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.f49887a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Params params;
        Integer intOrNull;
        Integer intOrNull2;
        l lVarA;
        WidgetTheme widgetThemeL;
        int i2 = this.f49887a;
        int iIntValue = 0;
        g gVar = this.b;
        switch (i2) {
            case 0:
                QuizProgressUpdatePayload quizProgressUpdatePayload = (QuizProgressUpdatePayload) obj;
                if (quizProgressUpdatePayload != null && (params = quizProgressUpdatePayload.f65810a) != null) {
                    String str = params.f65805a;
                    double dIntValue = (str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull2.intValue();
                    String str2 = params.b;
                    if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    if (iIntValue != 0) {
                        int i3 = (int) ((dIntValue / ((double) iIntValue)) * 100.0d);
                        gVar.y.f(Integer.valueOf(i3));
                        gVar.F0(i3, params);
                    }
                }
                break;
            default:
                m mVar = (m) obj;
                ThemeInfo defaultMode = (mVar == null || (lVarA = mVar.a()) == null || (widgetThemeL = lVarA.l()) == null) ? null : widgetThemeL.getDefaultMode();
                boolean zE = Intrinsics.e(mVar != null ? Boolean.valueOf(mVar.b()) : null, Boolean.TRUE);
                ObservableField observableField = gVar.x;
                if (zE) {
                    observableField.f(Integer.valueOf((defaultMode != null ? defaultMode.getBackgroundColor() : null) != null ? com.facebook.appevents.internal.e.Q(defaultMode.getBackgroundColor(), gVar.f49890d.a(in.swiggy.android.commonsui.ui.f.pale_grey_two)) : 0));
                } else {
                    observableField.f(0);
                }
                break;
        }
        return Unit.f87273a;
    }
}
