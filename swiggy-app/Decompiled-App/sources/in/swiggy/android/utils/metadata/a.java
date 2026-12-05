package in.swiggy.android.utils.metadata;

import android.net.Uri;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.feature.featureFlags.model.c;
import in.swiggy.android.feature.featureFlags.model.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.commons.utils.mediametadata.a, in.swiggy.android.analytics.newrelic.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f68079a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f68080c;

    public a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f68079a = iFeatureFlags;
    }

    public static String b(String str) {
        Object failure;
        if (StringsKt.T(str)) {
            return str;
        }
        try {
            k kVar = Result.b;
            Uri uri = Uri.parse(str);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str2 : uri.getQueryParameterNames()) {
                str2.getClass();
                if (!x.x(str2, "metadata_", false)) {
                    List<String> queryParameters = uri.getQueryParameters(str2);
                    queryParameters.getClass();
                    Iterator<T> it = queryParameters.iterator();
                    while (it.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                    }
                }
            }
            failure = builderClearQuery.build().toString();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        k kVar3 = Result.b;
        Object obj = str;
        if (!(failure instanceof Result.Failure)) {
            obj = failure;
        }
        return (String) obj;
    }

    public static String c(String str) {
        Object failure;
        str.getClass();
        if (!StringsKt.T(str)) {
            try {
                k kVar = Result.b;
                Uri uri = Uri.parse(str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str2 : uri.getQueryParameterNames()) {
                    str2.getClass();
                    if (x.x(str2, "metadata_", false)) {
                        List<String> queryParameters = uri.getQueryParameters(str2);
                        int size = queryParameters.size();
                        List<String> list = queryParameters;
                        if (size == 1) {
                            list = queryParameters.get(0);
                        }
                        linkedHashMap.put(str2, list);
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    failure = linkedHashMap.toString();
                    k kVar2 = Result.b;
                    return (String) (failure instanceof Result.Failure ? "" : failure);
                }
            } catch (Throwable th) {
                k kVar3 = Result.b;
                failure = new Result.Failure(th);
            }
        }
        return "";
    }

    public final String a(String str, Map map) {
        Object failure;
        str.getClass();
        if (StringsKt.T(str) || str.length() == 0) {
            return str;
        }
        try {
            k kVar = Result.b;
            f fVarD = d();
            if (map == null || map.isEmpty() || fVarD == null || !fVarD.a()) {
                return str;
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (str3 != null) {
                        builderBuildUpon.appendQueryParameter("metadata_" + str2, str3);
                    }
                }
            }
            builderBuildUpon.appendQueryParameter("metadata_url", str);
            failure = builderBuildUpon.build().toString();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        k kVar3 = Result.b;
        Object obj = str;
        if (!(failure instanceof Result.Failure)) {
            obj = failure;
        }
        return (String) obj;
    }

    public final f d() {
        if (this.b == null) {
            String value = this.f68079a.getValue("enable_media_req_metadata_logging");
            if (value == null) {
                value = "{\"enabled\":false,\"samplingRate\":0}";
            }
            r rVar = t.f32023a;
            rVar.getClass();
            this.b = (f) rVar.b(value, f.Companion.serializer());
        }
        return this.b;
    }

    public final c e() {
        Object failure;
        if (this.f68080c == null) {
            try {
                k kVar = Result.b;
                String value = this.f68079a.getValue("enable_lottie_video_no_fallback_logging");
                if (value == null) {
                    value = "{\"enabled\":true,\"lottieSamplingRate\":1,\"videoSamplingRate\":1}";
                }
                r rVar = t.f32023a;
                rVar.getClass();
                failure = (c) rVar.b(value, c.Companion.serializer());
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            this.f68080c = (c) failure;
        }
        return this.f68080c;
    }
}
