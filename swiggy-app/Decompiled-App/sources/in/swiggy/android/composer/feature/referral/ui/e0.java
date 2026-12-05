package in.swiggy.android.composer.feature.referral.ui;

import android.content.Context;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.composer.feature.referral.data.c1;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.grid.compose.k1;
import in.swiggy.android.widget.grid.compose.o1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38395a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f38396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38397d;

    public /* synthetic */ e0(androidx.compose.foundation.pager.f0 f0Var, int i2, androidx.compose.ui.q qVar, int i3) {
        this.f38395a = 17;
        this.b = f0Var;
        this.f38396c = i2;
        this.f38397d = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0356  */
    /* JADX WARN: Code duplicated, block: B:119:0x0364  */
    /* JADX WARN: Code duplicated, block: B:122:0x036b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0379  */
    /* JADX WARN: Code duplicated, block: B:127:0x0382  */
    /* JADX WARN: Code duplicated, block: B:130:0x038b  */
    /* JADX WARN: Code duplicated, block: B:135:0x039a A[Catch: Exception -> 0x0472, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x039f A[Catch: Exception -> 0x0472, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x03a5 A[Catch: Exception -> 0x0472, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x03aa A[Catch: Exception -> 0x0472, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03b0 A[Catch: Exception -> 0x0472, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03b5 A[Catch: Exception -> 0x0472, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03bb A[Catch: Exception -> 0x0472, TRY_LEAVE, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d6 A[Catch: Exception -> 0x0472, TryCatch #4 {Exception -> 0x0472, blocks: (B:133:0x0394, B:135:0x039a, B:149:0x03d0, B:151:0x03d6, B:153:0x03dc, B:155:0x03e2, B:157:0x03e8, B:198:0x046d, B:136:0x039f, B:138:0x03a5, B:139:0x03aa, B:141:0x03b0, B:142:0x03b5, B:144:0x03bb), top: B:318:0x0394 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0406 A[Catch: Exception -> 0x0433, TryCatch #3 {Exception -> 0x0433, blocks: (B:163:0x03f6, B:165:0x0406, B:167:0x0410, B:169:0x0416, B:171:0x041b, B:178:0x042d, B:179:0x0430), top: B:316:0x03f6 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x041b A[Catch: Exception -> 0x0433, TryCatch #3 {Exception -> 0x0433, blocks: (B:163:0x03f6, B:165:0x0406, B:167:0x0410, B:169:0x0416, B:171:0x041b, B:178:0x042d, B:179:0x0430), top: B:316:0x03f6 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0423 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x0435 A[Catch: Exception -> 0x045d, TRY_ENTER, TryCatch #1 {Exception -> 0x045d, blocks: (B:147:0x03c1, B:161:0x03f1, B:181:0x0435, B:183:0x043a, B:185:0x0440, B:188:0x0451, B:191:0x0458, B:196:0x0464, B:186:0x0448), top: B:312:0x03c1 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x043a A[Catch: Exception -> 0x045d, TryCatch #1 {Exception -> 0x045d, blocks: (B:147:0x03c1, B:161:0x03f1, B:181:0x0435, B:183:0x043a, B:185:0x0440, B:188:0x0451, B:191:0x0458, B:196:0x0464, B:186:0x0448), top: B:312:0x03c1 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0448 A[Catch: Exception -> 0x045d, TryCatch #1 {Exception -> 0x045d, blocks: (B:147:0x03c1, B:161:0x03f1, B:181:0x0435, B:183:0x043a, B:185:0x0440, B:188:0x0451, B:191:0x0458, B:196:0x0464, B:186:0x0448), top: B:312:0x03c1 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0451 A[Catch: Exception -> 0x045d, TryCatch #1 {Exception -> 0x045d, blocks: (B:147:0x03c1, B:161:0x03f1, B:181:0x0435, B:183:0x043a, B:185:0x0440, B:188:0x0451, B:191:0x0458, B:196:0x0464, B:186:0x0448), top: B:312:0x03c1 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0458 A[Catch: Exception -> 0x045d, TryCatch #1 {Exception -> 0x045d, blocks: (B:147:0x03c1, B:161:0x03f1, B:181:0x0435, B:183:0x043a, B:185:0x0440, B:188:0x0451, B:191:0x0458, B:196:0x0464, B:186:0x0448), top: B:312:0x03c1 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x045f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0462  */
    /* JADX WARN: Code duplicated, block: B:203:0x047e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0481  */
    /* JADX WARN: Code duplicated, block: B:207:0x0486  */
    /* JADX WARN: Code duplicated, block: B:209:0x048a  */
    /* JADX WARN: Code duplicated, block: B:210:0x048d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0497  */
    /* JADX WARN: Code duplicated, block: B:216:0x049e  */
    /* JADX WARN: Code duplicated, block: B:219:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:223:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:225:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:226:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:229:0x04c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:237:0x04da  */
    /* JADX WARN: Code duplicated, block: B:239:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:242:0x04e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:247:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:249:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:316:0x03f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0430 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0307  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String impressionObjectName;
        Map<String, String> mapC;
        String str;
        String str2;
        String strT;
        HttpUrl httpUrlV;
        HttpUrl httpUrl;
        in.swiggy.android.bottombar.j jVar;
        Object obj3;
        int i2;
        String host;
        int length;
        int i3;
        String strSubstring;
        BottomBarType bottomBarType;
        AnalyticsData analyticsData;
        String screenName;
        String clickObjectName;
        String value;
        String str3;
        String context;
        String string;
        String str4;
        String str5;
        boolean z;
        boolean z2;
        String strT2;
        HttpUrl httpUrl2;
        int length2;
        int iQ;
        int i4;
        int i5;
        char cCharAt;
        String strQueryParameter;
        List<String> listPathSegments;
        List<String> listPathSegments2;
        AnalyticsData analyticsData2;
        int i6 = this.f38395a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        int i7 = this.f38396c;
        Object obj4 = this.f38397d;
        Object obj5 = this.b;
        switch (i6) {
            case 0:
                ((Integer) obj2).getClass();
                c.q((in.swiggy.android.composer.feature.referral.data.g0) obj5, (h1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                c.h((in.swiggy.android.composer.feature.referral.data.g0) obj5, (Context) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.o((c1) obj5, (h1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.j((c1) obj5, (Context) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.restaurantclosing.a.a((in.swiggy.android.composer.feature.restaurantclosing.b) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1), i7);
                break;
            case 5:
                in.swiggy.android.tejas.feature.home.model.b bVar = (in.swiggy.android.tejas.feature.home.model.b) obj;
                int iIntValue = ((Integer) obj2).intValue();
                bVar.getClass();
                androidx.appcompat.app.t0 t0Var = ((in.swiggy.android.discovery.backToTop.c) obj5).f41645c;
                String requestId = bVar.getRequestId();
                String strD = ((in.swiggy.android.tejas.feature.home.model.b) obj4).d();
                requestId.getClass();
                strD.getClass();
                if (!t0Var.f317a) {
                    in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) t0Var.b;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cta-title", strD);
                    String string2 = JSONObjectInstrumentation.toString(jSONObject);
                    string2.getClass();
                    aVar.a(aVar.s("food-page", "impression-back-to-top-crouton", "", this.f38396c, string2, kotlin.collections.p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId), new Pair("facet_vpos", String.valueOf(iIntValue)))));
                }
                t0Var.f317a = true;
                break;
            case 6:
                Integer num = (Integer) obj2;
                num.getClass();
                ((String) obj).getClass();
                ((in.swiggy.android.dochatbot.viewmodels.x) obj5).b2.invoke((String) obj4, Integer.valueOf(i7), num);
                break;
            case 7:
                in.swiggy.android.feature.bottombar.l1bottombar.e eVar = (in.swiggy.android.feature.bottombar.l1bottombar.e) obj5;
                HashMap map = (HashMap) obj4;
                in.swiggy.android.bottombar.j jVar2 = (in.swiggy.android.bottombar.j) obj;
                in.swiggy.android.bottombar.j jVar3 = (in.swiggy.android.bottombar.j) obj2;
                jVar2.getClass();
                jVar3.getClass();
                in.swiggy.android.analytics.interfaces.a aVar2 = eVar.f47791a;
                AnalyticsData analyticsData3 = jVar2.B;
                String strA = in.swiggy.android.feature.bottombar.l1bottombar.e.a(eVar, analyticsData3 != null ? analyticsData3.getScreenName() : null, jVar3.f30804a);
                if (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) {
                    impressionObjectName = "impression-bottom-bar";
                }
                String str6 = impressionObjectName;
                String value2 = analyticsData3 != null ? analyticsData3.getValue() : null;
                String str7 = (in.swiggy.android.feature.bottombar.l1bottombar.d.b[eVar.n.ordinal()] != 1 || value2 == null || StringsKt.T(value2)) ? "L1" : value2;
                int i8 = i7 + 1;
                String context2 = analyticsData3 != null ? analyticsData3.getContext() : null;
                String string3 = (Intrinsics.e(context2, "{}") || context2 == null || StringsKt.T(context2)) ? null : StringsKt.u0(context2).toString();
                if (string3 == null) {
                    string3 = jVar2.f30804a;
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(strA, str6, str7, i8, string3, map);
                cVarS.getClass();
                aVar2.a(cVarS);
                break;
            case 8:
                in.swiggy.android.feature.bottombar.l1bottombar.e eVar2 = (in.swiggy.android.feature.bottombar.l1bottombar.e) obj5;
                in.swiggy.android.analytics.interfaces.a aVar3 = eVar2.f47791a;
                in.swiggy.android.bottombar.j jVar4 = (in.swiggy.android.bottombar.j) obj4;
                in.swiggy.android.bottombar.j jVar5 = (in.swiggy.android.bottombar.j) obj;
                in.swiggy.android.bottombar.j jVar6 = (in.swiggy.android.bottombar.j) obj2;
                jVar5.getClass();
                jVar6.getClass();
                BottomBarType bottomBarType2 = jVar4 != null ? jVar4.s : null;
                if (jVar4 == null || (analyticsData2 = jVar4.B) == null || (mapC = analyticsData2.getExtraData()) == null) {
                    mapC = kotlin.collections.p0.c();
                }
                HashMap mapD = eVar2.d(bottomBarType2, mapC);
                if (jVar4 == null || (str = jVar4.t) == null) {
                    str = "";
                }
                try {
                    try {
                        if (kotlin.text.x.x(str, "swiggy://", false)) {
                            strT = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                        } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                            strT = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                        } else if (!kotlin.text.x.x(str, "toing://", false)) {
                            if (kotlin.text.x.x(str, "instamart://", false)) {
                                strT = kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false);
                            } else {
                                str2 = str;
                            }
                            httpUrlV = com.airbnb.lottie.compose.a.v(str2, HttpUrl.INSTANCE);
                            if (!kotlin.text.x.x(str, "swiggy://", false)) {
                                httpUrl = httpUrlV;
                                if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) && !kotlin.text.x.x(str, "instamart://", false) && !kotlin.text.x.x(str, "swiggydiners://", false) && !kotlin.text.x.x(str, "toing://", false)) {
                                    if (httpUrl == null || (host = httpUrl.getHost()) == null) {
                                        host = "";
                                    }
                                    jVar = jVar6;
                                    obj3 = "{}";
                                    i2 = i7;
                                }
                                if (httpUrl != null) {
                                    httpUrl.query();
                                }
                                if (httpUrl != null || (listPathSegments2 = httpUrl.pathSegments()) == null) {
                                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                } else {
                                    new ArrayList(listPathSegments2);
                                }
                                if (httpUrl != null) {
                                    httpUrl.encodedPath();
                                }
                                if (!com.bumptech.glide.d.a0(host) && host.equals("openExternalApp")) {
                                    z = false;
                                    try {
                                        if (kotlin.text.x.x(str, "swiggy://", false)) {
                                            strT2 = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                                        } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                                            strT2 = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                                        } else if (kotlin.text.x.x(str, "toing://", false)) {
                                            strT2 = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                                        } else if (kotlin.text.x.x(str, "instamart://", false)) {
                                            strT2 = kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false);
                                        } else {
                                            strT2 = str;
                                        }
                                        try {
                                            httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.u0(strT2).toString());
                                            if (!kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
                                                try {
                                                    length2 = str.length();
                                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                                    i4 = iQ + 2;
                                                    if (length2 > i4 && str.charAt(iQ + 1) == '/' && str.charAt(i4) == '/') {
                                                        int i9 = iQ + 3;
                                                        for (i5 = i9; i5 < length2; i5++) {
                                                            cCharAt = str.charAt(i5);
                                                            if (cCharAt != '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                                                str.substring(i9, i5);
                                                            }
                                                            break;
                                                        }
                                                        str.substring(i9, i5);
                                                    }
                                                    break;
                                                } catch (Exception unused) {
                                                }
                                            } else if (httpUrl2 != null) {
                                                httpUrl2.getHost();
                                            }
                                            if (httpUrl2 != null) {
                                                httpUrl2.query();
                                            }
                                            if (httpUrl2 != null || (listPathSegments = httpUrl2.pathSegments()) == null) {
                                                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                            } else {
                                                new ArrayList(listPathSegments);
                                            }
                                            if (httpUrl2 != null) {
                                                httpUrl2.encodedPath();
                                            }
                                            if (httpUrl2 != null) {
                                                strQueryParameter = httpUrl2.queryParameter("pkg");
                                            } else {
                                                strQueryParameter = null;
                                            }
                                            if (strQueryParameter == null) {
                                                strQueryParameter = r11;
                                            }
                                            z = false;
                                            ((in.swiggy.android.commons.utils.contextservice.b) eVar2.f47801l).E().getPackageInfo(strQueryParameter, 0);
                                            z2 = true;
                                        } catch (Exception unused2) {
                                            z = false;
                                            z2 = z;
                                        }
                                    } catch (Exception unused3) {
                                    }
                                    mapD.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.IS_APP_INSTALLED, String.valueOf(z2));
                                }
                                if (jVar4 != null) {
                                    bottomBarType = jVar4.s;
                                } else {
                                    bottomBarType = null;
                                }
                                if (bottomBarType == BottomBarType.TYPE_FULL_IMAGE) {
                                    str4 = jVar5.f30806d;
                                    if (str4 == null) {
                                        str5 = r11;
                                    } else {
                                        str5 = str4;
                                    }
                                    mapD.put("asset_id", str5);
                                }
                                analyticsData = jVar5.B;
                                if (analyticsData != null) {
                                    screenName = analyticsData.getScreenName();
                                } else {
                                    screenName = null;
                                }
                                String strA2 = in.swiggy.android.feature.bottombar.l1bottombar.e.a(eVar2, screenName, jVar.f30804a);
                                if (analyticsData != null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                                    clickObjectName = "click-bottom-bar";
                                }
                                String str8 = clickObjectName;
                                if (analyticsData != null) {
                                    value = analyticsData.getValue();
                                } else {
                                    value = null;
                                }
                                if (in.swiggy.android.feature.bottombar.l1bottombar.d.b[eVar2.n.ordinal()] == 1 || value == null || StringsKt.T(value)) {
                                    str3 = "L1";
                                } else {
                                    str3 = value;
                                }
                                int i10 = i2 + 1;
                                if (analyticsData != null) {
                                    context = analyticsData.getContext();
                                } else {
                                    context = null;
                                }
                                if (!Intrinsics.e(context, obj3) || context == null || StringsKt.T(context)) {
                                    string = null;
                                } else {
                                    string = StringsKt.u0(context).toString();
                                }
                                if (string == null) {
                                    string = jVar5.f30804a;
                                }
                                in.swiggy.android.analytics.gtm.c cVarS2 = aVar3.s(strA2, str8, str3, i10, string, mapD);
                                cVarS2.getClass();
                                aVar3.d(cVarS2);
                            } else {
                                httpUrl = httpUrlV;
                            }
                            length = str.length();
                            jVar = jVar6;
                            obj3 = "{}";
                            i2 = i7;
                            int iQ2 = StringsKt.Q(str, ':', 0, 6);
                            i3 = iQ2 + 2;
                            if (length <= i3 && str.charAt(iQ2 + 1) == '/' && str.charAt(i3) == '/') {
                                int i11 = iQ2 + 3;
                                int i12 = i11;
                                while (i12 < length) {
                                    char cCharAt2 = str.charAt(i12);
                                    int i13 = length;
                                    if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                                        strSubstring = str.substring(i11, i12);
                                    } else {
                                        i12++;
                                        length = i13;
                                    }
                                    break;
                                }
                                strSubstring = str.substring(i11, i12);
                            } else {
                                strSubstring = r11;
                            }
                            host = strSubstring;
                            if (httpUrl != null) {
                                httpUrl.query();
                            }
                            if (httpUrl != null) {
                                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                            } else {
                                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                            }
                            if (httpUrl != null) {
                                httpUrl.encodedPath();
                            }
                            if (!com.bumptech.glide.d.a0(host)) {
                                z = false;
                                if (kotlin.text.x.x(str, "swiggy://", false)) {
                                    strT2 = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                                } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                                    strT2 = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                                } else if (kotlin.text.x.x(str, "toing://", false)) {
                                    strT2 = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                                } else if (kotlin.text.x.x(str, "instamart://", false)) {
                                    strT2 = kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false);
                                } else {
                                    strT2 = str;
                                }
                                httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.u0(strT2).toString());
                                if (kotlin.text.x.x(str, "swiggy://", false)) {
                                    length2 = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i4 = iQ + 2;
                                    if (length2 > i4) {
                                        int i14 = iQ + 3;
                                        while (i5 < length2) {
                                            cCharAt = str.charAt(i5);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i14, i5);
                                            break;
                                        }
                                        str.substring(i14, i5);
                                    }
                                } else {
                                    length2 = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i4 = iQ + 2;
                                    if (length2 > i4) {
                                        int i15 = iQ + 3;
                                        while (i5 < length2) {
                                            cCharAt = str.charAt(i5);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i15, i5);
                                            break;
                                        }
                                        str.substring(i15, i5);
                                    }
                                }
                                if (httpUrl2 != null) {
                                    httpUrl2.query();
                                }
                                if (httpUrl2 != null) {
                                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                } else {
                                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                }
                                if (httpUrl2 != null) {
                                    httpUrl2.encodedPath();
                                }
                                if (httpUrl2 != null) {
                                    strQueryParameter = httpUrl2.queryParameter("pkg");
                                } else {
                                    strQueryParameter = null;
                                }
                                if (strQueryParameter == null) {
                                    strQueryParameter = r11;
                                }
                                z = false;
                                ((in.swiggy.android.commons.utils.contextservice.b) eVar2.f47801l).E().getPackageInfo(strQueryParameter, 0);
                                z2 = true;
                                mapD.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.IS_APP_INSTALLED, String.valueOf(z2));
                            }
                            if (jVar4 != null) {
                                bottomBarType = jVar4.s;
                            } else {
                                bottomBarType = null;
                            }
                            if (bottomBarType == BottomBarType.TYPE_FULL_IMAGE) {
                                str4 = jVar5.f30806d;
                                if (str4 == null) {
                                    str5 = r11;
                                } else {
                                    str5 = str4;
                                }
                                mapD.put("asset_id", str5);
                            }
                            analyticsData = jVar5.B;
                            if (analyticsData != null) {
                                screenName = analyticsData.getScreenName();
                            } else {
                                screenName = null;
                            }
                            String strA3 = in.swiggy.android.feature.bottombar.l1bottombar.e.a(eVar2, screenName, jVar.f30804a);
                            if (analyticsData != null) {
                                clickObjectName = "click-bottom-bar";
                            } else {
                                clickObjectName = "click-bottom-bar";
                            }
                            String str9 = clickObjectName;
                            if (analyticsData != null) {
                                value = analyticsData.getValue();
                            } else {
                                value = null;
                            }
                            if (in.swiggy.android.feature.bottombar.l1bottombar.d.b[eVar2.n.ordinal()] == 1) {
                                str3 = "L1";
                            } else {
                                str3 = "L1";
                            }
                            int i16 = i2 + 1;
                            if (analyticsData != null) {
                                context = analyticsData.getContext();
                            } else {
                                context = null;
                            }
                            if (Intrinsics.e(context, obj3)) {
                                string = null;
                            } else {
                                string = null;
                            }
                            if (string == null) {
                                string = jVar5.f30804a;
                            }
                            in.swiggy.android.analytics.gtm.c cVarS3 = aVar3.s(strA3, str9, str3, i16, string, mapD);
                            cVarS3.getClass();
                            aVar3.d(cVarS3);
                        } else {
                            strT = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                        }
                        if (!kotlin.text.x.x(str, "swiggy://", false)) {
                            httpUrl = httpUrlV;
                            if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                            }
                            if (httpUrl != null) {
                                httpUrl.query();
                            }
                            if (httpUrl != null) {
                                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                            } else {
                                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                            }
                            if (httpUrl != null) {
                                httpUrl.encodedPath();
                            }
                            if (!com.bumptech.glide.d.a0(host)) {
                                z = false;
                                if (kotlin.text.x.x(str, "swiggy://", false)) {
                                    strT2 = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                                } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                                    strT2 = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                                } else if (kotlin.text.x.x(str, "toing://", false)) {
                                    strT2 = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                                } else if (kotlin.text.x.x(str, "instamart://", false)) {
                                    strT2 = kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false);
                                } else {
                                    strT2 = str;
                                }
                                httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.u0(strT2).toString());
                                if (kotlin.text.x.x(str, "swiggy://", false)) {
                                    length2 = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i4 = iQ + 2;
                                    if (length2 > i4) {
                                        int i17 = iQ + 3;
                                        while (i5 < length2) {
                                            cCharAt = str.charAt(i5);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i17, i5);
                                            break;
                                        }
                                        str.substring(i17, i5);
                                    }
                                } else {
                                    length2 = str.length();
                                    iQ = StringsKt.Q(str, ':', 0, 6);
                                    i4 = iQ + 2;
                                    if (length2 > i4) {
                                        int i18 = iQ + 3;
                                        while (i5 < length2) {
                                            cCharAt = str.charAt(i5);
                                            if (cCharAt != '#') {
                                            }
                                            str.substring(i18, i5);
                                            break;
                                        }
                                        str.substring(i18, i5);
                                    }
                                }
                                if (httpUrl2 != null) {
                                    httpUrl2.query();
                                }
                                if (httpUrl2 != null) {
                                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                } else {
                                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                }
                                if (httpUrl2 != null) {
                                    httpUrl2.encodedPath();
                                }
                                if (httpUrl2 != null) {
                                    strQueryParameter = httpUrl2.queryParameter("pkg");
                                } else {
                                    strQueryParameter = null;
                                }
                                if (strQueryParameter == null) {
                                    strQueryParameter = r11;
                                }
                                z = false;
                                ((in.swiggy.android.commons.utils.contextservice.b) eVar2.f47801l).E().getPackageInfo(strQueryParameter, 0);
                                z2 = true;
                                mapD.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.IS_APP_INSTALLED, String.valueOf(z2));
                            }
                            if (jVar4 != null) {
                                bottomBarType = jVar4.s;
                            } else {
                                bottomBarType = null;
                            }
                            if (bottomBarType == BottomBarType.TYPE_FULL_IMAGE) {
                                str4 = jVar5.f30806d;
                                if (str4 == null) {
                                    str5 = r11;
                                } else {
                                    str5 = str4;
                                }
                                mapD.put("asset_id", str5);
                            }
                            analyticsData = jVar5.B;
                            if (analyticsData != null) {
                                screenName = analyticsData.getScreenName();
                            } else {
                                screenName = null;
                            }
                            String strA4 = in.swiggy.android.feature.bottombar.l1bottombar.e.a(eVar2, screenName, jVar.f30804a);
                            if (analyticsData != null) {
                                clickObjectName = "click-bottom-bar";
                            } else {
                                clickObjectName = "click-bottom-bar";
                            }
                            String str10 = clickObjectName;
                            if (analyticsData != null) {
                                value = analyticsData.getValue();
                            } else {
                                value = null;
                            }
                            if (in.swiggy.android.feature.bottombar.l1bottombar.d.b[eVar2.n.ordinal()] == 1) {
                                str3 = "L1";
                            } else {
                                str3 = "L1";
                            }
                            int i19 = i2 + 1;
                            if (analyticsData != null) {
                                context = analyticsData.getContext();
                            } else {
                                context = null;
                            }
                            if (Intrinsics.e(context, obj3)) {
                                string = null;
                            } else {
                                string = null;
                            }
                            if (string == null) {
                                string = jVar5.f30804a;
                            }
                            in.swiggy.android.analytics.gtm.c cVarS4 = aVar3.s(strA4, str10, str3, i19, string, mapD);
                            cVarS4.getClass();
                            aVar3.d(cVarS4);
                        } else {
                            httpUrl = httpUrlV;
                        }
                        int iQ3 = StringsKt.Q(str, ':', 0, 6);
                        i3 = iQ3 + 2;
                        if (length <= i3) {
                            strSubstring = r11;
                        } else {
                            strSubstring = r11;
                        }
                        host = strSubstring;
                    } catch (Exception unused4) {
                        host = r11;
                    }
                    length = str.length();
                    jVar = jVar6;
                    obj3 = "{}";
                    i2 = i7;
                } catch (Exception unused5) {
                    jVar = jVar6;
                    obj3 = "{}";
                    i2 = i7;
                }
                str2 = strT;
                httpUrlV = com.airbnb.lottie.compose.a.v(str2, HttpUrl.INSTANCE);
                if (httpUrl != null) {
                    httpUrl.query();
                }
                if (httpUrl != null) {
                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                } else {
                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                }
                if (httpUrl != null) {
                    httpUrl.encodedPath();
                }
                if (!com.bumptech.glide.d.a0(host)) {
                    z = false;
                    if (kotlin.text.x.x(str, "swiggy://", false)) {
                        strT2 = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT2 = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (kotlin.text.x.x(str, "toing://", false)) {
                        strT2 = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                    } else if (kotlin.text.x.x(str, "instamart://", false)) {
                        strT2 = kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false);
                    } else {
                        strT2 = str;
                    }
                    httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.u0(strT2).toString());
                    if (kotlin.text.x.x(str, "swiggy://", false)) {
                        length2 = str.length();
                        iQ = StringsKt.Q(str, ':', 0, 6);
                        i4 = iQ + 2;
                        if (length2 > i4) {
                            int i110 = iQ + 3;
                            while (i5 < length2) {
                                cCharAt = str.charAt(i5);
                                if (cCharAt != '#') {
                                }
                                str.substring(i110, i5);
                                break;
                            }
                            str.substring(i110, i5);
                        }
                    } else {
                        length2 = str.length();
                        iQ = StringsKt.Q(str, ':', 0, 6);
                        i4 = iQ + 2;
                        if (length2 > i4) {
                            int i111 = iQ + 3;
                            while (i5 < length2) {
                                cCharAt = str.charAt(i5);
                                if (cCharAt != '#') {
                                }
                                str.substring(i111, i5);
                                break;
                            }
                            str.substring(i111, i5);
                        }
                    }
                    if (httpUrl2 != null) {
                        httpUrl2.query();
                    }
                    if (httpUrl2 != null) {
                        kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    }
                    if (httpUrl2 != null) {
                        httpUrl2.encodedPath();
                    }
                    if (httpUrl2 != null) {
                        strQueryParameter = httpUrl2.queryParameter("pkg");
                    } else {
                        strQueryParameter = null;
                    }
                    if (strQueryParameter == null) {
                        strQueryParameter = r11;
                    }
                    z = false;
                    ((in.swiggy.android.commons.utils.contextservice.b) eVar2.f47801l).E().getPackageInfo(strQueryParameter, 0);
                    z2 = true;
                    mapD.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.IS_APP_INSTALLED, String.valueOf(z2));
                }
                if (jVar4 != null) {
                    bottomBarType = jVar4.s;
                } else {
                    bottomBarType = null;
                }
                if (bottomBarType == BottomBarType.TYPE_FULL_IMAGE) {
                    str4 = jVar5.f30806d;
                    if (str4 == null) {
                        str5 = r11;
                    } else {
                        str5 = str4;
                    }
                    mapD.put("asset_id", str5);
                }
                analyticsData = jVar5.B;
                if (analyticsData != null) {
                    screenName = analyticsData.getScreenName();
                } else {
                    screenName = null;
                }
                String strA5 = in.swiggy.android.feature.bottombar.l1bottombar.e.a(eVar2, screenName, jVar.f30804a);
                if (analyticsData != null) {
                    clickObjectName = "click-bottom-bar";
                } else {
                    clickObjectName = "click-bottom-bar";
                }
                String str11 = clickObjectName;
                if (analyticsData != null) {
                    value = analyticsData.getValue();
                } else {
                    value = null;
                }
                if (in.swiggy.android.feature.bottombar.l1bottombar.d.b[eVar2.n.ordinal()] == 1) {
                    str3 = "L1";
                } else {
                    str3 = "L1";
                }
                int i112 = i2 + 1;
                if (analyticsData != null) {
                    context = analyticsData.getContext();
                } else {
                    context = null;
                }
                if (Intrinsics.e(context, obj3)) {
                    string = null;
                } else {
                    string = null;
                }
                if (string == null) {
                    string = jVar5.f30804a;
                }
                in.swiggy.android.analytics.gtm.c cVarS5 = aVar3.s(strA5, str11, str3, i112, string, mapD);
                cVarS5.getClass();
                aVar3.d(cVarS5);
                break;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.header_widget.ui.q.b((androidx.compose.ui.q) obj5, (in.swiggy.android.header_widget.data.a) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.l((androidx.compose.ui.q) obj5, (y2) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.h.d((in.swiggy.android.track.v4.data.trackactions.j) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 12:
                ((Integer) obj2).intValue();
                in.swiggy.android.dish.dishviewmodels.s.g((in.swiggy.android.track.v4.data.trackactions.n) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.l((androidx.compose.ui.graphics.m0) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.animated.carousel.compose.p.a((in.swiggy.android.widget.animated.carousel.compose.kit.n) obj5, (Function1) obj4, nVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.compact.item.v2.compose.g.h((in.swiggy.android.widget.compact.item.v2.compose.kit.j) obj5, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 16:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.deal.and.offer.compose.r.o((in.swiggy.android.widget.deal.and.offer.compose.kit.t) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.p((androidx.compose.foundation.pager.f0) obj5, i7, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.discovery.card.compose.k.c((in.swiggy.android.widget.discovery.card.compose.kit.k) obj5, (Function1) obj4, nVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.q((in.swiggy.android.widget.dish.compose.kit.a0) obj5, (String) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 20:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.entity.masthead.compose.m.i((in.swiggy.android.widget.entity.masthead.compose.kit.l) obj5, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.i((k1) obj5, (o1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.p.g((List) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.loginlimit.h.d((in.swiggy.android.widget.grid.text.box.v2.compose.kit.b) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.a((in.swiggy.android.widget.horizontal.menu.item.compose.kit.w) obj5, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.a((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.u) obj5, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.instamart.tooltip.compose.b.b((in.swiggy.android.widget.instamart.tooltip.compose.kit.d) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                com.facebook.appevents.iap.t.e((in.swiggy.android.widget.label.compose.f) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            case 28:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.loud.offer.compose.a.a((in.swiggy.android.widget.loud.offer.compose.kit.d) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.egregiouscart.d.a((in.swiggy.android.widget.menu.category.footer.compose.kit.a) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e0(in.swiggy.android.composer.feature.restaurantclosing.b bVar, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f38395a = 4;
        this.b = bVar;
        this.f38397d = qVar;
        this.f38396c = i3;
    }

    public /* synthetic */ e0(in.swiggy.android.widget.animated.carousel.compose.kit.n nVar, Function1 function1, int i2) {
        this.f38395a = 14;
        this.b = nVar;
        this.f38397d = function1;
        this.f38396c = i2;
    }

    public /* synthetic */ e0(in.swiggy.android.widget.discovery.card.compose.kit.k kVar, Function1 function1, int i2) {
        this.f38395a = 18;
        this.b = kVar;
        this.f38397d = function1;
        this.f38396c = i2;
    }

    public /* synthetic */ e0(in.swiggy.android.widget.label.compose.f fVar, Function0 function0, int i2) {
        this.f38395a = 27;
        this.b = fVar;
        this.f38397d = function0;
        this.f38396c = i2;
    }

    public /* synthetic */ e0(Object obj, int i2, Object obj2, int i3) {
        this.f38395a = i3;
        this.b = obj;
        this.f38396c = i2;
        this.f38397d = obj2;
    }

    public /* synthetic */ e0(Object obj, Object obj2, int i2, int i3) {
        this.f38395a = i3;
        this.b = obj;
        this.f38397d = obj2;
        this.f38396c = i2;
    }
}
