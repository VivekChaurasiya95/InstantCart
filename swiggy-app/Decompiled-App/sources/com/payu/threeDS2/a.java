package com.payu.threeDS2;

import android.app.Activity;
import androidx.camera.camera2.interop.c;
import androidx.work.impl.model.p;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.payu.threedsbase.data.e;
import com.payu.threedsbase.enums.CardScheme;
import com.payu.threedsbase.enums.PayUCurrency;
import com.payu.threedsui.uiCustomisation.b;
import com.payu.threedsui.uiCustomisation.d;
import com.payu.threedsui.uiCustomisation.enums.ButtonTextCaseType;
import com.payu.threedsui.uiCustomisation.f;
import com.payu.threedsui.uiCustomisation.g;
import com.wibmo.threeds2.sdk.cfg.BottomSheetButtonCustomization;
import com.wibmo.threeds2.sdk.cfg.BottomSheetLabelCustomization;
import com.wibmo.threeds2.sdk.cfg.ButtonCustomization;
import com.wibmo.threeds2.sdk.cfg.ChallengeParameters;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.cfg.FontFamilyCustomization;
import com.wibmo.threeds2.sdk.cfg.LabelCustomization;
import com.wibmo.threeds2.sdk.cfg.TextBoxCustomization;
import com.wibmo.threeds2.sdk.cfg.ToolbarCustomization;
import com.wibmo.threeds2.sdk.cfg.UiCustomization;
import com.wibmo.threeds2.sdk.error.InvalidInputException;
import com.wibmo.threeds2.sdk.error.SDKAlreadyInitializedException;
import com.wibmo.threeds2.sdk.error.SDKRuntimeException;
import com.wibmo.threeds2.sdk.pojo.PArq;
import com.wibmo.threeds2.sdk.ui.q;
import com.wibmo.threeds2.sdk.ui.r;
import in.juspay.hyperpayu.PayUBridge;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    static {
        PayUCurrency payUCurrency = PayUCurrency.INR;
    }

    public static final e a(com.payu.threedsbase.data.a aVar) {
        com.wibmo.threeds2.sdk.impl.e eVarB;
        if (b0.f42382a == null) {
            return new e(PayU3DS2ErrorConstants.SDK_NOT_INITIALIZED_ERROR_MESSAGE, 1, null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        CardScheme cardScheme = aVar.f25250a;
        String str = aVar.b;
        if (cardScheme == null || str == null) {
            Activity activity = b0.f42383c;
            activity.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.e(System.currentTimeMillis() - jCurrentTimeMillis, activity, LoggingConstants.THREE_DS_SDK, PayU3DS2ErrorConstants.CARD_SCHEME_OR_THREE_DS_VERSION_NULL);
            return new e(PayU3DS2ErrorConstants.CARD_SCHEME_OR_THREE_DS_VERSION_NULL, 1, null);
        }
        if (cardScheme == CardScheme.MASTERCARD) {
            c cVar = b0.f42382a;
            cVar.getClass();
            eVarB = cVar.b("m0001", str);
        } else if (cardScheme == CardScheme.VISA) {
            c cVar2 = b0.f42382a;
            cVar2.getClass();
            eVarB = cVar2.b("A000000003", str);
        } else {
            eVarB = null;
        }
        b0.b = eVarB;
        if (eVarB == null) {
            Activity activity2 = b0.f42383c;
            activity2.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.e(System.currentTimeMillis() - jCurrentTimeMillis, activity2, LoggingConstants.THREE_DS_SDK, PayU3DS2ErrorConstants.WIBMO_TRANSACTION_NOT_CREATED_ERROR_MESSAGE);
            return new e(PayU3DS2ErrorConstants.SCHEME_NOT_RECOGNISED_ERROR_MESSAGE, 1, null);
        }
        try {
            if (eVarB.f27229d == null) {
                try {
                    eVarB.h();
                } catch (Exception e2) {
                    throw new SDKRuntimeException(e2.getMessage(), e2);
                }
            }
            PArq pArqY = _COROUTINE.a.y(eVarB.f27229d, new Date());
            String sdkAppID = pArqY.getSdkAppID();
            sdkAppID.getClass();
            String sdkEncData = pArqY.getSdkEncData();
            sdkEncData.getClass();
            String crv = pArqY.getSdkEphemPubKey().getCrv();
            crv.getClass();
            String kty = pArqY.getSdkEphemPubKey().getKty();
            kty.getClass();
            String x = pArqY.getSdkEphemPubKey().getX();
            x.getClass();
            String y = pArqY.getSdkEphemPubKey().getY();
            y.getClass();
            String sdkTransID = pArqY.getSdkTransID();
            sdkTransID.getClass();
            String sdkReferenceNumber = pArqY.getSdkReferenceNumber();
            sdkReferenceNumber.getClass();
            com.payu.threedsbase.data.c cVar3 = new com.payu.threedsbase.data.c(sdkAppID, sdkEncData, crv, kty, x, y, sdkTransID, sdkReferenceNumber);
            Activity activity3 = b0.f42383c;
            activity3.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.e(System.currentTimeMillis() - jCurrentTimeMillis, activity3, LoggingConstants.THREE_DS_SDK, cVar3.toString());
            Activity activity4 = b0.f42383c;
            activity4.getClass();
            h0.k(activity4, LoggingConstants.THREE_DS_DEVICE_COLLECTION, "success", b0.f42384d);
            return new e(null, 0, cVar3);
        } catch (SDKRuntimeException e3) {
            Activity activity5 = b0.f42383c;
            activity5.getClass();
            String message = e3.getMessage();
            message.getClass();
            com.google.android.gms.internal.ads.a.n(jCurrentTimeMillis, activity5, LoggingConstants.THREE_DS_SDK, LoggingConstants.PARQ_EXCEPTION.concat(message));
            Activity activity6 = b0.f42383c;
            activity6.getClass();
            h0.k(activity6, LoggingConstants.THREE_DS_DEVICE_COLLECTION, LoggingConstants.FAILURE, b0.f42384d);
            String message2 = e3.getMessage();
            message2.getClass();
            return new e(message2, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final e b(String str, String str2, Activity activity, com.payu.threeDS2.config.a aVar) {
        e eVar;
        String strName;
        boolean zMatches;
        boolean zMatches2;
        boolean zMatches3;
        boolean zMatches4;
        String strName2;
        str.getClass();
        str2.getClass();
        if (str.length() == 0) {
            return new e(PayU3DS2ErrorConstants.MERCHANT_KEY_CANNOT_BE_NULL, 1, null);
        }
        if (str2.length() == 0) {
            return new e(PayU3DS2ErrorConstants.REQUEST_ID_CANNOT_BE_NULL, 1, null);
        }
        in.swiggy.android.commons.utils.c.f31943a = str;
        in.swiggy.android.commons.utils.c.b = str2;
        b0.f42382a = null;
        b0.b = null;
        b0.f42383c = activity;
        b0.f42384d = Boolean.FALSE;
        in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_SDK, LoggingConstants.THREE_DS_INITIALIZATION_STARTED);
        b0.f42382a = new c();
        g gVar = aVar.b;
        UiCustomization uiCustomization = new UiCustomization();
        if (gVar == null) {
            eVar = null;
        } else {
            b bVar = gVar.f25293a;
            if (bVar != null) {
                String str3 = bVar.f25280f;
                String str4 = bVar.f25278d;
                String str5 = bVar.f25276a;
                ButtonCustomization buttonCustomization = new ButtonCustomization();
                buttonCustomization.f27181d = -1;
                if (in.swiggy.android.discovery.b.j(str5)) {
                    buttonCustomization.f27180c = str5;
                }
                buttonCustomization.f27181d = bVar.b.intValue();
                ButtonTextCaseType buttonTextCaseType = bVar.f25277c;
                if (buttonTextCaseType != null) {
                    int i2 = com.payu.threeDS2.utils.a.b[buttonTextCaseType.ordinal()];
                    if (i2 == 1) {
                        strName2 = UiCustomization.ButtonTextTransformType.LOWER_CASE.name();
                    } else {
                        if (i2 != 2) {
                            p.j();
                            return null;
                        }
                        strName2 = UiCustomization.ButtonTextTransformType.UPPER_CASE.name();
                    }
                    buttonCustomization.f27183f = strName2;
                }
                buttonCustomization.b = bVar.f25279e.intValue();
                if (in.swiggy.android.discovery.b.j(str4)) {
                    buttonCustomization.f27214a = str4;
                }
                if (in.swiggy.android.discovery.b.j(str3)) {
                    buttonCustomization.f27182e = str3;
                }
                UiCustomization.ButtonType buttonType = UiCustomization.ButtonType.VERIFY;
                uiCustomization.b = buttonCustomization;
            }
            f fVar = gVar.f25295d;
            if (fVar != null) {
                String str6 = fVar.f25291d;
                String str7 = fVar.f25290c;
                String str8 = fVar.b;
                String str9 = fVar.f25289a;
                eVar = null;
                ToolbarCustomization toolbarCustomization = new ToolbarCustomization();
                String string = str9 != null ? StringsKt.u0(str9).toString() : null;
                if (string == null || string.length() == 0) {
                    zMatches3 = false;
                } else {
                    Pattern patternCompile = Pattern.compile("^#([A-Fa-f0-9]{6})$");
                    patternCompile.getClass();
                    Matcher matcher = patternCompile.matcher(str9);
                    matcher.getClass();
                    zMatches3 = matcher.matches();
                }
                if (zMatches3) {
                    toolbarCustomization.f27205c = str9;
                }
                String string2 = str8 != null ? StringsKt.u0(str8).toString() : null;
                if (string2 == null || string2.length() == 0) {
                    zMatches4 = false;
                } else {
                    Pattern patternCompile2 = Pattern.compile("^#([A-Fa-f0-9]{6})$");
                    patternCompile2.getClass();
                    Matcher matcher2 = patternCompile2.matcher(str8);
                    matcher2.getClass();
                    zMatches4 = matcher2.matches();
                }
                if (zMatches4) {
                    toolbarCustomization.f27214a = str8;
                }
                if (!(str7 == null || str7.length() == 0)) {
                    toolbarCustomization.f27207e = str7;
                }
                Integer num = fVar.f25292e;
                if (num != null) {
                    toolbarCustomization.b = num.intValue();
                }
                if (!(str6 == null || str6.length() == 0)) {
                    toolbarCustomization.f27206d = str6;
                }
                uiCustomization.f27211e = toolbarCustomization;
            } else {
                eVar = null;
            }
            d dVar = gVar.b;
            if (dVar != null) {
                String str10 = dVar.f25283c;
                String str11 = dVar.f25282a;
                LabelCustomization labelCustomization = new LabelCustomization();
                labelCustomization.f27201d = -1;
                String string3 = str11 != null ? StringsKt.u0(str11).toString() : eVar;
                if (string3 == 0 || string3.length() == 0) {
                    zMatches = false;
                } else {
                    Pattern patternCompile3 = Pattern.compile("^#([A-Fa-f0-9]{6})$");
                    patternCompile3.getClass();
                    Matcher matcher3 = patternCompile3.matcher(str11);
                    matcher3.getClass();
                    zMatches = matcher3.matches();
                }
                if (zMatches) {
                    labelCustomization.f27200c = str11;
                }
                labelCustomization.f27201d = dVar.b.intValue();
                String string4 = str10 != null ? StringsKt.u0(str10).toString() : eVar;
                if (string4 == 0 || string4.length() == 0) {
                    zMatches2 = false;
                } else {
                    Pattern patternCompile4 = Pattern.compile("^#([A-Fa-f0-9]{6})$");
                    patternCompile4.getClass();
                    Matcher matcher4 = patternCompile4.matcher(str10);
                    matcher4.getClass();
                    zMatches2 = matcher4.matches();
                }
                if (zMatches2) {
                    labelCustomization.f27214a = str10;
                }
                labelCustomization.b = dVar.f25284d.intValue();
                uiCustomization.f27208a = labelCustomization;
            }
            com.payu.threedsui.uiCustomisation.e eVar2 = gVar.f25294c;
            if (eVar2 != null) {
                Integer num2 = eVar2.f25287d;
                Integer num3 = eVar2.f25286c;
                String str12 = eVar2.f25285a;
                String str13 = eVar2.b;
                TextBoxCustomization textBoxCustomization = new TextBoxCustomization();
                textBoxCustomization.f27202c = -1;
                textBoxCustomization.f27204e = -1;
                if (in.swiggy.android.discovery.b.j(str12)) {
                    textBoxCustomization.f27214a = str12;
                }
                if (in.swiggy.android.discovery.b.j(str13)) {
                    textBoxCustomization.f27203d = str13;
                }
                textBoxCustomization.f27202c = num3.intValue();
                textBoxCustomization.f27204e = num2.intValue();
                textBoxCustomization.b = eVar2.f25288e.intValue();
                uiCustomization.f27212f = textBoxCustomization;
            }
            com.payu.threedsui.uiCustomisation.a aVar2 = gVar.f25296e;
            if (aVar2 != null) {
                String str14 = aVar2.f25275h;
                String str15 = aVar2.b;
                String str16 = aVar2.f25269a;
                BottomSheetButtonCustomization bottomSheetButtonCustomization = new BottomSheetButtonCustomization();
                bottomSheetButtonCustomization.f27176d = -1;
                if (in.swiggy.android.discovery.b.j(str16)) {
                    bottomSheetButtonCustomization.f27175c = str16;
                }
                Integer num4 = aVar2.f25270c;
                if (num4 != null) {
                    bottomSheetButtonCustomization.f27176d = num4.intValue();
                }
                if (in.swiggy.android.discovery.b.j(str15)) {
                    bottomSheetButtonCustomization.f27214a = str15;
                }
                Integer num5 = aVar2.f25271d;
                if (num5 != null) {
                    bottomSheetButtonCustomization.b = num5.intValue();
                }
                ButtonTextCaseType buttonTextCaseType2 = aVar2.f25274g;
                if (buttonTextCaseType2 != null) {
                    int i3 = com.payu.threeDS2.utils.a.b[buttonTextCaseType2.ordinal()];
                    if (i3 == 1) {
                        strName = UiCustomization.ButtonTextTransformType.LOWER_CASE.name();
                    } else {
                        if (i3 != 2) {
                            p.j();
                            return eVar;
                        }
                        strName = UiCustomization.ButtonTextTransformType.UPPER_CASE.name();
                    }
                    bottomSheetButtonCustomization.f27178f = strName;
                }
                if (in.swiggy.android.discovery.b.j(str14)) {
                    bottomSheetButtonCustomization.f27177e = str14;
                }
                uiCustomization.f27209c = bottomSheetButtonCustomization;
                BottomSheetLabelCustomization bottomSheetLabelCustomization = new BottomSheetLabelCustomization();
                bottomSheetLabelCustomization.f27179c = -1;
                bottomSheetLabelCustomization.b = aVar2.f25272e.intValue();
                bottomSheetLabelCustomization.f27179c = aVar2.f25273f.intValue();
                uiCustomization.f27210d = bottomSheetLabelCustomization;
            }
            j jVar = gVar.f25297f;
            if (jVar != null) {
                String str17 = (String) jVar.f69783c;
                String str18 = (String) jVar.b;
                FontFamilyCustomization fontFamilyCustomization = new FontFamilyCustomization();
                if (!(str18 == null || str18.length() == 0)) {
                    fontFamilyCustomization.f27199a = str18;
                }
                if (!(str17 == null || str17.length() == 0)) {
                    fontFamilyCustomization.b = str17;
                }
                uiCustomization.f27213g = fontFamilyCustomization;
            }
            UiCustomization.UICustomizationType.DEFAULT.name();
        }
        try {
            c cVar = b0.f42382a;
            cVar.getClass();
            cVar.c(activity, b0.l(aVar), uiCustomization);
            in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_SDK, LoggingConstants.THREE_DS_INITIALIZATION_SUCCESS);
            in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_SDK, aVar.toString());
            c cVar2 = b0.f42382a;
            cVar2.getClass();
            ArrayList arrayList = (ArrayList) cVar2.f1285d;
            arrayList.getClass();
            return new e(eVar, 0, in.swiggy.android.dovoucher.di.a.c(arrayList));
        } catch (InvalidInputException e2) {
            in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_SDK, LoggingConstants.THREE_DS_INITIALIZATION_FAILED + e2.getMessage());
            String message = e2.getMessage();
            message.getClass();
            return new e(message, 1, null);
        } catch (SDKAlreadyInitializedException e3) {
            in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_SDK, LoggingConstants.THREE_DS_ALREADY_INITIALIZED + e3.getMessage());
            return new e(PayU3DS2ErrorConstants.SDK_ALREADY_INITIALIZED_ERROR_MESSAGE, 1, null);
        } catch (SDKRuntimeException e4) {
            String message2 = e4.getMessage();
            message2.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_SDK, LoggingConstants.RUN_TIME_EXCEPTION.concat(message2));
            String message3 = e4.getMessage();
            message3.getClass();
            return new e(message3, 1, null);
        }
    }

    public static final void c(Activity activity, com.payu.threedsbase.data.b bVar, PayUBridge.AnonymousClass1 anonymousClass1) {
        if (b0.f42382a == null) {
            anonymousClass1.onError(1, PayU3DS2ErrorConstants.SDK_NOT_INITIALIZED_ERROR_MESSAGE);
            return;
        }
        if (b0.b == null) {
            in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_SDK, PayU3DS2ErrorConstants.WIBMO_TRANSACTION_NOT_CREATED_ERROR_MESSAGE);
            anonymousClass1.onError(2, PayU3DS2ErrorConstants.WIBMO_TRANSACTION_NOT_CREATED_ERROR_MESSAGE);
            return;
        }
        ChallengeParameters challengeParameters = new ChallengeParameters();
        challengeParameters.f27185c = bVar.f25251a;
        challengeParameters.b = bVar.f25252c;
        challengeParameters.f27184a = bVar.f25253d;
        in.swiggy.android.dodineoutwidgets.di.a.f(activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "Challenge Flow Initiated " + bVar);
        h0.k(activity, LoggingConstants.THREE_DS_ACS_INITIATED, "", b0.f42384d);
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.f87428a = System.currentTimeMillis();
        com.wibmo.threeds2.sdk.impl.e eVar = b0.b;
        eVar.getClass();
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(activity, ref$LongRef, anonymousClass1, false, 18);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConfigParameters configParameters = eVar.n;
        if (configParameters == null || !configParameters.f27190f) {
            eVar.x = Boolean.FALSE;
        } else {
            eVar.w = new q(activity, eVar.n.f27191g);
            eVar.x = Boolean.TRUE;
        }
        r rVar = new r(activity);
        eVar.v = rVar;
        com.wibmo.threeds2.sdk.ui.c cVar = eVar.f27236k;
        if (cVar != null) {
            cVar.dismiss();
            eVar.f27236k = null;
        }
        com.wibmo.threeds2.sdk.ui.c cVar2 = eVar.f27236k;
        if (cVar2 == null) {
            eVar.f27236k = new com.wibmo.threeds2.sdk.ui.c(activity);
        } else {
            cVar2.setOwnerActivity(activity);
        }
        eVar.f27236k.setCancelable(false);
        eVar.f27232g = aVar;
        eVar.t = challengeParameters.f27184a;
        eVar.u = challengeParameters.b;
        eVar.s = challengeParameters.f27185c;
        com.wibmo.threeds2.sdk.ui.a.w = eVar;
        com.wibmo.threeds2.sdk.ui.a.w = eVar;
        rx.d.a(new j(eVar, activity)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new com.wibmo.threeds2.sdk.impl.b(eVar, false, rVar, activity, jCurrentTimeMillis, aVar));
    }
}
