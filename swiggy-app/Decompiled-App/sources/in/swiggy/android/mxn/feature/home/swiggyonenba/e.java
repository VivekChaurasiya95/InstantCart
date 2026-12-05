package in.swiggy.android.mxn.feature.home.swiggyonenba;

import android.app.Application;

/* JADX INFO: loaded from: classes.dex */
public final class e implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59031a;
    public final dagger.internal.e b;

    public /* synthetic */ e(dagger.internal.e eVar, int i2) {
        this.f59031a = i2;
        this.b = eVar;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        switch (this.f59031a) {
            case 0:
                ((d) obj).u = (Application) this.b.get();
                break;
            default:
                ((in.swiggy.android.searchpagecommons.filterpopup.e) obj).f63839g = (in.swiggy.android.analytics.interfaces.a) this.b.get();
                break;
        }
    }
}
