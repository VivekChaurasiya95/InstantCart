package com.payu.threedsui.view.activities;

import android.content.Context;
import android.content.DialogInterface;
import com.payu.otpparser.OtpParser;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$PermissionEvent;
import in.swiggy.android.notificationkit.pushnotification.k;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25306a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f25306a = i2;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        int i3 = this.f25306a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                FallbackActivity fallbackActivity = (FallbackActivity) obj;
                int i4 = FallbackActivity.r;
                if (i2 == -2) {
                    dialogInterface.dismiss();
                    break;
                } else if (i2 == -1) {
                    OtpParser otpParser = fallbackActivity.f25300k;
                    if (otpParser != null) {
                        otpParser.lifeCycleOnDestroy();
                    }
                    fallbackActivity.f25300k = null;
                    fallbackActivity.finish();
                    break;
                }
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            default:
                DoDigitalMenuActivity doDigitalMenuActivity = (DoDigitalMenuActivity) obj;
                Context applicationContext = doDigitalMenuActivity.getApplicationContext();
                applicationContext.getClass();
                com.bumptech.glide.d.H(applicationContext, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity);
                break;
        }
    }
}
