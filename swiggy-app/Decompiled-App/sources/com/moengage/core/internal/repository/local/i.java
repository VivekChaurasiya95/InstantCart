package com.moengage.core.internal.repository.local;

import com.moengage.core.model.IntegrationPartner;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24522a;

    static {
        int[] iArr = new int[IntegrationPartner.values().length];
        try {
            iArr[IntegrationPartner.SEGMENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IntegrationPartner.M_PARTICLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f24522a = iArr;
    }
}
