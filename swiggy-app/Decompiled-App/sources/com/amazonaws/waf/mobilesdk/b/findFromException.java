package com.amazonaws.waf.mobilesdk.b;

import android.content.Context;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class findFromException implements getMetricName {
    private static int findFromException = 1;
    private static int valueOf;
    private Context e1;

    public findFromException(Context context) {
        this.e1 = context;
    }

    private static /* synthetic */ Object WAFConfiguration(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = valueOf;
        int i3 = i2 & PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
        int i4 = (i2 ^ PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE) | i3;
        int i5 = (i3 ^ i4) + ((i4 & i3) << 1);
        findFromException = i5 % 128;
        if (i5 % 2 != 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object e1(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = ((i2 | 55) << 1) - (((~i2) & 55) | (i2 & (-56)));
        valueOf = i3 % 128;
        if (i3 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object findFromException(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = valueOf;
        int i3 = i2 ^ 71;
        int i4 = (((i2 & 71) | i3) << 1) - i3;
        findFromException = i4 % 128;
        if (i4 % 2 != 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object getValue(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = (i2 ^ 93) + ((i2 & 93) << 1);
        valueOf = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 39 / 0;
        }
        return findfromexception;
    }

    private static /* synthetic */ Object isTokenNullOrEmpty(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = i2 & 69;
        int i4 = ((((i2 ^ 69) | i3) << 1) - (~(-((i2 | 69) & (~i3))))) - 1;
        valueOf = i4 % 128;
        if (i4 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object toString(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException + 78;
        int i3 = (i2 ^ (-1)) + (i2 << 1);
        valueOf = i3 % 128;
        if (i3 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object valueOf(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = i2 & 75;
        int i4 = (i2 | 75) & (~i3);
        int i5 = i3 << 1;
        int i6 = (i4 & i5) + (i4 | i5);
        valueOf = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 90 / 0;
        }
        return findfromexception;
    }

    public static /* synthetic */ Object values(int i2, int i3, int i4, int i5, int i6, int i7, Object[] objArr) {
        int i8 = ~((~i4) | i5);
        int i9 = ~((~i2) | i5);
        int i10 = i8 | i9;
        int i11 = i9 | (~((~i5) | i4)) | i8;
        int i12 = (2073254503 * i6) + ((-1814252664) * i7) + i5 + i4 + i3;
        int i13 = i12 * i12;
        int i14 = ((-1053032448) * i13) + ((-1368915968) * i6) + ((-1631584256) * i7) + ((-1386741760) * i3) + ((-1162804602) * i11) + (1162804602 * i8) + (i10 * 1162804602) + (1745420935 * i4) + ((-223937157) * i5) + 1943797760;
        int i15 = i8 * (-594);
        int i16 = i11 * 594;
        int i17 = i3 * (-1919121629);
        int i18 = i7 * (-390511720);
        int i19 = i6 * 1804971285;
        int i20 = i13 * 255066112;
        int i21 = i20 + i19 + i18 + i17 + i16 + i15 + (i10 * (-594)) + (i4 * (-1919121035)) + (i5 * (-1919122223)) + 1408767311;
        switch ((i21 * i21 * 379846656) + i14) {
            case 1:
                return values(objArr);
            case 2:
                return valueOf(objArr);
            case 3:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i22 = findFromException;
                int i23 = ((i22 | 126) << 1) - (i22 ^ 126);
                valueOf = ((i23 ^ (-1)) + (i23 << 1)) % 128;
                return findfromexception;
            case 4:
                return SDKError(objArr);
            case 5:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception2 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i24 = valueOf;
                int i25 = (i24 | 115) << 1;
                int i26 = -(i24 ^ 115);
                findFromException = ((i25 ^ i26) + ((i26 & i25) << 1)) % 128;
                return findfromexception2;
            case 6:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception3 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                findFromException = (valueOf + 125) % 128;
                return findfromexception3;
            case 7:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception4 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                valueOf = (findFromException + 77) % 128;
                return findfromexception4;
            case 8:
                return e1(objArr);
            case 9:
                return findFromException(objArr);
            case 10:
                return isTokenNullOrEmpty(objArr);
            case 11:
                return toString(objArr);
            case 12:
                return getMetricName(objArr);
            case 13:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception5 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i27 = valueOf;
                int i28 = i27 & 87;
                int i29 = (i27 ^ 87) | i28;
                findFromException = ((i28 ^ i29) + ((i29 & i28) << 1)) % 128;
                return findfromexception5;
            case 14:
                return WAFToken(objArr);
            case 15:
                return getValue(objArr);
            case 16:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception6 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i30 = valueOf;
                findFromException = ((-2) - (((i30 & 38) + (i30 | 38)) ^ (-1))) % 128;
                return findfromexception6;
            case 17:
                return WAFConfiguration(objArr);
            case 18:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception7 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i31 = valueOf;
                findFromException = ((((i31 ^ 7) | (i31 & 7)) << 1) - (((~i31) & 7) | (i31 & (-8)))) % 128;
                return findfromexception7;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception8 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i32 = valueOf;
                int i33 = i32 & 81;
                int i34 = i32 | 81;
                findFromException = (((i33 | i34) << 1) - (i34 ^ i33)) % 128;
                return findfromexception8;
            case 20:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception9 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i35 = findFromException;
                valueOf = (((((i35 ^ PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) | (i35 & PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE)) << 1) - (~(-(((~i35) & PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE) | (i35 & (-106)))))) - 1) % 128;
                return findfromexception9;
            default:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception10 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                valueOf = ((-2) - ((findFromException + 118) ^ (-1))) % 128;
                return findfromexception10;
        }
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException SDKError() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 679615335, -679615326, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException WAFToken() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 1161595046, -1161595041, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException builder() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -1924215169, 1924215179, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getApplicationIntegrationURL() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 805977215, -805977199, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getApplicationIntegrationURLObject() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 1288665620, -1288665603, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getDomainName() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -1242892954, 1242892961, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getMaxErrorTokenRefreshDelayMSec() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -1537604487, 1537604495, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getMaxRetryCount() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 801569161, -801569146, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getMetricName() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 488133630, -488133626, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getTokenCookiePath() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -1774716529, 1774716531, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getTokenRefreshDelaySec() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 1186132257, -1186132244, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException isBackgroundRefreshEnabled() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -1825005507, 1825005510, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException isContinueRetryAfterLimitReached() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 1523313122, -1523313104, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException isSetTokenCookie() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -1925366683, 1925366702, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    private static /* synthetic */ Object SDKError(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = (-2) - ((findFromException + 90) ^ (-1));
        valueOf = i2 % 128;
        if (i2 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object WAFToken(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = ((i2 | 125) << 1) - (i2 ^ 125);
        valueOf = i3 % 128;
        if (i3 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object getMetricName(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = valueOf;
        int i3 = i2 & 89;
        int i4 = i3 + ((i2 ^ 89) | i3);
        findFromException = i4 % 128;
        if (i4 % 2 != 0) {
            return findfromexception;
        }
        throw null;
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException findFromException() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 734681393, -734681387, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getValue() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 2050585397, -2050585385, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException WAFConfiguration() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 1714819281, -1714819267, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException e1() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -1866872153, 1866872153, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException valueOf() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, -411200397, 411200417, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    @Override // com.amazonaws.waf.mobilesdk.b.getMetricName
    public final Map<com.amazonaws.waf.mobilesdk.c.SDKError.values, e1<com.amazonaws.waf.mobilesdk.c.findFromException>> isTokenNullOrEmpty() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (Map) values(iE1, iE2, -1712762662, 1712762663, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }

    private static /* synthetic */ Object values(Object[] objArr) {
        final findFromException findfromexception = (findFromException) objArr[0];
        HashMap map = new HashMap();
        final int i2 = 0;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFConfigurationDomainName, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i3 = i2;
                findFromException findfromexception2 = this.b;
                switch (i3) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i3 = 2;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.build, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i4 = i3;
                findFromException findfromexception2 = this.b;
                switch (i4) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i4 = 3;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFConfigurationWAFConfigurationBuilder, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i5 = i4;
                findFromException findfromexception2 = this.b;
                switch (i5) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i5 = 4;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.domainName, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i6 = i5;
                findFromException findfromexception2 = this.b;
                switch (i6) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i6 = 5;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.storeTokenInCookieStorage, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i7 = i6;
                findFromException findfromexception2 = this.b;
                switch (i7) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i7 = 6;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.setTokenRefreshObserver, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i8 = i7;
                findFromException findfromexception2 = this.b;
                switch (i8) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i8 = 7;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.loadTokenIntoProvider, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i9 = i8;
                findFromException findfromexception2 = this.b;
                switch (i9) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i9 = 8;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getToken, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i10 = i9;
                findFromException findfromexception2 = this.b;
                switch (i10) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i10 = 9;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFTokenProvider, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i11 = i10;
                findFromException findfromexception2 = this.b;
                switch (i11) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i11 = 10;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.onRefreshEnd, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i12 = i11;
                findFromException findfromexception2 = this.b;
                switch (i12) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i12 = 11;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.shutdown, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i13 = i12;
                findFromException findfromexception2 = this.b;
                switch (i13) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i13 = 12;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.onTokenReady, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i14 = i13;
                findFromException findfromexception2 = this.b;
                switch (i14) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i14 = 13;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFTokenRefreshObserver, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i15 = i14;
                findFromException findfromexception2 = this.b;
                switch (i15) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i15 = 14;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.onRefreshStart, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i16 = i15;
                findFromException findfromexception2 = this.b;
                switch (i16) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i16 = 15;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.onRefreshFailed, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i17 = i16;
                findFromException findfromexception2 = this.b;
                switch (i17) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i17 = 16;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.onChallengeAcquired, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i18 = i17;
                findFromException findfromexception2 = this.b;
                switch (i18) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i18 = 17;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFTokenResultCallback, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i19 = i18;
                findFromException findfromexception2 = this.b;
                switch (i19) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i19 = 18;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.onChallengeSolved, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i110 = i19;
                findFromException findfromexception2 = this.b;
                switch (i110) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i20 = 19;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.onChallengeVerified, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i110 = i20;
                findFromException findfromexception2 = this.b;
                switch (i110) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        final int i21 = 1;
        map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.hashCode, new e1(findfromexception) { // from class: com.amazonaws.waf.mobilesdk.b.b
            public final /* synthetic */ findFromException b;

            {
                this.b = findfromexception;
            }

            @Override // com.amazonaws.waf.mobilesdk.b.e1
            public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                int i110 = i21;
                findFromException findfromexception2 = this.b;
                switch (i110) {
                    case 0:
                        return findfromexception2.findFromException();
                    case 1:
                        return findfromexception2.getTokenCookiePath();
                    case 2:
                        return findfromexception2.e1();
                    case 3:
                        return findfromexception2.SDKError();
                    case 4:
                        return findfromexception2.valueOf();
                    case 5:
                        return findfromexception2.values();
                    case 6:
                        return findfromexception2.getMetricName();
                    case 7:
                        return findfromexception2.WAFToken();
                    case 8:
                        return findfromexception2.getValue();
                    case 9:
                        return findfromexception2.WAFConfiguration();
                    case 10:
                        return findfromexception2.builder();
                    case 11:
                        return findfromexception2.getMaxErrorTokenRefreshDelayMSec();
                    case 12:
                        return findfromexception2.getApplicationIntegrationURL();
                    case 13:
                        return findfromexception2.getTokenRefreshDelaySec();
                    case 14:
                        return findfromexception2.getDomainName();
                    case 15:
                        return findfromexception2.getApplicationIntegrationURLObject();
                    case 16:
                        return findfromexception2.isSetTokenCookie();
                    case 17:
                        return findfromexception2.getMaxRetryCount();
                    case 18:
                        return findfromexception2.isBackgroundRefreshEnabled();
                    default:
                        return findfromexception2.isContinueRetryAfterLimitReached();
                }
            }
        });
        int i22 = findFromException;
        int i23 = ((i22 | 5) << 1) - (i22 ^ 5);
        valueOf = i23 % 128;
        if (i23 % 2 == 0) {
            return map;
        }
        throw null;
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException values() {
        int iE1 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE2 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        int iE3 = com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) values(iE1, iE2, 1960002883, -1960002872, com.amazonaws.waf.mobilesdk.publicmodel.WAFToken.e1(), iE3, new Object[]{this});
    }
}
