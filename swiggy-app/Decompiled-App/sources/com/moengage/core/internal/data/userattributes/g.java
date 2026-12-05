package com.moengage.core.internal.data.userattributes;

import com.moengage.core.internal.model.AttributeType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24065a;

    static {
        int[] iArr = new int[AttributeType.values().length];
        try {
            iArr[AttributeType.TIMESTAMP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f24065a = iArr;
    }
}
