package in.swiggy.android.feature.collection;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48236a;
    public final ObservableBoolean b = new ObservableBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f48237c = new ObservableBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f48238d = new ObservableInt(-1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f48239e = new ObservableInt(0);

    public final ObservableInt a() {
        return this.f48238d;
    }

    public final ObservableInt b() {
        return this.f48239e;
    }

    public final void c(boolean z) {
        if (this.f48236a || z) {
            this.f48237c.f(true);
            this.b.f(false);
        }
    }
}
