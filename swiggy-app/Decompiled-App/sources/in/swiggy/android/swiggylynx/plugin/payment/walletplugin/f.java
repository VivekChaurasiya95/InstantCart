package in.swiggy.android.swiggylynx.plugin.payment.walletplugin;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import com.amazon.identity.auth.device.api.authorization.AuthorizationManager;
import com.facebook.appevents.j;
import com.phonepe.intent.sdk.api.PhonePe;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dataencryption.userdetails.g;
import in.swiggy.android.payment.h;
import in.swiggy.android.payment.i;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements com.swiggy.lynx.plugin.a {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65668h = new com.swiggy.lynx.plugin.d("GET_WALLET_DATA", GetLinkWalletDataPayload$GetLinkWalletDataRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65669i = new com.swiggy.lynx.plugin.d("GET_LINKED_WALLET_DETAILS", GetLinkedWalletDataPayload$GetLinkedWalletDataRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65670j = new com.swiggy.lynx.plugin.d("WALLET_DELINKED", WalletDataConsumerPayload$WalletDelinked.INSTANCE.serializer());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65671k = new com.swiggy.lynx.plugin.d("WALLET_ADD_MONEY_SUCCESS", WalletDataConsumerPayload$WalletAddMoneySuccess.INSTANCE.serializer());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65672l = new com.swiggy.lynx.plugin.d("DELINK_AMAZON_PAY", AmazonDelinkPlugin$AmazonDelinkRequestPayload.INSTANCE.serializer());
    public final LynxActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LynxActivity f65673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f65674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f65676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f65677g;

    public f(LynxActivity lynxActivity, LynxActivity lynxActivity2, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, g gVar, IFeatureFlags iFeatureFlags) {
        this.b = lynxActivity;
        this.f65673c = lynxActivity2;
        this.f65674d = sharedPreferences;
        this.f65675e = bVar;
        this.f65676f = gVar;
        this.f65677g = iFeatureFlags;
    }

    public final WalletPlugin$Companion$ActivityResponseData D(b bVar) {
        bVar.getClass();
        if (bVar instanceof WalletDataConsumerPayload$WalletDelinked) {
            WalletDataConsumerPayload$WalletDelinked walletDataConsumerPayload$WalletDelinked = (WalletDataConsumerPayload$WalletDelinked) bVar;
            return new WalletPlugin$Companion$ActivityResponseData("wallet-delink", E(walletDataConsumerPayload$WalletDelinked.f65659a), walletDataConsumerPayload$WalletDelinked.b, walletDataConsumerPayload$WalletDelinked.f65660c, 16);
        }
        if (bVar instanceof WalletDataConsumerPayload$WalletAddMoneySuccess) {
            return new WalletPlugin$Companion$ActivityResponseData("add-money", E(((WalletDataConsumerPayload$WalletAddMoneySuccess) bVar).f65658a), (String) null, (String) null, 28);
        }
        p.j();
        return null;
    }

    public final String E(String str) {
        str.getClass();
        WalletPlugin$WalletCodes walletPlugin$WalletCodesG = G(str);
        switch (walletPlugin$WalletCodesG == null ? -1 : d.f65665a[walletPlugin$WalletCodesG.ordinal()]) {
            case 1:
                return "PayTM-SSO";
            case 2:
                return "Mobikwik-SSO";
            case 3:
                return PhonePe.TAG;
            case 4:
                return "AmazonPay";
            case 5:
                return "PayTM_PostPaid";
            case 6:
                return "PayLater_Simpl";
            case 7:
                return "mmt";
            default:
                return "none";
        }
    }

    public final Pair F(String str) {
        String strQ;
        String paytmIcon;
        String strQ2;
        String mobikwikIcon;
        String strQ3;
        String phonepeIcon;
        String strQ4;
        String amazonPayIcon;
        String strQ5;
        String paytmPostpaidIcon;
        String strQ6;
        String simplIcon;
        String strQ7;
        String mmtWalletIcon;
        str.getClass();
        SharedPreferences sharedPreferences = this.f65674d;
        String string = sharedPreferences.getString("payment_wallet_icon", "{\"amazon_pay_icon\":\"v1588992010/Amazon_Pay_Logos/Pay/logo_pay-primary-fullcolor-positive\",\"freecharge_icon\":\"freecharge_ya2xfq\",\"mobikwik_icon\":\"mobikwik_d5xhj5\",\"paytm_icon\":\"payments/paytm_payment_bank.jpg\",\"phonepe_icon\":\"phonepe_icon_aca9jf\",\"lazypay_icon\":\"LP-Logo_yeciem\",\"paytm_postpaid_icon\":\"payments/paylater/paytm_postpaid.png\",\"simpl_icon\":\"payments/paylater/simpl_logo.png\",\"mmt_wallet_icon\":\"android/static-assets/icons/payments/corporate/mmt_logo.png\"}");
        String string2 = sharedPreferences.getString("payment_wallet_icon_ux4", "\n        {\n        \"amazon_pay_icon\":\"PaymentLogos/paymentIcons/wallets/amazonpay\",\n        \"mobikwik_icon\":\"PaymentLogos/paymentIcons/wallets/mobikwik\",\n        \"paytm_icon\":\"PaymentLogos/paymentIcons/wallets/paytm\",\n        \"phonepe_icon\":\"PaymentLogos/paymentIcons/wallets/phonepe\",\n        \"paytm_postpaid_icon\":\"payments/paylater/paytm_postpaid.png\",\n        \"simpl_icon\":\"payments/paylater/simpl_logo.png\",\n        \"mmt_wallet_icon\":\"android/static-assets/icons/payments/corporate/mmt_logo.png\"\n        }\n        ");
        String string3 = sharedPreferences.getString("payment_wallet_name", "{\"amazon_pay_name\":\"Amazon Pay\",\"freecharge_name\":\"Freecharge\",\"mobikwik_name\":\"Mobikwik\",\"paytm_name\":\"Paytm Payments Bank Wallet\",\"phonepe_name\":\"Phonepe\",\"lazypay_name\":\"Lazypay\",\"paytm_postpaid_name\":\"Paytm Payments Bank Postpaid\",\"simpl_name\":\"Simpl\",\"mmt_wallet_name\":\"Bill To Company\"}");
        in.swiggy.android.tejas.feature.payment.d dVar = (in.swiggy.android.tejas.feature.payment.d) m.t().a(string2, in.swiggy.android.tejas.feature.payment.d.class);
        in.swiggy.android.tejas.feature.payment.d dVar2 = (in.swiggy.android.tejas.feature.payment.d) m.t().a(string, in.swiggy.android.tejas.feature.payment.d.class);
        in.swiggy.android.tejas.feature.payment.e eVar = (in.swiggy.android.tejas.feature.payment.e) m.t().a(string3, in.swiggy.android.tejas.feature.payment.e.class);
        WalletPlugin$WalletCodes walletPlugin$WalletCodesG = G(str);
        String paytmIcon2 = null;
        switch (walletPlugin$WalletCodesG == null ? -1 : d.f65665a[walletPlugin$WalletCodesG.ordinal()]) {
            case 1:
                if (eVar == null || (strQ = eVar.getPaytmName()) == null) {
                    strQ = in.swiggy.android.widget.instamart.item.kit.marker.c.q("PayTM-SSO");
                }
                if (dVar != null && (paytmIcon = dVar.getPaytmIcon()) != null) {
                    paytmIcon2 = paytmIcon;
                } else if (dVar2 != null) {
                    paytmIcon2 = dVar2.getPaytmIcon();
                }
                return new Pair(strQ, paytmIcon2);
            case 2:
                if (eVar == null || (strQ2 = eVar.getMobikwikName()) == null) {
                    strQ2 = in.swiggy.android.widget.instamart.item.kit.marker.c.q("Mobikwik-SSO");
                }
                if (dVar != null && (mobikwikIcon = dVar.getMobikwikIcon()) != null) {
                    paytmIcon2 = mobikwikIcon;
                } else if (dVar2 != null) {
                    paytmIcon2 = dVar2.getMobikwikIcon();
                }
                return new Pair(strQ2, paytmIcon2);
            case 3:
                if (eVar == null || (strQ3 = eVar.getPhonepeName()) == null) {
                    strQ3 = in.swiggy.android.widget.instamart.item.kit.marker.c.q(PhonePe.TAG);
                }
                if (dVar != null && (phonepeIcon = dVar.getPhonepeIcon()) != null) {
                    paytmIcon2 = phonepeIcon;
                } else if (dVar2 != null) {
                    paytmIcon2 = dVar2.getPhonepeIcon();
                }
                return new Pair(strQ3, paytmIcon2);
            case 4:
                if (eVar == null || (strQ4 = eVar.getAmazonPayName()) == null) {
                    strQ4 = in.swiggy.android.widget.instamart.item.kit.marker.c.q("AmazonPay");
                }
                if (dVar != null && (amazonPayIcon = dVar.getAmazonPayIcon()) != null) {
                    paytmIcon2 = amazonPayIcon;
                } else if (dVar2 != null) {
                    paytmIcon2 = dVar2.getAmazonPayIcon();
                }
                return new Pair(strQ4, paytmIcon2);
            case 5:
                if (eVar == null || (strQ5 = eVar.getPaytmPostpaidName()) == null) {
                    strQ5 = in.swiggy.android.widget.instamart.item.kit.marker.c.q("PayTM_PostPaid");
                }
                if (dVar != null && (paytmPostpaidIcon = dVar.getPaytmPostpaidIcon()) != null) {
                    paytmIcon2 = paytmPostpaidIcon;
                } else if (dVar2 != null) {
                    paytmIcon2 = dVar2.getPaytmPostpaidIcon();
                }
                return new Pair(strQ5, paytmIcon2);
            case 6:
                if (eVar == null || (strQ6 = eVar.getSimplName()) == null) {
                    strQ6 = in.swiggy.android.widget.instamart.item.kit.marker.c.q("PayLater_Simpl");
                }
                if (dVar != null && (simplIcon = dVar.getSimplIcon()) != null) {
                    paytmIcon2 = simplIcon;
                } else if (dVar2 != null) {
                    paytmIcon2 = dVar2.getSimplIcon();
                }
                return new Pair(strQ6, paytmIcon2);
            case 7:
                if (eVar == null || (strQ7 = eVar.getMmtWalletName()) == null) {
                    strQ7 = in.swiggy.android.widget.instamart.item.kit.marker.c.q("mmt");
                }
                if (dVar != null && (mmtWalletIcon = dVar.getMmtWalletIcon()) != null) {
                    paytmIcon2 = mmtWalletIcon;
                } else if (dVar2 != null) {
                    paytmIcon2 = dVar2.getMmtWalletIcon();
                }
                return new Pair(strQ7, paytmIcon2);
            default:
                return new Pair("", "");
        }
    }

    public final WalletPlugin$WalletCodes G(String str) {
        WalletPlugin$WalletCodes walletPlugin$WalletCodesValueOf;
        Object next;
        try {
            String value = this.f65677g.getValue("enable_wallet_code_case_insensitive");
            if (value == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            if (Boolean.valueOf(j.O(value, false)).equals(Boolean.TRUE)) {
                Iterator<E> it = WalletPlugin$WalletCodes.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!x.q(((WalletPlugin$WalletCodes) next).name(), str, true));
                walletPlugin$WalletCodesValueOf = (WalletPlugin$WalletCodes) next;
            } else {
                walletPlugin$WalletCodesValueOf = WalletPlugin$WalletCodes.valueOf(str);
            }
            if (walletPlugin$WalletCodesValueOf == null) {
                w.l("WalletPlugin", new IllegalArgumentException("No enum constant " + q.a(WalletPlugin$WalletCodes.class).e() + CLConstants.DOT_SALT_DELIMETER + str));
            }
            return walletPlugin$WalletCodesValueOf;
        } catch (Exception e2) {
            w.l("WalletPlugin", e2);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r16v0, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    @Override // com.swiggy.lynx.plugin.a
    public final void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        h hVar;
        h hVar2;
        GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
        Object getLinkWalletDataPayload$GetLinkWalletDataResponsePayload = null;
        if (Intrinsics.e(dVar, f65668h)) {
            fVar.getClass();
            str.getClass();
            String str2 = ((GetLinkWalletDataPayload$GetLinkWalletDataRequestPayload) fVar).f65646a;
            if (G(str2) != null) {
                try {
                    Pair pairF = F(str2);
                    getLinkWalletDataPayload$GetLinkWalletDataResponsePayload = new GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload(str2, this.f65676f.f(), (String) pairF.b, (String) pairF.f87263a);
                } catch (IllegalArgumentException e2) {
                    w.l(q.a(f.class).f(), e2);
                }
            }
            Object obj = getLinkWalletDataPayload$GetLinkWalletDataResponsePayload;
            if (obj != null) {
                swiggyLynxWebView.b(str, 0, "", obj, GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload.INSTANCE.serializer());
                return;
            }
            String strK = defpackage.w.k("invalid wallet code: ", str2);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, strK, aVar, aVar.serializer());
            return;
        }
        if (!Intrinsics.e(dVar, f65669i)) {
            boolean zE = Intrinsics.e(dVar, f65670j);
            LynxActivity lynxActivity = this.f65673c;
            LynxActivity lynxActivity2 = this.b;
            if (zE) {
                fVar.getClass();
                WalletPlugin$Companion$ActivityResponseData walletPlugin$Companion$ActivityResponseDataD = D((WalletDataConsumerPayload$WalletDelinked) fVar);
                Intent intent = new Intent();
                intent.putExtra("response", walletPlugin$Companion$ActivityResponseDataD);
                lynxActivity2.setResult(-1, intent);
                lynxActivity.finish();
                return;
            }
            if (!Intrinsics.e(dVar, f65671k)) {
                if (Intrinsics.e(dVar, f65672l)) {
                    fVar.getClass();
                    str.getClass();
                    AuthorizationManager.signOut(lynxActivity2, new e(swiggyLynxWebView, str, this));
                    return;
                }
                return;
            }
            fVar.getClass();
            str.getClass();
            WalletPlugin$Companion$ActivityResponseData walletPlugin$Companion$ActivityResponseDataD2 = D((WalletDataConsumerPayload$WalletAddMoneySuccess) fVar);
            Intent intent2 = new Intent();
            intent2.putExtra("response", walletPlugin$Companion$ActivityResponseDataD2);
            lynxActivity2.setResult(-1, intent2);
            lynxActivity.finish();
            return;
        }
        fVar.getClass();
        str.getClass();
        String str3 = ((GetLinkedWalletDataPayload$GetLinkedWalletDataRequestPayload) fVar).f65650a;
        str3.getClass();
        String strE = E(str3);
        SharedPreferences sharedPreferences = this.f65674d;
        switch (strE) {
            case "PayLater_Simpl":
                hVar2 = new h(strE, "", 80, "", false, in.swiggy.android.widget.instamart.item.kit.marker.c.q(strE), (String) null);
                hVar = hVar2;
                break;
            case "AmazonPay":
                hVar = new h(strE, sharedPreferences.getString("amazonPayBalance", "0"), 112, sharedPreferences.getString("amazonPayNumber", ""), false, in.swiggy.android.widget.instamart.item.kit.marker.c.q(strE), (String) null);
                break;
            case "Mobikwik-SSO":
                hVar = new h(strE, sharedPreferences.getString("mobikwikBalance", "0"), 112, sharedPreferences.getString("mobikwikNumber", ""), false, in.swiggy.android.widget.instamart.item.kit.marker.c.q(strE), (String) null);
                break;
            case "mmt":
                boolean z = sharedPreferences.getBoolean("bill_to_company_is_limitless", false);
                String string = sharedPreferences.getString("bill_to_company_email", "");
                if (string == null) {
                    string = "";
                }
                String string2 = sharedPreferences.getString("bill_to_company_partner_id", "");
                if (string2 == null) {
                    string2 = "";
                }
                hVar2 = new h(strE, sharedPreferences.getString("bill_to_company_balance", "0"), (String) null, in.swiggy.android.widget.instamart.item.kit.marker.c.q(strE), sharedPreferences.getString("bill_to_company_linked", ""), false, new i(z, string, string2));
                hVar = hVar2;
                break;
            case "PayTM_PostPaid":
                hVar = new h(strE, "", 112, sharedPreferences.getString("paytmPostPaidNumber", ""), false, in.swiggy.android.widget.instamart.item.kit.marker.c.q(strE), (String) null);
                break;
            case "PhonePe":
                hVar = new h(strE, sharedPreferences.getString("phonepeBalance", "0"), 112, sharedPreferences.getString("phonepeNumber", ""), false, in.swiggy.android.widget.instamart.item.kit.marker.c.q(strE), (String) null);
                break;
            case "PayTM-SSO":
                hVar = new h(strE, sharedPreferences.getString("paytmWalletBalance", "0"), 64, sharedPreferences.getString("paytmWalletNumber", ""), sharedPreferences.getBoolean("paytmWalletAddMoneyAllowed", true), in.swiggy.android.widget.instamart.item.kit.marker.c.q(strE), sharedPreferences.getString("paytmWalletStatus", ""));
                break;
            default:
                hVar = null;
                break;
        }
        String str4 = (String) F(str3).b;
        if (hVar != null) {
            String str5 = hVar.f61751d;
            String str6 = hVar.b;
            String str7 = str6 == null ? "" : str6;
            String str8 = hVar.f61750c;
            String str9 = str8 == null ? "" : str8;
            String str10 = hVar.f61752e;
            Boolean boolValueOf = Boolean.valueOf(hVar.f61753f);
            i iVar = hVar.f61754g;
            getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload = new GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload(str5, str7, str9, str4, str10, boolValueOf, Intrinsics.e(hVar.f61749a, "mmt") ? p0.g(new Pair("isLimitless", String.valueOf(iVar.f61755a)), new Pair("corporateEmail", iVar.b.toString()), new Pair("partnerId", iVar.f61756c.toString())) : null);
        } else {
            getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload = new GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload("", "", "", str4, null, null, null);
        }
        swiggyLynxWebView.b(str, 0, "", getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload, GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.INSTANCE.serializer());
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    public final boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        return a0.e(f65668h, f65669i, f65670j, f65671k, f65672l);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
    }
}
