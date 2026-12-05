package in.swiggy.android.doutils.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.mndutils.i;
import in.swiggy.dls.componentkit.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f47379d = new ObservableBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f47380e = new ObservableInt(i.dineout_no_internet_light);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f47381f = new ObservableField(ButtonType.Positive);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f47382g = new ObservableInt(l.dls_ck_dineout_connection_error_title);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f47383h = new ObservableInt(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f47384i;

    public final void R3() {
        this.f47379d.f(false);
        this.f47384i = null;
    }

    public final ObservableBoolean S3() {
        return this.f47379d;
    }

    public final void T3(boolean z, Function0 function0) {
        this.f47380e.f(z ? i.dineout_no_internet_dark : i.dineout_no_internet_light);
        this.f47381f.f(z ? ButtonType.Positive : ButtonType.Secondary);
        ObservableInt observableInt = this.f47383h;
        ObservableInt observableInt2 = this.f47382g;
        if (z) {
            observableInt2.f(l.dls_ck_dineout_connection_error_title);
            observableInt.f(0);
        } else {
            observableInt2.f(l.dls_ck_connection_error_title);
            observableInt.f(l.dls_ck_network_not_available_message);
        }
        this.f47384i = function0;
        this.f47379d.f(true);
    }
}
