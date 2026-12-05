package in.swiggy.android.dagger;

import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39782a;
    public Object b;

    public j0(w1 w1Var, m3 m3Var) {
        this.f39782a = 5;
        this.b = new u(w1Var, 13);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        switch (this.f39782a) {
            case 0:
                ((OfferInfoPopupFragment) obj).O = (u) this.b;
                break;
            case 1:
                ((OfferInfoPopupFragment) obj).O = (u) this.b;
                break;
            case 2:
                ((in.swiggy.android.print.e) obj).f62319e = (in.swiggy.android.feature.print.b) ((w) this.b).f40448c.get();
                break;
            case 3:
                ((in.swiggy.android.print.e) obj).f62319e = (in.swiggy.android.feature.print.b) ((w) this.b).f40448c.get();
                break;
            case 4:
                ((in.swiggy.android.print.o) obj).f62341i = (in.swiggy.android.feature.print.b) ((w) this.b).f40448c.get();
                break;
            case 5:
                ((OfferInfoPopupFragment) obj).O = (u) this.b;
                break;
            case 6:
                ((ImFullScreenPreviewFragment) obj).N = (in.swiggy.android.instamart_overlay_kit.data.a) ((s3) this.b).t.get();
                break;
            case 7:
                ((OfferInfoPopupFragment) obj).O = (u) this.b;
                break;
            case 8:
                ((OfferInfoPopupFragment) obj).O = (u) this.b;
                break;
            default:
                ((ImFullScreenPreviewFragment) obj).N = (in.swiggy.android.instamart_overlay_kit.data.a) ((y4) this.b).r3.get();
                break;
        }
    }

    public /* synthetic */ j0(dagger.android.b bVar, int i2) {
        this.f39782a = i2;
        this.b = bVar;
    }
}
