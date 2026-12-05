package in.swiggy.android.dash.orderdetails.viewmodels;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40892a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f40894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f40895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f40896f;

    public l(int i2, String str, String str2, String str3) {
        this.f40892a = i2;
        this.b = str;
        this.f40893c = str2;
        ObservableInt observableInt = new ObservableInt(8);
        this.f40894d = observableInt;
        ObservableInt observableInt2 = new ObservableInt(8);
        this.f40895e = observableInt2;
        ObservableField observableField = new ObservableField();
        this.f40896f = observableField;
        if (str3 == null) {
            observableInt.f(0);
            observableInt2.f(8);
            return;
        }
        observableInt.f(8);
        observableInt2.f(0);
        if (str3.length() >= 1) {
            observableField.f(str3.substring(0, 1));
        } else {
            observableField.f(str3);
        }
    }
}
