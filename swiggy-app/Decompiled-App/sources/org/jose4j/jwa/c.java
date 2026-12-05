package org.jose4j.jwa;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f90181a;

    static {
        int[] iArr = new int[AlgorithmConstraints$ConstraintType.values().length];
        f90181a = iArr;
        try {
            iArr[AlgorithmConstraints$ConstraintType.PERMIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f90181a[AlgorithmConstraints$ConstraintType.WHITELIST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f90181a[AlgorithmConstraints$ConstraintType.BLOCK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f90181a[AlgorithmConstraints$ConstraintType.BLACKLIST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
