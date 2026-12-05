package com.moengage.core.internal.storage;

import com.moengage.core.internal.model.storage.SharedPrefState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24575a;
    public final /* synthetic */ SharedPrefState b;

    public /* synthetic */ d(Object obj, SharedPrefState sharedPrefState, int i2) {
        this.f24575a = i2;
        this.b = sharedPrefState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24575a;
        SharedPrefState sharedPrefState = this.b;
        switch (i2) {
            case 0:
                return "Core_EncryptionHandler onStorageEncryptionDisabled() : Storage Encryption is disabled, will clear the shared pref: " + sharedPrefState + " and migrate required data";
            default:
                return "Core_MigrationHandler getCurrentSharedPreference(): currentState = " + sharedPrefState;
        }
    }
}
