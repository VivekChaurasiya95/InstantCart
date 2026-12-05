package in.swiggy.android.swiggylynx.plugin.dinersCart;

import android.content.SharedPreferences;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65304a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f65305c;

    public i(SwiggyApplication swiggyApplication, in.swiggy.android.analytics.newrelic.b bVar) {
        swiggyApplication.getClass();
        bVar.getClass();
        this.f65304a = bVar;
        this.b = swiggyApplication.getSharedPreferences("do_menu_config_pref", 0);
        this.f65305c = s.a(new in.swiggy.android.swiggylynx.plugin.cart.h(2));
    }

    public final RestaurantMenuConfig a() {
        String string = this.b.getString("restaurant_menu_config", null);
        if (string != null) {
            try {
                r rVar = this.f65305c;
                rVar.getClass();
                return (RestaurantMenuConfig) rVar.b(string, RestaurantMenuConfig.INSTANCE.serializer());
            } catch (Exception e2) {
                Pair pair = new Pair("type", "restaurant_menu_config");
                String message = e2.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                this.f65304a.a("dodigitalmenu_get_config_exc", p0.i(pair, new Pair(LogLevel.EXCEPTION, message)));
            }
        }
        return null;
    }
}
