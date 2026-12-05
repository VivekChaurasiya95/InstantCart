package in.swiggy.android.dagger;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class u3 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40375a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40376c;

    public /* synthetic */ u3(w1 w1Var, int i2, int i3) {
        this.f40375a = i3;
        this.b = w1Var;
        this.f40376c = i2;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f40375a;
        int i3 = this.f40376c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                if (i3 == 0) {
                    return new in.swiggy.android.instamartcommons.blockingloader.c((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                }
                if (i3 == 1) {
                    return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                }
                defpackage.e.d(i3);
                return null;
            default:
                if (i3 == 0) {
                    return new in.swiggy.android.feature.scratchCards.ui.p((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), w1Var.K(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.feature.scratchCards.b) w1Var.l7.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                }
                if (i3 == 1) {
                    return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                }
                defpackage.e.d(i3);
                return null;
        }
    }
}
