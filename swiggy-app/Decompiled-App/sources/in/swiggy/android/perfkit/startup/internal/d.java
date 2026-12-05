package in.swiggy.android.perfkit.startup.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.work.impl.model.m;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.perfkit.startup.internal.data.AppUpdateStartStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f62081a;
    public final Lazy b = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 25));

    public d(Application application) {
        this.f62081a = application;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:102:0x02c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:107:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x02db  */
    /* JADX WARN: Code duplicated, block: B:115:0x02de  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:129:0x0308  */
    /* JADX WARN: Code duplicated, block: B:132:0x031e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0323 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0325  */
    /* JADX WARN: Code duplicated, block: B:136:0x0328  */
    /* JADX WARN: Code duplicated, block: B:139:0x0332 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0338  */
    /* JADX WARN: Code duplicated, block: B:145:0x033e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0341  */
    /* JADX WARN: Code duplicated, block: B:149:0x034b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0360  */
    /* JADX WARN: Code duplicated, block: B:155:0x0364  */
    /* JADX WARN: Code duplicated, block: B:156:0x0372  */
    /* JADX WARN: Code duplicated, block: B:159:0x0378  */
    /* JADX WARN: Code duplicated, block: B:161:0x037d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0381  */
    /* JADX WARN: Code duplicated, block: B:164:0x0385 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0387  */
    /* JADX WARN: Code duplicated, block: B:166:0x038b  */
    /* JADX WARN: Code duplicated, block: B:168:0x038f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0392 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0394  */
    /* JADX WARN: Code duplicated, block: B:174:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:188:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x021a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0227  */
    /* JADX WARN: Code duplicated, block: B:77:0x0238  */
    /* JADX WARN: Code duplicated, block: B:81:0x027d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0299  */
    /* JADX WARN: Code duplicated, block: B:86:0x029e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:94:0x02af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ba  */
    public static final in.swiggy.android.perfkit.startup.internal.data.a a(d dVar) throws PackageManager.NameNotFoundException {
        String str;
        AppUpdateStartStatus appUpdateStartStatus;
        String strM;
        Boolean boolValueOf;
        AppUpdateStartStatus appUpdateStartStatus2;
        Boolean bool;
        String str2;
        ApplicationExitInfo applicationExitInfoA;
        int i2;
        Object failure;
        long j2;
        String str3;
        boolean zEquals;
        int reason;
        String str4;
        Object failure2;
        String str5;
        boolean z;
        boolean zK;
        String str6;
        String str7;
        String str8;
        int importance;
        boolean z2;
        boolean z3;
        long pss;
        Long lValueOf;
        Long lValueOf2;
        in.swiggy.android.perfkit.startup.internal.data.b bVar;
        boolean z4;
        Boolean bool2;
        AppUpdateStartStatus appUpdateStartStatus3;
        Boolean bool3;
        PackageInfo packageInfo = dVar.f62081a.getPackageManager().getPackageInfo(dVar.f62081a.getPackageName(), 0);
        String str9 = packageInfo.versionName;
        if (str9 == null) {
            str9 = "null";
        }
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        String strValueOf = String.valueOf(longVersionCode);
        if (dVar.b().contains("app_version_name")) {
            Object objValueOf = dVar.b().contains("app_long_version_code") ? Long.valueOf(dVar.b().getLong("app_long_version_code", -1L)) : Integer.valueOf(dVar.b().getInt("app_version_code", -1));
            String string = dVar.b().getString("app_all_version_names", str9);
            if (string == null) {
                string = "";
            }
            String string2 = dVar.b().getString("app_all_version_codes", strValueOf);
            if (string2 == null) {
                string2 = "";
            }
            if (objValueOf.equals(Long.valueOf(longVersionCode))) {
                str = string;
                appUpdateStartStatus = AppUpdateStartStatus.NORMAL_START;
                strM = string2;
            } else {
                AppUpdateStartStatus appUpdateStartStatus4 = AppUpdateStartStatus.FIRST_START_AFTER_UPGRADE;
                String strM2 = w.m(str9, ", ", string);
                strM = w.m(strValueOf, ", ", string2);
                str = strM2;
                appUpdateStartStatus = appUpdateStartStatus4;
            }
            String string3 = dVar.b().getString("build_fingerprint", "UNKNOWN_BUILD_FINGERPRINT");
            Boolean boolValueOf2 = Intrinsics.e(string3, "UNKNOWN_BUILD_FINGERPRINT") ? null : Boolean.valueOf(!Intrinsics.e(string3, Build.FINGERPRINT));
            String str10 = strM;
            String string4 = dVar.b().getString("crash_message", null);
            AppUpdateStartStatus appUpdateStartStatus5 = appUpdateStartStatus;
            long j3 = dVar.b().getLong("crash_realtime", -2L);
            boolValueOf = j3 == -2 ? null : Boolean.valueOf(j3 != -1);
            appUpdateStartStatus2 = appUpdateStartStatus5;
            bool = boolValueOf2;
            str2 = string4;
            strValueOf = str10;
        } else {
            if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                appUpdateStartStatus3 = AppUpdateStartStatus.FIRST_START_AFTER_CLEAR_DATA;
                bool3 = null;
                bool2 = null;
            } else {
                bool2 = Boolean.FALSE;
                appUpdateStartStatus3 = AppUpdateStartStatus.FIRST_START_AFTER_FRESH_INSTALL;
                bool3 = bool2;
            }
            appUpdateStartStatus2 = appUpdateStartStatus3;
            boolValueOf = bool3;
            bool = bool2;
            str2 = null;
            str = str9;
        }
        dVar.b().edit().putLong("app_long_version_code", longVersionCode).putString("app_version_name", str9).putString("app_all_version_names", str).putString("app_all_version_codes", strValueOf).putLong("crash_realtime", -1L).putString("build_fingerprint", Build.FINGERPRINT).apply();
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{r3}, false, 0, 6, null);
        List<String> listSplit$default2 = StringsKt__StringsKt.split$default(strValueOf, new String[]{", "}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(b0.q(listSplit$default2, 10));
        for (String str11 : listSplit$default2) {
            arrayList.add(Integer.valueOf(str11.length() == 0 ? -1 : Integer.parseInt(str11)));
        }
        long j4 = dVar.b().getLong("last_cold_launch_time", -1L);
        Application application = dVar.f62081a;
        try {
            Object systemService = application.getSystemService("activity");
            systemService.getClass();
            ActivityManager activityManager = (ActivityManager) systemService;
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(application.getPackageName(), 0, 1);
                    historicalProcessExitReasons.getClass();
                    if (!historicalProcessExitReasons.isEmpty()) {
                        applicationExitInfoA = p.a(CollectionsKt.U(historicalProcessExitReasons));
                    }
                } catch (Exception unused) {
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 < 30) {
                    if (applicationExitInfoA == null) {
                        bVar = new in.swiggy.android.perfkit.startup.internal.data.b("NONE", false, false, "none", false, false, -1L, null, "unknown", true);
                    } else {
                        if (i2 < 30) {
                            str3 = "";
                            j2 = 0;
                        } else {
                            try {
                                k kVar = Result.b;
                                failure = applicationExitInfoA.getProcessName();
                                if (failure == null) {
                                    failure = "";
                                }
                            } catch (Throwable th) {
                                k kVar2 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            if (failure instanceof Result.Failure) {
                                failure = "";
                            }
                            j2 = 0;
                            str3 = applicationExitInfoA.getTimestamp() + "_" + applicationExitInfoA.getReason() + "_" + ((String) failure) + "_" + applicationExitInfoA.getPss();
                        }
                        zEquals = str3.equals(dVar.b().getString("last_exit_info_dedupe_key", null));
                        boolean z5 = !zEquals;
                        if (!zEquals) {
                            dVar.b().edit().putString("last_exit_info_dedupe_key", str3).apply();
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        reason = applicationExitInfoA.getReason();
                        if (Build.VERSION.SDK_INT < 30) {
                            str4 = "UNAVAILABLE";
                        } else if (reason == 0) {
                            str4 = "UNKNOWN";
                        } else if (reason == 1) {
                            str4 = "EXIT_SELF";
                        } else if (reason == 2) {
                            str4 = "SIGNALED";
                        } else if (reason == 3) {
                            str4 = "LOW_MEMORY";
                        } else if (reason == 4) {
                            str4 = "CRASH";
                        } else if (reason == 5) {
                            str4 = "CRASH_NATIVE";
                        } else if (reason == 6) {
                            str4 = AnalyticsAttribute.ANR;
                        } else if (reason == 7) {
                            str4 = "INITIALIZATION_FAILURE";
                        } else if (reason == 8) {
                            str4 = "PERMISSION_CHANGE";
                        } else if (reason == 9) {
                            str4 = "EXCESSIVE_RESOURCE_USAGE";
                        } else if (reason == 10) {
                            str4 = "USER_REQUESTED";
                        } else if (reason == 11) {
                            str4 = "USER_STOPPED";
                        } else if (reason == 13) {
                            str4 = in.swiggy.android.tejas.feature.home.model.k.OTHER;
                        } else {
                            str4 = "UNKNOWN_REASON";
                        }
                        String str12 = str4;
                        try {
                            k kVar3 = Result.b;
                            failure2 = applicationExitInfoA.getDescription();
                            if (failure2 == null) {
                                failure2 = "";
                            }
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure2 = new Result.Failure(th2);
                        }
                        if (failure2 instanceof Result.Failure) {
                            failure2 = "";
                        }
                        str5 = (String) failure2;
                        z = true;
                        zK = StringsKt.K(str5, "MemoryLimiter:", true);
                        str6 = "unknown";
                        if (StringsKt.K(str5, "MemoryLimiter:AnonSwap", true)) {
                            str7 = "anon_swap";
                        } else {
                            if (zK) {
                                str8 = "unknown";
                            } else {
                                str7 = "none";
                            }
                            importance = applicationExitInfoA.getImportance();
                            if (reason != 3 || zK) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (importance >= 300) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            long timestamp = applicationExitInfoA.getTimestamp() > j2 ? jCurrentTimeMillis - applicationExitInfoA.getTimestamp() : -1L;
                            pss = applicationExitInfoA.getPss();
                            lValueOf = Long.valueOf(pss);
                            if (pss <= j2) {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                lValueOf2 = Long.valueOf(lValueOf.longValue() / FileUtils.ONE_KB);
                            } else {
                                lValueOf2 = null;
                            }
                            if (importance <= 125) {
                                str6 = "foreground";
                            } else if (importance <= 200) {
                                str6 = "visible";
                            } else if (importance <= 300) {
                                str6 = PaymentConstants.SERVICE;
                            } else if (importance < 400) {
                                str6 = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME;
                            } else if (importance >= 400) {
                                str6 = "cached";
                            }
                            bVar = new in.swiggy.android.perfkit.startup.internal.data.b(str12, z2, zK, str8, z3, z5, timestamp, lValueOf2, str6, true);
                        }
                        str8 = str7;
                        importance = applicationExitInfoA.getImportance();
                        if (reason != 3) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (importance >= 300) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        long timestamp2 = applicationExitInfoA.getTimestamp() > j2 ? jCurrentTimeMillis - applicationExitInfoA.getTimestamp() : -1L;
                        pss = applicationExitInfoA.getPss();
                        lValueOf = Long.valueOf(pss);
                        if (pss <= j2) {
                            lValueOf = null;
                        }
                        if (lValueOf != null) {
                            lValueOf2 = Long.valueOf(lValueOf.longValue() / FileUtils.ONE_KB);
                        } else {
                            lValueOf2 = null;
                        }
                        if (importance <= 125) {
                            str6 = "foreground";
                        } else if (importance <= 200) {
                            str6 = "visible";
                        } else if (importance <= 300) {
                            str6 = PaymentConstants.SERVICE;
                        } else if (importance < 400) {
                            str6 = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME;
                        } else if (importance >= 400) {
                            str6 = "cached";
                        }
                        bVar = new in.swiggy.android.perfkit.startup.internal.data.b(str12, z2, zK, str8, z3, z5, timestamp2, lValueOf2, str6, true);
                    }
                    AtomicBoolean atomicBoolean = in.swiggy.android.perfkit.memory.b.f61928a;
                    if (bVar.f62097f || !bVar.b) {
                        z4 = false;
                    } else {
                        long j5 = bVar.f62098g;
                        if (j2 > j5 || j5 >= 86400001) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                    }
                    in.swiggy.android.perfkit.memory.b.b = z4;
                    in.swiggy.android.perfkit.memory.b.f61928a.set(z4);
                    return new in.swiggy.android.perfkit.startup.internal.data.a(appUpdateStartStatus2, packageInfo.firstInstallTime, packageInfo.lastUpdateTime, j4, listSplit$default, arrayList, boolValueOf, str2, bool, applicationExitInfoA, bVar, (in.swiggy.android.perfkit.memory.a) ((Lazy) new m(dVar.f62081a, 15).b).getF87262a());
                }
                bVar = new in.swiggy.android.perfkit.startup.internal.data.b("UNAVAILABLE", false, false, "none", false, false, -1L, null, "unknown", false);
                z = true;
                j2 = 0;
                AtomicBoolean atomicBoolean2 = in.swiggy.android.perfkit.memory.b.f61928a;
                if (bVar.f62097f) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                in.swiggy.android.perfkit.memory.b.b = z4;
                in.swiggy.android.perfkit.memory.b.f61928a.set(z4);
                return new in.swiggy.android.perfkit.startup.internal.data.a(appUpdateStartStatus2, packageInfo.firstInstallTime, packageInfo.lastUpdateTime, j4, listSplit$default, arrayList, boolValueOf, str2, bool, applicationExitInfoA, bVar, (in.swiggy.android.perfkit.memory.a) ((Lazy) new m(dVar.f62081a, 15).b).getF87262a());
            }
        } catch (Exception unused2) {
        }
        applicationExitInfoA = null;
        i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            if (applicationExitInfoA == null) {
                bVar = new in.swiggy.android.perfkit.startup.internal.data.b("NONE", false, false, "none", false, false, -1L, null, "unknown", true);
            } else {
                if (i2 < 30) {
                    str3 = "";
                    j2 = 0;
                } else {
                    k kVar5 = Result.b;
                    failure = applicationExitInfoA.getProcessName();
                    if (failure == null) {
                        failure = "";
                    }
                    if (failure instanceof Result.Failure) {
                        failure = "";
                    }
                    j2 = 0;
                    str3 = applicationExitInfoA.getTimestamp() + "_" + applicationExitInfoA.getReason() + "_" + ((String) failure) + "_" + applicationExitInfoA.getPss();
                }
                zEquals = str3.equals(dVar.b().getString("last_exit_info_dedupe_key", null));
                boolean z6 = !zEquals;
                if (!zEquals) {
                    dVar.b().edit().putString("last_exit_info_dedupe_key", str3).apply();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                reason = applicationExitInfoA.getReason();
                if (Build.VERSION.SDK_INT < 30) {
                    str4 = "UNAVAILABLE";
                } else if (reason == 0) {
                    str4 = "UNKNOWN";
                } else if (reason == 1) {
                    str4 = "EXIT_SELF";
                } else if (reason == 2) {
                    str4 = "SIGNALED";
                } else if (reason == 3) {
                    str4 = "LOW_MEMORY";
                } else if (reason == 4) {
                    str4 = "CRASH";
                } else if (reason == 5) {
                    str4 = "CRASH_NATIVE";
                } else if (reason == 6) {
                    str4 = AnalyticsAttribute.ANR;
                } else if (reason == 7) {
                    str4 = "INITIALIZATION_FAILURE";
                } else if (reason == 8) {
                    str4 = "PERMISSION_CHANGE";
                } else if (reason == 9) {
                    str4 = "EXCESSIVE_RESOURCE_USAGE";
                } else if (reason == 10) {
                    str4 = "USER_REQUESTED";
                } else if (reason == 11) {
                    str4 = "USER_STOPPED";
                } else if (reason == 13) {
                    str4 = in.swiggy.android.tejas.feature.home.model.k.OTHER;
                } else {
                    str4 = "UNKNOWN_REASON";
                }
                String str13 = str4;
                k kVar6 = Result.b;
                failure2 = applicationExitInfoA.getDescription();
                if (failure2 == null) {
                    failure2 = "";
                }
                if (failure2 instanceof Result.Failure) {
                    failure2 = "";
                }
                str5 = (String) failure2;
                z = true;
                zK = StringsKt.K(str5, "MemoryLimiter:", true);
                str6 = "unknown";
                if (StringsKt.K(str5, "MemoryLimiter:AnonSwap", true)) {
                    str7 = "anon_swap";
                } else {
                    if (zK) {
                        str8 = "unknown";
                    } else {
                        str7 = "none";
                    }
                    importance = applicationExitInfoA.getImportance();
                    if (reason != 3) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (importance >= 300) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long timestamp3 = applicationExitInfoA.getTimestamp() > j2 ? jCurrentTimeMillis2 - applicationExitInfoA.getTimestamp() : -1L;
                    pss = applicationExitInfoA.getPss();
                    lValueOf = Long.valueOf(pss);
                    if (pss <= j2) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        lValueOf2 = Long.valueOf(lValueOf.longValue() / FileUtils.ONE_KB);
                    } else {
                        lValueOf2 = null;
                    }
                    if (importance <= 125) {
                        str6 = "foreground";
                    } else if (importance <= 200) {
                        str6 = "visible";
                    } else if (importance <= 300) {
                        str6 = PaymentConstants.SERVICE;
                    } else if (importance < 400) {
                        str6 = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME;
                    } else if (importance >= 400) {
                        str6 = "cached";
                    }
                    bVar = new in.swiggy.android.perfkit.startup.internal.data.b(str13, z2, zK, str8, z3, z6, timestamp3, lValueOf2, str6, true);
                }
                str8 = str7;
                importance = applicationExitInfoA.getImportance();
                if (reason != 3) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (importance >= 300) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                long timestamp4 = applicationExitInfoA.getTimestamp() > j2 ? jCurrentTimeMillis2 - applicationExitInfoA.getTimestamp() : -1L;
                pss = applicationExitInfoA.getPss();
                lValueOf = Long.valueOf(pss);
                if (pss <= j2) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    lValueOf2 = Long.valueOf(lValueOf.longValue() / FileUtils.ONE_KB);
                } else {
                    lValueOf2 = null;
                }
                if (importance <= 125) {
                    str6 = "foreground";
                } else if (importance <= 200) {
                    str6 = "visible";
                } else if (importance <= 300) {
                    str6 = PaymentConstants.SERVICE;
                } else if (importance < 400) {
                    str6 = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME;
                } else if (importance >= 400) {
                    str6 = "cached";
                }
                bVar = new in.swiggy.android.perfkit.startup.internal.data.b(str13, z2, zK, str8, z3, z6, timestamp4, lValueOf2, str6, true);
            }
            AtomicBoolean atomicBoolean3 = in.swiggy.android.perfkit.memory.b.f61928a;
            if (bVar.f62097f) {
                z4 = false;
            } else {
                z4 = false;
            }
            in.swiggy.android.perfkit.memory.b.b = z4;
            in.swiggy.android.perfkit.memory.b.f61928a.set(z4);
            return new in.swiggy.android.perfkit.startup.internal.data.a(appUpdateStartStatus2, packageInfo.firstInstallTime, packageInfo.lastUpdateTime, j4, listSplit$default, arrayList, boolValueOf, str2, bool, applicationExitInfoA, bVar, (in.swiggy.android.perfkit.memory.a) ((Lazy) new m(dVar.f62081a, 15).b).getF87262a());
        }
        bVar = new in.swiggy.android.perfkit.startup.internal.data.b("UNAVAILABLE", false, false, "none", false, false, -1L, null, "unknown", false);
        z = true;
        j2 = 0;
        AtomicBoolean atomicBoolean4 = in.swiggy.android.perfkit.memory.b.f61928a;
        if (bVar.f62097f) {
            z4 = false;
        } else {
            z4 = false;
        }
        in.swiggy.android.perfkit.memory.b.b = z4;
        in.swiggy.android.perfkit.memory.b.f61928a.set(z4);
        return new in.swiggy.android.perfkit.startup.internal.data.a(appUpdateStartStatus2, packageInfo.firstInstallTime, packageInfo.lastUpdateTime, j4, listSplit$default, arrayList, boolValueOf, str2, bool, applicationExitInfoA, bVar, (in.swiggy.android.perfkit.memory.a) ((Lazy) new m(dVar.f62081a, 15).b).getF87262a());
    }

    public final SharedPreferences b() {
        return (SharedPreferences) this.b.getF87262a();
    }
}
