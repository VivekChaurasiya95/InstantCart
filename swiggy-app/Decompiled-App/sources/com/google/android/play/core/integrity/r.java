package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.api.ApiException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.play.integrity.internal.j implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f22707a;
    public final /* synthetic */ t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.t f22709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f22710e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(t tVar, com.google.android.gms.tasks.i iVar, int i2) {
        this(tVar, iVar, (byte) 0);
        this.f22708c = i2;
        switch (i2) {
            case 1:
                this.f22710e = tVar;
                this(tVar, iVar, (byte) 0);
                this.f22709d = new com.google.android.play.integrity.internal.t("OnWarmUpIntegrityTokenCallback");
                break;
            default:
                this.f22710e = tVar;
                this.f22709d = new com.google.android.play.integrity.internal.t("OnRequestIntegrityTokenCallback");
                break;
        }
    }

    @Override // com.google.android.play.integrity.internal.j
    public final boolean d(int i2, Parcel parcel) {
        t tVar = this.f22710e;
        com.google.android.play.integrity.internal.t tVar2 = this.f22709d;
        int i3 = this.f22708c;
        com.google.android.gms.tasks.i iVar = this.f22707a;
        if (i2 == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) com.google.android.play.integrity.internal.l.a(parcel);
            com.google.android.play.integrity.internal.l.b(parcel);
            switch (i3) {
                case 1:
                    q(bundle);
                    tVar2.b("onWarmUpExpressIntegrityToken", new Object[0]);
                    ApiException apiExceptionA = tVar.f22713d.a(bundle);
                    if (apiExceptionA != null) {
                        iVar.c(apiExceptionA);
                        return true;
                    }
                    iVar.d(Long.valueOf(bundle.getLong("warm.up.sid")));
                    return true;
                default:
                    q(bundle);
                    return true;
            }
        }
        if (i2 != 3) {
            t tVar3 = this.b;
            if (i2 == 4) {
                Parcelable.Creator creator2 = Bundle.CREATOR;
                com.google.android.play.integrity.internal.l.b(parcel);
                tVar3.f22714e.c(iVar);
                return true;
            }
            if (i2 != 5) {
                return false;
            }
            Parcelable.Creator creator3 = Bundle.CREATOR;
            com.google.android.play.integrity.internal.l.b(parcel);
            tVar3.f22714e.c(iVar);
            return true;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) com.google.android.play.integrity.internal.l.a(parcel);
        com.google.android.play.integrity.internal.l.b(parcel);
        switch (i3) {
            case 0:
                k(bundle2);
                tVar2.b("onRequestExpressIntegrityToken", new Object[0]);
                ApiException apiExceptionA2 = tVar.f22713d.a(bundle2);
                if (apiExceptionA2 != null) {
                    iVar.c(apiExceptionA2);
                    return true;
                }
                bundle2.getLong("request.token.sid");
                defpackage.w.l("UID: [", "]  PID: [", Process.myUid(), Process.myPid(), "] ").concat("IntegrityDialogWrapper");
                String string = bundle2.getString(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN);
                if (string != null) {
                    iVar.d(new v(string));
                    return true;
                }
                com.google.gson.internal.c.s("Null token");
                return true;
            default:
                k(bundle2);
                return true;
        }
    }

    public final void k(Bundle bundle) {
        this.b.f22714e.c(this.f22707a);
    }

    public final void q(Bundle bundle) {
        this.b.f22714e.c(this.f22707a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, com.google.android.gms.tasks.i iVar, byte b) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = tVar;
        this.f22707a = iVar;
    }
}
