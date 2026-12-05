package com.moengage.core.internal.storage;

import com.moengage.core.internal.model.storage.SharedPrefState;
import com.moengage.core.internal.model.storage.StorageEncryptionState;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24595a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[StorageEncryptionState.values().length];
        try {
            iArr[StorageEncryptionState.ENCRYPTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StorageEncryptionState.NON_ENCRYPTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f24595a = iArr;
        int[] iArr2 = new int[SharedPrefState.values().length];
        try {
            iArr2[SharedPrefState.NON_ENCRYPTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[SharedPrefState.ENCRYPTED_V1.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
