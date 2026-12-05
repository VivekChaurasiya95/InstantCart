package org.npci.upi.security.pinactivitycomponent;

import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import org.npci.upi.security.services.CLResultReceiver;

/* JADX INFO: loaded from: classes8.dex */
public class CLServerResultReceiver extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CLResultReceiver f90627a;

    public CLServerResultReceiver(CLResultReceiver cLResultReceiver) {
        super(new Handler());
        this.f90627a = cLResultReceiver;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i2, Bundle bundle) {
        super.onReceiveResult(i2, bundle);
        try {
            if (i2 == 2) {
                this.f90627a.triggerOtp(bundle);
                return;
            }
            if (i2 == 3) {
                this.f90627a.forgotUpiPIN(bundle);
                return;
            }
            CLResultReceiver cLResultReceiver = this.f90627a;
            if (i2 == 4) {
                cLResultReceiver.triggerAadhaarOtp(bundle);
            } else {
                cLResultReceiver.sendCredential(bundle);
            }
        } catch (RemoteException e2) {
            q.a("onReceiveResult", "" + e2.getLocalizedMessage());
        }
    }
}
