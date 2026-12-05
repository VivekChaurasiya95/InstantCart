package in.swiggy.android.tejas.commons.utils;

import kotlin.Lazy;
import kotlin.LazyKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    private static final Lazy nonSerializerGson$delegate = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(25));

    @NotNull
    private static final Lazy gson$delegate = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(26));

    @NotNull
    private static final Lazy htmlSafeGson$delegate = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(27));

    private a() {
    }

    public static final in.swiggy.android.commons.utils.gson.d a() {
        return (in.swiggy.android.commons.utils.gson.d) gson$delegate.getF87262a();
    }

    public static final in.swiggy.android.commons.utils.gson.d b() {
        return (in.swiggy.android.commons.utils.gson.d) htmlSafeGson$delegate.getF87262a();
    }

    public static final in.swiggy.android.commons.utils.gson.c c() {
        return (in.swiggy.android.commons.utils.gson.c) nonSerializerGson$delegate.getF87262a();
    }
}
