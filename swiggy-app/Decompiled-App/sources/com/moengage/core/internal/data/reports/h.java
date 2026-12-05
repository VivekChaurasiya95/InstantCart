package com.moengage.core.internal.data.reports;

import com.google.mlkit.genai.common.GenAiException;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24032a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24032a) {
            case 0:
                return "Core_ReportsHandler onSyncDataFail() : max retry attempts reached, deleting the batch.";
            case 1:
                return "Core_ReportsHandler onSyncDataFail() : completed";
            case 2:
                return "Core_ReportsHandler onBackgroundSync() : ";
            case 3:
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                return "Core_ReportsManager setupForegroundPeriodicFlush() : Will sync data.";
            case 4:
                ScheduledExecutorService scheduledExecutorService2 = r.f24046a;
                return "Core_ReportsManager syncDataForAllInstances() : ";
            case 5:
                ScheduledExecutorService scheduledExecutorService3 = r.f24046a;
                return "Core_ReportsManager syncDataForAllInstances() : App in foreground, will not proceed.";
            case 6:
                ScheduledExecutorService scheduledExecutorService4 = r.f24046a;
                return "Core_ReportsManager deInitialise() : ";
            case 7:
                ScheduledExecutorService scheduledExecutorService5 = r.f24046a;
                return "Core_ReportsManager shutDownPeriodicFlush() : ";
            case 8:
                ScheduledExecutorService scheduledExecutorService6 = r.f24046a;
                return "Core_ReportsManager shutDownPeriodicFlush() : Shutting down scheduler.";
            case 9:
                ScheduledExecutorService scheduledExecutorService7 = r.f24046a;
                return "Core_ReportsManager setupForegroundPeriodicFlush() : ";
            case 10:
                ScheduledExecutorService scheduledExecutorService8 = r.f24046a;
                return "Core_ReportsManager onAppClose() : ";
            case 11:
                ScheduledExecutorService scheduledExecutorService9 = r.f24046a;
                return "Core_ReportsManager backgroundSync() : app is in foreground, background sync execution not required";
            case 12:
                ScheduledExecutorService scheduledExecutorService10 = r.f24046a;
                return "Core_ReportsManager backgroundSync() : Initiating background for all instances";
            case 13:
                ScheduledExecutorService scheduledExecutorService11 = r.f24046a;
                return "Core_ReportsManager backgroundSync() : Background Sync Job Completed";
            case 14:
                ScheduledExecutorService scheduledExecutorService12 = r.f24046a;
                return "Core_ReportsManager backgroundSync() : ";
            case 15:
                ScheduledExecutorService scheduledExecutorService13 = r.f24046a;
                return "Core_ReportsManager scheduleRetry() : Will schedule retry if required.";
            case 16:
                ScheduledExecutorService scheduledExecutorService14 = r.f24046a;
                return "Core_ReportsManager scheduleRetry() : will not schedule retry, count exhausted.";
            case 17:
                return "Core_SyncHandler instantAppCloseDataSync() : syncing data instantly, scheduling app close sync not required";
            case 18:
                return "Core_UserAttributeHandler processUserUniqueId(): Processing User Unique Id";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_UserAttributeHandler processUserUniqueId(): Force logout the user";
            case 20:
                return "Core_UserAttributeHandler processUserUniqueId(): ";
            case 21:
                return "Core_UserAttributeHandler trackUserAttributeIfRequired() : Attribute Already tracked. Will not be sent to server.";
            case 22:
                return "Core_UserAttributeHandler getEventForTimestamp() : ";
            case 23:
                return "Core_UserAttributeHandler getEventForTimestamp() : Not a valid date type";
            case 24:
                return "Core_UserAttributeHandler cacheAttribute(): Attribute to cache is USER_ATTRIBUTE_UNIQUE_ID will copy it to shared preference as well";
            case 25:
                return "Core_UserIdentityHandler updateIdentifier() : No identifiers to update.";
            case 26:
                return "Core_UserIdentityHandler updateIdentifier() : No identifiers set earlier.";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_UserIdentityHandler updateIdentity() : All the set identities are already present, nothing to process";
            case 28:
                return "Core_UserIdentityHandler updateIdentity() : Identity will batch existing data and update identity.";
            default:
                return "Core_UserIdentityHandler updateIdentifier() : ";
        }
    }

    public /* synthetic */ h(Object obj, int i2) {
        this.f24032a = i2;
    }
}
