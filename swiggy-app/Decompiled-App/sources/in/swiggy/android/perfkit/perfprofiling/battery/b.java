package in.swiggy.android.perfkit.perfprofiling.battery;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.perfkit.perfprofiling.base.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f61969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, j jVar) {
        super(jVar);
        context.getClass();
        this.f61969f = context;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final float a() {
        return 60.0f;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final int c() {
        return 5;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final in.swiggy.android.perfkit.perfprofiling.base.b d() {
        PerformanceLevel performanceLevel;
        float fIntValue;
        Context context = this.f61969f;
        context.getClass();
        a aVar = null;
        aVar = null;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            in.swiggy.android.perfkit.perfprofiling.utils.a aVarB = b();
            aVarB.getClass();
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            boolean z = intExtra == 2 || intExtra == 5;
            aVarB.c("IS BATTERY CHARGING: " + z);
            in.swiggy.android.perfkit.perfprofiling.utils.a aVarB2 = b();
            aVarB2.getClass();
            int intExtra2 = intentRegisterReceiver.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            Integer numValueOf = Integer.valueOf(intExtra2);
            if (intExtra2 == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                Integer numValueOf2 = Integer.valueOf(intExtra3);
                if (intExtra3 == -1) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    fIntValue = (iIntValue * 100) / numValueOf2.intValue();
                    aVarB2.c("BATTERY PERCENTAGE: " + fIntValue + "%");
                } else {
                    fIntValue = -1.0f;
                }
            } else {
                fIntValue = -1.0f;
            }
            if (fIntValue != -1.0f) {
                in.swiggy.android.perfkit.perfprofiling.utils.a aVarB3 = b();
                aVarB3.getClass();
                Object systemService = context.getSystemService("power");
                PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                boolean zIsPowerSaveMode = powerManager != null ? powerManager.isPowerSaveMode() : false;
                aVarB3.c("IS BATTERY SAVER ENABLED: " + zIsPowerSaveMode);
                aVar = new a(fIntValue, z, zIsPowerSaveMode);
            }
        }
        if (aVar == null) {
            return new in.swiggy.android.perfkit.perfprofiling.base.b(PerformanceLevel.UNKNOWN);
        }
        boolean z2 = aVar.f61967a;
        float f2 = aVar.b;
        if (f2 >= 80.0f || (z2 && f2 >= 70.0f)) {
            performanceLevel = PerformanceLevel.EXCELLENT;
        } else if (f2 >= 55.0f || (z2 && f2 >= 50.0f)) {
            performanceLevel = PerformanceLevel.HIGH;
        } else {
            performanceLevel = (f2 >= 40.0f || (z2 && f2 >= 35.0f)) ? PerformanceLevel.AVERAGE : PerformanceLevel.LOW;
        }
        return new in.swiggy.android.perfkit.perfprofiling.base.b(performanceLevel, p0.g(new Pair("is_battery_saver", Boolean.valueOf(aVar.f61968c)), new Pair("is_charging", Boolean.valueOf(z2)), new Pair("battery_percentage", Float.valueOf(f2))));
    }
}
