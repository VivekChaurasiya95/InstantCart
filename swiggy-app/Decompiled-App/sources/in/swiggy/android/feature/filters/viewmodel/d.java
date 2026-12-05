package in.swiggy.android.feature.filters.viewmodel;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.base.h {
    public final ObservableField A;
    public int B;
    public final ObservableInt C;
    public final ObservableInt D;
    public final in.swiggy.android.dodigitalmenu.ui.bottomsheet.b E;
    public final String v;
    public final Function1 w;
    public final ObservableField x;
    public final String y;
    public final String z;

    public d(String str, String str2, String str3, Function1 function1) {
        this.v = str;
        this.w = function1;
        ObservableField observableField = new ObservableField();
        this.x = observableField;
        ObservableField observableField2 = new ObservableField();
        this.y = "";
        this.z = "";
        this.A = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.B = in.swiggy.android.dls.f.colorBackgroundPrimary;
        this.C = new ObservableInt(8);
        this.D = new ObservableInt(4);
        this.E = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 22);
        observableField.f(str);
        observableField2.f("");
        this.y = str2 == null ? "" : str2;
        this.z = str3 == null ? "" : str3;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
