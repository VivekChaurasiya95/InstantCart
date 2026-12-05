package org.bouncycastle.jcajce.provider.symmetric.util;

import java.io.Serializable;
import java.security.PrivilegedAction;
import java.security.Security;
import org.bouncycastle.asn1.pkcs.b;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.asn1.e;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89535a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ a(int i2, Serializable serializable) {
        this.f89535a = i2;
        this.b = serializable;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        String str;
        String str2;
        int i2 = this.f89535a;
        Serializable serializable = this.b;
        switch (i2) {
            case 0:
                try {
                    return Class.forName((String) serializable);
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                return Security.getProperty((String) serializable);
            case 2:
                return System.getProperty((String) serializable);
            default:
                BouncyCastleProvider bouncyCastleProvider = (BouncyCastleProvider) serializable;
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.digest.", BouncyCastleProvider.f89542h);
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.f89537c);
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.f89538d);
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.f89539e);
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.asymmetric.", BouncyCastleProvider.f89540f);
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.asymmetric.", BouncyCastleProvider.f89541g);
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.keystore.", BouncyCastleProvider.f89543i);
                BouncyCastleProvider.b("org.bouncycastle.jcajce.provider.drbg.", BouncyCastleProvider.f89544j);
                BouncyCastleProvider.a(e.f89809d, new org.bouncycastle.pqc.jcajce.provider.lms.a(6));
                BouncyCastleProvider.a(e.f89810e, new org.bouncycastle.pqc.jcajce.provider.lms.a(3));
                int i3 = 7;
                BouncyCastleProvider.a(e.f89811f, new org.bouncycastle.pqc.jcajce.provider.lms.a(i3));
                BouncyCastleProvider.a(org.bouncycastle.asn1.isara.a.f89317a, new org.bouncycastle.pqc.jcajce.provider.lms.a(i3));
                int i4 = 8;
                BouncyCastleProvider.a(e.f89812g, new org.bouncycastle.pqc.jcajce.provider.lms.a(i4));
                BouncyCastleProvider.a(org.bouncycastle.asn1.isara.a.b, new org.bouncycastle.pqc.jcajce.provider.lms.a(i4));
                BouncyCastleProvider.a(e.b, new org.bouncycastle.pqc.jcajce.provider.lms.a(2));
                BouncyCastleProvider.a(e.f89808c, new org.bouncycastle.pqc.jcajce.provider.lms.a(1));
                BouncyCastleProvider.a(e.f89807a, new org.bouncycastle.pqc.jcajce.provider.lms.a(5));
                int i5 = 4;
                BouncyCastleProvider.a(e.f89813h, new org.bouncycastle.pqc.jcajce.provider.lms.a(i5));
                BouncyCastleProvider.a(e.f89814i, new org.bouncycastle.pqc.jcajce.provider.lms.a(i5));
                BouncyCastleProvider.a(b.p, new org.bouncycastle.pqc.jcajce.provider.lms.a(0));
                bouncyCastleProvider.put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
                bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
                bouncyCastleProvider.put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
                bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
                bouncyCastleProvider.put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
                bouncyCastleProvider.put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
                bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
                bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
                bouncyCastleProvider.put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
                bouncyCastleProvider.put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
                bouncyCastleProvider.put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
                bouncyCastleProvider.put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
                bouncyCastleProvider.put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
                bouncyCastleProvider.put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
                bouncyCastleProvider.put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
                Class cls = BouncyCastleProvider.b;
                bouncyCastleProvider.put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
                bouncyCastleProvider.put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
                if (cls != null) {
                    str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
                    bouncyCastleProvider.put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
                    str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
                } else {
                    str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
                    bouncyCastleProvider.put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
                    str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
                }
                bouncyCastleProvider.put("CertPathBuilder.RFC3280", str2);
                bouncyCastleProvider.put("CertPathValidator.PKIX", str);
                bouncyCastleProvider.put("CertPathBuilder.PKIX", str2);
                bouncyCastleProvider.put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
                bouncyCastleProvider.put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
                bouncyCastleProvider.put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
                bouncyCastleProvider.put("Alg.Alias.CertStore.X509LDAP", "LDAP");
                return null;
        }
    }
}
