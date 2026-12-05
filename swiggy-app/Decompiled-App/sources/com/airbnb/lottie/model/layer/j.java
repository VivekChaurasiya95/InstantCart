package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f14449a;

    static {
        int[] iArr = new int[DocumentData$Justification.values().length];
        f14449a = iArr;
        try {
            iArr[DocumentData$Justification.LEFT_ALIGN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f14449a[DocumentData$Justification.RIGHT_ALIGN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f14449a[DocumentData$Justification.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
