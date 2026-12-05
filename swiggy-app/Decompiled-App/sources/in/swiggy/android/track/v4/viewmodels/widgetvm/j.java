package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f67723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f67724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f67725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f67726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f67727h;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public j(in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.a aVar, int i2) {
        aVar.getClass();
        String str = aVar.f66530a;
        this.f67723d = i2;
        ObservableField observableField = new ObservableField();
        this.f67724e = observableField;
        ObservableField observableField2 = new ObservableField();
        this.f67725f = observableField2;
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
        ObservableField observableField3 = new ObservableField();
        this.f67726g = observableField3;
        ObservableField observableField4 = new ObservableField();
        this.f67727h = observableField4;
        boolean z = aVar.f66532d;
        String str2 = aVar.f66531c;
        String str3 = aVar.b;
        if (z) {
            eVar.i(str3);
            TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            eVar.b(textColor);
            eVar.f();
            observableField3.f(eVar);
            eVar2.i(str2);
            eVar2.b(textColor);
            eVar2.f();
            observableField4.f(eVar2);
        } else {
            eVar.i(str3);
            observableField3.f(eVar);
            eVar2.i(str2);
            observableField4.f(eVar2);
        }
        if (str.length() == 0) {
            return;
        }
        switch (str.hashCode()) {
            case -963521028:
                if (str.equals("tick_filled_12")) {
                    observableField2.f(IconColor.COLOR_POSITIVE);
                    observableField.f(Icon.GENERIC_TICK_FILLED_12DP);
                    break;
                }
                break;
            case -963521024:
                if (str.equals("tick_filled_16")) {
                    observableField2.f(IconColor.COLOR_POSITIVE);
                    observableField.f(Icon.GENERIC_TICK_FILLED_16DP);
                    break;
                }
                break;
            case -389452601:
                if (str.equals("clear_dark_filled_12")) {
                    observableField2.f(IconColor.COLOR_NEGATIVE);
                    observableField.f(Icon.GENERIC_CLEAR_FILLED_12DP);
                    break;
                }
                break;
            case -389452597:
                if (str.equals("clear_dark_filled_16")) {
                    observableField2.f(IconColor.COLOR_NEGATIVE);
                    observableField.f(Icon.GENERIC_CLEAR_FILLED_16DP);
                    break;
                }
                break;
            case 2002714939:
                if (str.equals("warning_filled_12")) {
                    observableField2.f(IconColor.COLOR_HIGHLIGHT);
                    observableField.f(Icon.GENERIC_CIRCULAR_WARNING_FILLED_12_DP);
                    break;
                }
                break;
            case 2002714943:
                if (str.equals("warning_filled_16")) {
                    observableField2.f(IconColor.COLOR_HIGHLIGHT);
                    observableField.f(Icon.GENERIC_CIRCULAR_WARNING_FILLED_16_DP);
                    break;
                }
                break;
        }
    }
}
