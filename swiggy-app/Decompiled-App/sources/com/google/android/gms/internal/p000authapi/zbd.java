package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.d;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.internal.h;
import com.google.android.gms.common.internal.i;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zbd extends i {
    private final d zba;

    public zbd(Context context, Looper looper, h hVar, d dVar, l lVar, m mVar) {
        super(context, looper, 68, hVar, lVar, mVar);
        dVar = dVar == null ? d.f20380c : dVar;
        a aVar = new a();
        aVar.f73254a = Boolean.FALSE;
        d dVar2 = d.f20380c;
        dVar.getClass();
        aVar.f73254a = Boolean.valueOf(dVar.f20381a);
        aVar.b = dVar.b;
        aVar.b = zbas.zba();
        this.zba = new d(aVar);
    }

    @Override // com.google.android.gms.common.internal.f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof zbe ? (zbe) iInterfaceQueryLocalInterface : new zbe(iBinder);
    }

    @Override // com.google.android.gms.common.internal.f
    public final Bundle getGetServiceRequestExtraArgs() {
        d dVar = this.zba;
        dVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", dVar.f20381a);
        bundle.putString("log_session_id", dVar.b);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
