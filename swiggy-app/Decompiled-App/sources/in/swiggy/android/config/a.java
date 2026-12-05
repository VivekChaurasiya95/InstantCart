package in.swiggy.android.config;

import android.app.Activity;
import android.content.SharedPreferences;
import com.facebook.appevents.iap.t;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.SettingsUpdateActivity;
import in.swiggy.android.utils.m;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f39039a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(b bVar, c cVar) {
        this.f39039a = bVar;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2;
        String str3;
        b bVar = this.f39039a;
        c cVar = this.b;
        if (((Boolean) obj).booleanValue()) {
            String strAsString = cVar.f39045f.getValue("android_settings_config").asString();
            strAsString.getClass();
            f fVar = (f) in.swiggy.android.tejas.commons.utils.a.a().a(strAsString, f.class);
            HashMap nonCritical = fVar.getNonCritical();
            HashMap map = fVar.getIn.juspay.hyper.constants.LogLevel.CRITICAL java.lang.String();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c cVar2 = bVar.f39040a;
            SharedPreferences.Editor editorEdit = cVar2.b.edit();
            if (nonCritical != null) {
                for (Map.Entry entry : nonCritical.entrySet()) {
                    editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Activity activity = null;
            boolean z = false;
            if (map != null) {
                for (Map.Entry entry2 : map.entrySet()) {
                    Object value = entry2.getValue();
                    if (value instanceof String) {
                        Object value2 = entry2.getValue();
                        value2.getClass();
                        String str4 = (String) value2;
                        editorEdit.putString((String) entry2.getKey(), str4);
                        linkedHashMap.put(entry2.getKey(), str4);
                    } else if (value instanceof Map) {
                        Object value3 = entry2.getValue();
                        Map map2 = value3 instanceof Map ? (Map) value3 : null;
                        String str5 = "";
                        if (map2 == null || (str = (String) map2.get("default")) == null) {
                            str = "";
                        }
                        Object value4 = entry2.getValue();
                        Map map3 = value4 instanceof Map ? (Map) value4 : null;
                        if (map3 != null && (str3 = (String) map3.get("value")) != null) {
                            str5 = str3;
                        }
                        Object value5 = entry2.getValue();
                        Map map4 = value5 instanceof Map ? (Map) value5 : null;
                        if (map4 == null || (str2 = (String) map4.get(LoggingConstants.VERSION_KEY)) == null) {
                            str2 = "0";
                        }
                        cVar2.f39042c.getClass();
                        if (1895 < Integer.parseInt(str2)) {
                            editorEdit.putString((String) entry2.getKey(), str);
                            linkedHashMap.put(entry2.getKey(), str);
                        } else {
                            editorEdit.putString((String) entry2.getKey(), str5);
                            linkedHashMap.put(entry2.getKey(), str5);
                        }
                    }
                    z = true;
                }
            }
            editorEdit.apply();
            b1 b1Var = b1.f87717a;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.w(b1Var, kotlinx.coroutines.scheduling.d.f88225a, null, new FirebaseConfig$updateInMemoryConfigValue$1(cVar2, linkedHashMap, null), 2);
            if (z) {
                CommonAppApplication commonAppApplication = cVar2.f39041a;
                Activity activity2 = (Activity) commonAppApplication.Q.get();
                if (activity2 == null || !commonAppApplication.S || activity2.isFinishing() || activity2.isDestroyed()) {
                    activity2 = null;
                }
                if (activity2 != null && !m.g(activity2) && !m.h(activity2)) {
                    activity = activity2;
                }
                if (activity != null) {
                    int i2 = SettingsUpdateActivity.E;
                    t.I(activity, z);
                } else {
                    com.facebook.appevents.internal.e.P(cVar2.b, "home_screen_force_refresh_flag", Boolean.TRUE);
                }
            }
        }
        return Unit.f87273a;
    }
}
