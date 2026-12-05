package org.jose4j.jwe;

import java.lang.invoke.MethodHandles;
import java.security.interfaces.EdECPrivateKey;
import java.security.interfaces.EdECPublicKey;
import java.security.interfaces.XECPrivateKey;
import java.security.interfaces.XECPublicKey;
import java.security.spec.NamedParameterSpec;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.xbill.DNS.WireParseException;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ MethodHandles.Lookup a(Object obj) {
        return (MethodHandles.Lookup) obj;
    }

    public static /* bridge */ /* synthetic */ EdECPrivateKey b(Object obj) {
        return (EdECPrivateKey) obj;
    }

    public static /* bridge */ /* synthetic */ EdECPublicKey c(Object obj) {
        return (EdECPublicKey) obj;
    }

    public static /* bridge */ /* synthetic */ XECPrivateKey d(Object obj) {
        return (XECPrivateKey) obj;
    }

    public static /* bridge */ /* synthetic */ XECPublicKey e(Object obj) {
        return (XECPublicKey) obj;
    }

    public static /* bridge */ /* synthetic */ NamedParameterSpec f(Object obj) {
        return (NamedParameterSpec) obj;
    }

    public static /* synthetic */ void g(Object obj, String str) throws InvalidKeyException {
        throw new InvalidKeyException(str + obj);
    }

    public static /* synthetic */ void h(String str) throws WireParseException {
        throw new WireParseException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Throwable th) throws JoseException {
        throw new JoseException(str + obj + obj2 + th, th);
    }

    public static /* synthetic */ void k(StringBuffer stringBuffer) {
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static /* bridge */ /* synthetic */ boolean l(Object obj) {
        return obj instanceof XECPublicKey;
    }
}
