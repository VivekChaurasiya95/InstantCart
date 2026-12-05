package com.moengage.core.internal.repository.local;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24515a;

    public /* synthetic */ d(int i2) {
        this.f24515a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24515a) {
            case 0:
                return "Core_DatabaseMigrationHelper migrateKeyStoreTable() : ";
            case 1:
                return "Core_DatabaseMigrationHelper migrateDataPointsTable() : will migrate data";
            case 2:
                return "Core_DatabaseMigrationHelper migrateDataPointsTable() : migration completed";
            case 3:
                return "Core_DatabaseMigrationHelper migrateDataPointsTable() : ";
            case 4:
                return "Core_DatabaseMigrationHelper migrateAttributeCacheTable() : will migrate data";
            case 5:
                return "Core_DatabaseMigrationHelper migrateAttributeCacheTable() : migration completed";
            case 6:
                return "Core_DatabaseMigrationHelper migrateAttributeCacheTable() : Closing cursor";
            case 7:
                return "Core_DatabaseMigrationHelper migrateAttributeCacheTable() : ";
            case 8:
                return "Core_KeyValueStore update() : ";
            case 9:
                return "Core_ApiManager sendLog() : ";
            case 10:
                return "Core_EncryptionHandler onStorageEncryptionEnabled() : Storage Encryption is enabled, will encrypt stored data";
            case 11:
                return "Core_MigrationHandler migrateSharedPreference() : ";
            case 12:
                return "Core_MigrationHandler migrateToNonEncryptedStorage() : migration completed";
            case 13:
                return "Core_MigrationHandler migrateDatabase() : Database migration completed";
            case 14:
                return "Core_MigrationHandler migrateDatabase():";
            case 15:
                return "Core_MigrationHandler migrateSharedPreference(): non-encrypted to non-encrypted migration not required";
            case 16:
                return "Core_MigrationHandler migrateSharedPreference(): failed to fetch current shared pref";
            case 17:
                return "Core_MigrationHandler migrateSharedPreference() : Shared preference migration completed";
            case 18:
                return "Core_MigrationHandler migrateSharedPreference():";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_MigrationHandler migrateToEncryptedStorage() : migration started";
            case 20:
                return "Core_MigrationHandler migrateToEncryptedStorage() : migration completed";
            case 21:
                return "Core_MigrationHandler getCurrentSharedPreference(): already on latest version";
            case 22:
                return "Core_MigrationHandler migrateToNonEncryptedStorage() : migration started";
            case 23:
                return "Core_StorageUtils clearEncryptedStorage(): will clear storage";
            case 24:
                return "Core_StorageUtils clearEncryptedStorage(): completed";
            case 25:
                return "Core_StorageUtils clearEncryptedStorage(): ";
            case 26:
                return "Core_StorageUtils clearEncryptedSharedPreferences(): clearing shared preferences";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_StorageUtils clearEncryptedSharedPreferences(): ";
            case 28:
                return "Core_DatabaseUtils isFieldExists() : No info found for table.";
            default:
                return "Core_DatabaseUtils isFieldExists() : ";
        }
    }

    public /* synthetic */ d(Object obj, int i2) {
        this.f24515a = i2;
    }
}
