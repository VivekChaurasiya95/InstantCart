package com.facebook.internal;

import com.facebook.FacebookRequestError;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16272a;

    static {
        int[] iArr = new int[FacebookRequestError.Category.values().length];
        try {
            iArr[FacebookRequestError.Category.OTHER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FacebookRequestError.Category.LOGIN_RECOVERABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FacebookRequestError.Category.TRANSIENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f16272a = iArr;
    }
}
