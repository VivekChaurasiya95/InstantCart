package in.swiggy.android.menu.header;

import in.swiggy.android.tejas.feature.menu.header.model.TokenType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55944a;

    static {
        int[] iArr = new int[TokenType.values().length];
        try {
            iArr[TokenType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TokenType.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TokenType.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f55944a = iArr;
    }
}
