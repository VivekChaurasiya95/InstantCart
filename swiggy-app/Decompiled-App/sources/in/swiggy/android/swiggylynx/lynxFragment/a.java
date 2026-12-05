package in.swiggy.android.swiggylynx.lynxFragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.commonapp.navigator.f;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2RequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import java.util.Optional;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.swiggylynx.plugin.dash.c {
    public final LynxFragment s;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(LynxFragment lynxFragment, io.reactivex.disposables.a aVar, in.swiggy.android.swiggylynx.headers.b bVar, String str, ICartService iCartService, androidx.camera.view.c cVar, in.swiggy.android.permission.d dVar, String str2, in.swiggy.android.swiggylocation.base.a aVar2) {
        aVar.getClass();
        bVar.getClass();
        str.getClass();
        iCartService.getClass();
        dVar.getClass();
        FragmentActivity fragmentActivityRequireActivity = lynxFragment.requireActivity();
        fragmentActivityRequireActivity.getClass();
        in.swiggy.android.repositories.interfaces.a aVar3 = lynxFragment.w1().b;
        in.swiggy.android.navigation.a aVar4 = lynxFragment.w1().f65956h;
        in.swiggy.koordinates.compass.core.b bVar2 = lynxFragment.w1().f65951c;
        super(fragmentActivityRequireActivity, lynxFragment, lynxFragment.w1().f65953e, lynxFragment.w1().f65952d, aVar4, bVar2, aVar3, aVar, bVar, str, lynxFragment.w1().f65961m, iCartService, cVar, dVar, str2, aVar2, lynxFragment.w1().v);
        this.s = lynxFragment;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.dash.c, in.swiggy.android.swiggylynx.plugin.dash.e
    public final void g(AddNewAddressRequestPayload addNewAddressRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        addNewAddressRequestPayload.getClass();
        str.getClass();
        this.o = str;
        this.p = swiggyLynxWebView;
        if (this.f65167d != null) {
            String str2 = addNewAddressRequestPayload.b;
            LynxFragment lynxFragment = this.s;
            lynxFragment.getClass();
            str2.getClass();
            String str3 = this.f65174k;
            str3.getClass();
            in.swiggy.android.utils.c.l(lynxFragment, new AddressTwoStepScreen1Configuration(false, false, false, "dash", str2, null, 624), 146, null, Intrinsics.e(str3, "instamart") ? BusinessLine.Instamart : BusinessLine.Food);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    @Override // in.swiggy.android.swiggylynx.plugin.dash.c, in.swiggy.android.swiggylynx.plugin.dash.e
    public final void t(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        f fVar;
        in.swiggy.android.commonapp.navigator.b bVar;
        openSuperV2RequestPayload.getClass();
        str.getClass();
        this.o = str;
        this.p = swiggyLynxWebView;
        in.swiggy.android.navigation.a aVar = this.f65167d;
        if (aVar != null) {
            String str2 = openSuperV2RequestPayload.f65096a;
            LynxFragment lynxFragment = this.s;
            lynxFragment.getClass();
            str2.getClass();
            Context f30397e = lynxFragment.getF30397e();
            if (f30397e != null) {
                Uri uri = Uri.parse(str2.concat("&fromCart=true"));
                if (aVar.f60191l.f()) {
                    Intent intent = new Intent(f30397e, (Class<?>) CollectionActivity.class);
                    intent.setData(uri);
                    intent.setAction("android.intent.action.VIEW");
                    String queryParameter = uri.getQueryParameter("source_page");
                    Pair pair = new Pair("source_page", queryParameter != null ? StringsKt.u0(queryParameter).toString() : null);
                    String queryParameter2 = uri.getQueryParameter("id");
                    intent.putExtras(com.facebook.appevents.cloudbridge.c.g(pair, new Pair("id", queryParameter2 != null ? StringsKt.u0(queryParameter2).toString() : null), new Pair("landingActivity", "fusion-landing"), new Pair("launchReferrer", str2), new Pair("is_landing_page", Boolean.TRUE)));
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, lynxFragment.getActivity());
                    lynxFragment.startActivityForResult(intent, 297);
                    return;
                }
                Context f30397e2 = lynxFragment.getF30397e();
                Context applicationContext = f30397e2 != null ? f30397e2.getApplicationContext() : null;
                CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
                if (commonAppApplication == null || (bVar = (in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()) == null) {
                    fVar = null;
                } else {
                    Optional optionalA = bVar.a();
                    if (!optionalA.isPresent()) {
                        optionalA = null;
                    }
                    if (optionalA != null) {
                        fVar = (f) optionalA.get();
                    } else {
                        fVar = null;
                    }
                }
                if (fVar != null) {
                    uri.getClass();
                    String str3 = f.f31358e;
                    Intent intent2 = new Intent(lynxFragment.getF30397e(), (Class<?>) LandingCollectionListingActivity.class);
                    intent2.setData(uri);
                    intent2.setAction("android.intent.action.VIEW");
                    String queryParameter3 = uri.getQueryParameter("source_page");
                    Pair pair2 = new Pair("source_page", queryParameter3 != null ? StringsKt.u0(queryParameter3).toString() : null);
                    String queryParameter4 = uri.getQueryParameter("id");
                    intent2.putExtras(com.facebook.appevents.cloudbridge.c.g(pair2, new Pair("id", queryParameter4 != null ? StringsKt.u0(queryParameter4).toString() : null), new Pair("landingActivity", "fusion-landing"), new Pair("launchReferrer", str2)));
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent2, lynxFragment.getActivity());
                    lynxFragment.startActivityForResult(intent2, 297);
                }
            }
        }
    }
}
