package in.swiggy.android.constants;

import in.swiggy.android.commons.utils.q;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static in.swiggy.android.cappingsdk.periodic.module.b b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f39058a = LazyKt.lazy(new q(14));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f39059c = a0.j("www.", "https://www.");

    public static String a(String str) {
        String str2;
        HashMap map = (HashMap) f39058a.getF87262a();
        return (map == null || (str2 = (String) map.get(str)) == null) ? str : str2;
    }
}
