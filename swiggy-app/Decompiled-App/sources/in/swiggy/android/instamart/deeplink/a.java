package in.swiggy.android.instamart.deeplink;

import android.net.Uri;
import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.apputils.bottombar.c;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imPdp.deeplink.NativePDPProcessor;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.im.feature.model.IMMigrationDataModel;
import in.swiggy.android.tejas.utils.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f53530a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f53531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f53532d;

    public a(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, c cVar, in.swiggy.android.differentialapps.b bVar2) {
        bVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        this.f53530a = bVar;
        this.b = cVar;
        this.f53531c = bVar2;
    }

    public static String a(Uri uri, String str, String str2, String str3) {
        String queryParameter = uri.getQueryParameter(str2);
        if (queryParameter == null || StringsKt.T(queryParameter)) {
            return str;
        }
        if (str3.equals("collection.brand")) {
            queryParameter = Uri.encode(queryParameter);
        }
        String strM = w.m(str3, "=", queryParameter);
        return !StringsKt.T(str) ? w.m(str, "&", strM) : strM;
    }

    public static boolean e(String str) {
        str.getClass();
        return StringsKt.K(str, "https://www.swiggy.com/instamart", false) || StringsKt.K(str, "www.swiggy.com/stores/instamart/p/", false) || StringsKt.K(str, "instamart.in", true);
    }

    public static boolean f(Uri uri) {
        String host = uri.getHost();
        if (host == null) {
            return false;
        }
        String lowerCase = host.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase.equals("instamart.in") || lowerCase.equals("www.instamart.in");
    }

    public static String h(String str) {
        Uri uri = Uri.parse("swiggy://stores/instamart");
        Regex regex = new Regex("^(https://)?www\\.swiggy\\.com/instamart/city/[^/?#]+/?$");
        try {
            String string = Uri.parse(str).buildUpon().clearQuery().toString();
            string.getClass();
            if (!string.equals("https://www.swiggy.com/instamart") && !string.equals("https://www.swiggy.com/instamart/") && !regex.f(string)) {
                if (!x.x(str, "https://www.swiggy.com/instamart", false) && !x.x(str, "www.swiggy.com/stores/instamart/p/", false)) {
                    Uri uri2 = Uri.parse(str);
                    uri2.getClass();
                    if (!f(uri2)) {
                        return str;
                    }
                }
                return "swiggy://webviewV2?webview_url=".concat(x.t(str, "www.swiggy.com", "stores.swiggy.com", false));
            }
            String string2 = uri.toString();
            string2.getClass();
            return string2;
        } catch (Exception unused) {
            String string3 = uri.toString();
            string3.getClass();
            return string3;
        }
    }

    public final boolean b(String str, Uri uri, IMMigrationDataModel iMMigrationDataModel) {
        boolean zK = StringsKt.K(str, "pageType=handpicked", false);
        boolean zK2 = StringsKt.K(str, "pageType=OFFERS", false);
        String queryParameter = uri.getQueryParameter("recipeId");
        boolean z = iMMigrationDataModel.getMxn() && !zK && !zK2 && (queryParameter == null || StringsKt.T(queryParameter));
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f53530a;
        return z || ((zK2 && ((in.swiggy.android.discovery.datamanager.c) bVar).A()) || (zK && ((in.swiggy.android.discovery.datamanager.c) bVar).x())) || ((in.swiggy.android.discovery.datamanager.c) bVar).C();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean c(String str) {
        String path;
        String strX0;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f53530a;
        str.getClass();
        try {
            Uri uri = Uri.parse(str);
            uri.getClass();
            if (f(uri) && (path = uri.getPath()) != null && (strX0 = StringsKt.x0(path, IOUtils.DIR_SEPARATOR_UNIX)) != null) {
                IMMigrationDataModel iMMigrationDataModelP = ((in.swiggy.android.discovery.datamanager.c) bVar).p();
                switch (strX0.hashCode()) {
                    case -2143336809:
                        if (strX0.equals("/search")) {
                            return ((in.swiggy.android.discovery.datamanager.c) bVar).C();
                        }
                        break;
                    case -1466318652:
                        if (strX0.equals("/collection-listing")) {
                            return iMMigrationDataModelP.getCollection();
                        }
                        break;
                    case 999497261:
                        if (strX0.equals("/category")) {
                            return ((in.swiggy.android.discovery.datamanager.c) bVar).v();
                        }
                        break;
                    case 1527398116:
                        if (strX0.equals("/category-listing")) {
                            return iMMigrationDataModelP.getCategoryListing();
                        }
                        break;
                    case 1561491041:
                        if (strX0.equals("/campaign-collection/listing")) {
                            return iMMigrationDataModelP.getCampaignCollection();
                        }
                        break;
                    case 1854265984:
                        if (strX0.equals("/campaign-collection/mxn")) {
                            return b(str, uri, iMMigrationDataModelP);
                        }
                        break;
                    default:
                        break;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean d(String str) {
        if (!((in.swiggy.android.discovery.datamanager.c) this.f53530a).w()) {
            return false;
        }
        this.f53531c.getClass();
        this.b.getClass();
        return c.b(str);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ce A[LOOP:26: B:98:0x02c8->B:100:0x02ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:113:0x0333 A[PHI: r10
  0x0333: PHI (r10v5 java.lang.String) = (r10v4 java.lang.String), (r10v26 java.lang.String) binds: [B:78:0x0243, B:112:0x0331] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0346  */
    /* JADX WARN: Code duplicated, block: B:128:0x0393 A[LOOP:3: B:126:0x038d->B:128:0x0393, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x04d5 A[LOOP:25: B:171:0x04cf->B:173:0x04d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x059b A[LOOP:24: B:187:0x0595->B:189:0x059b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x081e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0859 A[LOOP:10: B:256:0x0853->B:258:0x0859, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:261:0x0870  */
    /* JADX WARN: Code duplicated, block: B:271:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:273:0x08be  */
    /* JADX WARN: Code duplicated, block: B:277:0x08d7 A[LOOP:23: B:275:0x08d1->B:277:0x08d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:288:0x0928  */
    /* JADX WARN: Code duplicated, block: B:291:0x0930  */
    /* JADX WARN: Code duplicated, block: B:292:0x0938  */
    /* JADX WARN: Code duplicated, block: B:294:0x094c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0952  */
    /* JADX WARN: Code duplicated, block: B:297:0x0960  */
    /* JADX WARN: Code duplicated, block: B:298:0x0979  */
    /* JADX WARN: Code duplicated, block: B:301:0x0988  */
    /* JADX WARN: Code duplicated, block: B:305:0x09a1 A[LOOP:22: B:303:0x099b->B:305:0x09a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:317:0x0a05 A[LOOP:21: B:315:0x09ff->B:317:0x0a05, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:332:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:335:0x0aaa A[LOOP:12: B:333:0x0aa4->B:335:0x0aaa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:338:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:340:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:343:0x0aee A[LOOP:13: B:341:0x0ae8->B:343:0x0aee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:346:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:348:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:350:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:352:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:358:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:360:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:363:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:366:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:369:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:371:0x0b9a  */
    /* JADX WARN: Code duplicated, block: B:374:0x0bb7 A[LOOP:14: B:372:0x0bb1->B:374:0x0bb7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:377:0x0bce  */
    /* JADX WARN: Code duplicated, block: B:379:0x0bd6  */
    /* JADX WARN: Code duplicated, block: B:382:0x0bef A[LOOP:15: B:380:0x0be9->B:382:0x0bef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:385:0x0c06  */
    /* JADX WARN: Code duplicated, block: B:387:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:390:0x0c31 A[LOOP:16: B:388:0x0c2b->B:390:0x0c31, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:393:0x0c48  */
    /* JADX WARN: Code duplicated, block: B:395:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:397:0x0c5e  */
    /* JADX WARN: Code duplicated, block: B:405:0x0c80  */
    /* JADX WARN: Code duplicated, block: B:409:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:416:0x0cb2 A[Catch: Exception -> 0x0cc0, LOOP:17: B:414:0x0cac->B:416:0x0cb2, LOOP_END, TryCatch #0 {Exception -> 0x0cc0, blocks: (B:413:0x0c8e, B:414:0x0cac, B:416:0x0cb2, B:419:0x0cc2, B:420:0x0ccf, B:422:0x0cd5, B:423:0x0ce3, B:424:0x0cf3, B:426:0x0cf9, B:427:0x0d11, B:429:0x0d17, B:430:0x0d21), top: B:441:0x0c8e }] */
    /* JADX WARN: Code duplicated, block: B:422:0x0cd5 A[Catch: Exception -> 0x0cc0, LOOP:18: B:420:0x0ccf->B:422:0x0cd5, LOOP_END, TryCatch #0 {Exception -> 0x0cc0, blocks: (B:413:0x0c8e, B:414:0x0cac, B:416:0x0cb2, B:419:0x0cc2, B:420:0x0ccf, B:422:0x0cd5, B:423:0x0ce3, B:424:0x0cf3, B:426:0x0cf9, B:427:0x0d11, B:429:0x0d17, B:430:0x0d21), top: B:441:0x0c8e }] */
    /* JADX WARN: Code duplicated, block: B:426:0x0cf9 A[Catch: Exception -> 0x0cc0, TryCatch #0 {Exception -> 0x0cc0, blocks: (B:413:0x0c8e, B:414:0x0cac, B:416:0x0cb2, B:419:0x0cc2, B:420:0x0ccf, B:422:0x0cd5, B:423:0x0ce3, B:424:0x0cf3, B:426:0x0cf9, B:427:0x0d11, B:429:0x0d17, B:430:0x0d21), top: B:441:0x0c8e }] */
    /* JADX WARN: Code duplicated, block: B:429:0x0d17 A[Catch: Exception -> 0x0cc0, LOOP:20: B:427:0x0d11->B:429:0x0d17, LOOP_END, TryCatch #0 {Exception -> 0x0cc0, blocks: (B:413:0x0c8e, B:414:0x0cac, B:416:0x0cb2, B:419:0x0cc2, B:420:0x0ccf, B:422:0x0cd5, B:423:0x0ce3, B:424:0x0cf3, B:426:0x0cf9, B:427:0x0d11, B:429:0x0d17, B:430:0x0d21), top: B:441:0x0c8e }] */
    /* JADX WARN: Code duplicated, block: B:434:0x0d40  */
    /* JADX WARN: Code duplicated, block: B:441:0x0c8e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x0c76 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x012d  */
    /* JADX WARN: Code duplicated, block: B:490:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0146 A[LOOP:0: B:48:0x0140->B:50:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x015d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0175  */
    /* JADX WARN: Code duplicated, block: B:57:0x017b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0181  */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x020c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0245  */
    /* JADX WARN: Code duplicated, block: B:92:0x0285 A[Catch: Exception -> 0x0d46, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0d46, blocks: (B:5:0x000e, B:124:0x0366, B:92:0x0285), top: B:449:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b3  */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x015d, please report this as an issue */
    public final String g(String str) {
        String str2;
        String str3;
        String str4;
        boolean z;
        Uri uriA;
        Uri uriA2;
        String str5;
        Uri uriA3;
        String queryParameter;
        Uri uriA4;
        String lastPathSegment;
        List listSplit$default;
        String str6;
        Pair pair;
        String str7;
        Uri uriA5;
        boolean z2;
        String string;
        dagger.a aVar;
        IFeatureFlags iFeatureFlags;
        boolean zX;
        Uri uri;
        Uri uri2;
        LinkedHashMap linkedHashMap;
        Uri.Builder builderClearQuery;
        String str8;
        Iterator it;
        String path;
        Uri uriA6;
        Uri uriA7;
        Uri uriA8;
        String queryParameter2;
        String str9;
        String queryParameter3;
        String queryParameter4;
        Uri.Builder builderBuildUpon;
        Uri uriA9;
        String queryParameter5;
        String queryParameter6;
        Uri uriA10;
        Uri uriA11;
        Uri uriA12;
        String queryParameter7;
        Object failure;
        Uri uri3;
        Uri uriA13;
        String queryParameter8;
        Uri uri4;
        boolean zK;
        Uri uriA14;
        Uri uriA15;
        Uri uriA16;
        String strA;
        String queryParameter9;
        String queryParameter10;
        Uri uri5;
        Uri.Builder builderClearQuery2;
        ArrayList<String> arrayList;
        String queryParameter11;
        Uri uriA17;
        String path2;
        String path3;
        if (d(str)) {
            try {
                Uri uri6 = Uri.parse(str);
                uri6.getClass();
                String string2 = uri6.buildUpon().clearQuery().toString();
                string2.getClass();
                String strZ = StringsKt.Z(string2, RemoteSettings.FORWARD_SLASH_STRING);
                boolean zP = x.p(StringsKt.x0(strZ, IOUtils.DIR_SEPARATOR_UNIX), "instamart", false);
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f53530a;
                if ((zP || (f(uri6) && ((path3 = uri6.getPath()) == null || path3.length() == 0 || path3.equals(RemoteSettings.FORWARD_SLASH_STRING)))) && ((in.swiggy.android.discovery.datamanager.c) bVar).y()) {
                    Uri uri7 = Uri.parse("swiggy://discovery");
                    uri7.getClass();
                    Uri uriA18 = e.a(e.a(e.a(uri7, "screen_type", "landing"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "has_its_own_bottom_bar", "true");
                    Set<String> queryParameterNames = uri6.getQueryParameterNames();
                    queryParameterNames.getClass();
                    for (String str10 : queryParameterNames) {
                        uriA18.getClass();
                        uriA18 = e.a(uriA18, str10, uri6.getQueryParameter(str10));
                    }
                    String string3 = uriA18.toString();
                    string3.getClass();
                    return string3;
                }
                if (x.p(strZ, "instamart/category", false)) {
                    str2 = "swiggy://discovery";
                } else {
                    if (!f(uri6) || (path2 = uri6.getPath()) == null) {
                        str2 = "swiggy://discovery";
                    } else {
                        str2 = "swiggy://discovery";
                        if (x.x(path2, "/category", false)) {
                        }
                    }
                    if (x.p(strZ, "instamart/contextual_discovery_listing/halfcard", false)) {
                        uriA17 = Uri.parse("swiggy://contextual_discovery");
                        Set<String> queryParameterNames2 = uri6.getQueryParameterNames();
                        queryParameterNames2.getClass();
                        for (String str11 : queryParameterNames2) {
                            uriA17 = e.a(uriA17, str11, uri6.getQueryParameter(str11));
                        }
                        String string4 = uriA17.toString();
                        string4.getClass();
                        return string4;
                    }
                    if (x.p(strZ, "instamart/contextual_discovery_listing", false)) {
                        queryParameter10 = uri6.getQueryParameter("screen_name");
                        if (queryParameter10 == null) {
                            str9 = "store-menu-instamart";
                        } else {
                            str9 = StringsKt.T(queryParameter10) ? null : queryParameter10;
                            if (str9 == null) {
                                str9 = "store-menu-instamart";
                            }
                        }
                        Uri uriA19 = e.a(e.a(e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "split-page-overlay"), "page_type", "contextual_discovery_half_card"), "screen_name", str9);
                        uri5 = Uri.parse(x.t(str, "swiggy://stores/instamart/contextual_discovery_listing", "/api/v1/instamart/contextual_discovery", false));
                        builderClearQuery2 = uri5.buildUpon().clearQuery();
                        Set<String> queryParameterNames3 = uri5.getQueryParameterNames();
                        queryParameterNames3.getClass();
                        arrayList = new ArrayList();
                        for (Object obj : queryParameterNames3) {
                            if (!Intrinsics.e((String) obj, "screen_name")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str12 : arrayList) {
                            queryParameter11 = uri5.getQueryParameter(str12);
                            if (queryParameter11 != null) {
                                builderClearQuery2.appendQueryParameter(str12, queryParameter11);
                            }
                        }
                        String string5 = builderClearQuery2.build().toString();
                        string5.getClass();
                        String string6 = e.a(uriA19, "enrichedUrl", string5).toString();
                        string6.getClass();
                        return string6;
                    }
                    str3 = "";
                    if (x.p(strZ, "campaign-collection/mxn", false)) {
                        if (!StringsKt.K(str, "pageType=handpicked", false) && !StringsKt.K(str, "pageType=OFFERS", false)) {
                            queryParameter8 = uri6.getQueryParameter("recipeId");
                            if (queryParameter8 == null && !StringsKt.T(queryParameter8)) {
                                str4 = "campaign-collection/mxn";
                                str3 = "";
                            } else if (((in.swiggy.android.discovery.datamanager.c) bVar).p().getMxn()) {
                                uri4 = Uri.parse(str);
                                uri4.getClass();
                                zK = StringsKt.K(str, "pageType=PrintPage", false);
                                Uri uri8 = Uri.parse(str2);
                                uri8.getClass();
                                uriA14 = e.a(e.a(e.a(e.a(uri8, "screen_type", "collection"), "tags", "im_collection"), "launch_discovery_wrapper_fragment", "true"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                                if (zK) {
                                    uriA15 = e.a(uriA14, "excludeTab", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                } else {
                                    uriA15 = e.a(uriA14, "excludeTab", "true");
                                }
                                uriA16 = e.a(uriA15, "subPage", "instamart/campaign-collection/mxn-subpage");
                                Set<String> queryParameterNames4 = uri4.getQueryParameterNames();
                                queryParameterNames4.getClass();
                                for (String str13 : queryParameterNames4) {
                                    uriA16.getClass();
                                    uriA16 = e.a(uriA16, str13, uri4.getQueryParameter(str13));
                                }
                                if (Intrinsics.e(uri4.getQueryParameter("viewType"), "ITEM_PASS")) {
                                    uriA16.getClass();
                                    uriA16 = e.a(uriA16, "subPage", "instamart/item-pass-selection-page");
                                }
                                strA = a(uri4, a(uri4, "", "customerPage", "mxn.customer_page"), "mxn.customerPage", "mxn.customerPage");
                                queryParameter9 = uri4.getQueryParameter("mxn.bxgy.spin_id");
                                if (queryParameter9 != null && !StringsKt.T(queryParameter9)) {
                                    strA = a(uri4, strA, "mxn.bxgy.spin_id", "mxn.bxgy.spin_id");
                                }
                                uriA16.getClass();
                                String string7 = e.a(e.a(uriA16, "extraQueryParams", strA), "customerPage", "mxn").toString();
                                string7.getClass();
                                return string7;
                            }
                        }
                        str3 = "";
                        str4 = "campaign-collection/mxn";
                    } else {
                        str4 = "campaign-collection/mxn";
                    }
                    z = false;
                    if (x.p(strZ, str4, false)) {
                        if ((!StringsKt.K(str, "pageType=OFFERS", false) && ((in.swiggy.android.discovery.datamanager.c) bVar).A()) || (StringsKt.K(str, "pageType=handpicked", false) && ((in.swiggy.android.discovery.datamanager.c) bVar).x())) {
                            uri3 = Uri.parse(str);
                            uri3.getClass();
                            Uri uri9 = Uri.parse(str2);
                            uri9.getClass();
                            uriA13 = e.a(e.a(e.a(uri9, "screen_type", "collection"), "tags", "im_collection"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                            Set<String> queryParameterNames5 = uri3.getQueryParameterNames();
                            queryParameterNames5.getClass();
                            for (String str14 : queryParameterNames5) {
                                uriA13.getClass();
                                uriA13 = e.a(uriA13, str14, uri3.getQueryParameter(str14));
                            }
                            String string8 = uriA13.toString();
                            string8.getClass();
                            return string8;
                        }
                    }
                    if (!x.p(strZ, str4, z) && ((in.swiggy.android.discovery.datamanager.c) bVar).C()) {
                        try {
                            k kVar = Result.b;
                            Uri uri10 = Uri.parse(str);
                            uri10.getClass();
                            Uri uriA20 = e.a(uri10, "keep_back_stack", "true");
                            Set<String> queryParameterNames6 = uri10.getQueryParameterNames();
                            queryParameterNames6.getClass();
                            for (String str15 : queryParameterNames6) {
                                e.a(uriA20, str15, uri10.getQueryParameter(str15));
                            }
                            failure = uriA20.toString();
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        k kVar3 = Result.b;
                        if (failure instanceof Result.Failure) {
                            failure = str;
                        }
                        return (String) failure;
                    }
                    if (!x.p(strZ, "instamart/reorder", false) && ((in.swiggy.android.discovery.datamanager.c) bVar).B()) {
                        Uri uri11 = Uri.parse(str2);
                        uri11.getClass();
                        Uri uriA21 = e.a(e.a(e.a(uri11, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                        Set<String> queryParameterNames7 = uri6.getQueryParameterNames();
                        queryParameterNames7.getClass();
                        for (String str16 : queryParameterNames7) {
                            uriA21.getClass();
                            uriA21 = e.a(uriA21, str16, uri6.getQueryParameter(str16));
                        }
                        String strA2 = a(uri6, str3, "collectionId", "collection.id");
                        uriA21.getClass();
                        String string9 = e.a(uriA21, "extraQueryParams", strA2).toString();
                        string9.getClass();
                        return string9;
                    }
                    if ((!x.p(strZ, "instamart/category-listing", false) || (f(uri6) && x.p(strZ, "/category-listing", false))) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getCategoryListing()) {
                        Uri uri12 = Uri.parse(str2);
                        uri12.getClass();
                        uriA = e.a(e.a(e.a(e.a(e.a(uri12, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "subPage", "category-listing"), "excludeTab", "true");
                        Set<String> queryParameterNames8 = uri6.getQueryParameterNames();
                        queryParameterNames8.getClass();
                        for (String str17 : queryParameterNames8) {
                            uriA.getClass();
                            uriA = e.a(uriA, str17, uri6.getQueryParameter(str17));
                        }
                        String strA3 = a(uri6, a(uri6, a(uri6, a(uri6, str3, "categoryName", "category_listing.category_name"), "filterName", "category_listing.filter_name"), "taxonomyType", "category_listing.taxonomy_type"), "filterId", "category_listing.filter_id");
                        uriA.getClass();
                        String string10 = e.a(e.a(e.a(uriA, r31, strA3), "customerPage", "category_listing"), "launch_discovery_wrapper_fragment", "true").toString();
                        string10.getClass();
                        return string10;
                    }
                    if ((!x.p(strZ, "instamart/campaign-collection/listing", false) || (f(uri6) && x.p(strZ, "/campaign-collection/listing", false))) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getCampaignCollection()) {
                        Uri uri13 = Uri.parse(str2);
                        uri13.getClass();
                        uriA2 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(uri13, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "customerPage", "campaign_listing"), "excludeTab", "true"), "launch_discovery_wrapper_fragment", "true"), "subPage", "campaign-collection"), r31, a(uri6, str3, "collectionId", "collection.id"));
                        Set<String> queryParameterNames9 = uri6.getQueryParameterNames();
                        queryParameterNames9.getClass();
                        for (String str18 : queryParameterNames9) {
                            uriA2.getClass();
                            uriA2 = e.a(uriA2, str18, uri6.getQueryParameter(str18));
                        }
                        String string11 = uriA2.toString();
                        string11.getClass();
                        return string11;
                    }
                    if (!x.p(strZ, "instamart/personalised_mxn", false) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getMxn()) {
                        Uri uri14 = Uri.parse(str2);
                        uri14.getClass();
                        Uri uriA22 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(uri14, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "customerPage", "mxn"), "excludeTab", "true"), "launch_discovery_wrapper_fragment", "true"), "horizontalSplit", "true"), "subPage", "instamart/campaign-collection/mxn-subpage"), r31, a(uri6, a(uri6, str3, "mxn.customer_page", "mxn.customer_page"), "mxn.selectedTabId", "mxn.selectedTabId"));
                        Set<String> queryParameterNames10 = uri6.getQueryParameterNames();
                        queryParameterNames10.getClass();
                        for (String str19 : queryParameterNames10) {
                            uriA22.getClass();
                            uriA22 = e.a(uriA22, str19, uri6.getQueryParameter(str19));
                        }
                        String string12 = uriA22.toString();
                        string12.getClass();
                        return string12;
                    }
                    str5 = str3;
                    if (!x.p(strZ, "instamart/personalised_discovery", false) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getCampaignCollection()) {
                        Uri uri15 = Uri.parse(str2);
                        uri15.getClass();
                        Uri uriA23 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(uri15, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "customerPage", "contextual_discovery"), "excludeTab", "true"), "launch_discovery_wrapper_fragment", "true"), "horizontalSplit", "true");
                        try {
                            queryParameter7 = uri6.getQueryParameter("contextual_discovery.widget_context");
                            if (queryParameter7 == null || queryParameter7.length() == 0) {
                                queryParameter7 = null;
                            }
                        } catch (Exception unused) {
                        }
                        Uri uriA24 = (queryParameter7 == null || queryParameter7.length() == 0 || !queryParameter7.equals("WIDGET_CONTEXT_YMAL")) ? e.a(uriA23, "subPage", "instamart/ep/recently-browsed") : e.a(uriA23, "subPage", "instamart/ep/ymal");
                        Uri uriA25 = e.a(uriA24, r31, a(uri6, a(uri6, a(uri6, str5, "contextual_discovery.widget_context", "contextual_discovery.widget_context"), "contextual_discovery.eligible_categories", "contextual_discovery.eligible_categories"), "contextual_discovery.theme_id", "contextual_discovery.theme_id"));
                        Set<String> queryParameterNames11 = uri6.getQueryParameterNames();
                        queryParameterNames11.getClass();
                        for (String str20 : queryParameterNames11) {
                            uriA25.getClass();
                            uriA25 = e.a(uriA25, str20, uri6.getQueryParameter(str20));
                        }
                        String string13 = uriA25.toString();
                        string13.getClass();
                        return string13;
                    }
                    if (!x.p(strZ, "collection-listing", false) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getCollection()) {
                        Uri uri16 = Uri.parse(str2);
                        uri16.getClass();
                        Uri uriA26 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(uri16, "screen_type", "collection"), "tags", "im_collection"), "hasHeaderConfig", "true"), "subPage", "instamart/collection-listing-subpage"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "excludeTab", "true"), "customerPage", d.COLLECTION_PAGE_XP_KEY), "launch_discovery_wrapper_fragment", "true");
                        Set<String> queryParameterNames12 = uri6.getQueryParameterNames();
                        queryParameterNames12.getClass();
                        for (String str21 : queryParameterNames12) {
                            uriA26.getClass();
                            uriA26 = e.a(uriA26, str21, uri6.getQueryParameter(str21));
                        }
                        String strA4 = a(uri6, a(uri6, a(uri6, a(uri6, a(uri6, a(uri6, str5, "collectionId", "collection.id"), "brand", "collection.brand"), "layoutId", "layout_id"), "offerId", "collection.offerId"), "monetised", "collection.is_monetised"), "collection.view_context", "collection.view_context");
                        uriA26.getClass();
                        String string14 = e.a(uriA26, r31, strA4).toString();
                        string14.getClass();
                        return string14;
                    }
                    if (!x.p(strZ, "instamart/wishlist", false) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getCollection()) {
                        Uri uriA27 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(Uri.parse(str2), "screen_type", "collection"), "tags", "im_collection"), "hasHeaderConfig", "true"), "subPage", "instamart/wishlist-collection-subpage"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "excludeTab", "true"), "customerPage", uri6.getBooleanQueryParameter("showShoppingList", false) ? "list_landing_page" : "user_preference_list"), "launch_discovery_wrapper_fragment", "true");
                        Set<String> queryParameterNames13 = uri6.getQueryParameterNames();
                        queryParameterNames13.getClass();
                        for (String str22 : queryParameterNames13) {
                            uriA27 = e.a(uriA27, str22, uri6.getQueryParameter(str22));
                        }
                        String string15 = uriA27.toString();
                        string15.getClass();
                        return string15;
                    }
                    if (x.p(strZ, "instamart/item-pass-store", false)) {
                        uriA12 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(Uri.parse(str2), "screen_type", "collection"), "tags", "im_collection"), "hasHeaderConfig", "true"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "excludeTab", "true"), "customerPage", "item_pass"), "launch_discovery_wrapper_fragment", "true"), "subPage", "instamart/item-pass-store-page");
                        Set<String> queryParameterNames14 = uri6.getQueryParameterNames();
                        queryParameterNames14.getClass();
                        for (String str23 : queryParameterNames14) {
                            uriA12 = e.a(uriA12, str23, uri6.getQueryParameter(str23));
                        }
                        String string16 = uriA12.toString();
                        string16.getClass();
                        return string16;
                    }
                    if ((!x.p(strZ, "instamart/search", false) || (f(uri6) && x.p(strZ, "/search", false))) && ((in.swiggy.android.discovery.datamanager.c) bVar).C()) {
                        Uri uri17 = Uri.parse("swiggy://explore");
                        uri17.getClass();
                        uriA3 = e.a(e.a(e.a(e.a(uri17, "screen_type", "search"), "tags", "im_search"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), Labels.System.KEYBOARD, "true");
                        queryParameter = uri6.getQueryParameter("screenSource");
                        if (queryParameter != null || queryParameter.length() == 0) {
                            uriA3 = e.a(uriA3, "screenSource", "instamart");
                        }
                        Set<String> queryParameterNames15 = uri6.getQueryParameterNames();
                        queryParameterNames15.getClass();
                        for (String str24 : queryParameterNames15) {
                            uriA3.getClass();
                            uriA3 = e.a(uriA3, str24, uri6.getQueryParameter(str24));
                        }
                        String string17 = uriA3.toString();
                        string17.getClass();
                        return string17;
                    }
                    if ((!androidx.compose.ui.unit.a.C("[^?]*stores/instamart/p/.+", strZ) || androidx.compose.ui.unit.a.C("[^?]*instamart\\.in/p/.+", strZ)) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getPdp()) {
                        Uri uri18 = Uri.parse("swiggy://imNativePDP");
                        uri18.getClass();
                        uriA4 = e.a(e.a(uri18, "screen_type", NativePDPProcessor.PERF_SCREEN_NAME_PDP), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                        lastPathSegment = uri6.getLastPathSegment();
                        if (lastPathSegment == null) {
                            lastPathSegment = str5;
                        }
                        if (lastPathSegment.length() == 0) {
                            pair = new Pair(str5, str5);
                        } else {
                            listSplit$default = StringsKt__StringsKt.split$default(lastPathSegment, new String[]{"-"}, false, 0, 6, null);
                            if (listSplit$default.isEmpty()) {
                                pair = new Pair(lastPathSegment, str5);
                            } else {
                                str6 = (String) CollectionsKt.c0(listSplit$default);
                                if (androidx.compose.ui.unit.a.C("^[A-Z0-9]{6,}$", str6)) {
                                    pair = new Pair(CollectionsKt.b0(CollectionsKt.Q(listSplit$default), "-", null, null, null, 62), str6);
                                } else {
                                    pair = new Pair(lastPathSegment, str5);
                                }
                            }
                        }
                        str7 = (String) pair.b;
                        if (str7.length() > 0) {
                            uriA4 = e.a(uriA4, "spinId", str7);
                        }
                        Set<String> queryParameterNames16 = uri6.getQueryParameterNames();
                        queryParameterNames16.getClass();
                        for (String str25 : queryParameterNames16) {
                            uriA4.getClass();
                            uriA4 = e.a(uriA4, str25, uri6.getQueryParameter(str25));
                        }
                        String string18 = uriA4.toString();
                        string18.getClass();
                        return string18;
                    }
                    if ((!androidx.compose.ui.unit.a.C("[^?]*stores/instamart/item/[A-Za-z0-9]+(.*)", strZ) || androidx.compose.ui.unit.a.C("[^?]*instamart\\.in/item/.+", strZ)) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getPdp()) {
                        Uri uri19 = Uri.parse("swiggy://imNativePDP");
                        uri19.getClass();
                        uriA5 = e.a(e.a(e.a(uri19, "screen_type", NativePDPProcessor.PERF_SCREEN_NAME_PDP), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "product_id", uri6.getLastPathSegment());
                        Set<String> queryParameterNames17 = uri6.getQueryParameterNames();
                        queryParameterNames17.getClass();
                        for (String str26 : queryParameterNames17) {
                            uriA5.getClass();
                            uriA5 = e.a(uriA5, str26, uri6.getQueryParameter(str26));
                        }
                        String string19 = uriA5.toString();
                        string19.getClass();
                        return string19;
                    }
                    if (!androidx.compose.ui.unit.a.C("[^?]*/instamart/item/.+", strZ) && ((in.swiggy.android.discovery.datamanager.c) bVar).p().getPdp()) {
                        Uri uri20 = Uri.parse("swiggy://imNativePDP");
                        uri20.getClass();
                        Uri uriA28 = e.a(e.a(e.a(uri20, "screen_type", NativePDPProcessor.PERF_SCREEN_NAME_PDP), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "product_id", uri6.getLastPathSegment());
                        Set<String> queryParameterNames18 = uri6.getQueryParameterNames();
                        queryParameterNames18.getClass();
                        for (String str27 : queryParameterNames18) {
                            uriA28.getClass();
                            uriA28 = e.a(uriA28, str27, uri6.getQueryParameter(str27));
                        }
                        String string20 = uriA28.toString();
                        string20.getClass();
                        return string20;
                    }
                    if (x.p(strZ, "steal-deal", false)) {
                        Uri uri21 = Uri.parse("swiggy://miniOverlay");
                        uri21.getClass();
                        uriA11 = e.a(e.a(uri21, "screen_type", "mini-overlay"), "pageId", "steal_deal");
                        Set<String> queryParameterNames19 = uri6.getQueryParameterNames();
                        queryParameterNames19.getClass();
                        for (String str28 : queryParameterNames19) {
                            uriA11.getClass();
                            uriA11 = e.a(uriA11, str28, uri6.getQueryParameter(str28));
                        }
                        String string21 = uriA11.toString();
                        string21.getClass();
                        return string21;
                    }
                    if (x.p(strZ, "instamart/multivariant", false)) {
                        uriA10 = e.a(e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "mini-overlay"), "pageId", "variants");
                        Set<String> queryParameterNames20 = uri6.getQueryParameterNames();
                        queryParameterNames20.getClass();
                        for (String str29 : queryParameterNames20) {
                            uriA10 = e.a(uriA10, str29, uri6.getQueryParameter(str29));
                        }
                        String string22 = uriA10.toString();
                        string22.getClass();
                        return string22;
                    }
                    if (x.p(strZ, "instamart/view_similar", false)) {
                        Uri uriA29 = e.a(e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "split-page-overlay"), "page_type", "view_similar_item_half_card");
                        queryParameter2 = uri6.getQueryParameter("screen_name");
                        if (queryParameter2 == null) {
                            str9 = "store-menu-items-view-similar-instamart-hc";
                        } else {
                            str9 = StringsKt.T(queryParameter2) ? null : queryParameter2;
                            if (str9 == null) {
                                str9 = "store-menu-items-view-similar-instamart-hc";
                            }
                        }
                        Uri uriA30 = e.a(uriA29, "screen_name", str9);
                        queryParameter3 = uri6.getQueryParameter("spin_id");
                        queryParameter4 = uri6.getQueryParameter("type");
                        builderBuildUpon = Uri.parse("/api/v1/instamart/item_list").buildUpon();
                        if (queryParameter3 != null) {
                            builderBuildUpon.appendQueryParameter("item_list.source.spin_id", queryParameter3);
                        }
                        if (queryParameter4 != null) {
                            builderBuildUpon.appendQueryParameter("item_list.type", queryParameter4);
                        }
                        String string23 = builderBuildUpon.build().toString();
                        string23.getClass();
                        uriA9 = e.a(uriA30, "enrichedUrl", string23);
                        queryParameter5 = uri6.getQueryParameter("oos_similar_items");
                        if (queryParameter5 != null) {
                            uriA9 = e.a(uriA9, "oos_similar_items", queryParameter5);
                        }
                        queryParameter6 = uri6.getQueryParameter("parent_item_id");
                        if (queryParameter6 != null) {
                            uriA9 = e.a(uriA9, "parent_item_id", queryParameter6);
                        }
                        String string24 = uriA9.toString();
                        string24.getClass();
                        return string24;
                    }
                    if (x.p(strZ, "instamart/info_presentation", false)) {
                        uriA8 = e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "static-info-presenter");
                        Set<String> queryParameterNames21 = uri6.getQueryParameterNames();
                        queryParameterNames21.getClass();
                        for (String str30 : queryParameterNames21) {
                            uriA8 = e.a(uriA8, str30, uri6.getQueryParameter(str30));
                        }
                        String string25 = uriA8.toString();
                        string25.getClass();
                        return string25;
                    }
                    if (androidx.compose.ui.unit.a.C("[^?]*stores/instamart/shoppingListSearch+(.*)", strZ)) {
                        uriA7 = Uri.parse("swiggy://shoppingListSearch");
                        Set<String> queryParameterNames22 = uri6.getQueryParameterNames();
                        queryParameterNames22.getClass();
                        for (String str31 : queryParameterNames22) {
                            uriA7 = e.a(uriA7, str31, uri6.getQueryParameter(str31));
                        }
                        String string26 = uriA7.toString();
                        string26.getClass();
                        return string26;
                    }
                    if (androidx.compose.ui.unit.a.C("[^?]*stores/instamart/shopping-list+(.*)", strZ)) {
                        uriA6 = e.a(Uri.parse("swiggy://shopping-list"), "shoppingListMenuAction", uri6.getLastPathSegment());
                        Set<String> queryParameterNames23 = uri6.getQueryParameterNames();
                        queryParameterNames23.getClass();
                        for (String str32 : queryParameterNames23) {
                            uriA6 = e.a(uriA6, str32, uri6.getQueryParameter(str32));
                        }
                        String string27 = uriA6.toString();
                        string27.getClass();
                        return string27;
                    }
                    z2 = false;
                    if (x.p(strZ, "/instamart/cart", false)) {
                        string = uri6.toString();
                        string.getClass();
                        aVar = this.f53532d;
                        if (aVar != null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        iFeatureFlags = (IFeatureFlags) aVar.get();
                        try {
                            if (!x.x(string, "swiggy://", false) || x.x(string, "instamart://", false)) {
                                try {
                                    path = Uri.parse(string).getPath();
                                    if (path != null) {
                                        z2 = false;
                                        zX = x.x(path, "/instamart/cart", false);
                                    } else {
                                        z2 = false;
                                        zX = z2;
                                    }
                                } catch (Exception unused2) {
                                }
                            } else {
                                zX = false;
                            }
                        } catch (Exception unused3) {
                        }
                        if (!zX) {
                            return string;
                        }
                        try {
                            uri = Uri.parse(string);
                            uri2 = Uri.parse(b.a(iFeatureFlags));
                            linkedHashMap = new LinkedHashMap();
                            Set<String> queryParameterNames24 = uri2.getQueryParameterNames();
                            queryParameterNames24.getClass();
                            for (String str33 : queryParameterNames24) {
                                linkedHashMap.put(str33, uri2.getQueryParameters(str33));
                            }
                            Set<String> queryParameterNames25 = uri.getQueryParameterNames();
                            queryParameterNames25.getClass();
                            for (String str34 : queryParameterNames25) {
                                linkedHashMap.put(str34, uri.getQueryParameters(str34));
                            }
                            builderClearQuery = uri2.buildUpon().clearQuery();
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                str8 = (String) entry.getKey();
                                it = ((List) entry.getValue()).iterator();
                                while (it.hasNext()) {
                                    builderClearQuery.appendQueryParameter(str8, (String) it.next());
                                }
                            }
                            String string28 = builderClearQuery.build().toString();
                            string28.getClass();
                            return string28;
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.g("Error resolving IM cart deeplink: " + e2);
                            return string;
                        }
                    }
                }
                if (((in.swiggy.android.discovery.datamanager.c) bVar).v()) {
                    Uri uri22 = Uri.parse(str2);
                    uri22.getClass();
                    Uri uriA31 = e.a(e.a(e.a(uri22, "screen_type", "collection"), "tags", "im_category"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                    Set<String> queryParameterNames26 = uri6.getQueryParameterNames();
                    queryParameterNames26.getClass();
                    for (String str35 : queryParameterNames26) {
                        uriA31.getClass();
                        uriA31 = e.a(uriA31, str35, uri6.getQueryParameter(str35));
                    }
                    String string29 = uriA31.toString();
                    string29.getClass();
                    return string29;
                }
                if (x.p(strZ, "instamart/contextual_discovery_listing/halfcard", false)) {
                    uriA17 = Uri.parse("swiggy://contextual_discovery");
                    Set<String> queryParameterNames27 = uri6.getQueryParameterNames();
                    queryParameterNames27.getClass();
                    while (r1.hasNext()) {
                        uriA17 = e.a(uriA17, str11, uri6.getQueryParameter(str11));
                    }
                    String string30 = uriA17.toString();
                    string30.getClass();
                    return string30;
                }
                if (x.p(strZ, "instamart/contextual_discovery_listing", false)) {
                    queryParameter10 = uri6.getQueryParameter("screen_name");
                    if (queryParameter10 == null) {
                        str9 = "store-menu-instamart";
                    } else {
                        if (StringsKt.T(queryParameter10)) {
                        }
                        if (str9 == null) {
                            str9 = "store-menu-instamart";
                        }
                    }
                    Uri uriA110 = e.a(e.a(e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "split-page-overlay"), "page_type", "contextual_discovery_half_card"), "screen_name", str9);
                    uri5 = Uri.parse(x.t(str, "swiggy://stores/instamart/contextual_discovery_listing", "/api/v1/instamart/contextual_discovery", false));
                    builderClearQuery2 = uri5.buildUpon().clearQuery();
                    Set<String> queryParameterNames28 = uri5.getQueryParameterNames();
                    queryParameterNames28.getClass();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        if (!Intrinsics.e((String) obj, "screen_name")) {
                            arrayList.add(obj);
                        }
                    }
                    while (r3.hasNext()) {
                        queryParameter11 = uri5.getQueryParameter(str12);
                        if (queryParameter11 != null) {
                            builderClearQuery2.appendQueryParameter(str12, queryParameter11);
                        }
                    }
                    String string31 = builderClearQuery2.build().toString();
                    string31.getClass();
                    String string32 = e.a(uriA110, "enrichedUrl", string31).toString();
                    string32.getClass();
                    return string32;
                }
                str3 = "";
                if (x.p(strZ, "campaign-collection/mxn", false)) {
                    str4 = "campaign-collection/mxn";
                } else {
                    if (!StringsKt.K(str, "pageType=handpicked", false)) {
                        queryParameter8 = uri6.getQueryParameter("recipeId");
                        if (queryParameter8 == null) {
                        }
                        if (((in.swiggy.android.discovery.datamanager.c) bVar).p().getMxn()) {
                            uri4 = Uri.parse(str);
                            uri4.getClass();
                            zK = StringsKt.K(str, "pageType=PrintPage", false);
                            Uri uri23 = Uri.parse(str2);
                            uri23.getClass();
                            uriA14 = e.a(e.a(e.a(e.a(uri23, "screen_type", "collection"), "tags", "im_collection"), "launch_discovery_wrapper_fragment", "true"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                            if (zK) {
                                uriA15 = e.a(uriA14, "excludeTab", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                            } else {
                                uriA15 = e.a(uriA14, "excludeTab", "true");
                            }
                            uriA16 = e.a(uriA15, "subPage", "instamart/campaign-collection/mxn-subpage");
                            Set<String> queryParameterNames29 = uri4.getQueryParameterNames();
                            queryParameterNames29.getClass();
                            while (r1.hasNext()) {
                                uriA16.getClass();
                                uriA16 = e.a(uriA16, str13, uri4.getQueryParameter(str13));
                            }
                            if (Intrinsics.e(uri4.getQueryParameter("viewType"), "ITEM_PASS")) {
                                uriA16.getClass();
                                uriA16 = e.a(uriA16, "subPage", "instamart/item-pass-selection-page");
                            }
                            strA = a(uri4, a(uri4, "", "customerPage", "mxn.customer_page"), "mxn.customerPage", "mxn.customerPage");
                            queryParameter9 = uri4.getQueryParameter("mxn.bxgy.spin_id");
                            if (queryParameter9 != null) {
                                strA = a(uri4, strA, "mxn.bxgy.spin_id", "mxn.bxgy.spin_id");
                            }
                            uriA16.getClass();
                            String string33 = e.a(e.a(uriA16, "extraQueryParams", strA), "customerPage", "mxn").toString();
                            string33.getClass();
                            return string33;
                        }
                    }
                    str3 = "";
                    str4 = "campaign-collection/mxn";
                }
                z = false;
                if (x.p(strZ, str4, false)) {
                    z = !StringsKt.K(str, "pageType=OFFERS", false) ? false : false;
                    uri3 = Uri.parse(str);
                    uri3.getClass();
                    Uri uri24 = Uri.parse(str2);
                    uri24.getClass();
                    uriA13 = e.a(e.a(e.a(uri24, "screen_type", "collection"), "tags", "im_collection"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                    Set<String> queryParameterNames30 = uri3.getQueryParameterNames();
                    queryParameterNames30.getClass();
                    while (r2.hasNext()) {
                        uriA13.getClass();
                        uriA13 = e.a(uriA13, str14, uri3.getQueryParameter(str14));
                    }
                    String string34 = uriA13.toString();
                    string34.getClass();
                    return string34;
                }
                if (!x.p(strZ, str4, z)) {
                }
                if (!x.p(strZ, "instamart/reorder", false)) {
                }
                if (x.p(strZ, "instamart/category-listing", false)) {
                    Uri uri110 = Uri.parse(str2);
                    uri110.getClass();
                    uriA = e.a(e.a(e.a(e.a(e.a(uri110, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "subPage", "category-listing"), "excludeTab", "true");
                    Set<String> queryParameterNames31 = uri6.getQueryParameterNames();
                    queryParameterNames31.getClass();
                    while (r1.hasNext()) {
                        uriA.getClass();
                        uriA = e.a(uriA, str17, uri6.getQueryParameter(str17));
                    }
                    String strA5 = a(uri6, a(uri6, a(uri6, a(uri6, str3, "categoryName", "category_listing.category_name"), "filterName", "category_listing.filter_name"), "taxonomyType", "category_listing.taxonomy_type"), "filterId", "category_listing.filter_id");
                    uriA.getClass();
                    String string110 = e.a(e.a(e.a(uriA, r31, strA5), "customerPage", "category_listing"), "launch_discovery_wrapper_fragment", "true").toString();
                    string110.getClass();
                    return string110;
                }
                Uri uri111 = Uri.parse(str2);
                uri111.getClass();
                uriA = e.a(e.a(e.a(e.a(e.a(uri111, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "subPage", "category-listing"), "excludeTab", "true");
                Set<String> queryParameterNames32 = uri6.getQueryParameterNames();
                queryParameterNames32.getClass();
                while (r1.hasNext()) {
                    uriA.getClass();
                    uriA = e.a(uriA, str17, uri6.getQueryParameter(str17));
                }
                String strA6 = a(uri6, a(uri6, a(uri6, a(uri6, str3, "categoryName", "category_listing.category_name"), "filterName", "category_listing.filter_name"), "taxonomyType", "category_listing.taxonomy_type"), "filterId", "category_listing.filter_id");
                uriA.getClass();
                String string111 = e.a(e.a(e.a(uriA, r31, strA6), "customerPage", "category_listing"), "launch_discovery_wrapper_fragment", "true").toString();
                string111.getClass();
                return string111;
                if (x.p(strZ, "instamart/campaign-collection/listing", false)) {
                    Uri uri112 = Uri.parse(str2);
                    uri112.getClass();
                    uriA2 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(uri112, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "customerPage", "campaign_listing"), "excludeTab", "true"), "launch_discovery_wrapper_fragment", "true"), "subPage", "campaign-collection"), r31, a(uri6, str3, "collectionId", "collection.id"));
                    Set<String> queryParameterNames33 = uri6.getQueryParameterNames();
                    queryParameterNames33.getClass();
                    while (r1.hasNext()) {
                        uriA2.getClass();
                        uriA2 = e.a(uriA2, str18, uri6.getQueryParameter(str18));
                    }
                    String string112 = uriA2.toString();
                    string112.getClass();
                    return string112;
                }
                Uri uri113 = Uri.parse(str2);
                uri113.getClass();
                uriA2 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(uri113, "screen_type", "collection"), "tags", "split_page"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "customerPage", "campaign_listing"), "excludeTab", "true"), "launch_discovery_wrapper_fragment", "true"), "subPage", "campaign-collection"), r31, a(uri6, str3, "collectionId", "collection.id"));
                Set<String> queryParameterNames34 = uri6.getQueryParameterNames();
                queryParameterNames34.getClass();
                while (r1.hasNext()) {
                    uriA2.getClass();
                    uriA2 = e.a(uriA2, str18, uri6.getQueryParameter(str18));
                }
                String string113 = uriA2.toString();
                string113.getClass();
                return string113;
                if (!x.p(strZ, "instamart/personalised_mxn", false)) {
                }
                str5 = str3;
                if (!x.p(strZ, "instamart/personalised_discovery", false)) {
                }
                if (!x.p(strZ, "collection-listing", false)) {
                }
                if (!x.p(strZ, "instamart/wishlist", false)) {
                }
                if (x.p(strZ, "instamart/item-pass-store", false)) {
                    uriA12 = e.a(e.a(e.a(e.a(e.a(e.a(e.a(e.a(Uri.parse(str2), "screen_type", "collection"), "tags", "im_collection"), "hasHeaderConfig", "true"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "excludeTab", "true"), "customerPage", "item_pass"), "launch_discovery_wrapper_fragment", "true"), "subPage", "instamart/item-pass-store-page");
                    Set<String> queryParameterNames110 = uri6.getQueryParameterNames();
                    queryParameterNames110.getClass();
                    while (r1.hasNext()) {
                        uriA12 = e.a(uriA12, str23, uri6.getQueryParameter(str23));
                    }
                    String string114 = uriA12.toString();
                    string114.getClass();
                    return string114;
                }
                if (x.p(strZ, "instamart/search", false)) {
                    Uri uri114 = Uri.parse("swiggy://explore");
                    uri114.getClass();
                    uriA3 = e.a(e.a(e.a(e.a(uri114, "screen_type", "search"), "tags", "im_search"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), Labels.System.KEYBOARD, "true");
                    queryParameter = uri6.getQueryParameter("screenSource");
                    if (queryParameter != null) {
                        uriA3 = e.a(uriA3, "screenSource", "instamart");
                    } else {
                        uriA3 = e.a(uriA3, "screenSource", "instamart");
                    }
                    Set<String> queryParameterNames111 = uri6.getQueryParameterNames();
                    queryParameterNames111.getClass();
                    while (r1.hasNext()) {
                        uriA3.getClass();
                        uriA3 = e.a(uriA3, str24, uri6.getQueryParameter(str24));
                    }
                    String string115 = uriA3.toString();
                    string115.getClass();
                    return string115;
                }
                Uri uri115 = Uri.parse("swiggy://explore");
                uri115.getClass();
                uriA3 = e.a(e.a(e.a(e.a(uri115, "screen_type", "search"), "tags", "im_search"), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), Labels.System.KEYBOARD, "true");
                queryParameter = uri6.getQueryParameter("screenSource");
                if (queryParameter != null) {
                    uriA3 = e.a(uriA3, "screenSource", "instamart");
                } else {
                    uriA3 = e.a(uriA3, "screenSource", "instamart");
                }
                Set<String> queryParameterNames112 = uri6.getQueryParameterNames();
                queryParameterNames112.getClass();
                while (r1.hasNext()) {
                    uriA3.getClass();
                    uriA3 = e.a(uriA3, str24, uri6.getQueryParameter(str24));
                }
                String string116 = uriA3.toString();
                string116.getClass();
                return string116;
                if (androidx.compose.ui.unit.a.C("[^?]*stores/instamart/p/.+", strZ)) {
                    Uri uri116 = Uri.parse("swiggy://imNativePDP");
                    uri116.getClass();
                    uriA4 = e.a(e.a(uri116, "screen_type", NativePDPProcessor.PERF_SCREEN_NAME_PDP), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                    lastPathSegment = uri6.getLastPathSegment();
                    if (lastPathSegment == null) {
                        lastPathSegment = str5;
                    }
                    if (lastPathSegment.length() == 0) {
                        pair = new Pair(str5, str5);
                    } else {
                        listSplit$default = StringsKt__StringsKt.split$default(lastPathSegment, new String[]{"-"}, false, 0, 6, null);
                        if (listSplit$default.isEmpty()) {
                            pair = new Pair(lastPathSegment, str5);
                        } else {
                            str6 = (String) CollectionsKt.c0(listSplit$default);
                            if (androidx.compose.ui.unit.a.C("^[A-Z0-9]{6,}$", str6)) {
                                pair = new Pair(CollectionsKt.b0(CollectionsKt.Q(listSplit$default), "-", null, null, null, 62), str6);
                            } else {
                                pair = new Pair(lastPathSegment, str5);
                            }
                        }
                    }
                    str7 = (String) pair.b;
                    if (str7.length() > 0) {
                        uriA4 = e.a(uriA4, "spinId", str7);
                    }
                    Set<String> queryParameterNames113 = uri6.getQueryParameterNames();
                    queryParameterNames113.getClass();
                    while (r1.hasNext()) {
                        uriA4.getClass();
                        uriA4 = e.a(uriA4, str25, uri6.getQueryParameter(str25));
                    }
                    String string117 = uriA4.toString();
                    string117.getClass();
                    return string117;
                }
                Uri uri117 = Uri.parse("swiggy://imNativePDP");
                uri117.getClass();
                uriA4 = e.a(e.a(uri117, "screen_type", NativePDPProcessor.PERF_SCREEN_NAME_PDP), "layout_type", OrderInfo.JOB_TYPE_INSTAMART);
                lastPathSegment = uri6.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = str5;
                }
                if (lastPathSegment.length() == 0) {
                    pair = new Pair(str5, str5);
                } else {
                    listSplit$default = StringsKt__StringsKt.split$default(lastPathSegment, new String[]{"-"}, false, 0, 6, null);
                    if (listSplit$default.isEmpty()) {
                        pair = new Pair(lastPathSegment, str5);
                    } else {
                        str6 = (String) CollectionsKt.c0(listSplit$default);
                        if (androidx.compose.ui.unit.a.C("^[A-Z0-9]{6,}$", str6)) {
                            pair = new Pair(CollectionsKt.b0(CollectionsKt.Q(listSplit$default), "-", null, null, null, 62), str6);
                        } else {
                            pair = new Pair(lastPathSegment, str5);
                        }
                    }
                }
                str7 = (String) pair.b;
                if (str7.length() > 0) {
                    uriA4 = e.a(uriA4, "spinId", str7);
                }
                Set<String> queryParameterNames114 = uri6.getQueryParameterNames();
                queryParameterNames114.getClass();
                while (r1.hasNext()) {
                    uriA4.getClass();
                    uriA4 = e.a(uriA4, str25, uri6.getQueryParameter(str25));
                }
                String string118 = uriA4.toString();
                string118.getClass();
                return string118;
                if (androidx.compose.ui.unit.a.C("[^?]*stores/instamart/item/[A-Za-z0-9]+(.*)", strZ)) {
                    Uri uri118 = Uri.parse("swiggy://imNativePDP");
                    uri118.getClass();
                    uriA5 = e.a(e.a(e.a(uri118, "screen_type", NativePDPProcessor.PERF_SCREEN_NAME_PDP), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "product_id", uri6.getLastPathSegment());
                    Set<String> queryParameterNames115 = uri6.getQueryParameterNames();
                    queryParameterNames115.getClass();
                    while (r1.hasNext()) {
                        uriA5.getClass();
                        uriA5 = e.a(uriA5, str26, uri6.getQueryParameter(str26));
                    }
                    String string119 = uriA5.toString();
                    string119.getClass();
                    return string119;
                }
                Uri uri119 = Uri.parse("swiggy://imNativePDP");
                uri119.getClass();
                uriA5 = e.a(e.a(e.a(uri119, "screen_type", NativePDPProcessor.PERF_SCREEN_NAME_PDP), "layout_type", OrderInfo.JOB_TYPE_INSTAMART), "product_id", uri6.getLastPathSegment());
                Set<String> queryParameterNames116 = uri6.getQueryParameterNames();
                queryParameterNames116.getClass();
                while (r1.hasNext()) {
                    uriA5.getClass();
                    uriA5 = e.a(uriA5, str26, uri6.getQueryParameter(str26));
                }
                String string1110 = uriA5.toString();
                string1110.getClass();
                return string1110;
                if (!androidx.compose.ui.unit.a.C("[^?]*/instamart/item/.+", strZ)) {
                }
                if (x.p(strZ, "steal-deal", false)) {
                    Uri uri25 = Uri.parse("swiggy://miniOverlay");
                    uri25.getClass();
                    uriA11 = e.a(e.a(uri25, "screen_type", "mini-overlay"), "pageId", "steal_deal");
                    Set<String> queryParameterNames117 = uri6.getQueryParameterNames();
                    queryParameterNames117.getClass();
                    while (r1.hasNext()) {
                        uriA11.getClass();
                        uriA11 = e.a(uriA11, str28, uri6.getQueryParameter(str28));
                    }
                    String string210 = uriA11.toString();
                    string210.getClass();
                    return string210;
                }
                if (x.p(strZ, "instamart/multivariant", false)) {
                    uriA10 = e.a(e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "mini-overlay"), "pageId", "variants");
                    Set<String> queryParameterNames210 = uri6.getQueryParameterNames();
                    queryParameterNames210.getClass();
                    while (r1.hasNext()) {
                        uriA10 = e.a(uriA10, str29, uri6.getQueryParameter(str29));
                    }
                    String string211 = uriA10.toString();
                    string211.getClass();
                    return string211;
                }
                if (x.p(strZ, "instamart/view_similar", false)) {
                    Uri uriA210 = e.a(e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "split-page-overlay"), "page_type", "view_similar_item_half_card");
                    queryParameter2 = uri6.getQueryParameter("screen_name");
                    if (queryParameter2 == null) {
                        str9 = "store-menu-items-view-similar-instamart-hc";
                    } else {
                        if (StringsKt.T(queryParameter2)) {
                        }
                        if (str9 == null) {
                            str9 = "store-menu-items-view-similar-instamart-hc";
                        }
                    }
                    Uri uriA32 = e.a(uriA210, "screen_name", str9);
                    queryParameter3 = uri6.getQueryParameter("spin_id");
                    queryParameter4 = uri6.getQueryParameter("type");
                    builderBuildUpon = Uri.parse("/api/v1/instamart/item_list").buildUpon();
                    if (queryParameter3 != null) {
                        builderBuildUpon.appendQueryParameter("item_list.source.spin_id", queryParameter3);
                    }
                    if (queryParameter4 != null) {
                        builderBuildUpon.appendQueryParameter("item_list.type", queryParameter4);
                    }
                    String string212 = builderBuildUpon.build().toString();
                    string212.getClass();
                    uriA9 = e.a(uriA32, "enrichedUrl", string212);
                    queryParameter5 = uri6.getQueryParameter("oos_similar_items");
                    if (queryParameter5 != null) {
                        uriA9 = e.a(uriA9, "oos_similar_items", queryParameter5);
                    }
                    queryParameter6 = uri6.getQueryParameter("parent_item_id");
                    if (queryParameter6 != null) {
                        uriA9 = e.a(uriA9, "parent_item_id", queryParameter6);
                    }
                    String string213 = uriA9.toString();
                    string213.getClass();
                    return string213;
                }
                if (x.p(strZ, "instamart/info_presentation", false)) {
                    uriA8 = e.a(Uri.parse("swiggy://miniOverlay"), "screen_type", "static-info-presenter");
                    Set<String> queryParameterNames211 = uri6.getQueryParameterNames();
                    queryParameterNames211.getClass();
                    while (r1.hasNext()) {
                        uriA8 = e.a(uriA8, str30, uri6.getQueryParameter(str30));
                    }
                    String string214 = uriA8.toString();
                    string214.getClass();
                    return string214;
                }
                if (androidx.compose.ui.unit.a.C("[^?]*stores/instamart/shoppingListSearch+(.*)", strZ)) {
                    uriA7 = Uri.parse("swiggy://shoppingListSearch");
                    Set<String> queryParameterNames212 = uri6.getQueryParameterNames();
                    queryParameterNames212.getClass();
                    while (r1.hasNext()) {
                        uriA7 = e.a(uriA7, str31, uri6.getQueryParameter(str31));
                    }
                    String string215 = uriA7.toString();
                    string215.getClass();
                    return string215;
                }
                if (androidx.compose.ui.unit.a.C("[^?]*stores/instamart/shopping-list+(.*)", strZ)) {
                    uriA6 = e.a(Uri.parse("swiggy://shopping-list"), "shoppingListMenuAction", uri6.getLastPathSegment());
                    Set<String> queryParameterNames213 = uri6.getQueryParameterNames();
                    queryParameterNames213.getClass();
                    while (r1.hasNext()) {
                        uriA6 = e.a(uriA6, str32, uri6.getQueryParameter(str32));
                    }
                    String string216 = uriA6.toString();
                    string216.getClass();
                    return string216;
                }
                z2 = false;
                if (x.p(strZ, "/instamart/cart", false)) {
                    string = uri6.toString();
                    string.getClass();
                    aVar = this.f53532d;
                    if (aVar != null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    iFeatureFlags = (IFeatureFlags) aVar.get();
                    if (x.x(string, "swiggy://", false)) {
                        path = Uri.parse(string).getPath();
                        if (path != null) {
                            z2 = false;
                            zX = x.x(path, "/instamart/cart", false);
                        } else {
                            z2 = false;
                            zX = z2;
                        }
                    } else {
                        path = Uri.parse(string).getPath();
                        if (path != null) {
                            z2 = false;
                            zX = x.x(path, "/instamart/cart", false);
                        } else {
                            z2 = false;
                            zX = z2;
                        }
                    }
                    if (!zX) {
                        return string;
                    }
                    uri = Uri.parse(string);
                    uri2 = Uri.parse(b.a(iFeatureFlags));
                    linkedHashMap = new LinkedHashMap();
                    Set<String> queryParameterNames214 = uri2.getQueryParameterNames();
                    queryParameterNames214.getClass();
                    while (r4.hasNext()) {
                        linkedHashMap.put(str33, uri2.getQueryParameters(str33));
                    }
                    Set<String> queryParameterNames215 = uri.getQueryParameterNames();
                    queryParameterNames215.getClass();
                    while (r4.hasNext()) {
                        linkedHashMap.put(str34, uri.getQueryParameters(str34));
                    }
                    builderClearQuery = uri2.buildUpon().clearQuery();
                    while (r2.hasNext()) {
                        str8 = (String) entry.getKey();
                        it = ((List) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            builderClearQuery.appendQueryParameter(str8, (String) it.next());
                        }
                    }
                    String string217 = builderClearQuery.build().toString();
                    string217.getClass();
                    return string217;
                }
            } catch (Exception unused4) {
            }
        }
        return str;
    }
}
