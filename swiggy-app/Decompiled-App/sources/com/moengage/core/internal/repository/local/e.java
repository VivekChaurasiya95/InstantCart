package com.moengage.core.internal.repository.local;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.node.c1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24516a;
    public final /* synthetic */ c1 b;

    public /* synthetic */ e(c1 c1Var, int i2) {
        this.f24516a = i2;
        this.b = c1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb;
        String str;
        String str2;
        int i2 = this.f24516a;
        c1 c1Var = this.b;
        switch (i2) {
            case 0:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " deletedLastFailedBatchSyncData() : ";
                break;
            case 1:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " updateBatch() : ";
                break;
            case 2:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " isAttributePresentInCache() : ";
                break;
            case 3:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " storeLastFailedBatchSyncData() : ";
                break;
            case 4:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " clearData() : Clearing data";
                break;
            case 5:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " removeUserConfigurationOnLogout() : ";
                break;
            case 6:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " clearCachedData() : ";
                break;
            case 7:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " clearTrackedData(): ";
                break;
            case 8:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " addOrUpdateAttribute() : Updating attribute";
                break;
            case 9:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " addOrUpdateAttribute() : Adding attribute";
                break;
            case 10:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " addOrUpdateAttribute() : ";
                break;
            default:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " storeNetworkDataEncryptionKey(): ";
                break;
        }
        return l.v(sb, str, str2);
    }
}
