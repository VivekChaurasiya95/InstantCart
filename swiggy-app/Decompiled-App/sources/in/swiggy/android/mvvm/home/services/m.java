package in.swiggy.android.mvvm.home.services;

import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57672a;
    public final /* synthetic */ o b;

    public /* synthetic */ m(o oVar, int i2) {
        this.f57672a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f57672a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                oVar.y();
                AppCompatActivity appCompatActivity = oVar.f57674a;
                Object obj = oVar.l().get();
                obj.getClass();
                appCompatActivity.getClass();
                com.facebook.appevents.internal.e.M(appCompatActivity, (IFeatureFlags) obj);
                return Unit.f87273a;
            case 1:
                String value = ((IFeatureFlags) oVar.l().get()).getValue("enable_quick_navigate_improvement");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
            default:
                String value2 = ((IFeatureFlags) oVar.l().get()).getValue("android_close_app_config");
                if (value2 == null) {
                    value2 = "{\"enabled\":true,\"closeThreshold\":3000,\"message\":\"Press back again to quit the app!\"}";
                }
                return (a) kotlin.jvm.internal.m.t().a(value2, a.class);
        }
    }
}
