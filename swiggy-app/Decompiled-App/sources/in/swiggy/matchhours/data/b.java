package in.swiggy.matchhours.data;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.mvvm.viewmodels.j;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.matchhours_kit.domain.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f85095a = new ObservableBoolean(false);
    public final ObservableBoolean b = new ObservableBoolean(false);

    @Override // in.swiggy.matchhours_kit.domain.a
    public final boolean a() {
        return Boolean.valueOf(this.f85095a.b).equals(Boolean.TRUE);
    }

    @Override // in.swiggy.matchhours_kit.domain.a
    public final void b(boolean z) {
        this.b.f(z);
    }

    @Override // in.swiggy.matchhours_kit.domain.a
    public final void c(in.swiggy.android.discovery.contextualtrigger.triggers.usecase.b bVar) {
        this.f85095a.z(new j(bVar, 22));
    }
}
