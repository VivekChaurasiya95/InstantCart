package com.nimbusds.jose.crypto.impl;

import androidx.camera.camera2.internal.l;
import androidx.camera.core.imagecapture.k;
import androidx.camera.core.impl.utils.p;
import androidx.transition.o;
import com.nimbusds.jose.CompressionAlgorithm;
import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.KeyLengthException;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.IntegerOverflowException;
import in.swiggy.android.mndutils.n;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidParameterSpecException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f24989a;
    public static final Map b;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EncryptionMethod encryptionMethod = EncryptionMethod.f24942d;
        linkedHashSet.add(encryptionMethod);
        EncryptionMethod encryptionMethod2 = EncryptionMethod.f24943e;
        linkedHashSet.add(encryptionMethod2);
        EncryptionMethod encryptionMethod3 = EncryptionMethod.f24944f;
        linkedHashSet.add(encryptionMethod3);
        EncryptionMethod encryptionMethod4 = EncryptionMethod.f24947i;
        linkedHashSet.add(encryptionMethod4);
        EncryptionMethod encryptionMethod5 = EncryptionMethod.f24948j;
        linkedHashSet.add(encryptionMethod5);
        EncryptionMethod encryptionMethod6 = EncryptionMethod.f24949k;
        linkedHashSet.add(encryptionMethod6);
        EncryptionMethod encryptionMethod7 = EncryptionMethod.f24945g;
        linkedHashSet.add(encryptionMethod7);
        EncryptionMethod encryptionMethod8 = EncryptionMethod.f24946h;
        linkedHashSet.add(encryptionMethod8);
        f24989a = Collections.unmodifiableSet(linkedHashSet);
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        hashSet.add(encryptionMethod4);
        hashSet2.add(encryptionMethod5);
        hashSet3.add(encryptionMethod6);
        hashSet3.add(encryptionMethod);
        hashSet3.add(encryptionMethod7);
        hashSet4.add(encryptionMethod2);
        hashSet5.add(encryptionMethod3);
        hashSet5.add(encryptionMethod8);
        map.put(128, Collections.unmodifiableSet(hashSet));
        map.put(192, Collections.unmodifiableSet(hashSet2));
        map.put(256, Collections.unmodifiableSet(hashSet3));
        map.put(384, Collections.unmodifiableSet(hashSet4));
        map.put(512, Collections.unmodifiableSet(hashSet5));
        b = Collections.unmodifiableMap(map);
    }

    public static k a(JWEHeader jWEHeader, byte[] bArr, SecretKey secretKey, Base64URL base64URL, com.nimbusds.jose.jca.a aVar) throws Throwable {
        Deflater deflater;
        byte[] byteArray;
        Base64URL base64URL2;
        SecretKeySpec secretKeySpec;
        int i2;
        SecretKeySpec secretKeySpec2;
        byte[] iv;
        n nVar;
        n nVar2;
        EncryptionMethod encryptionMethod = jWEHeader.o;
        try {
            if (encryptionMethod.f24950c != o.H(secretKey.getEncoded())) {
                throw new KeyLengthException("The Content Encryption Key (CEK) length for " + encryptionMethod + " must be " + encryptionMethod.f24950c + " bits");
            }
            CompressionAlgorithm compressionAlgorithm = jWEHeader.q;
            DeflaterOutputStream deflaterOutputStream = null;
            if (compressionAlgorithm == null) {
                byteArray = bArr;
            } else {
                if (!compressionAlgorithm.equals(CompressionAlgorithm.b)) {
                    throw new JOSEException("Unsupported compression algorithm: " + compressionAlgorithm);
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        deflater = new Deflater(8, true);
                        try {
                            DeflaterOutputStream deflaterOutputStream2 = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                            try {
                                deflaterOutputStream2.write(bArr);
                                deflaterOutputStream2.close();
                                deflater.end();
                                byteArray = byteArrayOutputStream.toByteArray();
                            } catch (Throwable th) {
                                th = th;
                                deflaterOutputStream = deflaterOutputStream2;
                                if (deflaterOutputStream != null) {
                                    deflaterOutputStream.close();
                                }
                                if (deflater != null) {
                                    deflater.end();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        deflater = null;
                    }
                } catch (Exception e2) {
                    throw new JOSEException("Couldn't compress plain text: " + e2.getMessage(), e2);
                }
            }
            byte[] bytes = jWEHeader.b().f25070a.getBytes(StandardCharsets.US_ASCII);
            boolean zEquals = encryptionMethod.equals(EncryptionMethod.f24942d);
            String str = encryptionMethod.f24934a;
            if (zEquals || encryptionMethod.equals(EncryptionMethod.f24943e) || encryptionMethod.equals(EncryptionMethod.f24944f)) {
                base64URL2 = base64URL;
                byte[] bArr2 = new byte[16];
                new SecureRandom().nextBytes(bArr2);
                byte[] encoded = secretKey.getEncoded();
                if (encoded.length == 32) {
                    secretKeySpec = new SecretKeySpec(encoded, 0, 16, "HMACSHA256");
                    secretKeySpec2 = new SecretKeySpec(encoded, 16, 16, CLConstants.AES_KEY_VAULT_KEY);
                    i2 = 16;
                } else if (encoded.length == 48) {
                    i2 = 24;
                    secretKeySpec = new SecretKeySpec(encoded, 0, 24, "HMACSHA384");
                    secretKeySpec2 = new SecretKeySpec(encoded, 24, 24, CLConstants.AES_KEY_VAULT_KEY);
                } else {
                    if (encoded.length != 64) {
                        throw new KeyLengthException("Unsupported AES/CBC/PKCS5Padding/HMAC-SHA2 key length, must be 256, 384 or 512 bits");
                    }
                    secretKeySpec = new SecretKeySpec(encoded, 0, 32, "HMACSHA512");
                    i2 = 32;
                    secretKeySpec2 = new SecretKeySpec(encoded, 32, 32, CLConstants.AES_KEY_VAULT_KEY);
                }
                byte[] bArrA = c.a(secretKeySpec2, bArr2, byteArray, null);
                byte[] bArrArray = ByteBuffer.allocate(8).putLong(o.H(bytes)).array();
                n nVar3 = new n(bArrA, Arrays.copyOf(p.o(secretKeySpec, ByteBuffer.allocate(bytes.length + 16 + bArrA.length + bArrArray.length).put(bytes).put(bArr2).put(bArrA).put(bArrArray).array(), null), i2));
                iv = bArr2;
                nVar = nVar3;
            } else if (encryptionMethod.equals(EncryptionMethod.f24947i) || encryptionMethod.equals(EncryptionMethod.f24948j) || encryptionMethod.equals(EncryptionMethod.f24949k)) {
                base64URL2 = base64URL;
                byte[] bArr3 = new byte[12];
                new SecureRandom().nextBytes(bArr3);
                SecretKeySpec secretKeySpec3 = new SecretKeySpec(secretKey.getEncoded(), CLConstants.AES_KEY_VAULT_KEY);
                try {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(1, secretKeySpec3, new GCMParameterSpec(128, bArr3));
                    cipher.updateAAD(bytes);
                    try {
                        byte[] bArrDoFinal = cipher.doFinal(byteArray);
                        int length = bArrDoFinal.length - 16;
                        byte[] bArr4 = new byte[length];
                        System.arraycopy(bArrDoFinal, 0, bArr4, 0, length);
                        byte[] bArr5 = new byte[16];
                        System.arraycopy(bArrDoFinal, length, bArr5, 0, 16);
                        AlgorithmParameters parameters = cipher.getParameters();
                        if (parameters == null) {
                            throw new JOSEException("AES GCM ciphers are expected to make use of algorithm parameters");
                        }
                        try {
                            GCMParameterSpec gCMParameterSpec = (GCMParameterSpec) parameters.getParameterSpec(GCMParameterSpec.class);
                            iv = gCMParameterSpec.getIV();
                            int tLen = gCMParameterSpec.getTLen();
                            if (o.H(iv) != 96) {
                                throw new JOSEException(String.format("IV length of %d bits is required, got %d", 96, Integer.valueOf(o.H(iv))));
                            }
                            if (tLen != 128) {
                                throw new JOSEException(String.format("Authentication tag length of %d bits is required, got %d", 128, Integer.valueOf(tLen)));
                            }
                            nVar2 = new n(bArr4, bArr5);
                            nVar = nVar2;
                        } catch (InvalidParameterSpecException e3) {
                            throw new JOSEException(e3.getMessage(), e3);
                        }
                    } catch (BadPaddingException | IllegalBlockSizeException e4) {
                        throw new JOSEException("Couldn't encrypt with AES/GCM/NoPadding: " + e4.getMessage(), e4);
                    }
                } catch (NoClassDefFoundError unused) {
                    AESEngine aESEngine = new AESEngine();
                    aESEngine.init(true, new KeyParameter(secretKeySpec3.getEncoded()));
                    GCMBlockCipher gCMBlockCipher = new GCMBlockCipher(aESEngine);
                    gCMBlockCipher.init(true, new AEADParameters(new KeyParameter(secretKeySpec3.getEncoded()), 128, bArr3, bytes));
                    byte[] bArr6 = new byte[gCMBlockCipher.getOutputSize(byteArray.length)];
                    int iProcessBytes = gCMBlockCipher.processBytes(byteArray, 0, byteArray.length, bArr6, 0);
                    try {
                        int iDoFinal = (iProcessBytes + gCMBlockCipher.doFinal(bArr6, iProcessBytes)) - 16;
                        byte[] bArr7 = new byte[iDoFinal];
                        byte[] bArr8 = new byte[16];
                        System.arraycopy(bArr6, 0, bArr7, 0, iDoFinal);
                        System.arraycopy(bArr6, iDoFinal, bArr8, 0, 16);
                        nVar2 = new n(bArr7, bArr8);
                        iv = bArr3;
                    } catch (InvalidCipherTextException e5) {
                        throw new JOSEException("Couldn't generate GCM authentication tag: " + e5.getMessage(), e5);
                    }
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e6) {
                    throw new JOSEException("Couldn't create AES/GCM/NoPadding cipher: " + e6.getMessage(), e6);
                }
            } else {
                if (!encryptionMethod.equals(EncryptionMethod.f24945g) && !encryptionMethod.equals(EncryptionMethod.f24946h)) {
                    StringBuilder sb = new StringBuilder("Unsupported JWE encryption method ");
                    sb.append(encryptionMethod);
                    String strH = g.H(f24989a);
                    sb.append(", must be ");
                    sb.append(strH);
                    throw new JOSEException(sb.toString());
                }
                iv = new byte[16];
                new SecureRandom().nextBytes(iv);
                Map map = jWEHeader.f24955e;
                byte[] bArrA2 = map.get("epu") instanceof String ? new Base64URL((String) map.get("epu")).a() : null;
                byte[] bArrA3 = map.get("epv") instanceof String ? new Base64URL((String) map.get("epv")).a() : null;
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr9 = c.f24992a;
                    byteArrayOutputStream2.write(bArr9);
                    byte[] encoded2 = secretKey.getEncoded();
                    byteArrayOutputStream2.write(encoded2);
                    int length2 = encoded2.length * 8;
                    byteArrayOutputStream2.write(com.google.android.play.core.splitinstall.o.R(length2 / 2));
                    Charset charset = com.nimbusds.jose.util.a.f25071a;
                    byteArrayOutputStream2.write(str.getBytes(charset));
                    byte[] bArr10 = c.b;
                    if (bArrA2 != null) {
                        byteArrayOutputStream2.write(com.google.android.play.core.splitinstall.o.R(bArrA2.length));
                        byteArrayOutputStream2.write(bArrA2);
                    } else {
                        byteArrayOutputStream2.write(bArr10);
                    }
                    if (bArrA3 != null) {
                        byteArrayOutputStream2.write(com.google.android.play.core.splitinstall.o.R(bArrA3.length));
                        byteArrayOutputStream2.write(bArrA3);
                    } else {
                        byteArrayOutputStream2.write(bArr10);
                    }
                    byteArrayOutputStream2.write(c.f24993c);
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-" + length2).digest(byteArrayOutputStream2.toByteArray());
                        int length3 = bArrDigest.length / 2;
                        byte[] bArr11 = new byte[length3];
                        System.arraycopy(bArrDigest, 0, bArr11, 0, length3);
                        byte[] bArrA4 = c.a(new SecretKeySpec(bArr11, CLConstants.AES_KEY_VAULT_KEY), iv, byteArray, null);
                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                        try {
                            byteArrayOutputStream3.write(bArr9);
                            byte[] encoded3 = secretKey.getEncoded();
                            byteArrayOutputStream3.write(encoded3);
                            int length4 = encoded3.length * 8;
                            byteArrayOutputStream3.write(com.google.android.play.core.splitinstall.o.R(length4));
                            byteArrayOutputStream3.write(str.getBytes(charset));
                            if (bArrA2 != null) {
                                byteArrayOutputStream3.write(com.google.android.play.core.splitinstall.o.R(bArrA2.length));
                                byteArrayOutputStream3.write(bArrA2);
                            } else {
                                byteArrayOutputStream3.write(bArr10);
                            }
                            if (bArrA3 != null) {
                                byteArrayOutputStream3.write(com.google.android.play.core.splitinstall.o.R(bArrA3.length));
                                byteArrayOutputStream3.write(bArrA3);
                            } else {
                                byteArrayOutputStream3.write(bArr10);
                            }
                            byteArrayOutputStream3.write(c.f24994d);
                            try {
                                SecretKeySpec secretKeySpec4 = new SecretKeySpec(MessageDigest.getInstance("SHA-" + length4).digest(byteArrayOutputStream3.toByteArray()), l.i(length4, "HMACSHA"));
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(jWEHeader.b().f25070a);
                                sb2.append(CLConstants.DOT_SALT_DELIMETER);
                                base64URL2 = base64URL;
                                sb2.append(base64URL2.f25070a);
                                sb2.append(CLConstants.DOT_SALT_DELIMETER);
                                sb2.append(Base64URL.c(iv).f25070a);
                                sb2.append(CLConstants.DOT_SALT_DELIMETER);
                                sb2.append(Base64URL.c(bArrA4));
                                nVar = new n(bArrA4, p.o(secretKeySpec4, sb2.toString().getBytes(charset), null));
                            } catch (NoSuchAlgorithmException e7) {
                                throw new JOSEException(e7.getMessage(), e7);
                            }
                        } catch (IOException e8) {
                            throw new JOSEException(e8.getMessage(), e8);
                        }
                    } catch (NoSuchAlgorithmException e9) {
                        throw new JOSEException(e9.getMessage(), e9);
                    }
                } catch (IOException e10) {
                    throw new JOSEException(e10.getMessage(), e10);
                }
            }
            return new k(jWEHeader, base64URL2, Base64URL.c(iv), Base64URL.c((byte[]) nVar.b), Base64URL.c((byte[]) nVar.f57224c), 13);
        } catch (IntegerOverflowException e11) {
            throw new KeyLengthException("The Content Encryption Key (CEK) is too long: " + e11.getMessage());
        }
    }
}
