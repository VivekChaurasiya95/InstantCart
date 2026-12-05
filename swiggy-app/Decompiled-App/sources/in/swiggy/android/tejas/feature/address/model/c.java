package in.swiggy.android.tejas.feature.address.model;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    @NotNull
    public static final String FLOOR_FIELD_PREFIX_DEFAULT = "Floor ";

    @NotNull
    private static volatile String floorFieldPrefix = FLOOR_FIELD_PREFIX_DEFAULT;

    private c() {
    }

    public static String a() {
        return floorFieldPrefix;
    }

    public static void b(String str) {
        floorFieldPrefix = str;
    }
}
