package in.swiggy.android.dodigitalmenu.curation;

import android.content.SharedPreferences;
import in.swiggy.android.ondevicellm.food.TasteProfileSource;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    @NotNull
    private static final p Companion = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f45886a;

    public q(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f45886a = sharedPreferences;
    }

    public static List c(JSONArray jSONArray) {
        if (jSONArray == null) {
            return EmptyList.f87280a;
        }
        IntRange intRangeK = kotlin.ranges.r.k(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = intRangeK.iterator();
        while (((kotlin.ranges.j) it).f87490c) {
            String strOptString = jSONArray.optString(((k0) it).nextInt());
            if (StringsKt.T(strOptString)) {
                strOptString = null;
            }
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = this.f45886a.edit();
        editorEdit.remove("dm_taste_profile_cache");
        editorEdit.apply();
    }

    public final in.swiggy.android.ondevicellm.food.g b(String str) {
        Object failure;
        in.swiggy.android.ondevicellm.food.g gVar;
        Object failure2;
        in.swiggy.android.ondevicellm.food.g gVar2 = null;
        String string = this.f45886a.getString("dm_taste_profile_cache", null);
        if (string == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new JSONObject(string);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        JSONObject jSONObject = (JSONObject) failure;
        if (jSONObject == null) {
            a();
            return null;
        }
        if (jSONObject.optInt("cacheVersion", 0) != 2) {
            a();
            return null;
        }
        if (!Intrinsics.e(jSONObject.optString("owner"), str)) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            long jOptLong = jSONObject.optLong("generatedAt");
            Long lValueOf = Long.valueOf(jOptLong);
            if (jOptLong <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                int iOptInt = jSONObject.optInt("orderCount");
                List listC = c(jSONObject.optJSONArray("topDishes"));
                List listC2 = c(jSONObject.optJSONArray("topCuisines"));
                Float fValueOf = jSONObject.has("vegRatio") ? Float.valueOf((float) jSONObject.optDouble("vegRatio")) : null;
                String strOptString = jSONObject.optString("priceBand");
                strOptString.getClass();
                String str2 = !StringsKt.T(strOptString) ? strOptString : null;
                String strOptString2 = jSONObject.optString("spice");
                strOptString2.getClass();
                String str3 = !StringsKt.T(strOptString2) ? strOptString2 : null;
                String strOptString3 = jSONObject.optString(t.TYPE_SUMMARY);
                strOptString3.getClass();
                String str4 = !StringsKt.T(strOptString3) ? strOptString3 : null;
                try {
                    String strOptString4 = jSONObject.optString("source");
                    strOptString4.getClass();
                    failure2 = TasteProfileSource.valueOf(strOptString4);
                } catch (Throwable th2) {
                    kotlin.k kVar3 = Result.b;
                    failure2 = new Result.Failure(th2);
                }
                Object obj = TasteProfileSource.HEURISTIC;
                if (failure2 instanceof Result.Failure) {
                    failure2 = obj;
                }
                gVar = new in.swiggy.android.ondevicellm.food.g(jLongValue, iOptInt, listC, listC2, fValueOf, str2, str3, str4, (TasteProfileSource) failure2);
            } else {
                gVar = null;
            }
            if (gVar != null && gVar.b > 0 && System.currentTimeMillis() - gVar.f61137a <= 604800000) {
                gVar2 = gVar;
            }
        }
        if (gVar2 == null) {
            a();
        }
        return gVar2;
    }
}
