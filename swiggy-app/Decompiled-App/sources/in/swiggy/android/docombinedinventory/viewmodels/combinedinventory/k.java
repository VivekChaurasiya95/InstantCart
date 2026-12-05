package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.cta.model.a f45807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.dovoucher.utils.b f45809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f45810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f45811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f45812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f45813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f45814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u1 f45815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u1 f45816m;
    public u1 n;
    public boolean o;
    public final ObservableField p;
    public final in.swiggy.android.dataencryption.c q;

    public k(in.swiggy.android.tejas.feature.listing.cta.model.a aVar, String str) {
        aVar.getClass();
        str.getClass();
        this.f45807d = aVar;
        this.f45808e = str;
        this.f45814k = new ObservableField(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, in.swiggy.android.dls.cardcontainer.f.f44051l, in.swiggy.android.dls.cardcontainer.i.f44055a, CardThemeColor.COLOR_BACKGROUND_BUTTON_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        this.p = new ObservableField();
        this.q = new in.swiggy.android.dataencryption.c(this, 29);
    }

    public final void R3(Pair pair, boolean z) {
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.docombinedinventory.analytics.a(((Number) pair.f87263a).intValue(), ((Number) pair.b).doubleValue()));
        strC.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f45813j;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, this.f45808e, z ? "cart_bottom_crouton" : "cart_bottom_crouton_checkout", "", strC);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f45813j;
        if (z) {
            if (aVar2 != null) {
                aVar2.a(cVarF);
                return;
            } else {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
        }
        if (aVar2 != null) {
            aVar2.d(cVarF);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    public final void S3(in.swiggy.android.tejas.feature.restaurant.model.a aVar, int i2, double d2) {
        String string;
        int i3 = i2 < 0 ? 0 : i2;
        boolean z = i3 > 0;
        String strValueOf = String.valueOf(d2);
        in.swiggy.android.mvvm.services.k kVar = this.f45811h;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        String strJ = kVar.j(in.swiggy.android.docombinedinventory.d.cart_crouton_item, i3);
        in.swiggy.android.tejas.feature.listing.cta.model.a aVar2 = this.f45807d;
        CTA ctaB = aVar2.a().b();
        if (ctaB == null || (string = ctaB.getText()) == null) {
            in.swiggy.android.mvvm.services.k kVar2 = this.f45811h;
            if (kVar2 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            string = kVar2.getString(in.swiggy.android.docombinedinventory.e.voucher_cart_crouton_checkout);
        }
        String strC = aVar2.a().c();
        if (strC == null) {
            strC = "";
        }
        String string2 = StringsKt.u0(aVar2.a().d()).toString();
        in.swiggy.android.mvvm.services.k kVar3 = this.f45811h;
        if (kVar3 != null) {
            this.p.f(new in.swiggy.android.docombinedinventory.models.a(z, String.valueOf(i3), strValueOf, strJ, string, strC, !StringsKt.T(string2), d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? androidx.camera.camera2.internal.l.p(string2, " ", kVar3.getString(n.rupee_symbol), strValueOf) : string2, aVar));
        } else {
            Intrinsics.l("resourceService");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.feature.restaurant.model.a aVar = (in.swiggy.android.tejas.feature.restaurant.model.a) in.swiggy.android.docombinedinventory.usecase.a.f45726c.f87960a.getValue();
        e0 e0Var = in.swiggy.android.docombinedinventory.usecase.a.b;
        S3(aVar, ((Number) ((Pair) e0Var.f87960a.getValue()).f87263a).intValue(), ((Number) ((Pair) e0Var.f87960a.getValue()).b).doubleValue());
        u1 u1Var = this.f45816m;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f45816m = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ProceedV2ViewModel$initVoucherCartCrouton$1(this, null), 3);
        u1 u1Var2 = this.f45815l;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.f45815l = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ProceedV2ViewModel$initVoucherCartCrouton$2(this, null), 3);
        u1 u1Var3 = this.n;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.n = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ProceedV2ViewModel$initVoucherCartCrouton$3(this, null), 3);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        u1 u1Var = this.f45816m;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.f45815l;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        u1 u1Var3 = this.n;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
    }
}
