package com.moengage.core.internal.initialisation;

import com.moengage.core.internal.model.initialisation.InitialisationConfigDataType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24146a;

    static {
        int[] iArr = new int[InitialisationConfigDataType.values().length];
        try {
            iArr[InitialisationConfigDataType.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InitialisationConfigDataType.INTEGER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[InitialisationConfigDataType.LONG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[InitialisationConfigDataType.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[InitialisationConfigDataType.STRING_LIST.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[InitialisationConfigDataType.STRING_SET.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[InitialisationConfigDataType.DRAWABLE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[InitialisationConfigDataType.COLOR.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f24146a = iArr;
    }
}
