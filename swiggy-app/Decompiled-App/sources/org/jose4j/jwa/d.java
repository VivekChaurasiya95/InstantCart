package org.jose4j.jwa;

import defpackage.w;
import java.util.Arrays;
import java.util.HashSet;
import org.jose4j.lang.InvalidAlgorithmException;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f90182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f90183d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AlgorithmConstraints$ConstraintType f90184a;
    public final HashSet b;

    static {
        AlgorithmConstraints$ConstraintType algorithmConstraints$ConstraintType = AlgorithmConstraints$ConstraintType.BLOCK;
        f90182c = new d(algorithmConstraints$ConstraintType, new String[0]);
        f90183d = new d(algorithmConstraints$ConstraintType, "none");
        new d(AlgorithmConstraints$ConstraintType.PERMIT, "none");
    }

    public d(AlgorithmConstraints$ConstraintType algorithmConstraints$ConstraintType, String... strArr) {
        if (algorithmConstraints$ConstraintType == null) {
            com.google.gson.internal.c.s("ConstraintType cannot be null");
            throw null;
        }
        this.f90184a = algorithmConstraints$ConstraintType;
        this.b = new HashSet(Arrays.asList(strArr));
    }

    public final void a(String str) throws InvalidAlgorithmException {
        int i2 = c.f90181a[this.f90184a.ordinal()];
        HashSet hashSet = this.b;
        if (i2 == 1 || i2 == 2) {
            if (!hashSet.contains(str)) {
                throw new InvalidAlgorithmException(w.D("'", str, "' is not a permitted algorithm."));
            }
        } else if ((i2 == 3 || i2 == 4) && hashSet.contains(str)) {
            throw new InvalidAlgorithmException(w.D("'", str, "' is a blocked algorithm."));
        }
    }
}
