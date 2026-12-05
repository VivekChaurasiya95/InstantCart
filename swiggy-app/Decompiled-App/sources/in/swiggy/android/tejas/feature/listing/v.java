package in.swiggy.android.tejas.feature.listing;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v {

    @NotNull
    public static final u Companion = new u(0);

    @NotNull
    public static final String DISABLE_PARALLEL_TRANSFORMATION = "disable_parallel_transformation";

    @NotNull
    public static final String DISABLE_PARALLEL_TRANSFORMATION_DEFAULT = "false";

    @NotNull
    private final IFeatureFlags featureFlags;

    @NotNull
    private final Lazy isParallelTransformationEnabled$delegate = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 12));

    public v(IFeatureFlags iFeatureFlags) {
        this.featureFlags = iFeatureFlags;
    }

    public static boolean a(v vVar) {
        String value = vVar.featureFlags.getValue(DISABLE_PARALLEL_TRANSFORMATION);
        if (value == null) {
            value = DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return !com.facebook.appevents.j.O(value, true);
    }

    public final boolean b() {
        return ((Boolean) this.isParallelTransformationEnabled$delegate.getF87262a()).booleanValue();
    }
}
