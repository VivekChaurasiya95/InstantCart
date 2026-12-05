package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.google.android.play.integrity.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.t f22684a;
    public final com.google.android.gms.tasks.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f22685c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, com.google.android.gms.tasks.i iVar) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.f22685c = hVar;
        this.f22684a = new com.google.android.play.integrity.internal.t("OnRequestIntegrityTokenCallback");
        this.b = iVar;
    }

    @Override // com.google.android.play.integrity.internal.j
    public final boolean d(int i2, Parcel parcel) {
        if (i2 != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) com.google.android.play.integrity.internal.l.a(parcel);
        com.google.android.play.integrity.internal.l.b(parcel);
        h hVar = this.f22685c;
        com.google.android.play.integrity.internal.e eVar = hVar.f22689e;
        com.google.android.gms.tasks.i iVar = this.b;
        eVar.c(iVar);
        this.f22684a.b("onRequestIntegrityToken", new Object[0]);
        hVar.f22688d.getClass();
        int i3 = bundle.getInt("error");
        IntegrityServiceException integrityServiceException = i3 == 0 ? null : new IntegrityServiceException(i3, null);
        if (integrityServiceException != null) {
            iVar.c(integrityServiceException);
            return true;
        }
        String string = bundle.getString(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN);
        if (string == null) {
            iVar.c(new IntegrityServiceException(-100, null));
            return true;
        }
        bundle.getLong("request.token.sid");
        com.google.android.gms.measurement.internal.v vVar = new com.google.android.gms.measurement.internal.v();
        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b(10);
        bVar.k(string);
        bVar.g(vVar);
        iVar.d(bVar.o());
        return true;
    }
}
