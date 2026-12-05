package com.moengage.core.internal;

import com.moengage.core.DataCenter;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24470a;

    static {
        int[] iArr = new int[DataCenter.values().length];
        try {
            iArr[DataCenter.DATA_CENTER_1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DataCenter.DATA_CENTER_2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DataCenter.DATA_CENTER_3.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DataCenter.DATA_CENTER_4.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DataCenter.DATA_CENTER_5.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[DataCenter.DATA_CENTER_6.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[DataCenter.DATA_CENTER_101.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f24470a = iArr;
    }
}
