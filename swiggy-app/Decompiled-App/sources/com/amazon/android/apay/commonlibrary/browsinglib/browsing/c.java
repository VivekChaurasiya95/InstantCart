package com.amazon.android.apay.commonlibrary.browsinglib.browsing;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import androidx.work.impl.model.p;
import com.amazon.android.apay.commonlibrary.browsinglib.model.BrowsingRequest;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import com.appsflyer.internal.k;
import com.moengage.core.config.k1;
import com.moengage.core.config.l0;
import com.moengage.core.config.w;
import com.moengage.core.i;
import com.moengage.core.internal.initialisation.f;
import com.moengage.core.internal.model.initialisation.InitialisationConfigDataType;
import com.moengage.core.model.environment.MoEngageEnvironment;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14618a;

    public c(Context context) {
        context.getClass();
        this.f14618a = context;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    public static w b(Resources resources) {
        Locale locale;
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        MoEngageEnvironment moEngageEnvironment;
        InitialisationConfigDataType initialisationConfigDataType = InitialisationConfigDataType.STRING;
        int i2 = i.com_moengage_core_environment;
        Object objG = "DEFAULT";
        try {
            switch (f.f24146a[initialisationConfigDataType.ordinal()]) {
                case 1:
                    objG = k.g(i2, resources);
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                case 2:
                    objG = Integer.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                case 3:
                    objG = Long.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                case 4:
                    objG = Boolean.valueOf(resources.getBoolean(i2));
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                case 5:
                    objG = com.google.android.gms.internal.ads.a.l(i2, resources);
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                case 6:
                    objG = k.o(i2, resources);
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                case 7:
                    resources.getDrawable(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                case 8:
                    resources.getColor(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    locale = Locale.ROOT;
                    lowerCase = ((String) objG).toLowerCase(locale);
                    lowerCase.getClass();
                    lowerCase2 = "LIVE".toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        moEngageEnvironment = MoEngageEnvironment.LIVE;
                    } else {
                        lowerCase3 = "TEST".toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            moEngageEnvironment = MoEngageEnvironment.TEST;
                        } else {
                            moEngageEnvironment = MoEngageEnvironment.DEFAULT;
                        }
                    }
                    return new w(moEngageEnvironment);
                default:
                    p.j();
                    return null;
            }
        } catch (Resources.NotFoundException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:101:0x0253  */
    /* JADX WARN: Code duplicated, block: B:102:0x025c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0262  */
    /* JADX WARN: Code duplicated, block: B:106:0x026f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0273  */
    /* JADX WARN: Code duplicated, block: B:110:0x0277  */
    /* JADX WARN: Code duplicated, block: B:112:0x027b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126 A[Catch: NotFoundException -> 0x0158, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0158, blocks: (B:52:0x011e, B:53:0x0126), top: B:126:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0133  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Code duplicated, block: B:58:0x0141  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    /* JADX WARN: Code duplicated, block: B:62:0x015a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:66:0x0175 A[Catch: NotFoundException -> 0x01af, TRY_ENTER, TryCatch #6 {NotFoundException -> 0x01af, blocks: (B:66:0x0175, B:67:0x017d), top: B:144:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x017d A[Catch: NotFoundException -> 0x01af, TRY_LEAVE, TryCatch #6 {NotFoundException -> 0x01af, blocks: (B:66:0x0175, B:67:0x017d), top: B:144:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0185  */
    /* JADX WARN: Code duplicated, block: B:70:0x018a  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0198  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d1 A[Catch: NotFoundException -> 0x020b, TRY_ENTER, TryCatch #3 {NotFoundException -> 0x020b, blocks: (B:80:0x01d1, B:81:0x01d9), top: B:135:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d9 A[Catch: NotFoundException -> 0x020b, TRY_LEAVE, TryCatch #3 {NotFoundException -> 0x020b, blocks: (B:80:0x01d1, B:81:0x01d9), top: B:135:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0207  */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0222  */
    /* JADX WARN: Code duplicated, block: B:94:0x0226 A[Catch: NotFoundException -> 0x0260, TRY_ENTER, TryCatch #4 {NotFoundException -> 0x0260, blocks: (B:94:0x0226, B:95:0x022e), top: B:138:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:95:0x022e A[Catch: NotFoundException -> 0x0260, TRY_LEAVE, TryCatch #4 {NotFoundException -> 0x0260, blocks: (B:94:0x0226, B:95:0x022e), top: B:138:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0236  */
    /* JADX WARN: Code duplicated, block: B:98:0x023b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0240  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:108:0x0273
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static com.moengage.core.config.f0 d(android.content.res.Resources r10) {
        /*
            Method dump skipped, instruction units count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.android.apay.commonlibrary.browsinglib.browsing.c.d(android.content.res.Resources):com.moengage.core.config.f0");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    public static l0 e(Resources resources) {
        InitialisationConfigDataType initialisationConfigDataType = InitialisationConfigDataType.STRING;
        int i2 = i.com_moengage_core_project_id;
        Object objG = "";
        try {
            switch (f.f24146a[initialisationConfigDataType.ordinal()]) {
                case 1:
                    objG = k.g(i2, resources);
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 2:
                    objG = Integer.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 3:
                    objG = Long.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 4:
                    objG = Boolean.valueOf(resources.getBoolean(i2));
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 5:
                    objG = com.google.android.gms.internal.ads.a.l(i2, resources);
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 6:
                    objG = k.o(i2, resources);
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 7:
                    resources.getDrawable(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 8:
                    resources.getColor(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return new l0((String) objG);
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                default:
                    p.j();
                    return null;
            }
        } catch (Resources.NotFoundException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    public static k1 f(Resources resources) {
        InitialisationConfigDataType initialisationConfigDataType = InitialisationConfigDataType.BOOLEAN;
        int i2 = com.moengage.core.c.com_moengage_core_user_registration_enabled;
        Object objG = Boolean.FALSE;
        try {
            switch (f.f24146a[initialisationConfigDataType.ordinal()]) {
                case 1:
                    objG = k.g(i2, resources);
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                case 2:
                    objG = Integer.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                case 3:
                    objG = Long.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                case 4:
                    objG = Boolean.valueOf(resources.getBoolean(i2));
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                case 5:
                    objG = com.google.android.gms.internal.ads.a.l(i2, resources);
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                case 6:
                    objG = k.o(i2, resources);
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                case 7:
                    resources.getDrawable(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                case 8:
                    resources.getColor(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return new k1(((Boolean) objG).booleanValue());
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                default:
                    p.j();
                    return null;
            }
        } catch (Resources.NotFoundException unused) {
        }
    }

    @Override // com.amazon.android.apay.commonlibrary.browsinglib.browsing.a
    public void a(BrowsingRequest browsingRequest) {
        Context context = this.f14618a;
        InstrumentUtil.addMetricEvent("ExternalBrowserInvoked", "BrowsingManager", browsingRequest.getStitchingId());
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(browsingRequest.getPayUrl()));
            intent.addFlags(268435456);
            intent.putExtra("com.android.browser.application_id", context.getPackageName() + ".amazon.apay");
            intent.putExtra("com.android.browser.headers", n.c(browsingRequest));
            context.startActivity(intent);
        } catch (Exception e2) {
            InstrumentUtil.addMetricEvent("ExternalBrowserInvokedError", "BrowsingManager", browsingRequest.getStitchingId());
            throw new AmazonPayError(MerchantConstants.BROWSING_EXPERIENCE_ERROR, "Unable to launch url on external browser", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:347:0x085c  */
    /* JADX WARN: Code duplicated, block: B:358:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:359:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:361:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:363:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:365:0x08d9 A[Catch: NotFoundException -> 0x0913, TRY_ENTER, TryCatch #28 {NotFoundException -> 0x0913, blocks: (B:365:0x08d9, B:366:0x08e1), top: B:622:0x08d2 }] */
    /* JADX WARN: Code duplicated, block: B:366:0x08e1 A[Catch: NotFoundException -> 0x0913, TRY_LEAVE, TryCatch #28 {NotFoundException -> 0x0913, blocks: (B:365:0x08d9, B:366:0x08e1), top: B:622:0x08d2 }] */
    /* JADX WARN: Code duplicated, block: B:368:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:369:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:370:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:371:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:372:0x0906  */
    /* JADX WARN: Code duplicated, block: B:373:0x090f  */
    /* JADX WARN: Code duplicated, block: B:375:0x0915  */
    /* JADX WARN: Code duplicated, block: B:377:0x093b  */
    /* JADX WARN: Code duplicated, block: B:379:0x0941 A[Catch: NotFoundException -> 0x097b, TRY_ENTER, TryCatch #10 {NotFoundException -> 0x097b, blocks: (B:379:0x0941, B:380:0x0949), top: B:568:0x0938 }] */
    /* JADX WARN: Code duplicated, block: B:380:0x0949 A[Catch: NotFoundException -> 0x097b, TRY_LEAVE, TryCatch #10 {NotFoundException -> 0x097b, blocks: (B:379:0x0941, B:380:0x0949), top: B:568:0x0938 }] */
    /* JADX WARN: Code duplicated, block: B:382:0x0951  */
    /* JADX WARN: Code duplicated, block: B:383:0x0956  */
    /* JADX WARN: Code duplicated, block: B:384:0x095b  */
    /* JADX WARN: Code duplicated, block: B:385:0x0964  */
    /* JADX WARN: Code duplicated, block: B:386:0x096e  */
    /* JADX WARN: Code duplicated, block: B:387:0x0977  */
    /* JADX WARN: Code duplicated, block: B:389:0x097d  */
    /* JADX WARN: Code duplicated, block: B:391:0x0998  */
    /* JADX WARN: Code duplicated, block: B:392:0x099c A[Catch: NotFoundException -> 0x09d6, TRY_ENTER, TryCatch #22 {NotFoundException -> 0x09d6, blocks: (B:392:0x099c, B:393:0x09a4), top: B:604:0x0995 }] */
    /* JADX WARN: Code duplicated, block: B:393:0x09a4 A[Catch: NotFoundException -> 0x09d6, TRY_LEAVE, TryCatch #22 {NotFoundException -> 0x09d6, blocks: (B:392:0x099c, B:393:0x09a4), top: B:604:0x0995 }] */
    /* JADX WARN: Code duplicated, block: B:395:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:396:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:397:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:398:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:399:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:400:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:402:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:404:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:405:0x09f4 A[Catch: NotFoundException -> 0x0a2e, TRY_ENTER, TryCatch #13 {NotFoundException -> 0x0a2e, blocks: (B:405:0x09f4, B:406:0x09fc), top: B:577:0x09ec }] */
    /* JADX WARN: Code duplicated, block: B:406:0x09fc A[Catch: NotFoundException -> 0x0a2e, TRY_LEAVE, TryCatch #13 {NotFoundException -> 0x0a2e, blocks: (B:405:0x09f4, B:406:0x09fc), top: B:577:0x09ec }] */
    /* JADX WARN: Code duplicated, block: B:408:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:409:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:410:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:411:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:413:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:415:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:417:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:418:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:421:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:423:0x0a66 A[Catch: NotFoundException -> 0x0a6e, TRY_ENTER, TryCatch #14 {NotFoundException -> 0x0a6e, blocks: (B:423:0x0a66, B:425:0x0a70), top: B:580:0x0a5f }] */
    /* JADX WARN: Code duplicated, block: B:425:0x0a70 A[Catch: NotFoundException -> 0x0a6e, TRY_LEAVE, TryCatch #14 {NotFoundException -> 0x0a6e, blocks: (B:423:0x0a66, B:425:0x0a70), top: B:580:0x0a5f }] */
    /* JADX WARN: Code duplicated, block: B:427:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:428:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:429:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:430:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:431:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:432:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:435:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:436:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:440:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:443:0x0acb  */
    /* JADX WARN: Code duplicated, block: B:446:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:447:0x0ae5 A[Catch: NotFoundException -> 0x0b1f, TRY_ENTER, TryCatch #4 {NotFoundException -> 0x0b1f, blocks: (B:447:0x0ae5, B:448:0x0aed), top: B:550:0x0ade }] */
    /* JADX WARN: Code duplicated, block: B:448:0x0aed A[Catch: NotFoundException -> 0x0b1f, TRY_LEAVE, TryCatch #4 {NotFoundException -> 0x0b1f, blocks: (B:447:0x0ae5, B:448:0x0aed), top: B:550:0x0ade }] */
    /* JADX WARN: Code duplicated, block: B:450:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:451:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:452:0x0aff  */
    /* JADX WARN: Code duplicated, block: B:453:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:454:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:455:0x0b1b  */
    /* JADX WARN: Code duplicated, block: B:457:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b7e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:376:0x0938. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:390:0x0995. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:403:0x09ec. Please report as an issue. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:410:0x0a0e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public com.moengage.core.internal.initialisation.d c() {
        /*
            Method dump skipped, instruction units count: 3666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.android.apay.commonlibrary.browsinglib.browsing.c.c():com.moengage.core.internal.initialisation.d");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    public String g() {
        Resources resources = this.f14618a.getResources();
        resources.getClass();
        InitialisationConfigDataType initialisationConfigDataType = InitialisationConfigDataType.STRING;
        int i2 = i.com_moengage_core_workspace_id;
        Object objG = "";
        try {
            switch (f.f24146a[initialisationConfigDataType.ordinal()]) {
                case 1:
                    objG = k.g(i2, resources);
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 2:
                    objG = Integer.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 3:
                    objG = Long.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 4:
                    objG = Boolean.valueOf(resources.getBoolean(i2));
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 5:
                    objG = com.google.android.gms.internal.ads.a.l(i2, resources);
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 6:
                    objG = k.o(i2, resources);
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 7:
                    resources.getDrawable(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                case 8:
                    resources.getColor(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return (String) objG;
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.String");
                    return null;
                default:
                    p.j();
                    return null;
            }
        } catch (Resources.NotFoundException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    public boolean h() {
        Resources resources = this.f14618a.getResources();
        resources.getClass();
        InitialisationConfigDataType initialisationConfigDataType = InitialisationConfigDataType.BOOLEAN;
        int i2 = com.moengage.core.c.com_moengage_core_file_based_initialisation_enabled;
        Object objG = Boolean.TRUE;
        try {
            switch (f.f24146a[initialisationConfigDataType.ordinal()]) {
                case 1:
                    objG = k.g(i2, resources);
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                case 2:
                    objG = Integer.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                case 3:
                    objG = Long.valueOf(resources.getInteger(i2));
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                case 4:
                    objG = Boolean.valueOf(resources.getBoolean(i2));
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                case 5:
                    objG = com.google.android.gms.internal.ads.a.l(i2, resources);
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                case 6:
                    objG = k.o(i2, resources);
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                case 7:
                    resources.getDrawable(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                case 8:
                    resources.getColor(i2, null);
                    objG = Integer.valueOf(i2);
                    if (objG != null) {
                        return ((Boolean) objG).booleanValue();
                    }
                    com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Boolean");
                    return false;
                default:
                    p.j();
                    return false;
            }
        } catch (Resources.NotFoundException unused) {
        }
    }

    public /* synthetic */ c(Context context, boolean z) {
        this.f14618a = context;
    }
}
