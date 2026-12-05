package in.swiggy.android.compose.instamart.print.composable;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33573a;
    public final /* synthetic */ in.swiggy.android.compose.instamart.print.viewmodel.k b;

    public /* synthetic */ l(in.swiggy.android.compose.instamart.print.viewmodel.k kVar, int i2) {
        this.f33573a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f33573a;
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = this.b;
        switch (i2) {
            case 0:
                kVar.b4();
                return Unit.f87273a;
            case 1:
                y yVar = kVar.f33699i;
                in.swiggy.android.listingkit.interfaces.k kVar2 = kVar.f33700j;
                SharedPreferences sharedPreferences = kVar.f33701k;
                yVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences);
            case 2:
                return in.swiggy.android.commonsui.utils.dls.j.a(kVar.n, BusinessLine.Instamart, null, null, false, false, 1022);
            case 3:
                return Integer.valueOf(kVar.f33697g.n(in.swiggy.android.commonsui.ui.g.dimen_31dp));
            case 4:
                return in.swiggy.android.commonsui.utils.dls.j.a(kVar.n, BusinessLine.Instamart, null, null, false, false, 990);
            case 5:
                return Integer.valueOf(kVar.f33697g.n(in.swiggy.android.commonsui.ui.g.dimen_188dp));
            default:
                String string = kVar.q.getString("error_messages_v2", null);
                if (string == null) {
                    string = "";
                }
                return com.facebook.appevents.j.T(string, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
        }
    }
}
