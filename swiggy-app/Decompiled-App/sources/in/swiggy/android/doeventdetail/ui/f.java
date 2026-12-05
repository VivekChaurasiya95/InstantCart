package in.swiggy.android.doeventdetail.ui;

import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailFragment;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47052a;
    public final /* synthetic */ t b;

    public /* synthetic */ f(t tVar, int i2) {
        this.f47052a = i2;
        this.b = tVar;
    }

    @Override // io.reactivex.functions.a
    public final void run() {
        int i2 = this.f47052a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                int i3 = EventsDetailFragment.A1;
                tVar.invoke();
                break;
            case 1:
                int i4 = EventsDetailFragment.A1;
                tVar.invoke();
                break;
            case 2:
                int i5 = DineoutRestaurantDetailFragment.C0;
                tVar.invoke();
                break;
            default:
                int i6 = DineoutRestaurantDetailFragment.C0;
                tVar.invoke();
                break;
        }
    }
}
