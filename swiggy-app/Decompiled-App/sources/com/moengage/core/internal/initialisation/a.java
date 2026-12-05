package com.moengage.core.internal.initialisation;

import com.moengage.core.model.IntegrationPartner;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24131a;

    static {
        int[] iArr = new int[IntegrationPartner.values().length];
        try {
            iArr[IntegrationPartner.M_PARTICLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IntegrationPartner.SEGMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f24131a = iArr;
    }
}
