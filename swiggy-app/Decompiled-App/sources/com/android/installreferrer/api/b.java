package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.android.installreferrer.commons.InstallReferrerCommons;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f14875a;
    private final InstallReferrerStateListener mListener;

    public b(c cVar, InstallReferrerStateListener installReferrerStateListener) {
        this.f14875a = cVar;
        if (installReferrerStateListener != null) {
            this.mListener = installReferrerStateListener;
        } else {
            kotlinx.io.a.s("Please specify a listener to know when setup is done.");
            throw null;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.finsky.externalreferrer.c aVar;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
        int i2 = com.google.android.finsky.externalreferrer.b.f19952a;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            aVar = iInterfaceQueryLocalInterface instanceof com.google.android.finsky.externalreferrer.c ? (com.google.android.finsky.externalreferrer.c) iInterfaceQueryLocalInterface : new com.google.android.finsky.externalreferrer.a(iBinder);
        }
        c cVar = this.f14875a;
        cVar.f14877c = aVar;
        cVar.f14876a = 2;
        this.mListener.onInstallReferrerSetupFinished(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
        c cVar = this.f14875a;
        cVar.f14877c = null;
        cVar.f14876a = 0;
        this.mListener.onInstallReferrerServiceDisconnected();
    }
}
