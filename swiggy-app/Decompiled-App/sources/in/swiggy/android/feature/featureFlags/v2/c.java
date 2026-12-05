package in.swiggy.android.feature.featureFlags.v2;

import in.swiggy.android.commons.utils.q;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f48721a = LazyKt.lazy(new q(29));

    public static boolean a(String str) {
        str.getClass();
        Iterator it = ((List) f48721a.getF87262a()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((b) it.next()).a().iterator();
            while (it2.hasNext()) {
                if (Intrinsics.e(((in.swiggy.android.feature.featureFlags.v2.model.a) it2.next()).f48733a, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String b(String str) {
        Iterator it = ((List) f48721a.getF87262a()).iterator();
        while (it.hasNext()) {
            for (in.swiggy.android.feature.featureFlags.v2.model.a aVar : ((b) it.next()).a()) {
                if (Intrinsics.e(aVar.f48733a, str)) {
                    return aVar.b;
                }
            }
        }
        return "";
    }
}
