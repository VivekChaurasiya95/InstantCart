package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.ads.internal.client.m;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.internal.v;
import com.google.android.gms.common.api.internal.z0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.w;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.p000authapi.zbb;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends zbb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RevocationBoundService f20524a;

    public j(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        this.f20524a = revocationBoundService;
    }

    public final void d() {
        if (!o.C(this.f20524a, Binder.getCallingUid())) {
            throw new SecurityException(l.j(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int i2, Parcel parcel, Parcel parcel2, int i3) {
        BasePendingResult basePendingResultDoWrite;
        BasePendingResult basePendingResultDoWrite2;
        String strE;
        RevocationBoundService revocationBoundService = this.f20524a;
        if (i2 != 1) {
            if (i2 != 2) {
                return false;
            }
            d();
            h.o0(revocationBoundService).p0();
            return true;
        }
        d();
        a aVarA = a.a(revocationBoundService);
        GoogleSignInAccount googleSignInAccountB = aVarA.b();
        GoogleSignInOptions googleSignInOptionsA = GoogleSignInOptions.f20473k;
        if (googleSignInAccountB != null) {
            String strE2 = aVarA.e("defaultGoogleSignInAccount");
            if (TextUtils.isEmpty(strE2) || (strE = aVarA.e(a.f("googleSignInOptions", strE2))) == null) {
                googleSignInOptionsA = null;
            } else {
                try {
                    googleSignInOptionsA = GoogleSignInOptions.a(strE);
                } catch (JSONException unused) {
                    googleSignInOptionsA = null;
                }
            }
        }
        GoogleSignInOptions googleSignInOptions = googleSignInOptionsA;
        c0.i(googleSignInOptions);
        com.google.android.gms.auth.api.signin.a aVar = new com.google.android.gms.auth.api.signin.a(this.f20524a, null, com.google.android.gms.auth.api.a.f20350a, googleSignInOptions, new com.google.android.gms.common.api.j(new com.moengage.firebase.a(22), Looper.getMainLooper()));
        int i4 = 3;
        if (googleSignInAccountB != null) {
            n nVarAsGoogleApiClient = aVar.asGoogleApiClient();
            Context applicationContext = aVar.getApplicationContext();
            boolean z = aVar.c() == 3;
            g.f20521a.a("Revoking access", new Object[0]);
            String strE3 = a.a(applicationContext).e("refreshToken");
            g.a(applicationContext);
            if (!z) {
                basePendingResultDoWrite2 = ((f0) nVarAsGoogleApiClient).b.doWrite(new f(nVarAsGoogleApiClient, 1));
            } else if (strE3 == null) {
                com.google.android.gms.common.logging.a aVar2 = b.f20507c;
                Status status = new Status(4, null, null, null);
                c0.b(!status.a(), "Status code must not be SUCCESS");
                basePendingResultDoWrite2 = new w(status);
                basePendingResultDoWrite2.setResult(status);
            } else {
                b bVar = new b(strE3);
                new Thread(bVar).start();
                basePendingResultDoWrite2 = bVar.b;
            }
            basePendingResultDoWrite2.addStatusListener(new z0(basePendingResultDoWrite2, new com.google.android.gms.tasks.i(), new m(i4)));
        } else {
            n nVarAsGoogleApiClient2 = aVar.asGoogleApiClient();
            Context applicationContext2 = aVar.getApplicationContext();
            boolean z2 = aVar.c() == 3;
            g.f20521a.a("Signing out", new Object[0]);
            g.a(applicationContext2);
            if (z2) {
                basePendingResultDoWrite = new v(nVarAsGoogleApiClient2);
                basePendingResultDoWrite.setResult(Status.f20586e);
            } else {
                basePendingResultDoWrite = ((f0) nVarAsGoogleApiClient2).b.doWrite(new f(nVarAsGoogleApiClient2, 0));
            }
            basePendingResultDoWrite.addStatusListener(new z0(basePendingResultDoWrite, new com.google.android.gms.tasks.i(), new m(i4)));
        }
        return true;
    }
}
