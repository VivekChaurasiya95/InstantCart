package com.amazonaws.waf.mobilesdk.b;

import android.content.Context;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.io.IOException;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class WAFToken implements getMetricName {
    private static int findFromException = 1;
    private static int valueOf;
    private Context e1;

    public WAFToken(Context context) {
        this.e1 = context;
    }

    public static /* synthetic */ Object findFromException(int i2, int i3, int i4, Object[] objArr, int i5, int i6, int i7) {
        int i8 = ~(i7 | i6 | i2);
        int i9 = ~i6;
        int i10 = (~(i9 | i2)) | (~((~i2) | i7));
        int i11 = (~(i2 | (~i7))) | i9;
        int i12 = (1743660113 * i4) + ((-2044576983) * i3) + i7 + i6 + i5;
        int i13 = i12 * i12;
        int i14 = ((-1081737216) * i13) + ((-299892736) * i4) + (689963008 * i3) + (606076928 * i5) + ((-441125413) * i11) + (441125413 * i10) + (i8 * 441125413) + (164951516 * i6) + ((1047202342 * i7) - 713031680);
        int i15 = i10 * (-441);
        int i16 = i11 * 441;
        int i17 = i5 * 2048728315;
        int i18 = i3 * 2142076211;
        int i19 = i4 * (-1448904853);
        int i20 = i13 * 1885470720;
        int i21 = i20 + i19 + i18 + i17 + i16 + i15 + (i8 * (-441)) + (i6 * 2048728756) + ((i7 * 2048727874) - 782056376);
        switch ((i21 * i21 * (-1618345984)) + i14) {
            case 1:
                final WAFToken wAFToken = (WAFToken) objArr[0];
                HashMap map = new HashMap();
                final int i22 = 0;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getTokenRefreshDelaySec, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i23 = i22;
                        WAFToken wAFToken2 = this.b;
                        switch (i23) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i23 = 2;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.builder, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i24 = i23;
                        WAFToken wAFToken2 = this.b;
                        switch (i24) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i24 = 3;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getApplicationIntegrationURL, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i25 = i24;
                        WAFToken wAFToken2 = this.b;
                        switch (i25) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i25 = 4;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFConfiguration, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i26 = i25;
                        WAFToken wAFToken2 = this.b;
                        switch (i26) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i26 = 5;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getMaxErrorTokenRefreshDelayMSec, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i27 = i26;
                        WAFToken wAFToken2 = this.b;
                        switch (i27) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i27 = 6;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getMaxRetryCount, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i28 = i27;
                        WAFToken wAFToken2 = this.b;
                        switch (i28) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i28 = 7;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getDomainName, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i29 = i28;
                        WAFToken wAFToken2 = this.b;
                        switch (i29) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i29 = 8;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getApplicationIntegrationURLObject, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i29;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i30 = 9;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.isBackgroundRefreshEnabled, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i30;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i31 = 10;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.isSetTokenCookie, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i31;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i32 = 11;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getDeviceIdProvider, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i32;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i33 = 12;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getCookieDomain, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i33;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i34 = 13;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.isContinueRetryAfterLimitReached, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i34;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i35 = 14;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.getTokenCookiePath, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i35;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i36 = 15;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFConfiguration1, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i36;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i37 = 16;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.maxErrorTokenRefreshDelayMSec, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i37;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i38 = 17;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFConfigurationBuild, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i38;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i39 = 18;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.applicationIntegrationURL, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i39;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i40 = 19;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.tokenRefreshDelaySec, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i40;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                final int i41 = 1;
                map.put(com.amazonaws.waf.mobilesdk.c.SDKError.values.WAFConfigurationApplicationIntegrationURL, new e1(wAFToken) { // from class: com.amazonaws.waf.mobilesdk.b.a
                    public final /* synthetic */ WAFToken b;

                    {
                        this.b = wAFToken;
                    }

                    @Override // com.amazonaws.waf.mobilesdk.b.e1
                    public final com.amazonaws.waf.mobilesdk.c.findFromException get() {
                        int i210 = i41;
                        WAFToken wAFToken2 = this.b;
                        switch (i210) {
                            case 0:
                                return wAFToken2.values();
                            case 1:
                                return wAFToken2.isContinueRetryAfterLimitReached();
                            case 2:
                                return wAFToken2.SDKError();
                            case 3:
                                return wAFToken2.valueOf();
                            case 4:
                                return wAFToken2.e1();
                            case 5:
                                return wAFToken2.findFromException();
                            case 6:
                                return wAFToken2.getMetricName();
                            case 7:
                                return wAFToken2.getValue();
                            case 8:
                                return wAFToken2.WAFToken();
                            case 9:
                                return wAFToken2.getMaxErrorTokenRefreshDelayMSec();
                            case 10:
                                return wAFToken2.getApplicationIntegrationURL();
                            case 11:
                                return wAFToken2.getTokenRefreshDelaySec();
                            case 12:
                                return wAFToken2.builder();
                            case 13:
                                return wAFToken2.WAFConfiguration();
                            case 14:
                                return wAFToken2.isBackgroundRefreshEnabled();
                            case 15:
                                return wAFToken2.getDomainName();
                            case 16:
                                return wAFToken2.getMaxRetryCount();
                            case 17:
                                return wAFToken2.getApplicationIntegrationURLObject();
                            case 18:
                                return wAFToken2.isSetTokenCookie();
                            default:
                                return wAFToken2.WAFConfiguration1();
                        }
                    }
                });
                int i42 = findFromException;
                valueOf = ((i42 ^ 3) + ((i42 & 3) << 1)) % 128;
                return map;
            case 2:
                return valueOf(objArr);
            case 3:
                return values(objArr);
            case 4:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i43 = findFromException;
                int i44 = i43 ^ 67;
                int i45 = (i43 & 67) << 1;
                valueOf = ((i44 & i45) + (i45 | i44)) % 128;
                return findfromexception;
            case 5:
                return e1(objArr);
            case 6:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception2 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i46 = valueOf;
                findFromException = (((i46 & (-104)) | ((~i46) & PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE)) + ((103 & i46) << 1)) % 128;
                return findfromexception2;
            case 7:
                return findFromException(objArr);
            case 8:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception3 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i47 = valueOf;
                int i48 = i47 ^ 9;
                int i49 = -(-((i47 & 9) << 1));
                findFromException = ((i48 ^ i49) + ((i49 & i48) << 1)) % 128;
                return findfromexception3;
            case 9:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception4 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i50 = findFromException;
                int i51 = i50 ^ 47;
                int i52 = ((i50 & 47) | i51) << 1;
                int i53 = -i51;
                valueOf = ((i52 ^ i53) + ((i52 & i53) << 1)) % 128;
                return findfromexception4;
            case 10:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception5 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i54 = valueOf;
                findFromException = (((i54 ^ 124) + ((i54 & 124) << 1)) - 1) % 128;
                return findfromexception5;
            case 11:
                return getValue(objArr);
            case 12:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception6 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i55 = valueOf;
                int i56 = ((i55 ^ 85) | (i55 & 85)) << 1;
                int i57 = -(((~i55) & 85) | (i55 & (-86)));
                findFromException = (((i56 | i57) << 1) - (i57 ^ i56)) % 128;
                return findfromexception6;
            case 13:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception7 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i58 = findFromException;
                int i59 = i58 ^ PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE;
                int i60 = i58 & PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE;
                valueOf = ((((i59 | i60) << 1) - (~(-((103 | i58) & (~i60))))) - 1) % 128;
                return findfromexception7;
            case 14:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception8 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i61 = valueOf;
                findFromException = ((i61 ^ 125) + ((i61 & 125) << 1)) % 128;
                return findfromexception8;
            case 15:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception9 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i62 = findFromException;
                int i63 = i62 & 1;
                int i64 = (i62 | 1) & (~i63);
                int i65 = -(-(i63 << 1));
                valueOf = ((i64 & i65) + (i64 | i65)) % 128;
                return findfromexception9;
            case 16:
                return toString(objArr);
            case 17:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception10 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i66 = findFromException;
                valueOf = (((i66 | 93) << 1) - (i66 ^ 93)) % 128;
                return findfromexception10;
            case 18:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception11 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i67 = findFromException;
                int i68 = (i67 | 43) << 1;
                int i69 = -(i67 ^ 43);
                valueOf = ((i68 & i69) + (i69 | i68)) % 128;
                return findfromexception11;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                com.amazonaws.waf.mobilesdk.c.findFromException findfromexception12 = new com.amazonaws.waf.mobilesdk.c.findFromException("");
                int i70 = valueOf;
                int i71 = i70 & 51;
                findFromException = ((((i70 ^ 51) | i71) << 1) - ((i70 | 51) & (~i71))) % 128;
                return findfromexception12;
            case 20:
                return isTokenNullOrEmpty(objArr);
            default:
                return SDKError(objArr);
        }
    }

    private static /* synthetic */ Object getValue(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = (i2 & (-100)) | ((~i2) & 99);
        int i4 = (i2 & 99) << 1;
        int i5 = (i3 & i4) + (i4 | i3);
        valueOf = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return findfromexception;
    }

    private static /* synthetic */ Object toString(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = valueOf + 109;
        findFromException = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return findfromexception;
    }

    private static /* synthetic */ Object valueOf(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = valueOf;
        int i3 = i2 & 117;
        int i4 = (i2 ^ 117) | i3;
        int i5 = (i3 ^ i4) + ((i4 & i3) << 1);
        findFromException = i5 % 128;
        if (i5 % 2 != 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object values(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = i2 & 119;
        int i4 = (i3 - (~(-(-((i2 ^ 119) | i3))))) - 1;
        valueOf = i4 % 128;
        if (i4 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException SDKError() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 29251660, -29251655);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException WAFConfiguration() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -2134727137, 2134727153);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException WAFConfiguration1() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 463184276, -463184261);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException WAFToken() throws Exception {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 122537781, -122537768);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException builder() throws IOException {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1635871915, 1635871924);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException e1() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -594722387, 594722406);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getApplicationIntegrationURL() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1999154271, 1999154282);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getApplicationIntegrationURLObject() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1856450954, 1856450957);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getDomainName() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 1318142961, -1318142944);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getMaxErrorTokenRefreshDelayMSec() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1928275958, 1928275962);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getMaxRetryCount() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 1006293627, -1006293609);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getMetricName() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1460905476, 1460905478);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getTokenRefreshDelaySec() throws IOException {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1031116732, 1031116738);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException isBackgroundRefreshEnabled() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 418495308, -418495294);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException isContinueRetryAfterLimitReached() throws SocketException {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 115662421, -115662411);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException isSetTokenCookie() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1656770045, 1656770053);
    }

    @Override // com.amazonaws.waf.mobilesdk.b.getMetricName
    public final Map<com.amazonaws.waf.mobilesdk.c.SDKError.values, e1<com.amazonaws.waf.mobilesdk.c.findFromException>> isTokenNullOrEmpty() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (Map) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -142967050, 142967051);
    }

    private static /* synthetic */ Object SDKError(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException + 110;
        int i3 = (i2 ^ (-1)) + (i2 << 1);
        valueOf = i3 % 128;
        if (i3 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object e1(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = ((i2 & 126) + (i2 | 126)) - 1;
        valueOf = i3 % 128;
        if (i3 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    private static /* synthetic */ Object isTokenNullOrEmpty(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = findFromException;
        int i3 = (i2 & 23) + (i2 | 23);
        valueOf = i3 % 128;
        if (i3 % 2 == 0) {
            return findfromexception;
        }
        throw null;
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException valueOf() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, 2100587624, -2100587612);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException values() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1902870580, 1902870587);
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException getValue() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1130051857, 1130051877);
    }

    private static /* synthetic */ Object findFromException(Object[] objArr) {
        com.amazonaws.waf.mobilesdk.c.findFromException findfromexception = new com.amazonaws.waf.mobilesdk.c.findFromException("");
        int i2 = valueOf + PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE;
        findFromException = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return findfromexception;
    }

    public final com.amazonaws.waf.mobilesdk.c.findFromException findFromException() {
        int iSDKError = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        int iSDKError2 = com.amazonaws.waf.mobilesdk.d.SDKError.SDKError();
        return (com.amazonaws.waf.mobilesdk.c.findFromException) findFromException(iSDKError, com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), com.amazonaws.waf.mobilesdk.d.SDKError.SDKError(), new Object[]{this}, iSDKError2, -1393381725, 1393381725);
    }
}
