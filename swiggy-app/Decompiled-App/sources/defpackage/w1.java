package defpackage;

import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.gson.internal.c;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes4.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DevicePolicyManager f91166a;
    public final KeyguardManager b;

    public w1(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("device_policy");
        if (systemService == null) {
            c.s("null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
            throw null;
        }
        this.f91166a = (DevicePolicyManager) systemService;
        Object systemService2 = context.getSystemService("keyguard");
        if (systemService2 != null) {
            this.b = (KeyguardManager) systemService2;
        } else {
            c.s("null cannot be cast to non-null type android.app.KeyguardManager");
            throw null;
        }
    }

    public static HashMap b() {
        HashMap map = new HashMap();
        List<Pair> list = EmptyList.f87280a;
        try {
            Provider[] providers = Security.getProviders();
            providers.getClass();
            ArrayList arrayList = new ArrayList(providers.length);
            for (Provider provider : providers) {
                String name = provider.getName();
                String info = provider.getInfo();
                if (info == null) {
                    info = "";
                }
                arrayList.add(new Pair(name, info));
            }
            list = arrayList;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
        for (Pair pair : list) {
            map.put(pair.f87263a, pair.b);
        }
        return map;
    }

    public final String a() {
        try {
            int storageEncryptionStatus = this.f91166a.getStorageEncryptionStatus();
            if (storageEncryptionStatus == 0) {
                return "unsupported";
            }
            if (storageEncryptionStatus == 1) {
                return "inactive";
            }
            if (storageEncryptionStatus == 2) {
                return "activating";
            }
            if (storageEncryptionStatus != 3) {
                return storageEncryptionStatus != 5 ? "" : "active_per_user";
            }
            return "active";
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }

    public final boolean c() {
        try {
            return this.b.isKeyguardSecure();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }
}
