package com.moengage.core.internal.security;

import com.moengage.core.internal.exception.SecurityModuleMissingException;
import com.moengage.core.internal.model.cryptography.CryptographyAlgorithm;
import com.moengage.core.internal.model.cryptography.CryptographyType;
import com.moengage.core.internal.repository.d;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f24563a = LazyKt.lazy(new d(20));

    public static void a(CryptographyAlgorithm cryptographyAlgorithm, byte[] bArr, String str) {
        cryptographyAlgorithm.getClass();
        bArr.getClass();
        str.getClass();
        SecurityHandler securityHandlerC = c();
        if (securityHandlerC == null) {
            throw new SecurityModuleMissingException();
        }
        securityHandlerC.cryptoText(new com.moengage.core.internal.model.cryptography.a(cryptographyAlgorithm, CryptographyType.DECRYPT, bArr, str));
    }

    public static void b(CryptographyAlgorithm cryptographyAlgorithm, byte[] bArr, String str) {
        cryptographyAlgorithm.getClass();
        bArr.getClass();
        str.getClass();
        SecurityHandler securityHandlerC = c();
        if (securityHandlerC == null) {
            throw new SecurityModuleMissingException();
        }
        securityHandlerC.cryptoText(new com.moengage.core.internal.model.cryptography.a(cryptographyAlgorithm, CryptographyType.ENCRYPT, bArr, str));
    }

    public static SecurityHandler c() {
        return (SecurityHandler) f24563a.getF87262a();
    }
}
