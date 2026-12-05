package in.swiggy.android.discovery.dynamicbottombar;

import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f41811a;

    public e(ImmutableSet immutableSet) {
        immutableSet.getClass();
        this.f41811a = immutableSet;
    }

    public final String a(String str, ArrayList arrayList) {
        String strB;
        str.getClass();
        arrayList.getClass();
        for (in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b bVar : this.f41811a) {
            if (bVar.a(str) && (strB = bVar.b(str, arrayList)) != null) {
                return strB;
            }
        }
        return null;
    }
}
