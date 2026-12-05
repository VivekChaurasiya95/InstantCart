package defpackage;

import android.os.Build;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes4.dex */
public final class v1 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f91130a = a0.j("generic", "ranchu", "goldfish", "vbox86", "sdk_gphone", "emulator", "qemu", "p3sxxx", "exynos2100", "bluestacks", "bst", "b0q", "b0qxxx", "SM-S908E", "taro", "TP1A.220624.014", "arm64-v8a", "x86_64", "vili", "vili_in", "2107113SI", "SKQ1.211006.001", "motion_phone_arm64", "genymobile", "appetize.io", "goldfish_x86_64", "sdk_gphone64_x86_64", "beyond1q", "beyond1qlteue", "universal8895", "z3q", "z3qksx", "exynos8895", "nox", "memu", "ldplayer", "andy", "ttvm", "r3qxx", "SM8150", "SM-A908N");

    public static final List a(v1 v1Var) {
        String str = Build.PRODUCT;
        str.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        String lowerCase2 = str2.toLowerCase(locale);
        lowerCase2.getClass();
        String str3 = Build.MODEL;
        str3.getClass();
        String lowerCase3 = str3.toLowerCase(locale);
        lowerCase3.getClass();
        String str4 = Build.HARDWARE;
        str4.getClass();
        String lowerCase4 = str4.toLowerCase(locale);
        lowerCase4.getClass();
        String str5 = Build.BOARD;
        str5.getClass();
        String lowerCase5 = str5.toLowerCase(locale);
        lowerCase5.getClass();
        String str6 = Build.BRAND;
        str6.getClass();
        String lowerCase6 = str6.toLowerCase(locale);
        lowerCase6.getClass();
        String str7 = Build.DEVICE;
        str7.getClass();
        String lowerCase7 = str7.toLowerCase(locale);
        lowerCase7.getClass();
        String str8 = Build.FINGERPRINT;
        str8.getClass();
        String lowerCase8 = str8.toLowerCase(locale);
        lowerCase8.getClass();
        String str9 = Build.TAGS;
        str9.getClass();
        String lowerCase9 = str9.toLowerCase(locale);
        lowerCase9.getClass();
        List listJ = a0.j(lowerCase, lowerCase2, lowerCase3, lowerCase4, lowerCase5, lowerCase6, lowerCase7, lowerCase8, lowerCase9);
        if (Build.VERSION.SDK_INT < 31) {
            return listJ;
        }
        String str10 = Build.SOC_MODEL;
        str10.getClass();
        String lowerCase10 = str10.toLowerCase(locale);
        lowerCase10.getClass();
        return CollectionsKt.k0(lowerCase10, listJ);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:3:0x0001, B:5:0x000a, B:24:0x0048, B:27:0x0054, B:29:0x0061, B:32:0x006a, B:34:0x0072, B:36:0x007f, B:10:0x0014, B:11:0x0018, B:13:0x001e, B:15:0x002a, B:18:0x0031, B:19:0x0035, B:21:0x003b), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0072 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:3:0x0001, B:5:0x000a, B:24:0x0048, B:27:0x0054, B:29:0x0061, B:32:0x006a, B:34:0x0072, B:36:0x007f, B:10:0x0014, B:11:0x0018, B:13:0x001e, B:15:0x002a, B:18:0x0031, B:19:0x0035, B:21:0x003b), top: B:42:0x0001 }] */
    public final boolean b() {
        String str;
        try {
            List<String> listA = a(this);
            if (!(listA instanceof Collection) || !listA.isEmpty()) {
                for (String str2 : listA) {
                    List list = this.f91130a;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.K(str2, (String) it.next(), false)) {
                                return true;
                            }
                        }
                    }
                }
            }
            String str3 = Build.BRAND;
            if (!x.q(str3, "samsung", true)) {
                if (x.q(str3, "asus", true)) {
                    str = Build.MODEL;
                    str.getClass();
                    if (x.x(str, "ASUS_", false)) {
                    }
                }
                return false;
            }
            String str4 = Build.MODEL;
            str4.getClass();
            if (!x.x(str4, "SM-", false) || !Build.SUPPORTED_ABIS.equals("x86_64")) {
                if (x.q(str3, "asus", true)) {
                    str = Build.MODEL;
                    str.getClass();
                    if (x.x(str, "ASUS_", false) || !x.q(Build.CPU_ABI, "x86_64", true)) {
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }
}
