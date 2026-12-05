package in.swiggy.android.feature.splash;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.gson.c;
import in.swiggy.android.commons.utils.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f50519a;

    public a(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f50519a = sharedPreferences;
    }

    public final Map a() {
        Object objB;
        String string = this.f50519a.getString("splash_config_map", "");
        String str = string != null ? string : "";
        if (StringsKt.T(str)) {
            return new LinkedHashMap();
        }
        try {
            c cVarU = m.u();
            cVarU.getClass();
            objB = cVarU.b(str, new SplashDataManager$getSplashDataMap$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            w.l("Extension", th);
            objB = null;
        }
        Map map = (Map) objB;
        return map == null ? new LinkedHashMap() : map;
    }
}
