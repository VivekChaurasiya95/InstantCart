package com.amazon.identity.auth.device.authorization;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.AuthError;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MAPServiceConnection<T> implements ServiceConnection {
    protected d.a mListener;
    protected IInterface mService = null;

    public abstract IInterface getServiceInterface(IBinder iBinder);

    public abstract Class<T> getServiceInterfaceClass();

    public boolean isValidService(IBinder iBinder) {
        try {
            iBinder.getInterfaceDescriptor();
            getServiceInterfaceClass().getName();
            return iBinder.getInterfaceDescriptor().equals(getServiceInterfaceClass().getName());
        } catch (Exception e2) {
            e2.getMessage();
            return false;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (isValidService(iBinder)) {
            IInterface serviceInterface = getServiceInterface(iBinder);
            this.mService = serviceInterface;
            l lVar = (l) this.mListener;
            InstrumentUtil.addMetricEvent("BoundServiceEstablished", "LWA_LITE_SDK.AUTHORIZE_WITH_SERVICE", lVar.f14782a, (String) null, (String) null);
            m mVar = lVar.b;
            mVar.b = serviceInterface;
            mVar.f14787c = lVar.f14783c;
            mVar.f14788d = lVar.f14784d;
            lVar.f14785e.countDown();
            return;
        }
        d.a aVar = this.mListener;
        AuthError authError = new AuthError("Returned service's interface doesn't match authorization service", AuthError.ERROR_TYPE.ERROR_UNKNOWN);
        l lVar2 = (l) aVar;
        m mVar2 = lVar2.b;
        mVar2.b = null;
        mVar2.f14787c = null;
        mVar2.f14788d = null;
        authError.toString();
        lVar2.f14785e.countDown();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.mService = null;
    }

    public void setServiceListener(d.a aVar) {
        if (aVar != null) {
            this.mListener = aVar;
        } else {
            com.google.gson.internal.c.t("listener cannot be null!");
        }
    }
}
