package in.swiggy.android.swiggylynx.plugin.dash;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.l;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.h;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2RequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2ResponsePayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload;
import in.swiggy.android.swiggylynx.plugin.dash.kyc.KycInitPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class c implements e {

    @NotNull
    public static final b Companion = new b();
    public final FragmentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f65166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f65167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f65168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f65169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ICartService f65171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.camera.view.c f65172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.permission.d f65173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f65174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f65175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f65176m;
    public KycInitPayload n;
    public String o;
    public SwiggyLynxWebView p;
    public final r q;
    public final com.google.android.play.core.splitinstall.a r;

    public c(FragmentActivity fragmentActivity, com.swiggy.lynx.webinterface.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.impl.a aVar, in.swiggy.android.navigation.a aVar2, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar3, io.reactivex.disposables.a aVar4, in.swiggy.android.swiggylynx.headers.b bVar2, String str, in.swiggy.android.analytics.newrelic.b bVar3, ICartService iCartService, androidx.camera.view.c cVar2, in.swiggy.android.permission.d dVar, String str2, in.swiggy.android.swiggylocation.base.a aVar5, g gVar) {
        fragmentActivity.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        bVar2.getClass();
        str.getClass();
        bVar3.getClass();
        iCartService.getClass();
        dVar.getClass();
        str2.getClass();
        this.b = fragmentActivity;
        this.f65166c = sharedPreferences;
        this.f65167d = aVar2;
        this.f65168e = bVar;
        this.f65169f = aVar3;
        this.f65170g = bVar3;
        this.f65171h = iCartService;
        this.f65172i = cVar2;
        this.f65173j = dVar;
        this.f65174k = str2;
        this.f65175l = aVar5;
        this.f65176m = gVar;
        this.q = s.a(new h(1));
        com.google.android.play.core.splitinstall.a aVarU = in.swiggy.android.commons.utils.c.u(fragmentActivity.getApplicationContext());
        aVarU.getClass();
        this.r = aVarU;
    }

    public static final void D(c cVar, m mVar) {
        cVar.getClass();
        ArrayList arrayList = mVar.f54253c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            StoreType storeType = ((l) obj).f54250h;
            Object arrayList2 = linkedHashMap.get(storeType);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(storeType, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList3 = new ArrayList(b0.q(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList3.add(((l) it.next()).f54244a);
            }
            ((k) cVar.f65172i.f1978d).j(arrayList3, (StoreType) entry.getKey());
        }
    }

    public static void F(SwiggyLynxWebView swiggyLynxWebView, String str, Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "Instamart cart operation failed";
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.a(str, 1, message, aVar, aVar.serializer());
    }

    public final void E(String str, f fVar, InstamartGetLocalCartPayload instamartGetLocalCartPayload) {
        HashMap mapP = androidx.compose.ui.unit.a.p(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str);
        KSerializer kSerializerSerializer = f.Companion.serializer();
        r rVar = this.q;
        mapP.put("request_payload", rVar.d(kSerializerSerializer, fVar));
        mapP.put("response_payload", rVar.d(InstamartGetLocalCartPayload.INSTANCE.serializer(), instamartGetLocalCartPayload));
        this.f65170g.a("im_get_local_cart_nr_event", mapP);
    }

    public final void G() {
        Constructor<?>[] constructors = Class.forName("in.swiggy.kyc_helper_dfm.kyc.KycDfmImpl").getConstructors();
        constructors.getClass();
        Object objNewInstance = ((Constructor) x.x(constructors)).newInstance(null);
        com.example.kyc_helper_dfm_kit.a aVar = objNewInstance instanceof com.example.kyc_helper_dfm_kit.a ? (com.example.kyc_helper_dfm_kit.a) objNewInstance : null;
        KycInitPayload kycInitPayload = this.n;
        if (aVar == null || kycInitPayload == null) {
            return;
        }
        String str = kycInitPayload.f65225a;
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f65169f).t();
        strT.getClass();
        String str2 = this.o;
        SwiggyLynxWebView swiggyLynxWebView = this.p;
        boolean z = in.swiggy.android.analytics.newrelic.m.f30107a;
        aVar.startVerification(this.b, "", "", null, str, this.f65166c, strT, str2, swiggyLynxWebView, in.swiggy.android.analytics.newrelic.m.a());
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        e.Companion.getClass();
        return a0.e(d.b, d.f65179c, d.f65180d, d.f65181e, d.f65183g, d.f65184h, d.f65185i, d.f65186j, d.f65187k, d.f65182f, d.f65188l, d.f65189m);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.dash.e
    public void g(AddNewAddressRequestPayload addNewAddressRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        addNewAddressRequestPayload.getClass();
        str.getClass();
        this.o = str;
        this.p = swiggyLynxWebView;
        if (this.f65167d != null) {
            String str2 = addNewAddressRequestPayload.b;
            FragmentActivity fragmentActivity = this.b;
            fragmentActivity.getClass();
            str2.getClass();
            String str3 = this.f65174k;
            str3.getClass();
            in.swiggy.android.utils.c.m(fragmentActivity, null, new AddressTwoStepScreen1Configuration(false, false, false, "dash", str2, null, 624), 146, null, null, null, Intrinsics.e(str3, "instamart") ? BusinessLine.Instamart : BusinessLine.Food, 66);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (i3 == -1 && i2 == 297) {
            String str = this.o;
            SwiggyLynxWebView swiggyLynxWebView = this.p;
            Bundle extras = intent != null ? intent.getExtras() : null;
            if (str == null || swiggyLynxWebView == null || extras == null) {
                return;
            }
            swiggyLynxWebView.b(str, 0, null, new OpenSuperV2ResponsePayload(extras.getString("superV2SelectedPlanId")), OpenSuperV2ResponsePayload.INSTANCE.serializer());
            return;
        }
        FragmentActivity fragmentActivity = this.b;
        if (i2 != 4) {
            if (i3 == -1 && i2 == 146 && intent != null) {
                n.w(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), null, null, new DashPlugin$onActivityResult$3(this, intent, null), 3);
                return;
            }
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra("orderJobId") : null;
        if (stringExtra != null) {
            String strConcat = "swiggy://timeline?orderJobId=".concat(stringExtra);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(strConcat));
            fragmentActivity.startActivity(intent2);
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.dash.e
    public void t(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        openSuperV2RequestPayload.getClass();
        str.getClass();
        this.o = str;
        this.p = swiggyLynxWebView;
        in.swiggy.android.navigation.a aVar = this.f65167d;
        if (aVar != null) {
            String str2 = openSuperV2RequestPayload.f65096a;
            FragmentActivity fragmentActivity = this.b;
            fragmentActivity.getClass();
            str2.getClass();
            Uri uri = Uri.parse(str2.concat("&fromCart=true"));
            if (aVar.f60191l.f()) {
                Intent intent = new Intent(fragmentActivity, (Class<?>) CollectionActivity.class);
                intent.setData(uri);
                intent.setAction("android.intent.action.VIEW");
                String queryParameter = uri.getQueryParameter("source_page");
                Pair pair = new Pair("source_page", queryParameter != null ? StringsKt.u0(queryParameter).toString() : null);
                String queryParameter2 = uri.getQueryParameter("id");
                intent.putExtras(com.facebook.appevents.cloudbridge.c.g(pair, new Pair("id", queryParameter2 != null ? StringsKt.u0(queryParameter2).toString() : null), new Pair("landingActivity", "fusion-landing"), new Pair("launchReferrer", str2), new Pair("is_landing_page", Boolean.TRUE)));
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, fragmentActivity);
                fragmentActivity.startActivityForResult(intent, 297);
                return;
            }
            Context applicationContext = fragmentActivity.getApplicationContext();
            CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
            if (commonAppApplication == null) {
                return;
            }
            Optional optionalA = ((in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()).a();
            if (!optionalA.isPresent()) {
                optionalA = null;
            }
            if (optionalA == null || ((in.swiggy.android.commonapp.navigator.f) optionalA.get()) == null) {
                return;
            }
            uri.getClass();
            String str3 = in.swiggy.android.commonapp.navigator.f.f31358e;
            Intent intent2 = new Intent(fragmentActivity, (Class<?>) LandingCollectionListingActivity.class);
            intent2.setData(uri);
            intent2.setAction("android.intent.action.VIEW");
            String queryParameter3 = uri.getQueryParameter("source_page");
            Pair pair2 = new Pair("source_page", queryParameter3 != null ? StringsKt.u0(queryParameter3).toString() : null);
            String queryParameter4 = uri.getQueryParameter("id");
            intent2.putExtras(com.facebook.appevents.cloudbridge.c.g(pair2, new Pair("id", queryParameter4 != null ? StringsKt.u0(queryParameter4).toString() : null), new Pair("landingActivity", "fusion-landing"), new Pair("launchReferrer", str2)));
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent2, fragmentActivity);
            fragmentActivity.startActivityForResult(intent2, 297);
        }
    }
}
