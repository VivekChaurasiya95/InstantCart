package in.swiggy.android.nux.onboarding;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f60867a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f60868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.bottombar.c f60870e;

    public a(String str, d dVar, String str2, Function2 function2) {
        dVar.getClass();
        this.f60867a = dVar;
        this.b = str2;
        this.f60868c = function2;
        this.f60869d = androidx.compose.ui.unit.a.i(dVar.f60874a, str, " +");
        this.f60870e = new in.swiggy.android.feature.bottombar.c(this, 18);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
