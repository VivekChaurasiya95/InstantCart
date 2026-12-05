package in.swiggy.android.compose.screen.host;

import java.util.Map;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f34992a = new androidx.compose.runtime.z2(new r1(1));

    public static MapBuilder a(ComposeHostRoute composeHostRoute) {
        Map mapC = kotlin.collections.p0.c();
        composeHostRoute.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.putAll(mapC);
        String b = composeHostRoute.getA0();
        if (b != null) {
            mapBuilder.put("navigation_request_id", b);
        }
        if (composeHostRoute instanceof SearchRoute) {
            Boolean bool = Boolean.TRUE;
            mapBuilder.put("compose_host_search_root", bool);
            if (((SearchRoute) composeHostRoute).f34588e) {
                mapBuilder.put("compose_host_search_overlay_presentation", bool);
            }
        }
        if (composeHostRoute instanceof HalfCardComposeHostRoute) {
            mapBuilder.put("compose_host_half_card_presentation", Boolean.TRUE);
        }
        return mapBuilder.b();
    }
}
