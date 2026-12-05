package com.moengage.core.internal.repository.local;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24514a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24514a) {
            case 0:
                return "Core_CrashTrackerLocalRepositoryImpl isCrashSynced() : ";
            case 1:
                return "Core_CrashTrackerLocalRepositoryImpl deleteAllSyncedCrashes(): ";
            case 2:
                return "Core_CrashTrackerLocalRepositoryImpl deleteAllCrashData(): ";
            case 3:
                return "Core_CrashTrackerLocalRepositoryImpl isCrashSynced(): ";
            case 4:
                return "Core_CrashTrackerLocalRepositoryImpl isCrashDataSaved() : ";
            case 5:
                return "Core_CrashTrackerLocalRepositoryImpl isCrashDataSaved(): ";
            case 6:
                return "Core_CrashTrackerLocalRepositoryImpl saveCrashData(): ";
            case 7:
                return "Core_CrashTrackerLocalRepositoryImpl getCrashData(): ";
            case 8:
                return "Core_CrashTrackerLocalRepositoryImpl getCrashData(): Empty Cursor";
            case 9:
                return "Core_CrashTrackerLocalRepositoryImpl getDataPoints(): ";
            case 10:
                return "Core_CrashTrackerLocalRepositoryImpl storeSyncedCrashData(): ";
            case 11:
                return "Core_CrashTrackerLocalRepositoryImpl deleteCrashData(): ";
            case 12:
                return "Core_DataLocalRepositoryImpl deleteAllDeviceAttributes(): ";
            case 13:
                return "Core_DatabaseMigrationHelper migrateKeyStoreTable() : will migrate data";
            case 14:
                return "Core_DatabaseMigrationHelper migrateBatchDataTable() : will migrate data";
            case 15:
                return "Core_DatabaseMigrationHelper migrateBatchDataTable() : migration completed";
            case 16:
                return "Core_DatabaseMigrationHelper migrateBatchDataTable() : ";
            case 17:
                return "Core_DatabaseMigrationHelper migrateCustomDeviceAttributesTable(): will migrate data";
            case 18:
                return "Core_DatabaseMigrationHelper migrateCustomDeviceAttributesTable(): migration completed";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_DatabaseMigrationHelper migrateCustomDeviceAttributesTable() : ";
            case 20:
                return "Core_DatabaseMigrationHelper migrateCrashDataTable(): migration started";
            case 21:
                return "Core_DatabaseMigrationHelper migrateCrashDataTable(): migration completed";
            case 22:
                return "Core_DatabaseMigrationHelper migrateCrashDataTable() : ";
            case 23:
                return "Core_DatabaseMigrationHelper migrateDeviceAttributesTable() : will migrate data";
            case 24:
                return "Core_DatabaseMigrationHelper migrateKeyStoreTable() : migration completed";
            case 25:
                return "Core_DatabaseMigrationHelper migrateDeviceAttributesTable() : migration completed";
            case 26:
                return "Core_DatabaseMigrationHelper migrateDeviceAttributesTable() : ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_DatabaseMigrationHelper migrateSyncedCrashTable(): migration started";
            case 28:
                return "Core_DatabaseMigrationHelper migrateSyncedCrashTable(): migration completed";
            default:
                return "Core_DatabaseMigrationHelper migrateSyncedCrashTable() : ";
        }
    }
}
