package in.swiggy.android.mxn.feature.stackedwidget.placeholder;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.dls.cardcontainer.f;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.s;
import in.swiggy.android.dls.compose.superbutton.t;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f59211a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThemeColorMode f59212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f59213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f59214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f59215f;

    public e(k kVar, BusinessLine businessLine, ThemeColorMode themeColorMode, in.swiggy.android.commons.utils.a aVar, Function0 function0) {
        kVar.getClass();
        businessLine.getClass();
        themeColorMode.getClass();
        aVar.getClass();
        this.f59211a = kVar;
        this.b = businessLine;
        this.f59212c = themeColorMode;
        this.f59213d = aVar;
        this.f59214e = function0;
        this.f59215f = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mxn.feature.stackedwidget.placeholder.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                e eVar = this.f59210a;
                k kVar2 = eVar.f59211a;
                String string = kVar2.getString(n.try_again);
                String string2 = kVar2.getString(n.try_again);
                StackedWidgetErrorViewModel$tryAgainButtonState$2$1 stackedWidgetErrorViewModel$tryAgainButtonState$2$1 = new StackedWidgetErrorViewModel$tryAgainButtonState$2$1(0, eVar, e.class, "onTryAgainClicked", "onTryAgainClicked()V", 0);
                o oVar = new o(null);
                f fVar = f.n;
                return i.a(new in.swiggy.android.dlsutils.state.a(string, string2, stackedWidgetErrorViewModel$tryAgainButtonState$2$1, oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, null, new s(new t(new in.swiggy.android.dls.icon.compose.b(Icon.GENERIC_REFRESH_20_DP.getResId()), IconColor.TEXT_COLOR_BUTTON_PRIMARY, null)), fVar, eVar.b, eVar.f59212c, ((in.swiggy.android.dependencyconfig.d) eVar.f59213d).a(), null, 99968));
            }
        });
    }
}
