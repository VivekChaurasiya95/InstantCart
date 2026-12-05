package in.swiggy.android.feature.collection.floatingcta;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.floatingcta.kit.b;
import in.swiggy.android.floatingcta.kit.c;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements c, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f48047a = new ObservableBoolean(false);
    public final ObservableBoolean b = new ObservableBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f48048c = new ObservableInt(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f48049d = new ObservableInt(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f48050e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableFloat f48051f = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    @Override // in.swiggy.android.floatingcta.kit.b
    public final void a(int i2) {
        this.f48048c.f(i2);
    }

    @Override // in.swiggy.android.floatingcta.kit.b
    public final void b(float f2) {
        this.f48051f.f(f2);
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableBoolean c() {
        return this.f48047a;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableInt d() {
        return this.f48049d;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableFloat e() {
        return this.f48051f;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableBoolean f() {
        return this.f48050e;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableBoolean g() {
        return this.b;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableInt h() {
        return this.f48048c;
    }

    @Override // in.swiggy.android.floatingcta.kit.b
    public final void i(int i2, boolean z) {
        boolean z2 = false;
        this.f48049d.f(i2 < 0 ? 0 : i2);
        if (z && i2 > 0) {
            z2 = true;
        }
        this.f48050e.f(z2);
    }
}
