package in.swiggy.android.web.utility;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StatFs;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.web.tejas.resources.k;
import in.swiggy.android.web.tejas.resources.l;
import in.swiggy.android.web.tejas.resources.o;
import in.swiggy.android.web.tejas.resources.p;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.r;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.d0;
import okio.i0;
import okio.s0;
import org.json.JSONArray;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68657a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f68658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f68659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f68660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f68662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f68663h;

    public e(Context context, g gVar, m mVar, f fVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.differentialapps.b bVar2) {
        context.getClass();
        fVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        this.f68657a = context;
        this.b = gVar;
        this.f68658c = mVar;
        this.f68659d = fVar;
        this.f68660e = sharedPreferences;
        this.f68661f = bVar;
        this.f68662g = iFeatureFlags;
        this.f68663h = bVar2;
    }

    public static void a(e eVar, boolean z, String str) {
        Map mapG;
        int i2;
        long j2;
        in.swiggy.android.web.tejas.resources.c cVar;
        p pVar;
        boolean z2;
        Iterable iterable;
        eVar.getClass();
        if (eVar.f68657a.getFilesDir() == null) {
            eVar.f68661f.j("swiggy_generic_event", "invalid_storage", null);
            return;
        }
        if (eVar.f68660e.getInt("android_available_disk_space_threshold", 2097152) >= new StatFs(eVar.f68657a.getFilesDir().getPath()).getAvailableBytes()) {
            eVar.f68661f.j("swiggy_generic_event", "insufficient_storage", null);
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        SharedPreferences sharedPreferences = eVar.f68660e;
        IFeatureFlags iFeatureFlags = ((in.swiggy.android.differentialapps.c) eVar.f68663h).b;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("android_asset_aggregator_urls_config");
        if (value == null) {
            value = "\n        {\n            \"urls\": {\n                \"super\": \"https://media-assets.swiggy.com/assets-aggregator/main_v3.json\",\n                \"snacc\": \"https://media-assets.swiggy.com/assets-aggregator/snacc_main_v3.json\",\n                \"im_shell\": \"https://media-assets.swiggy.com/assets-aggregator/im_main_v3.json\",\n                \"do_shell\": \"https://media-assets.swiggy.com/assets-aggregator/do_main_v3.json\",\n                \"toing\": \"https://media-assets.swiggy.com/assets-aggregator/toing_main_v3.json\"\n            }\n        }\n    ";
        }
        if (StringsKt.T(value)) {
            mapG = p0.c();
        } else {
            try {
                r rVar = t.f32023a;
                rVar.getClass();
                mapG = ((in.swiggy.android.web.assetaggregator.c) rVar.b(value, in.swiggy.android.web.assetaggregator.c.Companion.serializer())).f68541a;
            } catch (Throwable th) {
                w.l("DifferentialAssetAggregatorHelper", th);
                mapG = p0.g(new Pair("super", "https://media-assets.swiggy.com/assets-aggregator/main_v3.json"), new Pair("snacc", "https://media-assets.swiggy.com/assets-aggregator/snacc_main_v3.json"), new Pair("im_shell", "https://media-assets.swiggy.com/assets-aggregator/im_main_v3.json"), new Pair("do_shell", "https://media-assets.swiggy.com/assets-aggregator/do_main_v3.json"), new Pair("toing", "https://media-assets.swiggy.com/assets-aggregator/toing_main_v3.json"));
            }
        }
        String str2 = (String) mapG.get("super");
        if (str2 == null) {
            str2 = "";
        }
        if (StringsKt.T(str2)) {
            str2 = "https://media-assets.swiggy.com/assets-aggregator/main_v3.json";
        }
        ref$ObjectRef.f87429a = str2;
        String string = sharedPreferences.getString("web_assets_version", "");
        String str3 = string == null ? "" : string;
        String string2 = sharedPreferences.getString("instamart_available", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string2 == null) {
            string2 = "";
        }
        boolean zEquals = string2.equals("true");
        try {
            String string3 = sharedPreferences.getString("android_web_resource_download_retry", "0");
            if (string3 == null) {
                string3 = "";
            }
            i2 = Integer.parseInt(string3);
        } catch (Exception e2) {
            w.l("WebResourceDownloadUtility", e2);
            i2 = 0;
        }
        try {
            String string4 = sharedPreferences.getString("android_web_resource_download_delay_in_seconds", "0");
            if (string4 == null) {
                string4 = "";
            }
            j2 = Long.parseLong(string4);
        } catch (Exception e3) {
            w.l("WebResourceDownloadUtility", e3);
            j2 = 0;
        }
        long j3 = j2;
        String packageName = eVar.f68657a.getPackageName();
        String str4 = (String) ref$ObjectRef.f87429a;
        o oVar = new o(i2, j3, str4, packageName == null ? "" : packageName, str3, zEquals);
        f fVar = eVar.f68659d;
        in.swiggy.android.payment.utility.placeorder.e eVar2 = new in.swiggy.android.payment.utility.placeorder.e(28, eVar, oVar);
        fVar.getClass();
        try {
            String value2 = fVar.f68668e.getValue("enable_web_resources_response_caching");
            if (value2 == null) {
                value2 = "{\"isEnabled\":false,\"cacheTtl\":15000}";
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            cVar = (in.swiggy.android.web.tejas.resources.c) aVar.b(value2, in.swiggy.android.web.tejas.resources.c.Companion.serializer());
        } catch (Exception e4) {
            w.l("WebResourceMappingUtility", e4);
            cVar = new in.swiggy.android.web.tejas.resources.c();
        }
        if (cVar.f68621a) {
            synchronized (fVar.f68672i) {
                try {
                    Pair pair = (Pair) fVar.f68673j.get(str4);
                    if (pair == null || System.currentTimeMillis() - ((Number) pair.f87263a).longValue() > cVar.b) {
                        pVar = (p) eVar2.invoke();
                        if (pVar.f68641a != null || !pVar.b.isEmpty() || !pVar.f68642c.isEmpty()) {
                            fVar.f68673j.put(str4, new Pair(Long.valueOf(System.currentTimeMillis()), pVar));
                        }
                    } else {
                        pVar = (p) pair.b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            pVar = (p) eVar2.invoke();
        }
        p pVar2 = pVar;
        String strE = eVar.f68659d.e();
        f fVar2 = eVar.f68659d;
        ArrayList<String> arrayListG = fVar2.g();
        if (arrayListG != null) {
            for (String str5 : arrayListG) {
                if (pVar2 == null || (iterable = pVar2.b) == null) {
                    iterable = EmptyList.f87280a;
                }
                str5.getClass();
                iterable.getClass();
                Iterator it = iterable.iterator();
                do {
                    if (!it.hasNext()) {
                        String strE2 = fVar2.e();
                        if (strE2 == null) {
                            break;
                        }
                        File file = new File(defpackage.w.m(strE2, RemoteSettings.FORWARD_SLASH_STRING, str5));
                        if (!file.exists()) {
                            file = null;
                        }
                        if (file == null) {
                            break;
                        }
                        file.delete();
                        break;
                    }
                } while (!x.q(f.f(((l) it.next()).getContentLink()), str5, false));
            }
        }
        if (pVar2.b.isEmpty()) {
            z2 = false;
        } else {
            if (strE != null) {
                File file2 = new File(strE);
                if (!file2.exists()) {
                    file2.mkdir();
                }
            }
            List list = pVar2.b;
            ArrayList arrayListS = androidx.activity.a.s(list);
            if (!z) {
                arrayListS.addAll(list);
                if (com.airbnb.lottie.compose.a.C(eVar.f68662g, "android_feature_flag_segmented_asset_aggregator_instamart", true)) {
                    IFeatureFlags iFeatureFlags2 = eVar.f68662g;
                    iFeatureFlags2.getClass();
                    String value3 = iFeatureFlags2.getValue("android_segmented_asset_aggregator_instamart");
                    if (value3 == null) {
                        value3 = "true";
                    }
                    if (value3.equals("true")) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            String contentLink = ((l) obj).getContentLink();
                            IFeatureFlags iFeatureFlags3 = eVar.f68662g;
                            iFeatureFlags3.getClass();
                            String value4 = iFeatureFlags3.getValue("instamart_base_url_wp");
                            if (value4 == null) {
                                value4 = "instamart-media-assets.swiggy.com";
                            }
                            if (StringsKt.K(contentLink, value4, true)) {
                                arrayList.add(obj);
                            }
                        }
                        arrayListS.removeAll(CollectionsKt.I0(arrayList));
                    }
                }
            } else if (str.equals("web_instamart_resource_download_v2")) {
                IFeatureFlags iFeatureFlags4 = eVar.f68662g;
                iFeatureFlags4.getClass();
                String value5 = iFeatureFlags4.getValue("android_segmented_asset_aggregator_instamart");
                if (value5 == null) {
                    value5 = "true";
                }
                if (value5.equals("true") && oVar.f68638f) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        String contentLink2 = ((l) obj2).getContentLink();
                        IFeatureFlags iFeatureFlags5 = eVar.f68662g;
                        iFeatureFlags5.getClass();
                        String value6 = iFeatureFlags5.getValue("instamart_base_url_wp");
                        if (value6 == null) {
                            value6 = "instamart-media-assets.swiggy.com";
                        }
                        if (StringsKt.K(contentLink2, value6, true)) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayListS.addAll(arrayList2);
                }
            }
            z2 = false;
            for (l lVar : CollectionsKt.E0(arrayListS)) {
                f fVar3 = eVar.f68659d;
                String contentLink3 = lVar.getContentLink();
                fVar3.getClass();
                String strF = f.f(contentLink3);
                if (strF != null && (!eVar.f68659d.c(strF) || (eVar.f68659d.c(strF) && !eVar.f68659d.j(strF, lVar.getSha256Hash())))) {
                    try {
                        File file3 = new File(strE + "/temp_" + strF);
                        if (file3.exists()) {
                            file3.delete();
                        }
                        File file4 = new File(strE + RemoteSettings.FORWARD_SLASH_STRING + strF);
                        m mVar = eVar.f68658c;
                        String contentLink4 = lVar.getContentLink();
                        contentLink4.getClass();
                        io.reactivex.t<Response<ResponseBody>> tVarA = ((in.swiggy.android.web.tejas.filedownload.e) mVar.b).a(contentLink4);
                        in.swiggy.android.tejas.payment.manager.b bVar = new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.swiggylynx.webchromeclient.a(mVar, 18), 2);
                        tVarA.getClass();
                        BufferedSource bufferedSource = (BufferedSource) new io.reactivex.internal.operators.single.b(tVarA, bVar, 2).a();
                        i0 i0Var = new i0(new d0(new FileOutputStream(file3, false), new s0()));
                        if (bufferedSource != null) {
                            try {
                                i0Var.T(bufferedSource);
                                bufferedSource.close();
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    com.facebook.appevents.c.j(bufferedSource, th3);
                                    throw th4;
                                }
                            }
                        }
                        i0Var.close();
                        LinkedHashMap linkedHashMapI = p0.i(new Pair(PaymentConstants.URL, lVar.getContentLink()));
                        f fVar4 = eVar.f68659d;
                        String path = file3.getPath();
                        path.getClass();
                        fVar4.getClass();
                        String strA = f.a(path);
                        if (strA.equalsIgnoreCase(lVar.getSha256Hash())) {
                            file3.renameTo(file4);
                            eVar.f68661f.a("file_download_successful", linkedHashMapI);
                        } else {
                            linkedHashMapI.put("client_checksum", strA);
                            linkedHashMapI.put("server_checksum", lVar.getSha256Hash());
                            eVar.f68661f.a("file_checksum_mismatched", linkedHashMapI);
                            z2 = true;
                        }
                    } catch (Throwable th5) {
                        w.l("WebResourceDownloadUtility", th5);
                    }
                }
            }
        }
        if (j.C(Boolean.valueOf(z))) {
            if (!pVar2.f68642c.isEmpty()) {
                List<k> list2 = pVar2.f68642c;
                f fVar5 = eVar.f68659d;
                try {
                    String strD = fVar5.d();
                    if (strD != null) {
                        File file5 = new File(strD.concat("/mappingTemp"));
                        if (file5.exists()) {
                            file5.delete();
                        }
                        String strD2 = fVar5.d();
                        String strConcat = strD2 != null ? strD2.concat("/web_resource_mapping.json") : null;
                        if (strConcat != null) {
                            File file6 = new File(strConcat);
                            JSONObject jSONObject = new JSONObject();
                            for (k kVar : list2) {
                                String interceptLink = kVar.getInterceptLink();
                                if (interceptLink != null) {
                                    jSONObject.put(interceptLink, kotlin.jvm.internal.m.t().c(kVar));
                                }
                            }
                            FileWriter fileWriter = new FileWriter(file5);
                            fileWriter.write(JSONObjectInstrumentation.toString(jSONObject));
                            fileWriter.flush();
                            fileWriter.close();
                            file5.renameTo(file6);
                        }
                    }
                } catch (Throwable th6) {
                    w.l("WebResourceDownloadUtility", th6);
                }
            }
            f fVar6 = eVar.f68659d;
            if (Intrinsics.e(fVar6.b.getString("enable_revamped_webview_cache_miss", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
                try {
                    String strD3 = fVar6.d();
                    if (strD3 != null) {
                        File file7 = new File(strD3.concat("/assetUrlTemp"));
                        if (file7.exists()) {
                            file7.delete();
                        }
                        String strD4 = fVar6.d();
                        String strConcat2 = strD4 != null ? strD4.concat("/web_resource_url.json") : null;
                        if (strConcat2 != null) {
                            File file8 = new File(strConcat2);
                            JSONArray jSONArray = new JSONArray();
                            Iterator it2 = pVar2.b.iterator();
                            while (it2.hasNext()) {
                                jSONArray.put(((l) it2.next()).getContentLink());
                            }
                            FileWriter fileWriter2 = new FileWriter(file7);
                            fileWriter2.write(JSONArrayInstrumentation.toString(jSONArray));
                            fileWriter2.flush();
                            fileWriter2.close();
                            file7.renameTo(file8);
                        }
                    }
                } catch (Throwable th7) {
                    w.l("WebResourceDownloadUtility", th7);
                }
            }
        }
        if (z2) {
            return;
        }
        HashMap map = new HashMap();
        f fVar7 = eVar.f68659d;
        fVar7.getClass();
        float length = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        try {
            String strE3 = fVar7.e();
            if (strE3 != null) {
                File file9 = new File(strE3);
                if (file9.exists()) {
                    File[] fileArrListFiles = file9.listFiles();
                    fileArrListFiles.getClass();
                    for (File file10 : fileArrListFiles) {
                        length += file10.length();
                    }
                }
            }
        } catch (Exception e5) {
            w.l("Swiggy", e5);
        }
        map.put("asset_aggregator_cache_size_in_bytes", Float.valueOf(length));
        NewRelic.recordCustomEvent("swiggy_generic_event", "asset_aggregator_success", map);
        eVar.f68660e.edit().putString("web_assets_version", pVar2.f68641a).apply();
    }
}
