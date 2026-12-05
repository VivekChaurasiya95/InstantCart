package in.swiggy.android.discovery.contextualtrigger.triggers;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f41738a = new HashMap();
    public final HashMap b = new HashMap();

    public final boolean a(String str) {
        str.getClass();
        Boolean bool = (Boolean) this.f41738a.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
