package in.swiggy.android.discovery.pageviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f42264a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f42265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f42266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f42267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f42268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static BusinessLine f42269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayList f42270h = new ArrayList();

    public static boolean a(BusinessLine businessLine) {
        businessLine.getClass();
        return ((f42264a && f42269g == businessLine) || f42265c || f42266d) ? false : true;
    }

    public static void b() {
        f42264a = false;
        b = false;
        f42265c = false;
        f42266d = false;
        f42268f = false;
        f42267e = false;
        f42269g = null;
        ArrayList arrayList = f42270h;
        synchronized (arrayList) {
            arrayList.clear();
        }
        in.swiggy.android.discovery.pmm.a.f42307a.b();
    }

    public static void c() {
        List listE0;
        boolean z = f42267e || f42268f;
        f42268f = false;
        f42267e = false;
        if (z) {
            ArrayList arrayList = f42270h;
            synchronized (arrayList) {
                listE0 = CollectionsKt.E0(arrayList);
            }
            Iterator it = listE0.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }

    public static boolean d(f0 f0Var, boolean z, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        int iS;
        f0Var.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        if (!f0Var.c()) {
            return false;
        }
        int i2 = sharedPreferences.getInt("ftue_v2_seen_count", 0);
        try {
            String value = iFeatureFlags.getValue("android_hp_revamp_v2_frequency_count");
            if (value == null) {
                value = "1";
            }
            iS = com.facebook.appevents.j.S(-1, value);
        } catch (Exception unused) {
            iS = com.facebook.appevents.j.S(-1, "1");
        }
        return i2 < iS && !f42264a && z;
    }

    public static boolean e(BusinessLine businessLine) {
        businessLine.getClass();
        if (businessLine == BusinessLine.Food && !in.swiggy.android.discovery.pmm.a.f(FoodPmmOrchestrator$PmmType.BL_FTUE)) {
            return false;
        }
        f42264a = true;
        b = false;
        f42269g = businessLine;
        return true;
    }
}
