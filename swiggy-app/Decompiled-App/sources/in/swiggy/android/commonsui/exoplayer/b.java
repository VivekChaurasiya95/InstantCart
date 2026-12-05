package in.swiggy.android.commonsui.exoplayer;

import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.w;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.text.x;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        Response responseProceed = chain.proceed(chain.request());
        LinkedHashMap linkedHashMapI = p0.i(new Pair("vid_url", responseProceed.getRequest().getUrl().getUrl()), new Pair("vid_status_code", Integer.valueOf(responseProceed.getCode())));
        Map<String, List<String>> multimap = responseProceed.getRequest().getHeaders().toMultimap();
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(multimap.size()));
        Iterator<T> it = multimap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt.b0((Iterable) entry.getValue(), ",", null, null, null, 62));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put("vid_req_header_".concat(x.t((String) entry2.getKey(), "-", "_", false)), entry2.getValue());
        }
        linkedHashMapI.putAll(linkedHashMap2);
        Map<String, List<String>> multimap2 = responseProceed.getHeaders().toMultimap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(o0.a(multimap2.size()));
        Iterator<T> it2 = multimap2.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it2.next();
            linkedHashMap3.put(entry3.getKey(), CollectionsKt.b0((Iterable) entry3.getValue(), ",", null, null, null, 62));
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(o0.a(linkedHashMap3.size()));
        for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
            linkedHashMap4.put("vid_resp_header_".concat(x.t((String) entry4.getKey(), "-", "_", false)), entry4.getValue());
        }
        linkedHashMapI.putAll(linkedHashMap4);
        j.H("imagekit_videos_416_cases", linkedHashMapI);
        w.e("VideoLogger", "imagekit_videos_416_cases: " + linkedHashMapI);
        return responseProceed;
    }
}
