package in.swiggy.android.feature.filters.viewmodel;

import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48782e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f48781d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48783f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f48784g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f48785h = new ObservableField("https://media-assets.swiggy.com/android/static-assets/webp/cuisine_empty_state.webp");

    public b(String str) {
        this.f48782e = str;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f48783f = !this.f48781d ? 8 : 0;
        this.f48784g = this.f48782e;
    }
}
