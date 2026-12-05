package in.swiggy.android.feature.featureFlags;

import com.moengage.core.internal.utils.f;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f48704a;

    static {
        Boolean bool = Boolean.FALSE;
        f48704a = in.swiggy.android.feature.logout.a.D(new Pair("enable_menu_edge_cache", new Pair(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, bool)), new Pair("/api/v2/staticmenu", new Pair("", bool)), new Pair("/api/v2/dynamicmenu", new Pair("", bool)));
    }
}
