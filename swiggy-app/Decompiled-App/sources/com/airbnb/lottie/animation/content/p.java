package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.model.content.PolystarShape$Type;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f14029a;

    static {
        int[] iArr = new int[PolystarShape$Type.values().length];
        f14029a = iArr;
        try {
            iArr[PolystarShape$Type.STAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f14029a[PolystarShape$Type.POLYGON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
