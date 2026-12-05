package coil.util;

import coil.size.Precision;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13418a;

    static {
        int[] iArr = new int[Precision.values().length];
        iArr[Precision.EXACT.ordinal()] = 1;
        iArr[Precision.INEXACT.ordinal()] = 2;
        iArr[Precision.AUTOMATIC.ordinal()] = 3;
        f13418a = iArr;
    }
}
