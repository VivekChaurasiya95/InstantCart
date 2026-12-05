package in.swiggy.android.dash.tracking.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f41273a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41274c = new ObservableField(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f41275d = new ObservableBoolean(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f41276e = new ObservableInt(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f41277f = new ObservableField("");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f41278g = new ObservableField("");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f41279h = new ObservableInt();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f41280i = new ObservableInt();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f41281j = new ObservableField("");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f41282k = new ObservableInt();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableFloat f41283l;

    public a(in.swiggy.android.analytics.interfaces.a aVar, k kVar) {
        this.f41273a = kVar;
        this.b = aVar;
        this.f41283l = new ObservableFloat(kVar.s(g.dimen_12dp));
    }
}
