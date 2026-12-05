package org.jsoup.nodes;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f90285a;

    static {
        int[] iArr = new int[Entities$CoreCharset.values().length];
        f90285a = iArr;
        try {
            iArr[Entities$CoreCharset.ascii.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f90285a[Entities$CoreCharset.utf.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
