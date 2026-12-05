package in.swiggy.android.menupage.prefetch;

import android.os.SystemClock;
import android.util.Base64;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.gson.d;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.k;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.databinding.b f56483a;
    public final in.swiggy.android.menucommons.prefetch.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f56484c;

    public c(in.swiggy.android.dochatbot.databinding.b bVar, in.swiggy.android.menucommons.prefetch.a aVar, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f56483a = bVar;
        this.b = aVar;
        this.f56484c = iFeatureFlags;
    }

    public static JsonElement a(JsonElement jsonElement) {
        if (!jsonElement.isJsonObject()) {
            if (!jsonElement.isJsonArray()) {
                return jsonElement;
            }
            JsonArray jsonArray = new JsonArray();
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            asJsonArray.getClass();
            for (JsonElement jsonElement2 : asJsonArray) {
                jsonElement2.getClass();
                jsonArray.add(a(jsonElement2));
            }
            return jsonArray;
        }
        JsonObject jsonObject = new JsonObject();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonElement.getAsJsonObject().entrySet();
        setEntrySet.getClass();
        for (Map.Entry entry : CollectionsKt.s0(new in.swiggy.android.feature.address.a(4), setEntrySet)) {
            entry.getClass();
            String str = (String) entry.getKey();
            JsonElement jsonElement3 = (JsonElement) entry.getValue();
            jsonElement3.getClass();
            jsonObject.add(str, a(jsonElement3));
        }
        return jsonObject;
    }

    public static String b(Object obj) {
        d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        JsonElement jsonTree = in.swiggy.android.tejas.commons.utils.a.a().f31976a.toJsonTree(obj);
        jsonTree.getClass();
        String strC = dVarA.c(a(jsonTree));
        strC.getClass();
        return c(strC);
    }

    public static String c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return x.E(bArrDigest, "", new r1(23), 30);
    }

    public final void d(String str, a aVar) {
        Object failure;
        PostableMenuRequest postableMenuRequest = aVar.f56479e;
        d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        JsonElement jsonTree = in.swiggy.android.tejas.commons.utils.a.a().f31976a.toJsonTree(aVar);
        jsonTree.getClass();
        String strC = dVarA.c(a(jsonTree));
        strC.getClass();
        String strConcat = "menu:".concat(c(strC));
        String strB = b(aVar.f56476a);
        boolean z = aVar.b;
        String strB2 = b(a0.j(Double.valueOf(aVar.f56477c), Double.valueOf(aVar.f56478d)));
        String strB3 = b(postableMenuRequest);
        String strB4 = b(postableMenuRequest.getAppContext());
        String strB5 = b(postableMenuRequest.getSubSource());
        String strB6 = b(postableMenuRequest.getSearchMetaMap());
        String strB7 = b(postableMenuRequest.getSecondaryFacets());
        String strB8 = b(a0.j(postableMenuRequest.getOfferIds(), postableMenuRequest.getCollectionId()));
        String strB9 = b(aVar.f56480f);
        String strB10 = b(aVar.f56481g);
        StringBuilder sbW = w.w("MENU_PREFETCH_REQUEST source=", str, " key=", strConcat, " restaurant=");
        androidx.compose.ui.unit.a.A(sbW, strB, " completeMenu=", z, " location=");
        androidx.compose.ui.unit.a.z(sbW, strB2, " postable=", strB3, " appContext=");
        androidx.compose.ui.unit.a.z(sbW, strB4, " subSource=", strB5, " searchMeta=");
        androidx.compose.ui.unit.a.z(sbW, strB6, " secondaryFacets=", strB7, " offerCollection=");
        androidx.compose.ui.unit.a.z(sbW, strB8, " groupCart=", strB9, " headers=");
        sbW.append(strB10);
        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", sbW.toString());
        String appContext = postableMenuRequest.getAppContext();
        try {
            k kVar = Result.b;
            if (appContext == null) {
                appContext = "";
            }
            byte[] bArrDecode = Base64.decode(appContext, 0);
            bArrDecode.getClass();
            failure = new JSONObject(new String(bArrDecode, Charsets.UTF_8));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        JSONObject jSONObject = (JSONObject) failure;
        String strB11 = b(jSONObject != null ? jSONObject.opt("cart_rest_id") : null);
        String strB12 = b(jSONObject != null ? jSONObject.opt("promoted") : null);
        String strB13 = b(jSONObject != null ? jSONObject.opt("subSource") : null);
        String strB14 = b(jSONObject != null ? jSONObject.opt("prev_rest_id") : null);
        StringBuilder sbW2 = w.w("MENU_PREFETCH_APP_CONTEXT_FIELDS source=", str, " cartRestId=", strB11, " promoted=");
        androidx.compose.ui.unit.a.z(sbW2, strB12, " subSource=", strB13, " previousRestId=");
        sbW2.append(strB14);
        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", sbW2.toString());
        Set setEntrySet = p0.f(new Pair("slug", postableMenuRequest.getSlug()), new Pair("passCode", postableMenuRequest.getPassCode()), new Pair("takeaway", Boolean.valueOf(postableMenuRequest.getTakeaway())), new Pair("sld", Boolean.valueOf(postableMenuRequest.getSld())), new Pair("source", postableMenuRequest.getSource()), new Pair("sourceRequestId", postableMenuRequest.getSourceRequestId()), new Pair("sourceSessionId", postableMenuRequest.getSourceSessionId()), new Pair("query", postableMenuRequest.getQuery()), new Pair(APIConstants.PAYMENT_API_META_DATA, postableMenuRequest.getMetaData()), new Pair("submitAction", postableMenuRequest.getSubmitAction()), new Pair("suggestType", postableMenuRequest.getSuggestType()), new Pair("appContext", postableMenuRequest.getAppContext()), new Pair("subSource", postableMenuRequest.getSubSource()), new Pair("suggestionTitle", postableMenuRequest.getSuggestionTitle()), new Pair("offerIds", postableMenuRequest.getOfferIds()), new Pair("collectionId", postableMenuRequest.getCollectionId()), new Pair("itemId", postableMenuRequest.getItemId()), new Pair("requestContexts", postableMenuRequest.getRequestContexts()), new Pair("qrEnabled", postableMenuRequest.getQrEnabled()), new Pair("flowContext", postableMenuRequest.getFlowContext()), new Pair("secondaryFacets", postableMenuRequest.getSecondaryFacets()), new Pair("searchMetaMap", postableMenuRequest.getSearchMetaMap()), new Pair("disableNearestOutletSelector", postableMenuRequest.getDisableNearestOutletSelector()), new Pair("preSelectedTabs", postableMenuRequest.getPreSelectedTabs())).entrySet();
        setEntrySet.getClass();
        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_POSTABLE_FIELDS source=" + str + " " + CollectionsKt.b0(setEntrySet, " ", null, null, new r1(this, 21), 30));
        Map searchMetaMap = postableMenuRequest.getSearchMetaMap();
        String strB0 = CollectionsKt.b0(CollectionsKt.s0(new in.swiggy.android.feature.address.a(5), (searchMetaMap == null ? p0.c() : searchMetaMap).entrySet()), " ", null, null, new r1(this, 22), 30);
        StringBuilder sbR = androidx.activity.a.r(searchMetaMap != null ? searchMetaMap.size() : 0, "MENU_PREFETCH_SEARCH_META_FIELDS source=", str, " count=", " ");
        sbR.append(strB0);
        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", sbR.toString());
    }

    public final String e(a aVar) {
        if (!com.airbnb.lottie.compose.a.C(this.f56484c, "menu_prefetch_enabled", false)) {
            return null;
        }
        d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        JsonElement jsonTree = in.swiggy.android.tejas.commons.utils.a.a().f31976a.toJsonTree(aVar);
        jsonTree.getClass();
        String strC = dVarA.c(a(jsonTree));
        strC.getClass();
        String strConcat = "menu:".concat(c(strC));
        d(Labels.HyperSdk.PREFETCH, aVar);
        String str = aVar.f56476a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        StringBuilder sbW = w.w("MENU_API_START source=prefetch restaurant=", str, " key=", strConcat, " uptime=");
        sbW.append(jUptimeMillis);
        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", sbW.toString());
        this.b.b(strConcat, new MenuPrefetchService$prefetch$1(this, aVar, null));
        return strConcat;
    }
}
