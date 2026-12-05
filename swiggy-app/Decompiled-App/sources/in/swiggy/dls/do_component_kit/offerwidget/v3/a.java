package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83175a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ a(int i2, ViewGroup viewGroup) {
        this.f83175a = i2;
        this.b = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f83175a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                AddonOfferItemV3.setDataModel$lambda$1((AddonOfferItemV3) viewGroup);
                break;
            default:
                OfferPanelV3.b((OfferPanelV3) viewGroup);
                break;
        }
    }
}
