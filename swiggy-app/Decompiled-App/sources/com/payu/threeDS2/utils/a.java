package com.payu.threeDS2.utils;

import com.payu.threedsbase.enums.ACSActionType;
import com.payu.threedsui.uiCustomisation.enums.ButtonTextCaseType;
import com.payu.threedsui.uiCustomisation.enums.FontName;
import com.wibmo.threeds2.sdk.cfg.Severity;
import com.wibmo.threeds2.sdk.event.ActionType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25249a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[Severity.values().length];
        iArr[Severity.LOW.ordinal()] = 1;
        iArr[Severity.MEDIUM.ordinal()] = 2;
        iArr[Severity.HIGH.ordinal()] = 3;
        f25249a = iArr;
        int[] iArr2 = new int[FontName.values().length];
        iArr2[FontName.ROBOTO_MEDIUM.ordinal()] = 1;
        iArr2[FontName.ROBOTO_REGULAR.ordinal()] = 2;
        int[] iArr3 = new int[ButtonTextCaseType.values().length];
        iArr3[ButtonTextCaseType.LOWER_CASE.ordinal()] = 1;
        iArr3[ButtonTextCaseType.UPPER_CASE.ordinal()] = 2;
        b = iArr3;
        int[] iArr4 = new int[ACSActionType.values().length];
        iArr4[ACSActionType.CANCEL.ordinal()] = 1;
        iArr4[ACSActionType.RESEND.ordinal()] = 2;
        iArr4[ACSActionType.SUBMIT.ordinal()] = 3;
        int[] iArr5 = new int[ActionType.values().length];
        iArr5[ActionType.CANCEL.ordinal()] = 1;
        iArr5[ActionType.RESEND.ordinal()] = 2;
        iArr5[ActionType.SUBMIT.ordinal()] = 3;
    }
}
