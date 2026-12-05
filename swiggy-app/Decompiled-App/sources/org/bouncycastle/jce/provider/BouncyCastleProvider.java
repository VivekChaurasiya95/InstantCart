package org.bouncycastle.jce.provider;

import androidx.camera.camera2.internal.l;
import in.juspay.hypersdk.core.Constants;
import java.security.AccessController;
import java.security.Provider;
import java.util.HashMap;
import java.util.HashSet;
import org.bouncycastle.asn1.k;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class BouncyCastleProvider extends Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f89536a;
    public static final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f89537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f89538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f89539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f89540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f89541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f89542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f89543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f89544j;

    static {
        Class<?> clsLoadClass;
        new ThreadLocal();
        new ThreadLocal();
        new HashSet();
        new HashMap();
        f89536a = new HashMap();
        try {
            ClassLoader classLoader = BouncyCastleProvider.class.getClassLoader();
            clsLoadClass = classLoader != null ? classLoader.loadClass("java.security.cert.PKIXRevocationChecker") : (Class) AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(0, "java.security.cert.PKIXRevocationChecker"));
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        b = clsLoadClass;
        f89537c = new String[]{"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
        f89538d = new String[]{"SipHash", "SipHash128", "Poly1305"};
        f89539e = new String[]{CLConstants.AES_KEY_VAULT_KEY, "ARC4", "ARIA", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF", "DSTU7624", "GOST3412_2015", "Zuc"};
        f89540f = new String[]{"X509", "IES", "COMPOSITE"};
        f89541g = new String[]{"DSA", "DH", "EC", Constants.ALG_RSA, "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC"};
        f89542h = new String[]{"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka"};
        f89543i = new String[]{"BC", "BCFKS", "PKCS12"};
        f89544j = new String[]{"DRBG"};
    }

    public BouncyCastleProvider() {
        super("BC", 1.67d, "BouncyCastle Security Provider v1.67");
        AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(3, this));
    }

    public static void a(k kVar, org.bouncycastle.pqc.jcajce.provider.lms.a aVar) {
        HashMap map = f89536a;
        synchronized (map) {
            map.put(kVar, aVar);
        }
    }

    public static void b(String str, String[] strArr) {
        Class<?> clsLoadClass;
        for (int i2 = 0; i2 != strArr.length; i2++) {
            String strV = l.v(l.y(str), strArr[i2], "$Mappings");
            try {
                ClassLoader classLoader = BouncyCastleProvider.class.getClassLoader();
                clsLoadClass = classLoader != null ? classLoader.loadClass(strV) : (Class) AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(0, strV));
            } catch (ClassNotFoundException unused) {
                clsLoadClass = null;
            }
            if (clsLoadClass != null) {
                try {
                    if (clsLoadClass.newInstance() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                } catch (Exception e2) {
                    throw new InternalError("cannot create instance of " + str + strArr[i2] + "$Mappings : " + e2);
                }
            }
        }
    }
}
