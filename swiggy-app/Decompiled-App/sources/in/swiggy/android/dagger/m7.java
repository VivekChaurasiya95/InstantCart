package in.swiggy.android.dagger;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes4.dex */
public final class m7 implements in.swiggy.android.floatingcta.kit.c, in.swiggy.android.floatingcta.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f40002a = new ObservableBoolean(false);
    public final ObservableBoolean b = new ObservableBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f40003c = new ObservableInt(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f40004d = new ObservableInt(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f40005e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableFloat f40006f = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    @Override // in.swiggy.android.floatingcta.kit.b
    public final void a(int i2) {
        this.f40003c.f(i2);
    }

    @Override // in.swiggy.android.floatingcta.kit.b
    public final void b(float f2) {
        this.f40006f.f(f2);
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableBoolean c() {
        return this.f40002a;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableInt d() {
        return this.f40004d;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableFloat e() {
        return this.f40006f;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableBoolean f() {
        return this.f40005e;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableBoolean g() {
        return this.b;
    }

    @Override // in.swiggy.android.floatingcta.kit.c
    public final ObservableInt h() {
        return this.f40003c;
    }

    @Override // in.swiggy.android.floatingcta.kit.b
    public final void i(int i2, boolean z) {
        boolean z2 = false;
        this.f40004d.f(i2 < 0 ? 0 : i2);
        if (z && i2 > 0) {
            z2 = true;
        }
        this.f40005e.f(z2);
    }
}
