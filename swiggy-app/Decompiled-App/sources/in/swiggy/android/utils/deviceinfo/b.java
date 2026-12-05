package in.swiggy.android.utils.deviceinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68019a;

    public b(Context context) {
        context.getClass();
        this.f68019a = context;
    }

    public final a a() throws IOException {
        String str;
        String str2;
        Collection collectionW0;
        BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
            List listI = new Regex(":").i(line);
            if (listI.isEmpty()) {
                collectionW0 = EmptyList.f87280a;
                break;
            }
            ListIterator listIterator = listI.listIterator(listI.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionW0 = EmptyList.f87280a;
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    collectionW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                    break;
                }
            }
            String[] strArr = (String[]) collectionW0.toArray(new String[0]);
            if (strArr.length > 1) {
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = Intrinsics.f(str3.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String strT = x.t(str3.subSequence(i2, length + 1).toString(), " ", "_", false);
                String str4 = strArr[1];
                int length2 = str4.length() - 1;
                int i3 = 0;
                boolean z3 = false;
                while (i3 <= length2) {
                    boolean z4 = Intrinsics.f(str4.charAt(!z3 ? i3 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        }
                        length2--;
                    } else if (z4) {
                        i3++;
                    } else {
                        z3 = true;
                    }
                }
                linkedHashMap.put(strT, str4.subSequence(i3, length2 + 1).toString());
            }
        }
        bufferedReader.close();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Object systemService = this.f68019a.getSystemService("activity");
        systemService.getClass();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem;
        String str5 = (String) linkedHashMap.get("processor");
        if (str5 == null) {
            str5 = "";
        }
        int i4 = Integer.parseInt(str5);
        if (Build.VERSION.SDK_INT >= 31) {
            str2 = Build.SOC_MANUFACTURER;
            str = Build.SOC_MODEL;
        } else {
            String str6 = (String) linkedHashMap.get("Hardware");
            str = str6 != null ? str6 : "";
            str2 = null;
        }
        return new a(str2, str, i4, j2);
    }
}
