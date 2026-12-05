package com.moengage.core.internal.storage;

import com.moengage.core.internal.model.cryptography.CryptographyState;
import com.moengage.core.internal.model.storage.SharedPrefState;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24597a;

    static {
        try {
            new int[CryptographyState.values().length][CryptographyState.FAILURE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        int[] iArr = new int[SharedPrefState.values().length];
        try {
            iArr[SharedPrefState.NON_ENCRYPTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        f24597a = iArr;
    }
}
