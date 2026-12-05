package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.work.e0;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12764a = androidx.work.r.g("ProcessUtils");

    public static final boolean a(Context context, androidx.work.b bVar) {
        String strE;
        Object next;
        context.getClass();
        bVar.getClass();
        String str = bVar.f12359j;
        if (Build.VERSION.SDK_INT >= 28) {
            strE = a.e();
        } else {
            strE = null;
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, e0.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                objInvoke.getClass();
                if (objInvoke instanceof String) {
                    strE = (String) objInvoke;
                } else {
                    int iMyPid = Process.myPid();
                    Object systemService = context.getSystemService("activity");
                    systemService.getClass();
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                    if (runningAppProcesses != null) {
                        Iterator<T> it = runningAppProcesses.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                        if (runningAppProcessInfo != null) {
                            strE = runningAppProcessInfo.processName;
                        }
                    }
                }
            } catch (Throwable th) {
                androidx.work.r.e().b(f12764a, "Unable to check ActivityThread for processName", th);
            }
        }
        return (str == null || str.length() == 0) ? Intrinsics.e(strE, context.getApplicationInfo().processName) : Intrinsics.e(strE, str);
    }
}
