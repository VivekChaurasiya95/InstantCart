package in.swiggy.android.perfkit.jankstats;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f61909a = x.U(new String[]{"categoryid", "categoryname", "collectionid", "custom_back", "customerpage", "entityid", "eventid", "excludetab", "filtername", "has_its_own_bottom_bar", "hasmasthead", CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, "itemid", "launch_discovery_wrapper_fragment", "layout_type", "layoutid", "menuid", "offset", "page", "restaurantid", "screen_type", "showageconsent", "showloader", "slug", "storeid", "subpage", "tab", "tabid", "tags", "taxonomytype", "type"});
    public static final Set b = x.U(new String[]{"screenKey", "screenOwner", "screenKeySource", "renderPhase", "trackingStatus", "screenDurationMs", "totalFrames", "slowFrames", "frozenFrames", "screenInstanceKey", "reproDeeplink", "surfaceType", "composeShowChrome", "total_recyclerviews", "total_inflations", "total_bindings", "avg_inflation_time_ms", "avg_binding_time_ms", "avg_cache_hit_rate", "avg_scroll_cache_hit_rate", "problematic_cache_performance", "problematic_recyclerviews", "total_scroll_jank_events", "viewholder_creation_avoidance_rate", "precache_hit_rate", "slowest_inflation_widget", "slowest_inflation_ms", "slowest_binding_widget", "slowest_binding_ms", "javaHeapDeltaMb", "deviceMemoryTier", "recentMemoryPressure"});

    public static final Map a(Map map) {
        map.getClass();
        return p0.p(s.n(new kotlin.sequences.i(s.m(s.f(CollectionsKt.L(map.entrySet()), new in.swiggy.android.mxn.feature.reels.analytics.a(29)), new i(0)), false, new i(1)), 5));
    }
}
