package in.swiggy.android.feature.web;

import android.content.SharedPreferences;
import androidx.compose.foundation.text.input.internal.n;
import androidx.work.impl.model.m;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.Result;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {
    public static final /* synthetic */ k[] O;
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final String I;
    public final String J;
    public final String K;
    public final String L;
    public final String M;
    public final String N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f50655a;
    public final in.swiggy.android.differentialapps.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f50656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f50659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f50660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f50662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f50663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f50664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f50665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f50666m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final androidx.work.impl.model.c v;
    public final String w;
    public final m x;
    public final String y;
    public final String z;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(a.class, "helpEndUrl", "getHelpEndUrl()Ljava/lang/String;", 0);
        q.f87457a.getClass();
        O = new k[]{propertyReference1Impl, new PropertyReference1Impl(a.class, "tncUrl", "getTncUrl()Ljava/lang/String;", 0), new PropertyReference1Impl(a.class, "privacyPolicyUrl", "getPrivacyPolicyUrl()Ljava/lang/String;", 0)};
    }

    public a(SharedPreferences sharedPreferences, in.swiggy.android.differentialapps.b bVar, d dVar) {
        Object failure;
        String refundStatus;
        String paymentModes;
        String logoutOptions;
        String editProfile;
        sharedPreferences.getClass();
        bVar.getClass();
        dVar.getClass();
        this.f50655a = sharedPreferences;
        this.b = bVar;
        this.f50656c = dVar;
        String string = sharedPreferences.getString("web_end_points_wp", "{}");
        try {
            kotlin.k kVar = Result.b;
            failure = (b) kotlin.jvm.internal.m.t().a(string, b.class);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        b bVar2 = (b) (failure instanceof Result.Failure ? null : failure);
        SharedPreferences sharedPreferences2 = this.f50655a;
        this.f50656c.getClass();
        String string2 = sharedPreferences2.getString("web_endpoint", LynxData.DEFAULT_URL);
        string2 = string2 == null ? "" : string2;
        this.f50657d = string2;
        SharedPreferences sharedPreferences3 = this.f50655a;
        this.f50656c.getClass();
        String string3 = sharedPreferences3.getString("web_payment_url", "https://payments.swiggy.com");
        string3 = string3 == null ? "" : string3;
        SharedPreferences sharedPreferences4 = this.f50655a;
        this.f50656c.getClass();
        String string4 = sharedPreferences4.getString("web_endpoint", LynxData.DEFAULT_URL);
        String strL = com.airbnb.lottie.compose.a.l(string4 == null ? "" : string4, RemoteSettings.FORWARD_SLASH_STRING);
        this.f50658e = strL;
        SharedPreferences sharedPreferences5 = this.f50655a;
        this.f50656c.getClass();
        sharedPreferences5.getString("insta_max_endpoint", "https://instamax.swiggy.com");
        SharedPreferences sharedPreferences6 = this.f50655a;
        this.f50656c.getClass();
        sharedPreferences6.getString("insanelygood_endpoint", "https://insanelygood.swiggy.com/insanelygood");
        this.f50659f = strL.concat("swiggy-super");
        this.f50660g = strL.concat("swiggy-super/plan-selection");
        this.f50661h = strL.concat("auth");
        this.f50662i = strL.concat("payment");
        this.f50663j = strL.concat("swiggy-super/confirm?");
        SharedPreferences sharedPreferences7 = this.f50655a;
        this.f50656c.getClass();
        String string5 = sharedPreferences7.getString("web_endpoint", LynxData.DEFAULT_URL);
        this.f50664k = com.airbnb.lottie.compose.a.l(string5 == null ? "" : string5, "/my-account/swiggy-money");
        SharedPreferences sharedPreferences8 = this.f50655a;
        this.f50656c.getClass();
        String string6 = sharedPreferences8.getString("web_endpoint", LynxData.DEFAULT_URL);
        this.f50665l = com.airbnb.lottie.compose.a.l(string6 == null ? "" : string6, "/my-account");
        this.f50666m = new n(string2, this.b);
        this.n = string2.concat("/help/conversations/");
        String string7 = this.f50655a.getString("chat_auto_pay_endpoint", "/help/conversations?issueType=order&title=I%20have%20payment%20and%20bill%20related%20queries%20for%20this%20order&isBackupNode=false&isLeaf=false&platform=swiggy-android");
        this.o = string2 + ((Object) (string7 == null ? "" : string7));
        this.p = string2.concat("/support/issues/dash_order?orderId=");
        this.q = string2.concat("/support/issues/order?orderId=");
        this.r = string2.concat("/support/gifting-order-details/{gifting_order_id}");
        this.s = "&serviceLine=GIFTING";
        this.t = string2.concat("/support/gifting-order-details/{gifting_order_id}?expandRefund=true");
        this.u = string2.concat("/support/issues/{order_param}?orderId=");
        in.swiggy.android.differentialapps.b bVar3 = this.b;
        bVar3.getClass();
        androidx.work.impl.model.c cVar = new androidx.work.impl.model.c();
        cVar.f12620a = string2;
        cVar.b = bVar3;
        this.v = cVar;
        this.w = "https://instamart.in/instamart-terms-of-use";
        in.swiggy.android.differentialapps.b bVar4 = this.b;
        bVar4.getClass();
        m mVar = new m();
        mVar.f12634a = string2;
        mVar.b = bVar4;
        this.x = mVar;
        SharedPreferences sharedPreferences9 = this.f50655a;
        this.f50656c.getClass();
        String string8 = sharedPreferences9.getString("dash_endpoint", "https://stores.swiggy.com");
        this.y = com.airbnb.lottie.compose.a.l(string8 == null ? "" : string8, "/instamart/track?orderId=");
        SharedPreferences sharedPreferences10 = this.f50655a;
        this.f50656c.getClass();
        String string9 = sharedPreferences10.getString("dash_endpoint", "https://stores.swiggy.com");
        this.z = com.airbnb.lottie.compose.a.l(string9 == null ? "" : string9, "/go/track?orderId=");
        SharedPreferences sharedPreferences11 = this.f50655a;
        this.f50656c.getClass();
        String string10 = sharedPreferences11.getString("insta_max_endpoint", "https://instamax.swiggy.com");
        this.A = com.airbnb.lottie.compose.a.l(string10 == null ? "" : string10, "/timeline?orderId=");
        SharedPreferences sharedPreferences12 = this.f50655a;
        this.f50656c.getClass();
        String string11 = sharedPreferences12.getString("insanelygood_endpoint", "https://insanelygood.swiggy.com/insanelygood");
        this.B = com.airbnb.lottie.compose.a.l(string11 == null ? "" : string11, "/track?orderId=");
        SharedPreferences sharedPreferences13 = this.f50655a;
        this.f50656c.getClass();
        String string12 = sharedPreferences13.getString("dash_endpoint", "https://stores.swiggy.com");
        this.C = com.airbnb.lottie.compose.a.l(string12 == null ? "" : string12, "/order-detail?orderId=");
        SharedPreferences sharedPreferences14 = this.f50655a;
        this.f50656c.getClass();
        String string13 = sharedPreferences14.getString("insta_max_endpoint", "https://instamax.swiggy.com");
        this.D = com.airbnb.lottie.compose.a.l(string13 == null ? "" : string13, "/order-detail?orderId=");
        SharedPreferences sharedPreferences15 = this.f50655a;
        this.f50656c.getClass();
        String string14 = sharedPreferences15.getString("insanelygood_endpoint", "https://insanelygood.swiggy.com/insanelygood");
        this.E = com.airbnb.lottie.compose.a.l(string14 != null ? string14 : "", "/order-detail?orderId=");
        this.F = string2.concat("/support/issues/handpicked_order?orderId=");
        this.G = string2.concat("/support/issues/dash_order?orderId=");
        this.H = string2.concat("/support/issues/dash_order?orderId=");
        this.I = string2.concat("/support/dineout-issues?action=details&orderId=");
        this.J = string2.concat("/support/dineout-issues?action=help&orderId=");
        this.K = (bVar2 == null || (editProfile = bVar2.getEditProfile()) == null) ? string2.concat("/my-account/profile-edit") : editProfile;
        this.L = (bVar2 == null || (logoutOptions = bVar2.getLogoutOptions()) == null) ? string2.concat("/my-account/logout-options") : logoutOptions;
        this.M = (bVar2 == null || (paymentModes = bVar2.getPaymentModes()) == null) ? string3.concat("/static-html/payment-modes") : paymentModes;
        this.N = (bVar2 == null || (refundStatus = bVar2.getRefundStatus()) == null) ? string2.concat("/my-account/refunds") : refundStatus;
    }
}
