package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27492a;

    public h1(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-48827038815619L);
        context.getClass();
        this.f27492a = context;
    }

    public final boolean a() {
        Context context = this.f27492a;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Deobfuscator$devicefingerprint$Release.getString(-48998837507459L);
            applicationInfo.getClass();
            for (String str : applicationInfo.metaData.keySet()) {
                Deobfuscator$devicefingerprint$Release.getString(-49217880839555L);
                str.getClass();
                if (StringsKt.K(str, Deobfuscator$devicefingerprint$Release.getString(-49235060708739L), false) || StringsKt.K(str, Deobfuscator$devicefingerprint$Release.getString(-49278010381699L), false)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final boolean b() {
        try {
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) this.f27492a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-49316665087363L));
            List<ComponentName> activeAdmins = devicePolicyManager != null ? devicePolicyManager.getActiveAdmins() : null;
            if (activeAdmins != null) {
                Iterator<ComponentName> it = activeAdmins.iterator();
                if (it.hasNext()) {
                    String packageName = it.next().getPackageName();
                    Deobfuscator$devicefingerprint$Release.getString(-49376794629507L);
                    packageName.getClass();
                    return Intrinsics.e(packageName, Deobfuscator$devicefingerprint$Release.getString(-49454104040835L));
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final boolean c() {
        try {
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) this.f27492a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-48861398553987L));
            List<ComponentName> activeAdmins = devicePolicyManager != null ? devicePolicyManager.getActiveAdmins() : null;
            if (activeAdmins != null) {
                Iterator<ComponentName> it = activeAdmins.iterator();
                if (it.hasNext()) {
                    String packageName = it.next().getPackageName();
                    Deobfuscator$devicefingerprint$Release.getString(-48921528096131L);
                    packageName.getClass();
                    return devicePolicyManager.isProfileOwnerApp(packageName);
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }
}
