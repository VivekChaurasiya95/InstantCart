package in.swiggy.android.dish.toppicks;

import dagger.internal.e;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.docamerapaybill.viewmodels.f;
import in.swiggy.android.feature.landing.viewmodel.w;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menu.header.d0;
import in.swiggy.android.mvvm.viewmodels.p;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.searchcommons.q;
import in.swiggy.android.track.v4.viewmodels.widgetvm.i;
import in.swiggy.swiggy.mxn_kit.common.d;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43846a;
    public final e b;

    public b(dagger.internal.a aVar, e eVar, v1 v1Var, v1 v1Var2) {
        this.f43846a = 20;
        this.b = v1Var;
    }

    public static void a(d dVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        dVar.f85378f = cVar;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f43846a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                ((a) obj).f43845l = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                return;
            case 1:
                ((f) obj).Y = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                return;
            case 2:
                ((in.swiggy.android.dochatbot.viewmodels.e) obj).f45632f = (in.swiggy.android.analytics.newrelic.b) eVar.get();
                return;
            case 3:
                ((in.swiggy.android.dodineoutwidgets.viewmodels.bot.a) obj).f46704h = (k) eVar.get();
                return;
            case 4:
                ((w) obj).f49447c = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                return;
            case 5:
                ((in.swiggy.android.instamart_widgets.pdp.infocard.b) obj).q = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                return;
            case 6:
                ((in.swiggy.android.instamart_widgets.pdp.offerpanel.e) obj).f54804k = (k) eVar.get();
                return;
            case 7:
                ((d0) obj).L = (IMroCartService) eVar.get();
                return;
            case 8:
                ((p) obj).f58191f = (in.swiggy.android.mvvm.services.k) eVar.get();
                return;
            case 9:
                ((in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.a) obj).f58632g = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                return;
            case 10:
                ((in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.c) obj).f58665f = (dagger.b) eVar.get();
                return;
            case 11:
                ((in.swiggy.android.mxn.feature.home.timebound.c) obj).f59060h = (in.swiggy.android.mvvm.e) eVar.get();
                return;
            case 12:
                ((in.swiggy.android.mxn.grid.helpers.a) obj).b = (io.reactivex.d) eVar.get();
                return;
            case 13:
                ((in.swiggy.android.mxn.grid.viewmodels.a) obj).s = dagger.internal.b.a(eVar);
                return;
            case 14:
                ((in.swiggy.android.mxn.grid.viewmodels.browsabililty.a) obj).n = (in.swiggy.android.listingkit.handlers.c) eVar.get();
                return;
            case 15:
                ((in.swiggy.android.mxn.grid.viewmodels.itemcollection.a) obj).f59622e = (dagger.b) eVar.get();
                return;
            case 16:
                ((in.swiggy.android.mxn.instamart.pdp.a) obj).f59931l = (in.swiggy.android.widget.instamart.item.kit.pdp.a) eVar.get();
                return;
            case 17:
                ((q) obj).f63508a = (in.swiggy.android.mvvm.services.k) eVar.get();
                return;
            case 18:
                ((in.swiggy.android.searchpagecommons.filterpopup.c) obj).f63832d = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.searchresults.flashanimation.b) obj).f64014a = (in.swiggy.android.mvvm.services.k) eVar.get();
                return;
            case 20:
                if (obj != null) {
                    throw new ClassCastException();
                }
                throw null;
            case 21:
                ((i) obj).f67718i = (String) eVar.get();
                return;
            case 22:
                ((in.swiggy.android.widget.inlineFilters.viewmodels.a) obj).f73579h = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                return;
            default:
                ((d) obj).f85378f = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                return;
        }
    }

    public /* synthetic */ b(e eVar, int i2) {
        this.f43846a = i2;
        this.b = eVar;
    }
}
