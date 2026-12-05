package in.swiggy.android.listingkit.handlers;

import in.swiggy.android.widget.rxcards.viewmodels.p;

/* JADX INFO: loaded from: classes6.dex */
public interface d extends in.swiggy.android.listingkit.interfaces.a {
    default void q() {
        p pVar = (p) this;
        if (pVar.f78000e) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - pVar.f78001f <= 300) {
                return;
            } else {
                pVar.f78001f = jCurrentTimeMillis;
            }
        }
        pVar.n();
    }
}
