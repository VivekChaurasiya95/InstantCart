package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f67708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f67709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f67710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f67711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f67712h;

    public h(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        this.f67708d = i2;
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
        in.swiggy.android.dls.span.e eVar3 = new in.swiggy.android.dls.span.e();
        ObservableField observableField = new ObservableField();
        this.f67709e = observableField;
        ObservableField observableField2 = new ObservableField();
        this.f67710f = observableField2;
        ObservableField observableField3 = new ObservableField();
        this.f67711g = observableField3;
        this.f67712h = str5.length() > 0 ? 0 : 8;
        eVar.i(str);
        String strF = in.swiggy.android.commons.utils.p.f(str2);
        int iF = in.swiggy.android.dlsutils.e.f(strF == null ? "text_color_high_emphasis" : strF, "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        eVar.b(in.swiggy.android.dlsutils.e.g(iF, textColor));
        eVar2.i(str3);
        String strF2 = in.swiggy.android.commons.utils.p.f(str4);
        eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2 != null ? strF2 : "text_color_high_emphasis", "button_background_primary"), textColor));
        eVar3.i(str5);
        String strF3 = in.swiggy.android.commons.utils.p.f(str6);
        eVar3.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF3 == null ? "text_color_low_emphasis" : strF3, "button_background_primary"), textColor));
        observableField.f(eVar);
        observableField2.f(eVar2);
        observableField3.f(eVar3);
    }
}
