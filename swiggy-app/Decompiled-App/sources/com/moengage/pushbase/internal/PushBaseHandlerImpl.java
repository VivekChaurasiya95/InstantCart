package com.moengage.pushbase.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.Keep;
import androidx.appcompat.app.d0;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.push.base.PushBaseHandler;
import com.moengage.pushbase.internal.activity.PermissionActivity;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ7\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/moengage/pushbase/internal/PushBaseHandlerImpl;", "Lcom/moengage/core/internal/push/base/PushBaseHandler;", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, "", "onAppOpen", "(Landroid/content/Context;)V", "", "", PaymentConstants.PAYLOAD, "requestPushPermission", "(Landroid/content/Context;Ljava/util/Map;)V", "navigateToSettings", "Lcom/moengage/core/internal/model/t;", "unencryptedSdkInstance", "encryptedSdkInstance", "Lcom/moengage/core/internal/storage/database/g;", "unencryptedDbAdapter", "encryptedDbAdapter", "onDatabaseMigration", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;Lcom/moengage/core/internal/model/t;Lcom/moengage/core/internal/storage/database/g;Lcom/moengage/core/internal/storage/database/g;)V", "sdkInstance", "clearData", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;)V", "", "Lcom/moengage/core/internal/model/p;", "getModuleInfo", "()Ljava/util/List;", "setup", "pushbase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PushBaseHandlerImpl implements PushBaseHandler {
    @Override // com.moengage.core.internal.push.base.PushBaseHandler
    public void clearData(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        d0.d(context, sdkInstance);
    }

    @Override // com.moengage.core.internal.push.base.PushBaseHandler, com.moengage.core.internal.a
    @NotNull
    public List<com.moengage.core.internal.model.p> getModuleInfo() {
        List moduleInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.moengage.core.internal.model.p("pushbase", "9.5.0", true));
        RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
        RichNotificationHandlerImpl richNotificationHandlerImpl2 = com.moengage.pushbase.internal.richnotification.a.f24722a;
        if (richNotificationHandlerImpl2 == null || (moduleInfo = richNotificationHandlerImpl2.getModuleInfo()) == null) {
            moduleInfo = EmptyList.f87280a;
        }
        arrayList.addAll(moduleInfo);
        return arrayList;
    }

    @Override // com.moengage.core.internal.push.base.PushBaseHandler
    public void navigateToSettings(@NotNull Context context) {
        Intent intent;
        o oVar;
        context.getClass();
        o oVar2 = o.f24705a;
        if (oVar2 == null) {
            synchronized (o.class) {
                try {
                    oVar = o.f24705a;
                    if (oVar == null) {
                        oVar = new o();
                    }
                    o.f24705a = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            oVar2 = oVar;
        }
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(4, null, null, new n(oVar2, 2), 6);
            if (Build.VERSION.SDK_INT >= 26) {
                intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            } else {
                intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, context.getPackageName(), ""));
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            oVar2.f(context, "settings_notification");
        } catch (Throwable th2) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new n(oVar2, 3), 4);
        }
    }

    @Override // com.moengage.core.internal.push.base.PushBaseHandler
    public void onAppOpen(@NotNull Context context) {
        o oVar;
        context.getClass();
        o oVar2 = o.f24705a;
        if (oVar2 == null) {
            synchronized (o.class) {
                try {
                    oVar = o.f24705a;
                    if (oVar == null) {
                        oVar = new o();
                    }
                    o.f24705a = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            oVar2 = oVar;
        }
        try {
            if (Build.VERSION.SDK_INT < 33) {
                oVar2.a(context);
            } else if (com.moengage.core.internal.utils.d.r(context)) {
                oVar2.a(context);
            }
        } catch (Throwable th2) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new com.moengage.pushamp.internal.e(oVar2, 9), 4);
        }
    }

    @Override // com.moengage.core.internal.push.base.PushBaseHandler
    public void onDatabaseMigration(@NotNull Context context, @NotNull t unencryptedSdkInstance, @NotNull t encryptedSdkInstance, @NotNull com.moengage.core.internal.storage.database.g unencryptedDbAdapter, @NotNull com.moengage.core.internal.storage.database.g encryptedDbAdapter) {
        context.getClass();
        unencryptedSdkInstance.getClass();
        encryptedSdkInstance.getClass();
        unencryptedDbAdapter.getClass();
        encryptedDbAdapter.getClass();
        new androidx.camera.core.imagecapture.k(context, unencryptedSdkInstance, encryptedSdkInstance, unencryptedDbAdapter, encryptedDbAdapter).A();
    }

    @Override // com.moengage.core.internal.push.base.PushBaseHandler
    public void requestPushPermission(@NotNull Context context, @NotNull Map<String, String> payload) {
        o oVar;
        context.getClass();
        payload.getClass();
        o oVar2 = o.f24705a;
        if (oVar2 == null) {
            synchronized (o.class) {
                try {
                    oVar = o.f24705a;
                    if (oVar == null) {
                        oVar = new o();
                    }
                    o.f24705a = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            oVar2 = oVar;
        }
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new n(oVar2, 4), 7);
        if (Build.VERSION.SDK_INT < 33) {
            com.moengage.firebase.a.q(0, null, null, new n(oVar2, 6), 7);
            return;
        }
        if (com.moengage.core.internal.utils.d.r(context)) {
            com.moengage.firebase.a.q(0, null, null, new n(oVar2, 5), 7);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
        for (Map.Entry<String, String> entry : payload.entrySet()) {
            intent.putExtra(entry.getKey(), entry.getValue());
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        try {
            Map map = com.moengage.core.internal.q.b;
            map.getClass();
            for (t tVar : map.values()) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(oVar2, 24), 7);
                l.c(context, tVar).g();
            }
        } catch (Throwable th2) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new i(oVar2, 25), 4);
        }
        oVar2.f(context, "opt_in_pop_up");
    }

    @Override // com.moengage.core.internal.push.base.PushBaseHandler
    public void setup(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        com.moengage.pushbase.internal.observers.e eVar = new com.moengage.pushbase.internal.observers.e(context, sdkInstance);
        com.moengage.core.internal.notifier.c.a(sdkInstance, eVar);
        com.moengage.core.internal.notifier.c.b(sdkInstance, eVar);
        RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
        if (richNotificationHandlerImpl != null) {
            richNotificationHandlerImpl.setup(context, sdkInstance);
        }
    }
}
