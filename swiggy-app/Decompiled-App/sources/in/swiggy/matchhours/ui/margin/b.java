package in.swiggy.matchhours.ui.margin;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f85302a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f85303c;

    public b(k kVar) {
        kVar.getClass();
        this.f85302a = kVar.s(g.dimen_20dp);
        this.b = new ObservableField();
        this.f85303c = new ObservableField();
    }

    @Override // in.swiggy.matchhours.ui.margin.a
    public final ObservableField a() {
        return this.b;
    }

    @Override // in.swiggy.matchhours.ui.margin.a
    public final ObservableField b() {
        return this.f85303c;
    }
}
