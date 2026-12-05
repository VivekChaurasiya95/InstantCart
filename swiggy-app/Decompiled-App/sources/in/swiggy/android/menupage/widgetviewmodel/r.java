package in.swiggy.android.menupage.widgetviewmodel;

import androidx.compose.runtime.s0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.view.filtergroup.u;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableArrayList f57073a = new ObservableArrayList();
    public final ObservableBoolean b = new ObservableBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f57074c = new ObservableBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f57075d = new ObservableField();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f57076e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f57077f = new g(this, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f57078g = new ObservableField(FilterUiType.DontKnowYet);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f57079h = new ObservableField();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f57080i = new ObservableInt(-1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s0 f57081j;

    public final void a(int i2, u uVar) {
        if (i2 >= 0) {
            ObservableArrayList observableArrayList = this.f57073a;
            if (i2 < observableArrayList.size()) {
                this.f57074c.f(false);
                this.f57075d.f(null);
                observableArrayList.set(i2, uVar);
            }
        }
    }
}
