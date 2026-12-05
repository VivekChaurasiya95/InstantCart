package org.jose4j.jwe.kdf;

import org.slf4j.d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final org.slf4j.b f90211a;
    public static final Class b;

    static {
        org.slf4j.b bVarB = d.b(b.class);
        f90211a = bVarB;
        String property = System.getProperty("org.jose4j.jwe.kdf.ConcatenationKeyDerivationFunctionWithSha256");
        if (property != null) {
            try {
                Class<?> cls = Class.forName(property);
                b = cls;
                ((a) cls.newInstance()).a(512, new byte[]{124, -81, 43, 14, -71, -72, -84, 75, 115, 73, -52, -39, 74, -58, 77, -83}, new byte[8]);
                bVarB.debug("Using custom ConcatenationKeyDerivationFunctionWithSha256 implementation: " + a.class);
            } catch (Throwable th) {
                b = null;
                f90211a.d("Using jose4j's concatenation key derivation function implementation because of problems with ".concat(property), th);
            }
        }
    }
}
