package com.nimbusds.jose;

import com.nimbusds.jose.util.Base64URL;
import java.io.Serializable;
import java.text.ParseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JOSEObject implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Payload f24957a = null;

    public static Base64URL[] a(String str) throws ParseException {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(CLConstants.DOT_SALT_DELIMETER);
        if (iIndexOf == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing part delimiters", 0);
        }
        int i2 = iIndexOf + 1;
        int iIndexOf2 = strTrim.indexOf(CLConstants.DOT_SALT_DELIMETER, i2);
        if (iIndexOf2 == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing second delimiter", 0);
        }
        int i3 = iIndexOf2 + 1;
        int iIndexOf3 = strTrim.indexOf(CLConstants.DOT_SALT_DELIMETER, i3);
        if (iIndexOf3 == -1) {
            return new Base64URL[]{new Base64URL(strTrim.substring(0, iIndexOf)), new Base64URL(strTrim.substring(i2, iIndexOf2)), new Base64URL(strTrim.substring(i3))};
        }
        int i4 = iIndexOf3 + 1;
        int iIndexOf4 = strTrim.indexOf(CLConstants.DOT_SALT_DELIMETER, i4);
        if (iIndexOf4 == -1) {
            throw new ParseException("Invalid serialized JWE object: Missing fourth delimiter", 0);
        }
        if (iIndexOf4 == -1 || strTrim.indexOf(CLConstants.DOT_SALT_DELIMETER, iIndexOf4 + 1) == -1) {
            return new Base64URL[]{new Base64URL(strTrim.substring(0, iIndexOf)), new Base64URL(strTrim.substring(i2, iIndexOf2)), new Base64URL(strTrim.substring(i3, iIndexOf3)), new Base64URL(strTrim.substring(i4, iIndexOf4)), new Base64URL(strTrim.substring(iIndexOf4 + 1))};
        }
        throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Too many part delimiters", 0);
    }
}
