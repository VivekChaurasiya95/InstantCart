package com.moengage.core.internal.storage.database;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24580a;
    public final /* synthetic */ f b;

    public /* synthetic */ c(f fVar, int i2) {
        this.f24580a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb;
        String str;
        String str2;
        int i2 = this.f24580a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createBatchDataTable() : ";
                break;
            case 1:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createSyncedCrashTable() : ";
                break;
            case 2:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createCrashDataTable() : ";
                break;
            case 3:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createAttributeCacheTableIfRequired() : ";
                break;
            case 4:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createTriggerCampaignPathTable() : ";
                break;
            case 5:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createDeviceTriggerTable() : ";
                break;
            case 6:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createCardsTable() : ";
                break;
            case 7:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createInAppV2Table() : ";
                break;
            case 8:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createTestInAppDataPointsTable() : ";
                break;
            case 9:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createCampaignListTable() : ";
                break;
            case 10:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createInAppStatsTable() : ";
                break;
            case 11:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createTestInAppBatchDataTable() : ";
                break;
            case 12:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createCustomDeviceAttributeTable() : ";
                break;
            case 13:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " onCreate() : Creating database";
                break;
            case 14:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createTemplateCampaignListTable() : ";
                break;
            case 15:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createDeviceAttributeTable() : ";
                break;
            case 16:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createInAppV3Table() : ";
                break;
            case 17:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createInboxTable() : ";
                break;
            case 18:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createDataPointsTable() : ";
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createKeyValueTable() : ";
                break;
            case 20:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " onCreate() : ";
                break;
            default:
                sb = new StringBuilder();
                str = fVar.f24591c;
                str2 = " createUniversalLinkDataPointsTable() : ";
                break;
        }
        return l.v(sb, str, str2);
    }
}
