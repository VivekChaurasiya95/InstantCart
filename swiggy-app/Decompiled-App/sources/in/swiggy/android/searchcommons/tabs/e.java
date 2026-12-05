package in.swiggy.android.searchcommons.tabs;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.searchkit.tabs.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f63537a;
    public final ObservableBoolean b = new ObservableBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f63538c = new ObservableBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f63539d = new ObservableInt(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f63540e = new ObservableInt(0);

    public e(Function2 function2) {
        this.f63537a = function2;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void a() {
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void b() {
        this.f63540e.f(0);
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void c(int i2) {
        this.f63540e.f(in.swiggy.android.searchcommons.h.layout_animation_fade_scale_staggered);
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableInt d() {
        return this.f63539d;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void e(boolean z, boolean z2) {
        this.f63537a.invoke(Boolean.valueOf(z), Boolean.FALSE);
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableBoolean f() {
        return this.f63538c;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableInt g() {
        return this.f63540e;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void h() {
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableBoolean i() {
        return this.b;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final boolean j(in.swiggy.android.searchkit.l lVar) {
        lVar.getClass();
        return Intrinsics.e(lVar, in.swiggy.android.searchkit.k.b);
    }
}
