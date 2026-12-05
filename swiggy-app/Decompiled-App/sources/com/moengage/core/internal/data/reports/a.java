package com.moengage.core.internal.data.reports;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24024a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(Object obj, int i2, int i3) {
        this.f24024a = i3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        int i2 = this.f24024a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                str = "Core_BatchHelper getBatchData() : batch size = ";
                break;
            default:
                str = "Core_DataLocalRepositoryImpl storeUsageMetaDataSyncVersion(): ";
                break;
        }
        return androidx.camera.camera2.internal.l.i(i3, str);
    }
}
