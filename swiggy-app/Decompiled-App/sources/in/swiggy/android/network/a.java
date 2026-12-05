package in.swiggy.android.network;

import in.swiggy.android.commons.utils.w;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import okhttp3.Request;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f60193a = a0.j("/api/v2/instamart/STORES_MENU", "/api/v2/staticmenu");

    public final boolean a(Request request) {
        try {
            String path = request.getUrl().url().getPath();
            path.getClass();
            List list = this.f60193a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.K(path, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            w.g(message);
            return false;
        }
    }
}
