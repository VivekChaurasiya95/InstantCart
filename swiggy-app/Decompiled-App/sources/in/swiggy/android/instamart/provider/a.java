package in.swiggy.android.instamart.provider;

import in.swiggy.android.instamart_base.store.i;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f54052a = new LinkedHashMap();

    public final boolean a(String str) {
        i iVar = (i) this.f54052a.get(str);
        return iVar != null && iVar.f54241e;
    }
}
