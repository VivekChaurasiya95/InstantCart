package in.swiggy.android.swiggylynx.ui.fragment;

import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.web.loader.b f65980a;
    public final ObservableBoolean b = new ObservableBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65981c;

    public n(in.swiggy.android.web.loader.b bVar) {
        this.f65980a = bVar;
    }

    public final in.swiggy.android.web.loader.b a() {
        return this.f65980a;
    }

    public final void b(boolean z) {
        boolean z2 = this.f65981c;
        ObservableBoolean observableBoolean = this.b;
        in.swiggy.android.web.loader.b bVar = this.f65980a;
        if (z) {
            if (z2) {
                observableBoolean.f(true);
                return;
            } else {
                if (bVar != null) {
                    bVar.d();
                    return;
                }
                return;
            }
        }
        if (z2) {
            observableBoolean.f(false);
        } else if (bVar != null) {
            bVar.c();
        }
    }

    public final void c() {
        this.f65981c = true;
    }
}
