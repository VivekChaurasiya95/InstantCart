package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a1 f54317a = new a1();
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f54318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static z0 f54319d;

    public boolean a(String str, in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVar, SharedPreferences sharedPreferences) {
        str.getClass();
        dVar.getClass();
        sharedPreferences.getClass();
        String tooltipFrequency = dVar.getTooltipFrequency();
        Integer intOrNull = tooltipFrequency != null ? StringsKt.toIntOrNull(tooltipFrequency) : null;
        return intOrNull == null || intOrNull.intValue() <= 0 || sharedPreferences.getInt("menu_filter_tooltip_frequency_".concat(str), 0) < intOrNull.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    public synchronized z0 b(IFeatureFlags iFeatureFlags) {
        String value;
        String string;
        Object failure;
        String string2;
        String string3;
        String string4;
        String string5;
        z0 z0Var = null;
        if (iFeatureFlags != null) {
            try {
                value = iFeatureFlags.getValue("android_switch_tooltip_config");
            } catch (Throwable th) {
                throw th;
            }
        } else {
            value = null;
        }
        if (f54318c && Intrinsics.e(b, value)) {
            return f54319d;
        }
        if (value == null || (string = StringsKt.u0(value).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            try {
                kotlin.k kVar = Result.b;
                JSONObject jSONObject = new JSONObject(string);
                Object objOpt = jSONObject.opt("is_enabled");
                Boolean bool = objOpt instanceof Boolean ? (Boolean) objOpt : null;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    Object objOpt2 = jSONObject.opt(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
                    String str = objOpt2 instanceof String ? (String) objOpt2 : null;
                    if (str == null || (string2 = StringsKt.u0(str).toString()) == null) {
                        failure = null;
                    } else {
                        Object objOpt3 = jSONObject.opt("max_display_sessions");
                        Number number = objOpt3 instanceof Number ? (Number) objOpt3 : null;
                        if (number == null) {
                            failure = null;
                        } else {
                            int iIntValue = number.intValue();
                            Integer numValueOf = Integer.valueOf(iIntValue);
                            if (number.doubleValue() != iIntValue) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                int iIntValue2 = numValueOf.intValue();
                                Object objOpt4 = jSONObject.opt("left_arrow_color");
                                String str2 = objOpt4 instanceof String ? (String) objOpt4 : null;
                                if (str2 == null || (string3 = StringsKt.u0(str2).toString()) == null) {
                                    failure = null;
                                } else {
                                    Object objOpt5 = jSONObject.opt("middle_arrow_color");
                                    String str3 = objOpt5 instanceof String ? (String) objOpt5 : null;
                                    if (str3 == null || (string4 = StringsKt.u0(str3).toString()) == null) {
                                        failure = null;
                                    } else {
                                        Object objOpt6 = jSONObject.opt("right_arrow_color");
                                        String str4 = objOpt6 instanceof String ? (String) objOpt6 : null;
                                        if (str4 == null || (string5 = StringsKt.u0(str4).toString()) == null) {
                                            failure = null;
                                        } else {
                                            failure = new z0(string2, string3, iIntValue2, string4, string5, zBooleanValue);
                                        }
                                    }
                                }
                            } else {
                                failure = null;
                            }
                        }
                    }
                } else {
                    failure = null;
                }
            } catch (Throwable th2) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th2);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            z0 z0Var2 = (z0) failure;
            if (z0Var2 != null && z0Var2.f54474a && !StringsKt.T(z0Var2.b) && z0Var2.f54475c > 0) {
                if (in.swiggy.android.dish.dishviewmodels.s.V(z0Var2.f54476d) != null) {
                    if (in.swiggy.android.dish.dishviewmodels.s.V(z0Var2.f54477e) != null) {
                        if (in.swiggy.android.dish.dishviewmodels.s.V(z0Var2.f54478f) != null) {
                            z0Var = z0Var2;
                        }
                    }
                }
            }
        }
        b = value;
        f54319d = z0Var;
        f54318c = true;
        return z0Var;
    }
}
