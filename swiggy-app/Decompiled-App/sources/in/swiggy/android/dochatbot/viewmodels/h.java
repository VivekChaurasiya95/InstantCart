package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.model.e f45649a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f45650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f45651d = new ObservableInt(-2);

    public h(in.swiggy.android.dochatbot.model.e eVar, boolean z) {
        this.f45649a = eVar;
        this.b = z;
        this.f45650c = new ObservableField(eVar.f45539a);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f45651d.f(this.b ? -1 : -2);
    }
}
