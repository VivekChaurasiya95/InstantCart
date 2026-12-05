package in.swiggy.android.commonapp.search.compose.result;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f31680a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f31682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.illustration.o f31683e;

    public q(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.view.illustration.o oVar) {
        kVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        oVar.getClass();
        this.f31680a = kVar;
        this.b = cVar;
        this.f31681c = aVar2;
        this.f31682d = sharedPreferences;
        this.f31683e = oVar;
    }

    public final in.swiggy.android.widget.compose.kit.h0 a(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        int i2 = in.swiggy.android.searchresults.m.search_empty_state_title;
        in.swiggy.android.mvvm.services.k kVar = this.f31680a;
        String string = kVar.getString(i2);
        String string2 = kVar.getString(in.swiggy.android.searchresults.m.search_empty_state_description);
        try {
            in.swiggy.android.analytics.interfaces.a aVar = this.f31681c;
            HashMap mapE = kotlin.collections.p0.e(new Pair("queryUniqueId", str2), new Pair("query", str));
            aVar.getClass();
            aVar.a(aVar.s("explore", "impression-error-card", "-", 9999, in.swiggy.android.logging.error.b.a(string, string2, "no-results-found", str3, mapE), null));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
        int i3 = in.swiggy.android.searchresults.i.error_no_results;
        int iA = kVar.a(in.swiggy.android.commonsui.ui.f.v3_error_color);
        String str4 = !StringsKt.T(str) ? str : null;
        return in.swiggy.android.mxn.feature.floatingwidget.view.a.a(new in.swiggy.android.widget.search.error.compose.c("search_result_empty", new in.swiggy.android.widget.search.error.compose.a(i3, string, string2, iA, null, str4 != null ? kVar.d(in.swiggy.android.searchcommons.l.search_no_match_found, str4) : null, 16), new in.swiggy.android.widget.restaurant.commons.i(21)));
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final in.swiggy.android.widget.compose.kit.h0 b(in.swiggy.android.compose.search.result.t tVar, String str, String str2, String str3, in.swiggy.android.accounts.components.ui.header.m mVar, in.swiggy.android.accounts.components.ui.header.m mVar2) {
        String string;
        String string2;
        int i2;
        String str4;
        String str5;
        String str6;
        Function0 aVar;
        int i3;
        String str7;
        in.swiggy.android.commonsui.view.illustration.m mVar3;
        in.swiggy.android.logging.error.a aVar2;
        String str8;
        String str9;
        in.swiggy.android.logging.error.a aVar3;
        tVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        boolean zEquals = tVar.equals(in.swiggy.android.compose.search.result.q.f37164a);
        in.swiggy.android.mvvm.services.k kVar = this.f31680a;
        try {
            if (!zEquals) {
                if (tVar.equals(in.swiggy.android.compose.search.result.p.f37163a)) {
                    String string3 = this.f31682d.getString("error_messages_v2", null);
                    if (string3 == null) {
                        string3 = "";
                    }
                    String strT = com.facebook.appevents.j.T(string3, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
                    in.swiggy.android.commonsui.view.illustration.n nVarA = this.f31683e.a(in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE, strT != null ? strT : "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}", in.swiggy.android.constants.e.a("explore"));
                    if (nVarA == null || (mVar3 = nVarA.f32856a) == null) {
                        mVar3 = in.swiggy.android.constants.e.f39053a;
                    }
                    String string4 = mVar3.b;
                    if (string4 == null || string4.length() == 0) {
                        string4 = null;
                    }
                    if (string4 == null) {
                        string4 = kVar.getString(in.swiggy.android.commonsui.ui.n.we_are_taking_a_tiny_break);
                    }
                    String string5 = mVar3.f32853c;
                    if (string5 == null || string5.length() == 0) {
                        string5 = null;
                    }
                    if (string5 == null) {
                        string5 = kVar.getString(in.swiggy.android.commonsui.ui.n.our_server_needs_some_time);
                    }
                    str5 = string5;
                    i3 = in.swiggy.android.viewmodelfactoryutils.h.error_throttle;
                    str6 = "throttle-error";
                    str7 = string4;
                    aVar = null;
                } else if (tVar instanceof in.swiggy.android.compose.search.result.n) {
                    in.swiggy.android.compose.search.result.n nVar = (in.swiggy.android.compose.search.result.n) tVar;
                    String string6 = nVar.f36929a;
                    if (string6 == null || string6.length() == 0) {
                        string6 = null;
                    }
                    if (string6 == null) {
                        string6 = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.blackzone_title);
                    }
                    String string7 = nVar.b;
                    if (string7 == null || string7.length() == 0) {
                        string7 = null;
                    }
                    if (string7 == null) {
                        string7 = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.blackzone_message);
                    }
                    i2 = in.swiggy.android.viewmodelfactoryutils.h.error_black_zone;
                    ref$ObjectRef.f87429a = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.tooltip_change_location_cta);
                    str7 = string6;
                    aVar = new in.swiggy.android.clusterwidget.themedrop.a(18);
                    str6 = "click-location-black-zone-retry";
                    str5 = string7;
                    i3 = i2;
                } else if (tVar.equals(in.swiggy.android.compose.search.result.o.f36940a)) {
                    string = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.no_results_found_listing_title);
                    String string8 = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.no_results_found_listing_message);
                    i2 = in.swiggy.android.viewmodelfactoryutils.h.error_new_location;
                    ref$ObjectRef.f87429a = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.change_address);
                    str6 = "click-location-unserviceable-retry";
                    str5 = string8;
                    aVar = new in.swiggy.android.clusterwidget.themedrop.a(19);
                } else if (tVar instanceof in.swiggy.android.compose.search.result.r) {
                    String string9 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                    String str10 = ((in.swiggy.android.compose.search.result.r) tVar).f37165a;
                    int i4 = in.swiggy.android.commonsui.ui.h.error_descriptive;
                    ref$ObjectRef.f87429a = kVar.getString(in.swiggy.android.commonsui.ui.n.retry);
                    str5 = str10;
                    i3 = i4;
                    str6 = "service-error";
                    str7 = string9;
                    aVar = mVar2;
                } else {
                    if (!tVar.equals(in.swiggy.android.compose.search.result.s.f37166a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    if (((in.swiggy.android.commons.utils.contextservice.b) this.b).J()) {
                        string = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                        string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
                        i2 = in.swiggy.android.viewmodelfactoryutils.h.error_generic;
                        str4 = "miscellaneous_error";
                    } else {
                        string = kVar.getString(in.swiggy.android.commonsui.ui.n.connection_error_title);
                        string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.network_not_available_message);
                        i2 = in.swiggy.android.commonsui.ui.h.error_descriptive;
                        str4 = "internet-error";
                    }
                    ref$ObjectRef.f87429a = kVar.getString(in.swiggy.android.commonsui.ui.n.retry);
                    str5 = string2;
                    str6 = str4;
                    aVar = mVar2;
                }
                aVar2 = new in.swiggy.android.logging.error.a("explore", str3, null);
                in.swiggy.android.logging.error.b.e(this.f31681c, str7, str5, str6, aVar2, null, kotlin.collections.p0.e(new Pair("query", str), new Pair("queryUniqueId", str2)), 32);
                if (aVar != null) {
                    try {
                        try {
                            str8 = str6;
                            try {
                                in.swiggy.android.logging.error.b.c(this.f31681c, str7, str5, (String) ref$ObjectRef.f87429a, str8, aVar2, null);
                                str9 = str8;
                                aVar3 = aVar2;
                            } catch (Exception unused) {
                                str9 = str8;
                                aVar3 = aVar2;
                            }
                        } catch (CancellationException e2) {
                            throw e2;
                        }
                    } catch (Exception unused2) {
                        str9 = str6;
                        aVar3 = aVar2;
                    }
                } else {
                    str9 = str6;
                    aVar3 = aVar2;
                }
                int iA = kVar.a(in.swiggy.android.commonsui.ui.f.v3_error_color);
                String str11 = (String) ref$ObjectRef.f87429a;
                String str12 = str5;
                String str13 = str7;
                return in.swiggy.android.mxn.feature.floatingwidget.view.a.a(new in.swiggy.android.widget.search.error.compose.c("search_result_error", new in.swiggy.android.widget.search.error.compose.a(i3, str13, str12, iA, str11 != null ? new in.swiggy.android.widget.search.error.compose.b(str11, kVar.a(in.swiggy.android.commonsui.ui.f.error_button_color)) : null, null, 32), new in.swiggy.android.apputils.m(aVar, mVar, this, str13, str12, ref$ObjectRef, str9, aVar3)));
            }
            string = kVar.getString(in.swiggy.android.commonsui.ui.n.we_are_taking_a_tiny_break);
            String string10 = kVar.getString(in.swiggy.android.commonsui.ui.n.our_server_needs_some_time);
            i2 = in.swiggy.android.viewmodelfactoryutils.h.error_internal;
            str5 = string10;
            aVar = null;
            str6 = "internal-server-error";
            in.swiggy.android.logging.error.b.e(this.f31681c, str7, str5, str6, aVar2, null, kotlin.collections.p0.e(new Pair("query", str), new Pair("queryUniqueId", str2)), 32);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused3) {
        }
        str7 = string;
        i3 = i2;
        aVar2 = new in.swiggy.android.logging.error.a("explore", str3, null);
        if (aVar != null) {
            str8 = str6;
            in.swiggy.android.logging.error.b.c(this.f31681c, str7, str5, (String) ref$ObjectRef.f87429a, str8, aVar2, null);
            str9 = str8;
            aVar3 = aVar2;
        } else {
            str9 = str6;
            aVar3 = aVar2;
        }
        int iA2 = kVar.a(in.swiggy.android.commonsui.ui.f.v3_error_color);
        String str14 = (String) ref$ObjectRef.f87429a;
        String str15 = str5;
        String str16 = str7;
        return in.swiggy.android.mxn.feature.floatingwidget.view.a.a(new in.swiggy.android.widget.search.error.compose.c("search_result_error", new in.swiggy.android.widget.search.error.compose.a(i3, str16, str15, iA2, str14 != null ? new in.swiggy.android.widget.search.error.compose.b(str14, kVar.a(in.swiggy.android.commonsui.ui.f.error_button_color)) : null, null, 32), new in.swiggy.android.apputils.m(aVar, mVar, this, str16, str15, ref$ObjectRef, str9, aVar3)));
    }
}
