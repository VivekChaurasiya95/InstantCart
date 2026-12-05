package com.google.android.play.core.splitinstall.internal;

import android.content.res.AssetManager;
import android.util.Pair;
import androidx.camera.camera2.internal.d0;
import com.google.android.gms.measurement.internal.v;
import com.google.android.gms.measurement.internal.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.juspay.hypersdk.core.Constants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o implements f {
    public static h a(Object obj, Class cls, String str) {
        return new h(13, obj, p(obj, str), Array.newInstance((Class<?>) cls, 0).getClass());
    }

    public static void b(in.swiggy.android.feature.kycDownloader.k kVar, String str) {
        if (kVar != null) {
            return;
        }
        com.google.gson.internal.c.s(str);
    }

    public static X509Certificate[][] d(String str) {
        Pair pairF;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            if (randomAccessFile.length() < 22) {
                pairF = null;
            } else {
                pairF = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.F(randomAccessFile, 0);
                if (pairF == null) {
                    pairF = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.F(randomAccessFile, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
                }
            }
            if (pairF == null) {
                throw new zzf("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairF.first;
            long jLongValue = ((Long) pairF.second).longValue();
            long j2 = jLongValue - 20;
            if (j2 >= 0) {
                randomAccessFile.seek(j2);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new zzf("ZIP64 APK not supported");
                }
            }
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.G(byteBuffer);
            long j3 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
            if (j3 >= jLongValue) {
                throw new zzf("ZIP Central Directory offset out of range: " + j3 + ". ZIP End of Central Directory offset: " + jLongValue);
            }
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.G(byteBuffer);
            if ((((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) + j3 != jLongValue) {
                throw new zzf("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (j3 < 32) {
                throw new zzf("APK too small for APK Signing Block. ZIP Central Directory offset: " + j3);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(j3 - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new zzf("No APK Signing Block before ZIP Central Directory");
            }
            long j4 = byteBufferAllocate.getLong(0);
            long j5 = j3;
            if (j4 < byteBufferAllocate.capacity() || j4 > 2147483639) {
                throw new zzf("APK Signing Block size out of range: " + j4);
            }
            int i2 = (int) (8 + j4);
            long j6 = j5 - ((long) i2);
            if (j6 < 0) {
                throw new zzf("APK Signing Block offset out of range: " + j6);
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
            byteBufferAllocate2.order(byteOrder);
            randomAccessFile.seek(j6);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j7 = byteBufferAllocate2.getLong(0);
            if (j7 != j4) {
                throw new zzf("APK Signing Block sizes in header and footer do not match: " + j7 + " vs " + j4);
            }
            Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j6));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            long jLongValue2 = ((Long) pairCreate.second).longValue();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                throw new IllegalArgumentException("end < start: " + iCapacity + " < 8");
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                throw new IllegalArgumentException("end > capacity: " + iCapacity + " > " + iCapacity2);
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                int i3 = 0;
                while (byteBufferSlice.hasRemaining()) {
                    i3++;
                    if (byteBufferSlice.remaining() < 8) {
                        throw new zzf("Insufficient data to read size of APK Signing Block entry #" + i3);
                    }
                    long j8 = byteBufferSlice.getLong();
                    if (j8 < 4 || j8 > 2147483647L) {
                        throw new zzf("APK Signing Block entry #" + i3 + " size out of range: " + j8);
                    }
                    int i4 = (int) j8;
                    int iPosition2 = byteBufferSlice.position() + i4;
                    if (i4 > byteBufferSlice.remaining()) {
                        throw new zzf("APK Signing Block entry #" + i3 + " size out of range: " + i4 + ", available: " + byteBufferSlice.remaining());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        X509Certificate[][] x509CertificateArrU = u(randomAccessFile.getChannel(), new com.google.android.exoplayer2.audio.q(l(byteBufferSlice, i4 - 4), jLongValue2, j5, jLongValue, byteBuffer));
                        randomAccessFile.close();
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                        return x509CertificateArrU;
                    }
                    long j9 = jLongValue2;
                    long j10 = jLongValue;
                    long j11 = j5;
                    ByteBuffer byteBuffer3 = byteBuffer;
                    byteBufferSlice.position(iPosition2);
                    jLongValue = j10;
                    byteBuffer = byteBuffer3;
                    j5 = j11;
                    jLongValue2 = j9;
                }
                throw new zzf("No APK Signature Scheme v2 block in APK Signing Block");
            } catch (Throwable th) {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    public static int e(int i2) {
        if (i2 == 1) {
            return 32;
        }
        if (i2 == 2) {
            return 64;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown content digest algorthm: "));
        return 0;
    }

    public static int f(int i2) {
        if (i2 == 513) {
            return 1;
        }
        if (i2 == 514) {
            return 2;
        }
        if (i2 == 769) {
            return 1;
        }
        switch (i2) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                com.google.gson.internal.c.t("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i2))));
                return 0;
        }
    }

    public static Object g() {
        try {
            Constructor declaredConstructor = AssetManager.class.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor.newInstance(null);
        } catch (Exception e2) {
            throw new zzbl("Failed to invoke default constructor on class ".concat(AssetManager.class.getName()), e2);
        }
    }

    public static Object i(Object obj, String str, Class cls, Class cls2, Serializable serializable) {
        try {
            return cls.cast(q(obj.getClass(), str, cls2).invoke(obj, serializable));
        } catch (Exception e2) {
            throw new zzbl("Failed to invoke method " + str + " on an object of type " + obj.getClass(), e2);
        }
    }

    public static String j(int i2) {
        if (i2 == 1) {
            return "SHA-256";
        }
        if (i2 == 2) {
            return "SHA-512";
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown content digest algorthm: "));
        return null;
    }

    public static Object k(Object obj, String str, Class cls, ArrayList arrayList, File file, Class cls2, ArrayList arrayList2) {
        try {
            return Object[].class.cast(q(obj.getClass(), str, cls, File.class, cls2).invoke(obj, arrayList, file, arrayList2));
        } catch (Exception e2) {
            throw new zzbl("Failed to invoke method " + str + " on an object of type " + obj.getClass(), e2);
        }
    }

    public static ByteBuffer l(ByteBuffer byteBuffer, int i2) {
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (i3 < iPosition || i3 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i3);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i3);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    public static boolean m(ClassLoader classLoader, File file, File file2, boolean z, v vVar, String str, x xVar) {
        boolean zExists;
        ArrayList arrayList = new ArrayList();
        Field fieldP = p(classLoader, "pathList");
        try {
            Object objCast = Object.class.cast(fieldP.get(classLoader));
            h hVarA = a(objCast, Object.class, "dexElements");
            List listAsList = Arrays.asList((Object[]) hVarA.e0());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listAsList) {
                Field fieldP2 = p(obj, str);
                try {
                    arrayList2.add((File) File.class.cast(fieldP2.get(obj)));
                } catch (Exception e2) {
                    String name = fieldP2.getName();
                    String name2 = obj.getClass().getName();
                    String name3 = File.class.getName();
                    StringBuilder sbW = w.w("Failed to get value of field ", name, " of type ", name2, " on object of type ");
                    sbW.append(name3);
                    throw new zzbl(sbW.toString(), e2);
                }
            }
            if (!arrayList2.contains(file2)) {
                if (!z) {
                    switch (xVar.f21705a) {
                        case 17:
                            Class<?> cls = objCast.getClass();
                            try {
                                zExists = new File((String) String.class.cast(q(cls, "optimizedPathFor", File.class, File.class).invoke(null, file2, file))).exists();
                                if (!zExists) {
                                    LogInstrumentation.w("SplitCompat", "Should be optimized ".concat(String.valueOf(file2.getPath())));
                                    return false;
                                }
                            } catch (Exception e3) {
                                throw new zzbl(androidx.compose.ui.unit.a.m(cls, "Failed to invoke static method optimizedPathFor on type "), e3);
                            }
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            try {
                                Class<?> cls2 = Class.forName("dalvik.system.DexFile");
                                try {
                                    if (((Boolean) Boolean.class.cast(q(cls2, "isDexOptNeeded", String.class).invoke(null, file2.getPath()))).booleanValue()) {
                                        zExists = false;
                                    }
                                    if (!zExists) {
                                        LogInstrumentation.w("SplitCompat", "Should be optimized ".concat(String.valueOf(file2.getPath())));
                                        return false;
                                    }
                                } catch (Exception e4) {
                                    throw new zzbl("Failed to invoke static method isDexOptNeeded on type " + cls2, e4);
                                }
                            } catch (ClassNotFoundException unused) {
                                LogInstrumentation.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
                            }
                        case 18:
                        default:
                            zExists = true;
                            if (!zExists) {
                                LogInstrumentation.w("SplitCompat", "Should be optimized ".concat(String.valueOf(file2.getPath())));
                                return false;
                            }
                            break;
                    }
                }
                hVarA.g0(Arrays.asList((Object[]) k(objCast, "makePathElements", List.class, new ArrayList(Collections.singleton(file2)), file, List.class, arrayList)));
                if (!arrayList.isEmpty()) {
                    zzbh zzbhVar = new zzbh("DexPathList.makeDexElement failed");
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        IOException iOException = (IOException) arrayList.get(i2);
                        LogInstrumentation.e("SplitCompat", "DexPathList.makeDexElement failed", iOException);
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, iOException);
                        } catch (Exception unused2) {
                        }
                    }
                    a(objCast, IOException.class, "dexElementsSuppressedExceptions").g0(arrayList);
                    throw zzbhVar;
                }
            }
            return true;
        } catch (Exception e5) {
            String name4 = fieldP.getName();
            String name5 = classLoader.getClass().getName();
            String name6 = Object.class.getName();
            StringBuilder sbW2 = w.w("Failed to get value of field ", name4, " of type ", name5, " on object of type ");
            sbW2.append(name6);
            throw new zzbl(sbW2.toString(), e5);
        }
    }

    public static ByteBuffer n(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            kotlinx.io.a.B(androidx.camera.camera2.internal.l.i(byteBuffer.remaining(), "Remaining buffer too short to contain length of length-prefixed field. Remaining: "));
            return null;
        }
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            com.google.gson.internal.c.t("Negative length");
            return null;
        }
        if (i2 <= byteBuffer.remaining()) {
            return l(byteBuffer, i2);
        }
        kotlinx.io.a.B(w.g(i2, byteBuffer.remaining(), "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: "));
        return null;
    }

    public static void o(int i2, byte[] bArr) {
        bArr[1] = (byte) (i2 & 255);
        bArr[2] = (byte) ((i2 >>> 8) & 255);
        bArr[3] = (byte) ((i2 >>> 16) & 255);
        bArr[4] = (byte) (i2 >> 24);
    }

    public static Field p(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new zzbl(w.n("Failed to find a field named ", str, " on an object of instance ", obj.getClass().getName()));
    }

    public static Method q(Class cls, String str, Class... clsArr) {
        for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new zzbl(String.format("Could not find a method named %s with parameters %s in type %s", str, Arrays.asList(clsArr), cls));
    }

    public static byte[] r(ByteBuffer byteBuffer) throws IOException {
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            kotlinx.io.a.B("Negative length");
            return null;
        }
        if (i2 > byteBuffer.remaining()) {
            kotlinx.io.a.B(w.g(i2, byteBuffer.remaining(), "Underflow while reading length-prefixed value. Length: ", ", available: "));
            return null;
        }
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static X509Certificate[] s(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferN = n(byteBuffer);
        ByteBuffer byteBufferN2 = n(byteBuffer);
        byte[] bArrR = r(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrR2 = null;
        byte[] bArrR3 = null;
        int i2 = -1;
        int i3 = 0;
        while (byteBufferN2.hasRemaining()) {
            i3++;
            try {
                ByteBuffer byteBufferN3 = n(byteBufferN2);
                if (byteBufferN3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i4 = byteBufferN3.getInt();
                arrayList.add(Integer.valueOf(i4));
                if (i4 != 513 && i4 != 514 && i4 != 769) {
                    switch (i4) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i2 != -1) {
                    int iF = f(i4);
                    int iF2 = f(i2);
                    if (iF != 1 && iF2 == 1) {
                    }
                }
                bArrR3 = r(byteBufferN3);
                i2 = i4;
            } catch (IOException e2) {
                e = e2;
                throw new SecurityException(androidx.camera.camera2.internal.l.i(i3, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e3) {
                e = e3;
                throw new SecurityException(androidx.camera.camera2.internal.l.i(i3, "Failed to parse signature record #"), e);
            }
        }
        if (i2 == -1) {
            if (i3 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i2 == 513 || i2 == 514) {
            str = "EC";
        } else if (i2 != 769) {
            switch (i2) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = Constants.ALG_RSA;
                    break;
                default:
                    com.google.gson.internal.c.t("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i2))));
                    return null;
            }
        } else {
            str = "DSA";
        }
        if (i2 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i2 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i2 != 769) {
            switch (i2) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    com.google.gson.internal.c.t("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i2))));
                    return null;
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrR));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferN);
            if (!signature.verify(bArrR3)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            byteBufferN.clear();
            ByteBuffer byteBufferN4 = n(byteBufferN);
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            while (byteBufferN4.hasRemaining()) {
                i5++;
                try {
                    ByteBuffer byteBufferN5 = n(byteBufferN4);
                    if (byteBufferN5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i6 = byteBufferN5.getInt();
                    arrayList2.add(Integer.valueOf(i6));
                    if (i6 == i2) {
                        bArrR2 = r(byteBufferN5);
                    }
                } catch (IOException e4) {
                    e = e4;
                    throw new IOException(androidx.camera.camera2.internal.l.i(i5, "Failed to parse digest record #"), e);
                } catch (BufferUnderflowException e5) {
                    e = e5;
                    throw new IOException(androidx.camera.camera2.internal.l.i(i5, "Failed to parse digest record #"), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iF3 = f(i2);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iF3), bArrR2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrR2)) {
                throw new SecurityException(j(iF3).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferN6 = n(byteBufferN);
            ArrayList arrayList3 = new ArrayList();
            int i7 = 0;
            while (byteBufferN6.hasRemaining()) {
                i7++;
                byte[] bArrR4 = r(byteBufferN6);
                try {
                    arrayList3.add(new zzg((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrR4)), bArrR4));
                } catch (CertificateException e6) {
                    throw new SecurityException(androidx.camera.camera2.internal.l.i(i7, "Failed to decode certificate #"), e6);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrR, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e7) {
            e = e7;
            throw new SecurityException(w.D("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeyException e8) {
            e = e8;
            throw new SecurityException(w.D("Failed to verify ", str2, " signature"), e);
        } catch (NoSuchAlgorithmException e9) {
            e = e9;
            throw new SecurityException(w.D("Failed to verify ", str2, " signature"), e);
        } catch (SignatureException e10) {
            e = e10;
            throw new SecurityException(w.D("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeySpecException e11) {
            e = e11;
            throw new SecurityException(w.D("Failed to verify ", str2, " signature"), e);
        }
    }

    public static byte[][] t(int[] iArr, g[] gVarArr) throws DigestException {
        long j2;
        int i2;
        int length;
        char c2;
        byte[][] bArr;
        String str;
        int i3 = 0;
        int i4 = 0;
        long jZza = 0;
        while (true) {
            j2 = FileUtils.ONE_MB;
            if (i4 >= 3) {
                break;
            }
            jZza += (gVarArr[i4].zza() + 1048575) / FileUtils.ONE_MB;
            i4++;
        }
        if (jZza >= 2097151) {
            throw new DigestException(androidx.camera.camera2.internal.l.k(jZza, "Too many chunks: "));
        }
        byte[][] bArr2 = new byte[iArr.length][];
        int i5 = 0;
        while (true) {
            length = iArr.length;
            c2 = 5;
            if (i5 >= length) {
                break;
            }
            int i6 = (int) jZza;
            byte[] bArr3 = new byte[(e(iArr[i5]) * i6) + 5];
            bArr3[0] = 90;
            o(i6, bArr3);
            bArr2[i5] = bArr3;
            i5++;
        }
        byte[] bArr4 = new byte[5];
        bArr4[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i7 = 0;
        while (true) {
            bArr = null;
            str = " digest not supported";
            if (i7 >= iArr.length) {
                break;
            }
            String strJ = j(iArr[i7]);
            try {
                messageDigestArr[i7] = MessageDigest.getInstance(strJ);
                i7++;
            } catch (NoSuchAlgorithmException e2) {
                retrofit2.b.c(strJ.concat(" digest not supported"), e2);
                return null;
            }
        }
        int i8 = 0;
        int i9 = 0;
        for (i2 = 3; i8 < i2; i2 = 3) {
            g gVar = gVarArr[i8];
            int i10 = i8;
            long jZza2 = gVar.zza();
            byte[][] bArr5 = bArr2;
            long j3 = 0;
            while (jZza2 > 0) {
                byte[][] bArr6 = bArr;
                String str2 = str;
                int iMin = (int) Math.min(jZza2, j2);
                o(iMin, bArr4);
                for (int i11 = 0; i11 < length; i11++) {
                    messageDigestArr[i11].update(bArr4);
                }
                try {
                    gVar.l(messageDigestArr, j3, iMin);
                    int i12 = 0;
                    while (i12 < iArr.length) {
                        int i13 = iArr[i12];
                        byte[] bArr7 = bArr5[i12];
                        int iE = e(i13);
                        char c3 = c2;
                        MessageDigest messageDigest = messageDigestArr[i12];
                        g gVar2 = gVar;
                        int iDigest = messageDigest.digest(bArr7, (i9 * iE) + 5, iE);
                        if (iDigest != iE) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                        i12++;
                        c2 = c3;
                        gVar = gVar2;
                    }
                    long j4 = iMin;
                    j3 += j4;
                    jZza2 -= j4;
                    i9++;
                    bArr = bArr6;
                    str = str2;
                    j2 = FileUtils.ONE_MB;
                } catch (IOException e3) {
                    throw new DigestException(w.g(i9, i3, "Failed to digest chunk #", " of section #"), e3);
                }
            }
            i3++;
            i8 = i10 + 1;
            bArr2 = bArr5;
            j2 = FileUtils.ONE_MB;
        }
        byte[][] bArr8 = bArr2;
        byte[][] bArr9 = bArr;
        String str3 = str;
        byte[][] bArr10 = new byte[iArr.length][];
        for (int i14 = 0; i14 < iArr.length; i14++) {
            int i15 = iArr[i14];
            byte[] bArr11 = bArr8[i14];
            String strJ2 = j(i15);
            try {
                bArr10[i14] = MessageDigest.getInstance(strJ2).digest(bArr11);
            } catch (NoSuchAlgorithmException e4) {
                retrofit2.b.c(strJ2.concat(str3), e4);
                return bArr9;
            }
        }
        return bArr10;
    }

    public static X509Certificate[][] u(FileChannel fileChannel, com.google.android.exoplayer2.audio.q qVar) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferN = n((ByteBuffer) qVar.f17042d);
                int i2 = 0;
                while (byteBufferN.hasRemaining()) {
                    i2++;
                    try {
                        arrayList.add(s(n(byteBufferN), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e2) {
                        throw new SecurityException(androidx.camera.camera2.internal.l.j(i2, "Failed to parse/verify signer #", " block"), e2);
                    }
                }
                if (i2 <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                long j2 = qVar.f17040a;
                long j3 = qVar.b;
                long j4 = qVar.f17041c;
                ByteBuffer byteBuffer = (ByteBuffer) qVar.f17043e;
                if (map.isEmpty()) {
                    throw new SecurityException("No digests provided");
                }
                d0 d0Var = new d0(fileChannel, 0L, j2);
                d0 d0Var2 = new d0(fileChannel, j3, j4 - j3);
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.G(byteBufferDuplicate);
                int iPosition = byteBufferDuplicate.position() + 16;
                if (j2 < 0 || j2 > 4294967295L) {
                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j2, "uint32 value of out range: "));
                    return null;
                }
                byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition, (int) j2);
                com.google.android.material.internal.l lVar = new com.google.android.material.internal.l(byteBufferDuplicate);
                int size = map.size();
                int[] iArr = new int[size];
                Iterator it = map.keySet().iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    iArr[i3] = ((Integer) it.next()).intValue();
                    i3++;
                }
                try {
                    byte[][] bArrT = t(iArr, new g[]{d0Var, d0Var2, lVar});
                    for (int i4 = 0; i4 < size; i4++) {
                        int i5 = iArr[i4];
                        if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i5)), bArrT[i4])) {
                            throw new SecurityException(j(i5).concat(" digest of contents did not verify"));
                        }
                    }
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } catch (DigestException e3) {
                    throw new SecurityException("Failed to compute digest(s) of contents", e3);
                }
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            retrofit2.b.c("Failed to obtain X.509 CertificateFactory", e5);
            return null;
        }
    }
}
