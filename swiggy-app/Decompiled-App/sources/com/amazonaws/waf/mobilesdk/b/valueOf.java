package com.amazonaws.waf.mobilesdk.b;

import android.content.Context;
import com.amazonaws.waf.mobilesdk.publicmodel.toString;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class valueOf implements getMetricName {
    private static int SDKError = 1;
    private static int valueOf;
    private Context findFromException;

    public valueOf(Context context) {
        this.findFromException = context;
    }

    public static /* synthetic */ Object e1(int i2, Object[] objArr, int i3, int i4, int i5, int i6, int i7) {
        int i8 = ~i6;
        int i9 = ~i4;
        int i10 = ~i3;
        int i11 = (~(i8 | i9 | i10)) | (~(i6 | i4));
        int i12 = ~(i3 | i4);
        int i13 = i11 | i12;
        int i14 = ~(i8 | i4);
        int i15 = i12 | i8 | (~(i9 | i10));
        int i16 = (-88080384) * i2;
        int i17 = (1735201104 * i5) + (1349231875 * i7) + i6 + i4 + i2;
        int i18 = i17 * i17;
        int i19 = (1272971264 * i18) + (469762048 * i5) + ((-1337982976) * i7) + i16 + ((-325430244) * i15) + (325430244 * i14) + (i13 * 325430244) + (237349861 * i4) + ((-413510627) * i6) + 1558183936;
        int i20 = i14 * (-836);
        int i21 = i15 * 836;
        int i22 = i2 * 236313959;
        int i23 = i7 * (-66979019);
        int i24 = i5 * (-1872492752);
        int i25 = i18 * (-417333248);
        int i26 = i25 + i24 + i23 + i22 + i21 + i20 + (i13 * (-836)) + (i4 * 236313123) + ((i6 * 236314795) - 374860141);
        switch ((i26 * i26 * 639631360) + i19) {
            case 1:
                final valueOf valueof = (valueOf) objArr[0];
                HashMap map = new HashMap();
                final int i27 = 0;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.maxRetryCount, new e1(valueof) { // from class: com.amazonaws.waf.mobilesdk.b.d
                    public final /* synthetic */ valueOf b;

                    {
                        this.b = valueof;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i28 = i27;
                        valueOf valueof2 = this.b;
                        switch (i28) {
                            case 0:
                                return valueof2.values();
                            case 1:
                                return valueof2.SDKError();
                            case 2:
                                return valueof2.valueOf();
                            case 3:
                                return valueof2.findFromException();
                            case 4:
                                return valueof2.getValue();
                            default:
                                return valueof2.e1();
                        }
                    }
                });
                final int i28 = 1;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.setTokenCookie, new e1(valueof) { // from class: com.amazonaws.waf.mobilesdk.b.d
                    public final /* synthetic */ valueOf b;

                    {
                        this.b = valueof;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i29 = i28;
                        valueOf valueof2 = this.b;
                        switch (i29) {
                            case 0:
                                return valueof2.values();
                            case 1:
                                return valueof2.SDKError();
                            case 2:
                                return valueof2.valueOf();
                            case 3:
                                return valueof2.findFromException();
                            case 4:
                                return valueof2.getValue();
                            default:
                                return valueof2.e1();
                        }
                    }
                });
                final int i29 = 2;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.continueRetryAfterLimitReached, new e1(valueof) { // from class: com.amazonaws.waf.mobilesdk.b.d
                    public final /* synthetic */ valueOf b;

                    {
                        this.b = valueof;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i29;
                        valueOf valueof2 = this.b;
                        switch (i210) {
                            case 0:
                                return valueof2.values();
                            case 1:
                                return valueof2.SDKError();
                            case 2:
                                return valueof2.valueOf();
                            case 3:
                                return valueof2.findFromException();
                            case 4:
                                return valueof2.getValue();
                            default:
                                return valueof2.e1();
                        }
                    }
                });
                final int i30 = 3;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.tokenCookiePath, new e1(valueof) { // from class: com.amazonaws.waf.mobilesdk.b.d
                    public final /* synthetic */ valueOf b;

                    {
                        this.b = valueof;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i30;
                        valueOf valueof2 = this.b;
                        switch (i210) {
                            case 0:
                                return valueof2.values();
                            case 1:
                                return valueof2.SDKError();
                            case 2:
                                return valueof2.valueOf();
                            case 3:
                                return valueof2.findFromException();
                            case 4:
                                return valueof2.getValue();
                            default:
                                return valueof2.e1();
                        }
                    }
                });
                final int i31 = 4;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.backgroundRefreshEnabled, new e1(valueof) { // from class: com.amazonaws.waf.mobilesdk.b.d
                    public final /* synthetic */ valueOf b;

                    {
                        this.b = valueof;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i31;
                        valueOf valueof2 = this.b;
                        switch (i210) {
                            case 0:
                                return valueof2.values();
                            case 1:
                                return valueof2.SDKError();
                            case 2:
                                return valueof2.valueOf();
                            case 3:
                                return valueof2.findFromException();
                            case 4:
                                return valueof2.getValue();
                            default:
                                return valueof2.e1();
                        }
                    }
                });
                final int i32 = 5;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.deviceIdProvider, new e1(valueof) { // from class: com.amazonaws.waf.mobilesdk.b.d
                    public final /* synthetic */ valueOf b;

                    {
                        this.b = valueof;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i32;
                        valueOf valueof2 = this.b;
                        switch (i210) {
                            case 0:
                                return valueof2.values();
                            case 1:
                                return valueof2.SDKError();
                            case 2:
                                return valueof2.valueOf();
                            case 3:
                                return valueof2.findFromException();
                            case 4:
                                return valueof2.getValue();
                            default:
                                return valueof2.e1();
                        }
                    }
                });
                valueOf = (SDKError + 21) % 128;
                return map;
            case 2:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i33 = SDKError;
                int i34 = i33 & 65;
                int i35 = -(-((i33 ^ 65) | i34));
                valueOf = (((i34 | i35) << 1) - (i35 ^ i34)) % 128;
                return findfromexception;
            case 3:
                return values(objArr);
            case 4:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception2 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i36 = valueOf;
                int i37 = i36 ^ 83;
                int i38 = (i36 & 83) << 1;
                SDKError = ((i37 & i38) + (i38 | i37)) % 128;
                return findfromexception2;
            case 5:
                return findFromException(objArr);
            case 6:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception3 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                SDKError = (valueOf + 117) % 128;
                return findfromexception3;
            default:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception4 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i39 = SDKError;
                int i40 = i39 & 55;
                valueOf = ((((i39 | 55) & (~i40)) - (~(-(-(i40 << 1))))) - 1) % 128;
                return findfromexception4;
        }
    }

    private static /* synthetic */ Object values(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = SDKError;
        int i3 = (i2 & (-44)) | ((~i2) & 43);
        int i4 = (i2 & 43) << 1;
        int i5 = (i3 & i4) + (i4 | i3);
        valueOf = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return findfromexception;
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException SDKError() {
        int iFindFromException = toString.findFromException();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) e1(toString.findFromException(), new Object[]{this}, iFindFromException, 1381523652, toString.findFromException(), -1381523647, toString.findFromException());
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException findFromException() {
        int iFindFromException = toString.findFromException();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) e1(toString.findFromException(), new Object[]{this}, iFindFromException, 1501647573, toString.findFromException(), -1501647573, toString.findFromException());
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getValue() {
        int iFindFromException = toString.findFromException();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) e1(toString.findFromException(), new Object[]{this}, iFindFromException, 475958197, toString.findFromException(), -475958191, toString.findFromException());
    }

    @Override // com.amazonaws.waf.mobilesdk.b.getMetricName
    public final Map<com.amazonaws.waf.mobilesdk.c.SDKError.values, e1<com.amazonaws.waf.mobilesdk.c.findFromException>> isTokenNullOrEmpty() {
        int iFindFromException = toString.findFromException();
        return (Map) e1(toString.findFromException(), new Object[]{this}, iFindFromException, 799198489, toString.findFromException(), -799198488, toString.findFromException());
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException valueOf() throws com.amazonaws.waf.mobilesdk.d.e1 {
        int iFindFromException = toString.findFromException();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) e1(toString.findFromException(), new Object[]{this}, iFindFromException, -57426350, toString.findFromException(), 57426354, toString.findFromException());
    }

    private static /* synthetic */ Object findFromException(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = valueOf + 62;
        int i3 = (i2 ^ (-1)) + (i2 << 1);
        SDKError = i3 % 128;
        if (i3 % 2 != 0) {
            return findfromexception;
        }
        throw null;
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException values() {
        int iFindFromException = toString.findFromException();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) e1(toString.findFromException(), new Object[]{this}, iFindFromException, -1914261474, toString.findFromException(), 1914261476, toString.findFromException());
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException e1() {
        int iFindFromException = toString.findFromException();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) e1(toString.findFromException(), new Object[]{this}, iFindFromException, -1116016351, toString.findFromException(), 1116016354, toString.findFromException());
    }
}
