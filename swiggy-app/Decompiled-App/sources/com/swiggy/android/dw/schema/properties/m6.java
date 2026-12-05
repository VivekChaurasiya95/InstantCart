package com.swiggy.android.dw.schema.properties;

import com.swiggy.android.dw.schema.model.v2.ThemePropertyType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26223a;

    static {
        int[] iArr = new int[ThemePropertyType.values().length];
        try {
            iArr[ThemePropertyType.COLOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemePropertyType.COLOR_REF.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f26223a = iArr;
    }
}
