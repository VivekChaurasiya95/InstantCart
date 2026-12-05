package in.swiggy.android.menupage.widgetviewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.view.filtergroup.u;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57057a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f57058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f57059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.filter.model.a f57061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FilterUiType f57062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f57063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.material.snackbar.e f57064i;

    public n(String str, ObservableField observableField, kotlin.jvm.functions.c cVar, ObservableBoolean observableBoolean, int i2, in.swiggy.android.tejas.feature.menu.filter.model.a aVar, FilterUiType filterUiType, in.swiggy.android.mvvm.services.k kVar) {
        str.getClass();
        aVar.getClass();
        filterUiType.getClass();
        this.f57057a = str;
        this.b = observableField;
        this.f57058c = cVar;
        this.f57059d = observableBoolean;
        this.f57060e = i2;
        this.f57061f = aVar;
        this.f57062g = filterUiType;
        this.f57063h = kVar;
        this.f57064i = new com.google.android.material.snackbar.e(this, 26);
    }

    public final void a(int i2) {
        ObservableField observableField = this.b;
        Integer num = (Integer) observableField.b;
        if (num != null && num.intValue() == i2) {
            return;
        }
        observableField.f(Integer.valueOf(i2));
        ObservableBoolean observableBoolean = this.f57059d;
        if (!observableBoolean.b) {
            this.f57058c.invoke(Integer.valueOf(i2), Integer.valueOf(this.f57060e), this.f57061f);
        }
        observableBoolean.f(false);
    }
}
