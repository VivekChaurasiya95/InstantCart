package in.swiggy.android.filtergroup;

import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.filters_kit.FilterUiType;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50688a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GradientDrawable f50689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableArrayList f50690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f50691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f50692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f50693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f50694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f50695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f50696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f50697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f50698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f50699m;
    public final ObservableBoolean n;
    public final ObservableInt o;
    public final in.swiggy.android.listingkit.rv.b p;

    public b() {
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f50690d = observableArrayList;
        this.f50692f = new ObservableField(FilterUiType.DontKnowYet);
        this.f50693g = new ObservableBoolean(false);
        this.f50694h = new ObservableField(new a());
        this.f50695i = new ObservableBoolean(false);
        this.f50696j = new ObservableInt(0);
        this.f50697k = new ObservableInt(0);
        this.f50698l = new ObservableInt();
        this.f50699m = new ObservableField();
        this.n = new ObservableBoolean(false);
        this.o = new ObservableInt();
        this.p = new in.swiggy.android.listingkit.rv.b(observableArrayList);
    }
}
