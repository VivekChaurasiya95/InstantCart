package in.swiggy.android.track.v4.viewmodels.crosssell;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.utils.dls.g;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.listeners.j;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.track.v4.navigation.r;
import in.swiggy.android.track.v4.service.a0;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f67481a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableArrayList f67482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f67483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.track.v4.repository.local.crosssell.a f67484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f67485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f67486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f67487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.imCart.crouton.b f67488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.imCart.crouton.c f67489j;

    public a(d0 d0Var, c cVar, ObservableArrayList observableArrayList, MutableLiveData mutableLiveData, g gVar, in.swiggy.android.commonsui.utils.dls.a aVar) {
        d0Var.getClass();
        cVar.getClass();
        observableArrayList.getClass();
        mutableLiveData.getClass();
        this.f67481a = d0Var;
        this.b = cVar;
        this.f67482c = observableArrayList;
        this.f67483d = mutableLiveData;
        y yVar = cVar.f67492a;
        k kVar = cVar.f67497g;
        SharedPreferences sharedPreferences = cVar.f67498h;
        yVar.getClass();
        sharedPreferences.getClass();
        this.f67487h = new b(new j(yVar, kVar, sharedPreferences), mutableLiveData);
        this.f67488i = new in.swiggy.android.imCart.crouton.b(cVar.f67492a, gVar, aVar, cVar.b, cVar.f67493c, cVar.f67494d, cVar.f67496f, false, new a0(4), cVar.f67495e.f(StoreType.PRIMARY), new in.swiggy.android.searchresults.shimmer.a(this, 24), null);
        this.f67489j = new in.swiggy.android.imCart.crouton.c();
    }

    public final void a(in.swiggy.android.track.v4.repository.local.crosssell.a aVar) throws JSONException {
        boolean z;
        List list = aVar.f66993c;
        this.f67484e = aVar;
        e0 cart = this.b.f67492a.getCart();
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        List list2 = c0Var != null ? c0Var.f52017a.b : null;
        if (list2 == null) {
            z = false;
            break;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (list.contains(((l) it.next()).f52274c.getItemId())) {
                z = true;
                break;
            }
        }
        this.f67485f = z;
        this.f67483d.setValue(new in.swiggy.android.commons.utils.l(new r(z)));
        if (z) {
            this.f67488i.b(null);
            c();
        }
        n.w(this.f67481a, null, null, new TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1(this, list, null), 3);
    }

    public final String b() {
        in.swiggy.android.imCart.crouton.b bVar = this.f67488i;
        return "{items_qty:" + bVar.v + ", cart_amount:" + bVar.u + ", cart_discount:" + bVar.w;
    }

    public final void c() {
        if (this.f67486g) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.b.f67494d;
        aVar.a(aVar.f(9999, "track_v4", "impression-im-cross-sell-cart", "", b()));
        this.f67486g = true;
    }
}
