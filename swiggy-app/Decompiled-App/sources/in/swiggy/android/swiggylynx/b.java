package in.swiggy.android.swiggylynx;

import androidx.lifecycle.ViewModelKt;
import in.juspay.hyper.constants.Labels;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f64833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.disposables.a f64834f = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.swiggylynx.plugin.location.e f64835g;

    public final in.swiggy.android.swiggylynx.plugin.location.e R3() {
        in.swiggy.android.swiggylynx.plugin.location.e eVar = this.f64835g;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("locationHandler");
        throw null;
    }

    public final io.reactivex.disposables.a S3() {
        return this.f64834f;
    }

    public final void T3() {
        in.swiggy.android.analytics.gtm.b.d(Labels.Android.WEBVIEW);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.koordinates.compass.core.b bVar = this.f64833e;
        if (bVar != null) {
            this.f64835g = new in.swiggy.android.swiggylynx.plugin.location.e(bVar, ViewModelKt.getViewModelScope(this));
        } else {
            Intrinsics.l("locationContext");
            throw null;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f64834f.dispose();
    }
}
