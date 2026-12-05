package in.swiggy.android.dash.additionaldetail;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f40730a;
    public final ObservableInt b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f40731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f40732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f40733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f40734f;

    public a(String str, String str2, String str3, k kVar, c cVar) {
        kVar.getClass();
        cVar.getClass();
        ObservableField observableField = new ObservableField();
        this.f40730a = observableField;
        ObservableInt observableInt = new ObservableInt(8);
        this.b = observableInt;
        ObservableField observableField2 = new ObservableField();
        this.f40731c = observableField2;
        ObservableInt observableInt2 = new ObservableInt(8);
        this.f40732d = observableInt2;
        ObservableField observableField3 = new ObservableField();
        this.f40733e = observableField3;
        ObservableInt observableInt3 = new ObservableInt(8);
        this.f40734f = observableInt3;
        if (str != null) {
            observableField.f(str);
            observableInt.f(0);
        } else {
            observableInt.f(8);
        }
        if (str3 != null) {
            observableInt3.f(0);
            Boolean boolValueOf = Boolean.valueOf(StringsKt.K(str3, "https://", false));
            Boolean bool = Boolean.TRUE;
            observableField3.f((boolValueOf.equals(bool) || Boolean.valueOf(StringsKt.K(str3, "http://", false)).equals(bool)) ? str3 : c.l(cVar, kVar.n(g.dimen_80dp), kVar.n(g.dimen_80dp), str3, null, 56));
        } else {
            observableInt3.f(8);
        }
        if (str2 == null) {
            observableInt2.f(8);
        } else {
            observableInt2.f(0);
            observableField2.f(str2);
        }
    }
}
