package in.swiggy.android.mndutils.interfaces;

import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.dialog.OfferAlertConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OfferAlertConfig f57136a;

    public e(OfferAlertConfig offerAlertConfig) {
        this.f57136a = offerAlertConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f57136a.equals(((e) obj).f57136a);
    }

    public final int hashCode() {
        return this.f57136a.hashCode();
    }

    public final String toString() {
        return "LaunchOfferModal(offerAlertConfig=" + this.f57136a + ")";
    }
}
