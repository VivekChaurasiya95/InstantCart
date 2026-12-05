package com.payu.threeDS2.config;

import androidx.camera.camera2.internal.l;
import androidx.camera.core.imagecapture.k;
import com.payu.threedsbase.enums.PayUCurrency;
import com.payu.threedsui.uiCustomisation.g;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25238a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PayUCurrency f25245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f25246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f25248l;

    public final String toString() {
        StringBuilder sb = new StringBuilder("PayU3DS2Config(fallback3DS1=");
        sb.append(this.f25238a);
        sb.append(",authenticateOnly=false, autoRead=");
        sb.append(this.f25239c);
        sb.append(",autoSubmit=");
        sb.append(this.f25240d);
        sb.append(", supportedUIMode=null,defaultProgressLoaderColor=");
        sb.append(this.f25241e);
        sb.append(", showDefaultLoader=");
        sb.append(this.f25242f);
        sb.append(",enableCustomizedOtpUIFlow=");
        sb.append(this.f25246j);
        sb.append(", enableTxnTimeoutTimer=");
        sb.append(this.f25247k);
        sb.append(",merchantName=");
        sb.append(this.f25243g);
        sb.append(", amount=");
        sb.append(this.f25244h);
        sb.append(",submitButtonTitle=");
        k kVar = this.f25248l;
        sb.append(kVar != null ? (String) kVar.f1365c : null);
        sb.append(", resendButtonTitle=");
        k kVar2 = this.f25248l;
        sb.append(kVar2 != null ? (String) kVar2.f1366d : null);
        sb.append(",otpContent=");
        k kVar3 = this.f25248l;
        sb.append(kVar3 != null ? (String) kVar3.f1367e : null);
        sb.append(", currency=");
        sb.append(this.f25245i);
        sb.append(",resendInfoContent=");
        k kVar4 = this.f25248l;
        sb.append(kVar4 != null ? (String) kVar4.b : null);
        sb.append(", maxResendInfoContent=");
        k kVar5 = this.f25248l;
        return l.t(sb, kVar5 != null ? (String) kVar5.f1368f : null, ')');
    }
}
