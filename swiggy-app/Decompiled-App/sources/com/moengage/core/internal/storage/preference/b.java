package com.moengage.core.internal.storage.preference;

import com.moengage.core.internal.model.storage.SupportedEncryptionDataType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24599a;

    static {
        int[] iArr = new int[SupportedEncryptionDataType.values().length];
        try {
            iArr[SupportedEncryptionDataType.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SupportedEncryptionDataType.STRING_SET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SupportedEncryptionDataType.INT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SupportedEncryptionDataType.FLOAT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SupportedEncryptionDataType.LONG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SupportedEncryptionDataType.BOOLEAN.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f24599a = iArr;
    }
}
