package in.swiggy.android.accounts.viewmodel;

import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends in.swiggy.android.tejas.oldapi.network.responses.handlers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f29733a;

    public l(m mVar) {
        this.f29733a = mVar;
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.a
    public final void b() {
        this.f29733a.c2.f("");
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.a
    public final void c(String str) {
        m mVar = this.f29733a;
        ObservableField observableField = mVar.c2;
        if (str == null || str.length() == 0) {
            observableField.f("");
        } else {
            observableField.f(str);
            ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new in.swiggy.android.accounts.servicelines.o(25));
        }
    }
}
