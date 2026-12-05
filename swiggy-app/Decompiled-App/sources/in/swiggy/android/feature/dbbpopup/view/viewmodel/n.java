package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f48477a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f48478c;

    public n(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar) {
        String strA;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h hVarB;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f48477a = observableBoolean;
        ObservableField observableField = new ObservableField("");
        this.b = observableField;
        ObservableInt observableInt = new ObservableInt(0);
        this.f48478c = observableInt;
        String strA2 = null;
        if (gVar != null) {
            try {
                strA = gVar.a();
            } catch (Exception unused) {
                observableBoolean.f(false);
                return;
            }
        } else {
            strA = null;
        }
        if (strA != null && !StringsKt.T(strA)) {
            observableBoolean.f(true);
            observableField.f(gVar != null ? gVar.a() : null);
            if (gVar != null && (hVarB = gVar.b()) != null) {
                strA2 = hVarB.a();
            }
            observableInt.f(Color.parseColor(strA2));
            return;
        }
        observableBoolean.f(false);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
