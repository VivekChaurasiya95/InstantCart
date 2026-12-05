package in.swiggy.android.aod;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import androidx.recyclerview.widget.p;
import com.oplus.flashbacksdk.m;
import com.payu.crashlogger.e;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30163a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f30164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f30165d;

    public a(Context context, SharedPreferences sharedPreferences, b bVar) {
        context.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        this.f30163a = context;
        this.b = sharedPreferences;
        this.f30164c = bVar;
    }

    public final void a(Map map) {
        Context context = this.f30163a;
        try {
            String str = (String) map.get("aodTitle");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = (String) map.get("aodContent");
            if (str3 == null) {
                str3 = "";
            }
            String string = this.b.getString("android_enable_aod_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string != null) {
                str2 = string;
            }
            if (str2.equals("true") && str.length() != 0 && str3.length() != 0) {
                Handler handler = m.o;
                if (e.G(context)) {
                    m mVar = this.f30165d;
                    if (mVar == null || mVar.b()) {
                        p pVar = new p(context);
                        pVar.d();
                        pVar.f();
                        pVar.e();
                        this.f30165d = pVar.a();
                    }
                    m mVar2 = this.f30165d;
                    if (mVar2 != null) {
                        mVar2.e(str);
                        mVar2.d(str3);
                        mVar2.f();
                        HashMap map2 = new HashMap();
                        map2.put("aodTitle", str);
                        map2.put("aodContent", str3);
                        this.f30164c.a("AODService", map2);
                    }
                }
            }
        } catch (Exception e2) {
            w.l("AODServiceImpl", e2);
        }
    }
}
