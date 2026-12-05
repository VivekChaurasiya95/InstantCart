package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import java.util.Set;
import kotlin.collections.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    @NotNull
    public static final String DINEOUT_SIMILAR_CUISINE_THEME = "DINEOUT_SIMILAR_CUISINE";
    public static final int GENERIC_SMALL_WIDGET_TYPE_ALIAS_VALUE = -7001;

    @NotNull
    public static final String GENERIC_SMALL_WIDGET_TYPE_NAME = "WIDGET_TYPE_GENERIC_SMALL";

    @NotNull
    public static final String GENERIC_SMALL_V1_WIDGET_TYPE_NAME = "WIDGET_TYPE_GENERIC_SMALL_V1";

    @NotNull
    private static final Set<String> GENERIC_SMALL_WIDGET_TYPE_NAMES = x.U(new String[]{GENERIC_SMALL_WIDGET_TYPE_NAME, GENERIC_SMALL_V1_WIDGET_TYPE_NAME});

    public static final Set a() {
        return GENERIC_SMALL_WIDGET_TYPE_NAMES;
    }
}
