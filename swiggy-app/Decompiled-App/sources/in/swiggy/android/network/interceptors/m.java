package in.swiggy.android.network.interceptors;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class m {
    public static InstamartLatLngQueryInterceptor$LatLngMode a(String str) {
        Object obj;
        Object next;
        Iterator<E> it = InstamartLatLngQueryInterceptor$LatLngMode.getEntries().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.text.x.q(((InstamartLatLngQueryInterceptor$LatLngMode) next).name(), str, true));
        InstamartLatLngQueryInterceptor$LatLngMode instamartLatLngQueryInterceptor$LatLngMode = (InstamartLatLngQueryInterceptor$LatLngMode) next;
        if (instamartLatLngQueryInterceptor$LatLngMode != null) {
            return instamartLatLngQueryInterceptor$LatLngMode;
        }
        for (Object obj2 : InstamartLatLngQueryInterceptor$LatLngMode.getEntries()) {
            if (kotlin.text.x.q(((InstamartLatLngQueryInterceptor$LatLngMode) obj2).name(), "both", true)) {
                obj = obj2;
                break;
            }
        }
        InstamartLatLngQueryInterceptor$LatLngMode instamartLatLngQueryInterceptor$LatLngMode2 = (InstamartLatLngQueryInterceptor$LatLngMode) obj;
        return instamartLatLngQueryInterceptor$LatLngMode2 == null ? InstamartLatLngQueryInterceptor$LatLngMode.SHORT : instamartLatLngQueryInterceptor$LatLngMode2;
    }
}
