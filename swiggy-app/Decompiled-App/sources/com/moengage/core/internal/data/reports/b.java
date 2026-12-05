package com.moengage.core.internal.data.reports;

import androidx.compose.foundation.text.v0;
import com.google.mlkit.genai.common.GenAiException;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24025a;

    public /* synthetic */ b(int i2) {
        this.f24025a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24025a) {
            case 0:
                return "Core_BatchHelper getBatchData() : valid batch size";
            case 1:
                return "Core_BatchHelper getBatchData() : only event size is 1, dropping event";
            case 2:
                return "Core_BatchHelper getBatchData() : only device attribute size is 1, dropping device attribute";
            case 3:
                return "Core_BatchHelper getBatchData() : dropping last device attribute from current batch";
            case 4:
                return "Core_BatchHelper getBatchData() : dropping last event from current batch";
            case 5:
                return "Core_BatchHelper getBatchData() : unreachable code, dropping attribute for safer execution in next cycle";
            case 6:
                return "Core_BatchHelper createBatchesForDataPoints() : no data in this batch, will try next batch";
            case 7:
                return kotlinx.serialization.json.s.a(new v0(22));
            case 8:
                return "Core_BatchUpdater updateBatchIfRequired() : Batch already updated.";
            case 9:
                return "Core_BatchUpdater updateBatchIfRequired() : Updating batch.";
            case 10:
                return "Core_BatchUpdater updateBatchIfRequired() : ";
            case 11:
                return ReportSyncTriggerPoint._init_$_anonymous_();
            case 12:
                return "Core_ReportsHandler syncData() : ";
            case 13:
                return "Core_ReportsHandler syncInteractionData() : ";
            case 14:
                return "Core_ReportsHandler appendDebugMetaData() : ";
            case 15:
                return "Core_ReportsHandler batchData() : Batching data";
            case 16:
                return "Core_ReportsHandler batchData() : ";
            case 17:
                return "Core_ReportsHandler syncData() : Nothing found to send.";
            case 18:
                return "Core_ReportsManager syncData() : isAsync: true";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                return "Core_ReportsManager onAppOpen() : ";
            case 20:
                ScheduledExecutorService scheduledExecutorService2 = r.f24046a;
                return "Core_ReportsManager batchData() : ";
            case 21:
                ScheduledExecutorService scheduledExecutorService3 = r.f24046a;
                return "Core_ReportsManager setupForegroundPeriodicFlush() : ";
            case 22:
                return "Core_SyncHandler scheduleDataSending() : ";
            case 23:
                return "Core_UserAttributeHandler trackUserAttribute() : No need to cache custom attributes, will track attribute.";
            case 24:
                return "Core_UserAttributeHandler trackUserAttribute() Cannot Track User Attribute with Empty Array Value";
            case 25:
                return "Core_UserAttributeHandler isAttributeTrackable(): Project Configuration is missing while tracking the attribute at the portfolio level";
            case 26:
                return "Core_UserAttributeHandler isAttributeTrackable(): unique id can't be tracked at portfolio level";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_UserAttributeHandler isAttributeTrackable(): Attribute name cannot be null or empty.";
            case 28:
                return "Core_UserAttributeHandler setUniqueId()";
            default:
                return "Core_UserAttributeHandler isAttributeTrackable(): Data tracking is disabled";
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f24025a = i2;
    }
}
