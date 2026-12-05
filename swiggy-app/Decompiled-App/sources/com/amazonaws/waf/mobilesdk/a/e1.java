package com.amazonaws.waf.mobilesdk.a;

import android.content.pm.ApplicationInfo;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class e1 {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int $14 = 0;
    private static int $15 = 1;
    private static int $16 = 0;
    private static int $17 = 1;
    private static Object WAFConfiguration1;
    private static long WAFConfigurationBuild;
    private static int backgroundRefreshEnabled;
    private static int build;
    private static int continueRetryAfterLimitReached;
    private static byte[] getCookieDomain;
    private static byte[] getDeviceIdProvider;
    public static final Map getTokenCookiePath;
    public static final Map isContinueRetryAfterLimitReached;
    private static Object maxErrorTokenRefreshDelayMSec;
    private static boolean maxRetryCount;
    private static int setTokenCookie;
    private static int tokenCookiePath;
    private static long tokenRefreshDelaySec;

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, byte r8) {
        /*
            int r7 = 1202 - r7
            int r6 = 119 - r6
            byte[] r0 = com.amazonaws.waf.mobilesdk.a.e1.$$a
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L19
            int r3 = com.amazonaws.waf.mobilesdk.a.e1.$17
            int r3 = r3 + 9
            int r3 = r3 % 128
            com.amazonaws.waf.mobilesdk.a.e1.$16 = r3
            r3 = r0
            r4 = r2
            r0 = r7
            goto L30
        L19:
            r3 = r2
        L1a:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L30:
            int r6 = r6 + r7
            int r6 = r6 + (-3)
            int r7 = com.amazonaws.waf.mobilesdk.a.e1.$16
            int r7 = r7 + 121
            int r7 = r7 % 128
            com.amazonaws.waf.mobilesdk.a.e1.$17 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.waf.mobilesdk.a.e1.$$c(byte, int, byte):java.lang.String");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 73281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    static {
        /*
            Method dump skipped, instruction units count: 7328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.waf.mobilesdk.a.e1.<clinit>():void");
    }

    private e1() {
    }

    private static URL SDKError(String str, ApplicationInfo applicationInfo) throws Throwable {
        char c2;
        try {
            ArrayList<File> arrayList = new ArrayList();
            byte[] bArr = $$a;
            byte b = bArr[22];
            int i2 = $$b;
            Class<?> cls = Class.forName($$c(b, (short) ((i2 ^ 1057) | (i2 & 1057)), bArr[282]));
            byte b2 = bArr[69];
            if (cls.getField($$c(b2, (short) (b2 | 1162), bArr[132])).get(applicationInfo) != null) {
                int i3 = $10;
                $11 = (((i3 | 95) << 1) - (i3 ^ 95)) % 128;
                c2 = 'E';
                Class<?> cls2 = Class.forName($$c(bArr[22], (short) ((i2 ^ 1057) | (i2 & 1057)), bArr[282]));
                byte b3 = bArr[69];
                Object obj = cls2.getField($$c(b3, (short) (b3 | 1162), bArr[132])).get(applicationInfo);
                $10 = ($11 + 47) % 128;
                try {
                    arrayList.add(Class.forName($$c(bArr[72], 1158, bArr[336])).getDeclaredConstructor(String.class).newInstance(obj));
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            } else {
                c2 = 'E';
            }
            if (Class.forName($$c(bArr[r6], (short) ((i2 ^ 1057) | (i2 & 1057)), bArr[r10])).getField($$c(bArr[c2], 1147, bArr[59])).get(applicationInfo) != null) {
                $10 = ($11 + 39) % 128;
                for (Object obj2 : (Object[]) Class.forName($$c(bArr[22], (short) ((i2 & 1057) | (i2 ^ 1057)), bArr[282])).getField($$c(bArr[c2], 1147, bArr[59])).get(applicationInfo)) {
                    $10 = ($11 + 87) % 128;
                    try {
                        byte[] bArr2 = $$a;
                        arrayList.add(Class.forName($$c(bArr2[72], 1158, bArr2[336])).getDeclaredConstructor(String.class).newInstance(obj2));
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th2;
                    }
                }
            }
            for (File file : arrayList) {
                int i4 = $10;
                $11 = (((i4 | 111) << 1) - (i4 ^ 111)) % 128;
                try {
                    byte[] bArr3 = $$a;
                    if (((Boolean) Class.forName($$c(bArr3[72], 1158, bArr3[336])).getMethod($$c(bArr3[76], 1133, bArr3[41]), null).invoke(file, null)).booleanValue()) {
                        int i5 = $10;
                        int i6 = i5 + 115;
                        $11 = i6 % 128;
                        if (i6 % 2 == 0) {
                            try {
                                throw null;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        $11 = (((i5 | 1) << 1) - (i5 ^ 1)) % 128;
                        try {
                            try {
                                try {
                                    if (((String) Class.forName($$c(bArr3[72], 1158, bArr3[336])).getMethod($$c(bArr3[4], 1128, bArr3[54]), null).invoke(file, null)).endsWith($$c(bArr3[316], 1122, bArr3[24]))) {
                                        StringBuilder sb = new StringBuilder();
                                        byte b4 = bArr3[72];
                                        sb.append($$c(b4, (short) (b4 | 1106), bArr3[132]));
                                        try {
                                            Class<?> cls3 = Class.forName($$c(bArr3[72], 1158, bArr3[336]));
                                            byte b5 = bArr3[4];
                                            sb.append((String) cls3.getMethod($$c(b5, (short) ((b5 ^ 1095) | (b5 & 1095)), bArr3[59]), null).invoke(file, null));
                                            sb.append($$c((byte) 86, 1097, bArr3[7]));
                                            sb.append(str);
                                            try {
                                                URL url = (URL) Class.forName($$c(bArr3[72], 1097, bArr3[336])).getDeclaredConstructor(String.class).newInstance(sb.toString());
                                                ZipFile zipFile = new ZipFile(file);
                                                try {
                                                    if (zipFile.getEntry(str.substring(1)) != null) {
                                                        int i7 = $10;
                                                        int i8 = (i7 ^ 17) + ((i7 & 17) << 1);
                                                        $11 = i8 % 128;
                                                        if (i8 % 2 == 0) {
                                                            zipFile.close();
                                                            throw null;
                                                        }
                                                        zipFile.close();
                                                        int i9 = $10;
                                                        int i10 = (i9 ^ 61) + ((i9 & 61) << 1);
                                                        $11 = i10 % 128;
                                                        if (i10 % 2 == 0) {
                                                            int i11 = 96 / 0;
                                                        }
                                                        return url;
                                                    }
                                                    zipFile.close();
                                                    int i12 = $10;
                                                    $11 = ((i12 ^ PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) + ((i12 & PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) << 1)) % 128;
                                                } catch (Throwable th4) {
                                                    try {
                                                        zipFile.close();
                                                        throw th4;
                                                    } catch (Throwable th5) {
                                                        th4.addSuppressed(th5);
                                                        throw th4;
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                Throwable cause3 = th6.getCause();
                                                if (cause3 != null) {
                                                    throw cause3;
                                                }
                                                throw th6;
                                            }
                                        } catch (Throwable th7) {
                                            Throwable cause4 = th7.getCause();
                                            if (cause4 != null) {
                                                throw cause4;
                                            }
                                            throw th7;
                                        }
                                    }
                                } catch (Exception unused) {
                                    continue;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                Throwable cause5 = th.getCause();
                                if (cause5 != null) {
                                    throw cause5;
                                }
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    }
                } catch (Throwable th10) {
                    Throwable cause6 = th10.getCause();
                    if (cause6 != null) {
                        throw cause6;
                    }
                    throw th10;
                }
            }
        } catch (Exception unused2) {
        }
        int i13 = $11;
        $10 = ((i13 ^ 39) + ((i13 & 39) << 1)) % 128;
        return null;
    }

    public static int e1(int i2) throws Throwable {
        int i3 = $11;
        int i4 = ((i3 | 101) << 1) - (i3 ^ 101);
        $10 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        Object obj = WAFConfiguration1;
        $10 = (((i3 | 55) << 1) - (i3 ^ 55)) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i2)};
            byte[] bArr = $$a;
            int iIntValue = ((Integer) Class.forName($$c(bArr[85], 539, bArr[146]), true, (ClassLoader) maxErrorTokenRefreshDelayMSec).getMethod($$c(bArr[76], 500, bArr[28]), Integer.TYPE).invoke(obj, objArr)).intValue();
            $10 = ($11 + 7) % 128;
            return iIntValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static Object findFromException(char c2, int i2, int i3) throws Throwable {
        Object obj;
        int i4 = $11;
        int i5 = (i4 & 113) + (i4 | 113);
        int i6 = i5 % 128;
        $10 = i6;
        if (i5 % 2 != 0) {
            obj = WAFConfiguration1;
            int i7 = 28 / 0;
        } else {
            obj = WAFConfiguration1;
        }
        $11 = (i6 + 67) % 128;
        try {
            Object[] objArr = {Character.valueOf(c2), Integer.valueOf(i2), Integer.valueOf(i3)};
            byte[] bArr = $$a;
            Class<?> cls = Class.forName($$c(bArr[85], 539, bArr[146]), true, (ClassLoader) maxErrorTokenRefreshDelayMSec);
            String str$$c = $$c(bArr[76], 500, bArr[28]);
            Class cls2 = Character.TYPE;
            Class cls3 = Integer.TYPE;
            Object objInvoke = cls.getMethod(str$$c, cls2, cls3, cls3).invoke(obj, objArr);
            int i8 = $10 + 11;
            $11 = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 48 / 0;
            }
            return objInvoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static void init$0() {
        int i2;
        int i3 = $10;
        int i4 = (i3 & 69) + (i3 | 69);
        $11 = i4 % 128;
        if (i4 % 2 == 0) {
            byte[] bArr = new byte[1210];
            System.arraycopy("T\n\u0018\u009a\u0010ù\u0011\u0000ýþÍ8\u000f\u0002\tô\f\t½E\u0000Ä\u00162\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002Þ(û\fÿ\t\u0000ô\u0005â(\fú\u0018îÐ>\tÂ\u001b&\u0006ü\u0000ÿ\u0000\u000eâ\u001f\t\u0000ô\u0005â(\f\u0004\u0016ô\r\u0004\u0002\u0001\u0012Ý\u0016\u000fû6\u0012þú\u0014Ë/\u0006\u0006üØ\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷ú\u0018îÐCú\u0012½*\u0000ý\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ'ô\ný0\u0003\u0000\u0006ä\u0003\u000f\u0001Ä6\u000f÷\u001cø\u0002ö\u0019ÿ¾Lí\bËB\u0005ö\n\u0006ü\u0011ô\n\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0001\u0012Õ&\u0006ü\u0011Ô(\f\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\u0001\u0012Ò!\u0005\b\u0000â(\f8\u0000\u0016ðÑ8\u0000\u0016ðÑú\u0018îÐ>\tÂIü\u0006÷\b\fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ô\n\u0017í\b\t\u0001\u0010ì\u001eú\u000eôî\tí\u000bú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\f\u0006\u0007õî\u0006ð\u000b5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ5Ò4Ö3Ñ\u0005\u00053Í\fþ3Ó4ÿÏ\u0001\u0012á\u0016\u0011ÿ\t\u0000ô\u0005\u0001\u0012Ð2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002Þ(û\f\u0001\u0012ß\u0014\u0016÷ú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000föÿ\u0006å2ú\u0003\u0010ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u000f\u0001Ä7Ï6Ð(ô\ný0\u0003\u0000\u0006\u000f\u0001Ä6\u000f÷\u001cø\u0002ö\u0019ÿ¾Lí\bËB\u0005ö\n\u0006ü\u0011ô\nÆ6Ð(ô\ný0\u0003\u0000\u0006ä\u0003Ïû\u0001\nöÿ\u0006õ\u0012á\u0016ÿ\u0006î\"\u0001\u0010î\u0007ï\u000bþú\u000eô\u0001\u0012Õ\u0001ú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006\tøø\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u0006õ\u0006ã$\u0016\u0004\nü\u0012ô\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nÜ(\u0005\b\u0002â$\u0001öÿ\u000f\u0001\u0012Ý\u001a\u0016ÿÔ,\t\u0001\nú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nØ,\t\u0001\n\u0001\u0012â\u0019\u0014îú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010\u000e\u0003\u0006÷\u0001\u0016ôâ(\fö\u0001\u0014\b\u0002ú\u0018îÐ>\tÂ\u0018,\u0006\u0007õÿ\u0004\rü\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0002\u0007ù\u000eø\t\u0002\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ô\u0016÷ç \r\u0004ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\u0001\u0012Ò/\u0001\u0006\u0002\u0002ú\f\tã(úøî\u000bë\u000b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ9ÏöF5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ\rÿ0\u0007Ö\u0001\u0002\u0001\u0002\t0Î\u0005\u00042Ö/Îî\u000e\fóêî\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸ô\ný0\u0003\u0000\u0006".getBytes("ISO-8859-1"), 0, bArr, 0, 1210);
            $$a = bArr;
            i2 = 11411;
        } else {
            byte[] bArr2 = new byte[1210];
            System.arraycopy("T\n\u0018\u009a\u0010ù\u0011\u0000ýþÍ8\u000f\u0002\tô\f\t½E\u0000Ä\u00162\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002Þ(û\fÿ\t\u0000ô\u0005â(\fú\u0018îÐ>\tÂ\u001b&\u0006ü\u0000ÿ\u0000\u000eâ\u001f\t\u0000ô\u0005â(\f\u0004\u0016ô\r\u0004\u0002\u0001\u0012Ý\u0016\u000fû6\u0012þú\u0014Ë/\u0006\u0006üØ\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷ú\u0018îÐCú\u0012½*\u0000ý\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ'ô\ný0\u0003\u0000\u0006ä\u0003\u000f\u0001Ä6\u000f÷\u001cø\u0002ö\u0019ÿ¾Lí\bËB\u0005ö\n\u0006ü\u0011ô\n\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0001\u0012Õ&\u0006ü\u0011Ô(\f\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\u0001\u0012Ò!\u0005\b\u0000â(\f8\u0000\u0016ðÑ8\u0000\u0016ðÑú\u0018îÐ>\tÂIü\u0006÷\b\fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ô\n\u0017í\b\t\u0001\u0010ì\u001eú\u000eôî\tí\u000bú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\f\u0006\u0007õî\u0006ð\u000b5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ5Ò4Ö3Ñ\u0005\u00053Í\fþ3Ó4ÿÏ\u0001\u0012á\u0016\u0011ÿ\t\u0000ô\u0005\u0001\u0012Ð2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002Þ(û\f\u0001\u0012ß\u0014\u0016÷ú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000föÿ\u0006å2ú\u0003\u0010ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u000f\u0001Ä7Ï6Ð(ô\ný0\u0003\u0000\u0006\u000f\u0001Ä6\u000f÷\u001cø\u0002ö\u0019ÿ¾Lí\bËB\u0005ö\n\u0006ü\u0011ô\nÆ6Ð(ô\ný0\u0003\u0000\u0006ä\u0003Ïû\u0001\nöÿ\u0006õ\u0012á\u0016ÿ\u0006î\"\u0001\u0010î\u0007ï\u000bþú\u000eô\u0001\u0012Õ\u0001ú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006\tøø\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u0006õ\u0006ã$\u0016\u0004\nü\u0012ô\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nÜ(\u0005\b\u0002â$\u0001öÿ\u000f\u0001\u0012Ý\u001a\u0016ÿÔ,\t\u0001\nú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nØ,\t\u0001\n\u0001\u0012â\u0019\u0014îú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010\u000e\u0003\u0006÷\u0001\u0016ôâ(\fö\u0001\u0014\b\u0002ú\u0018îÐ>\tÂ\u0018,\u0006\u0007õÿ\u0004\rü\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0002\u0007ù\u000eø\t\u0002\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ô\u0016÷ç \r\u0004ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\u0001\u0012Ò/\u0001\u0006\u0002\u0002ú\f\tã(úøî\u000bë\u000b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ9ÏöF5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u000f÷\u001cø\u0002ö\u0019ÿ¿Kí\bÌA\u0005ö\n\u0006ü\u0011ô\nÇ5Ñ\rÿ0\u0007Ö\u0001\u0002\u0001\u0002\t0Î\u0005\u00042Ö/Îî\u000e\fóêî\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸ô\ný0\u0003\u0000\u0006".getBytes("ISO-8859-1"), 0, bArr2, 0, 1210);
            $$a = bArr2;
            i2 = 142;
        }
        $$b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008a  */
    /* JADX WARN: Code duplicated, block: B:18:0x008f  */
    public static Object values(char c2, int i2, int i3, int i4, boolean z, String str, Class[] clsArr) throws Throwable {
        Object method;
        int i5;
        int i6;
        Map map = isContinueRetryAfterLimitReached;
        Object obj = map.get(Integer.valueOf(i4));
        if (obj != null) {
            int i7 = $11 + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
            $10 = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 16 / 0;
            }
            return obj;
        }
        Integer numValueOf = Integer.valueOf(i4);
        Object obj2 = WAFConfiguration1;
        try {
            Object[] objArr = {Character.valueOf(c2), Integer.valueOf(i2), Integer.valueOf(i3)};
            byte[] bArr = $$a;
            Class<?> cls = Class.forName($$c(bArr[85], 539, bArr[146]), true, (ClassLoader) maxErrorTokenRefreshDelayMSec);
            String str$$c = $$c(bArr[76], 500, bArr[28]);
            Class cls2 = Character.TYPE;
            Class cls3 = Integer.TYPE;
            Class cls4 = (Class) cls.getMethod(str$$c, cls2, cls3, cls3).invoke(obj2, objArr);
            if (str != null) {
                if (clsArr == null) {
                    int i9 = $11;
                    $10 = (i9 + 45) % 128;
                    if (z) {
                        $10 = (i9 + 71) % 128;
                        method = cls4.getDeclaredField(str);
                    } else {
                        method = cls4.getField(str);
                    }
                } else if (z) {
                    method = cls4.getDeclaredMethod(str, clsArr);
                    int i10 = $11;
                    i5 = i10 & 85;
                    i6 = 85 | i10;
                } else {
                    method = cls4.getMethod(str, clsArr);
                    $11 = ($10 + 21) % 128;
                }
                map.put(numValueOf, method);
                $10 = ($11 + 33) % 128;
                return method;
            }
            int i11 = $10 + 39;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 47 / 0;
                if (z) {
                    method = cls4.getDeclaredConstructor(clsArr);
                } else {
                    method = cls4.getConstructor(clsArr);
                }
            } else if (z) {
                method = cls4.getDeclaredConstructor(clsArr);
            } else {
                method = cls4.getConstructor(clsArr);
            }
            int i13 = $11;
            i5 = i13 ^ 51;
            i6 = (i13 & 51) << 1;
            $10 = (i5 + i6) % 128;
            map.put(numValueOf, method);
            $10 = ($11 + 33) % 128;
            return method;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static Object findFromException(int i2) {
        $11 = ($10 + 57) % 128;
        Map map = isContinueRetryAfterLimitReached;
        int i3 = setTokenCookie;
        Object obj = map.get(Integer.valueOf(((~i2) & i3) | ((~i3) & i2)));
        int i4 = $10;
        $11 = (((i4 | 71) << 1) - (i4 ^ 71)) % 128;
        return obj;
    }

    public static int findFromException(Object obj) throws Throwable {
        int i2 = $11;
        int i3 = (i2 & 55) + (i2 | 55);
        int i4 = i3 % 128;
        $10 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        Object obj2 = WAFConfiguration1;
        $11 = (i4 + 77) % 128;
        try {
            byte[] bArr = $$a;
            return ((Integer) Class.forName($$c(bArr[85], 539, bArr[146]), true, (ClassLoader) maxErrorTokenRefreshDelayMSec).getMethod($$c(bArr[95], bArr[7], bArr[351]), Object.class).invoke(obj2, obj)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void values(Object obj) {
        $10 = ($11 + 73) % 128;
    }
}
