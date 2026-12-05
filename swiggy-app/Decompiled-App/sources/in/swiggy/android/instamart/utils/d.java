package in.swiggy.android.instamart.utils;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54188a;
    public final /* synthetic */ SharedPreferences b;

    public /* synthetic */ d(SharedPreferences sharedPreferences, int i2) {
        this.f54188a = i2;
        this.b = sharedPreferences;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f54188a;
        SharedPreferences sharedPreferences = this.b;
        switch (i2) {
            case 0:
                try {
                    in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                    String string = sharedPreferences.getString("im_debounce_config", "{\"click_item\":{\"is_config_active\": false,\"debounce_value\": 2000}}");
                    if (string == null) {
                        string = "";
                    }
                    return (in.swiggy.android.instamart.models.e) dVarA.a(string, in.swiggy.android.instamart.models.e.class);
                } catch (Exception e2) {
                    w.h("InstamartItemDebounceController", e2.getMessage());
                    return new in.swiggy.android.instamart.models.e(0);
                }
            default:
                return new in.swiggy.android.nudgeFramework.capping.a(sharedPreferences);
        }
    }
}
