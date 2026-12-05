package com.swiggy.android.dw.expression;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25446a;

    static {
        int[] iArr = new int[TokenType.values().length];
        try {
            iArr[TokenType.BANG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TokenType.MINUS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TokenType.PLUS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f25446a = iArr;
    }
}
