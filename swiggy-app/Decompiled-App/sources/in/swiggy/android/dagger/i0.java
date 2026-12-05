package in.swiggy.android.dagger;

import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class i0 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39736a;
    public final w1 b;

    public /* synthetic */ i0(w1 w1Var, dagger.android.b bVar, int i2) {
        this.f39736a = i2;
        this.b = w1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        switch (this.f39736a) {
            case 0:
                ((OfferInfoPopupFragment) obj).getClass();
                j0 j0Var = new j0(0);
                j0Var.b = new u(this.b, 3);
                return j0Var;
            case 1:
                ((OfferInfoPopupFragment) obj).getClass();
                j0 j0Var2 = new j0(1);
                j0Var2.b = new u(this.b, 6);
                return j0Var2;
            case 2:
                ((OfferInfoPopupFragment) obj).getClass();
                j0 j0Var3 = new j0(7);
                j0Var3.b = new u(this.b, 16);
                return j0Var3;
            default:
                ((OfferInfoPopupFragment) obj).getClass();
                j0 j0Var4 = new j0(8);
                j0Var4.b = new u(this.b, 21);
                return j0Var4;
        }
    }
}
