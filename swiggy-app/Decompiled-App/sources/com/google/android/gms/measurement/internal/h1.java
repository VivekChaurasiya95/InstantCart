package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzbw;
import com.google.android.gms.internal.measurement.zzbx;
import com.google.android.gms.internal.measurement.zzpi;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 extends zzbx implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3 f21450a;
    public Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21451c;

    public h1(u3 u3Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        com.google.android.gms.common.internal.c0.i(u3Var);
        this.f21450a = u3Var;
        this.f21451c = null;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final byte[] D(zzbh zzbhVar, String str) {
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.i(zzbhVar);
        k(str, true);
        u3 u3Var = this.f21450a;
        j0 j0Var = u3Var.zzj().n;
        f1 f1Var = u3Var.f21669l;
        g0 g0Var = f1Var.f21422m;
        String str2 = zzbhVar.f21747a;
        j0Var.c("Log and bundle. event", g0Var.c(str2));
        ((com.google.android.gms.common.util.c) u3Var.zzb()).getClass();
        long jNanoTime = System.nanoTime() / Constants.Network.MAX_PAYLOAD_SIZE;
        try {
            byte[] bArr = (byte[]) u3Var.zzl().D(new x0(this, zzbhVar, str)).get();
            if (bArr == null) {
                u3Var.zzj().f21443g.c("Log and bundle returned null. appId", h0.z(str));
                bArr = new byte[0];
            }
            ((com.google.android.gms.common.util.c) u3Var.zzb()).getClass();
            u3Var.zzj().n.d("Log and bundle processed. event, size, time_ms", f1Var.f21422m.c(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / Constants.Network.MAX_PAYLOAD_SIZE) - jNanoTime));
            return bArr;
        } catch (InterruptedException e2) {
            e = e2;
            u3Var.zzj().f21443g.d("Failed to log and bundle. appId, event, error", h0.z(str), f1Var.f21422m.c(str2), e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            u3Var.zzj().f21443g.d("Failed to log and bundle. appId, event, error", h0.z(str), f1Var.f21422m.c(str2), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void F(zzbh zzbhVar, zzp zzpVar) {
        com.google.android.gms.common.internal.c0.i(zzbhVar);
        q(zzpVar);
        r(new androidx.core.provider.j(this, zzbhVar, zzpVar, false, 7));
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void G(zzp zzpVar) {
        q(zzpVar);
        r(new i1(this, zzpVar, 1));
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void K(zzaf zzafVar, zzp zzpVar) {
        com.google.android.gms.common.internal.c0.i(zzafVar);
        com.google.android.gms.common.internal.c0.i(zzafVar.f21736c);
        q(zzpVar);
        zzaf zzafVar2 = new zzaf(zzafVar);
        zzafVar2.f21735a = zzpVar.f21758a;
        r(new androidx.core.provider.j(this, zzafVar2, zzpVar, false, 5));
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void N(zzp zzpVar) {
        q(zzpVar);
        r(new g1(this, zzpVar, 2));
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void O(zzp zzpVar) {
        com.google.android.gms.common.internal.c0.f(zzpVar.f21758a);
        k(zzpVar.f21758a, false);
        r(new g1(this, zzpVar, 3));
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final zzak R(zzp zzpVar) {
        q(zzpVar);
        String str = zzpVar.f21758a;
        com.google.android.gms.common.internal.c0.f(str);
        u3 u3Var = this.f21450a;
        try {
            return (zzak) u3Var.zzl().D(new m1(0, this, zzpVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            u3Var.zzj().f21443g.a(h0.z(str), "Failed to get consent. appId", e2);
            return new zzak(null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final String Z(zzp zzpVar) {
        q(zzpVar);
        u3 u3Var = this.f21450a;
        try {
            return (String) u3Var.zzl().z(new m1(2, u3Var, zzpVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            u3Var.zzj().f21443g.a(h0.z(zzpVar.f21758a), "Failed to get app instance id. appId", e2);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List a(Bundle bundle, zzp zzpVar) {
        q(zzpVar);
        String str = zzpVar.f21758a;
        com.google.android.gms.common.internal.c0.i(str);
        u3 u3Var = this.f21450a;
        try {
            return (List) u3Var.zzl().z(new n1(this, zzpVar, bundle)).get();
        } catch (InterruptedException | ExecutionException e2) {
            u3Var.zzj().f21443g.a(h0.z(str), "Failed to get trigger URIs. appId", e2);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void c0(Bundle bundle, zzp zzpVar) {
        if (zzpi.zza() && this.f21450a.M().I(null, t.j1)) {
            q(zzpVar);
            String str = zzpVar.f21758a;
            com.google.android.gms.common.internal.c0.i(str);
            j1 j1Var = new j1(0);
            j1Var.b = this;
            j1Var.f21485c = bundle;
            j1Var.f21486d = str;
            r(j1Var);
        }
    }

    public final void d(Runnable runnable) {
        u3 u3Var = this.f21450a;
        if (u3Var.zzl().G()) {
            runnable.run();
        } else {
            u3Var.zzl().F(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List e(String str, String str2, zzp zzpVar) {
        q(zzpVar);
        String str3 = zzpVar.f21758a;
        com.google.android.gms.common.internal.c0.i(str3);
        u3 u3Var = this.f21450a;
        try {
            return (List) u3Var.zzl().z(new l1(this, str3, str, str2, 1)).get();
        } catch (InterruptedException | ExecutionException e2) {
            u3Var.zzj().f21443g.c("Failed to get conditional user properties", e2);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List g(String str, String str2, String str3, boolean z) {
        k(str, true);
        u3 u3Var = this.f21450a;
        try {
            List<y3> list = (List) u3Var.zzl().z(new l1(this, str, str2, str3, 2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (y3 y3Var : list) {
                if (z || !a4.B0(y3Var.f21727c)) {
                    arrayList.add(new zzok(y3Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            u3Var.zzj().f21443g.a(h0.z(str), "Failed to get user properties as. appId", e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e3) {
            e = e3;
            u3Var.zzj().f21443g.a(h0.z(str), "Failed to get user properties as. appId", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void i0(zzp zzpVar) {
        q(zzpVar);
        r(new g1(this, zzpVar, 1));
    }

    public final void k(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        u3 u3Var = this.f21450a;
        if (zIsEmpty) {
            u3Var.zzj().f21443g.b("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.b == null) {
                    this.b = Boolean.valueOf("com.google.android.gms".equals(this.f21451c) || in.swiggy.android.widget.rxcards.viewmodels.rig.o.C(u3Var.f21669l.f21411a, Binder.getCallingUid()) || com.google.android.gms.common.f.a(u3Var.f21669l.f21411a).b(Binder.getCallingUid()));
                }
                if (this.b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e2) {
                u3Var.zzj().f21443g.c("Measurement Service called with invalid calling package. appId", h0.z(str));
                throw e2;
            }
        }
        if (this.f21451c == null) {
            Context context = u3Var.f21669l.f21411a;
            int callingUid = Binder.getCallingUid();
            int i2 = com.google.android.gms.common.e.f20708e;
            if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.e0(context, callingUid, str)) {
                this.f21451c = str;
            }
        }
        if (str.equals(this.f21451c)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void m0(zzp zzpVar) {
        com.google.android.gms.common.internal.c0.f(zzpVar.f21758a);
        com.google.android.gms.common.internal.c0.i(zzpVar.v);
        g1 g1Var = new g1();
        g1Var.f21432c = this;
        g1Var.b = zzpVar;
        d(g1Var);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void n(long j2, String str, String str2, String str3) {
        r(new k1(this, str2, str3, str, j2, 0));
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List o(String str, String str2, String str3) {
        k(str, true);
        u3 u3Var = this.f21450a;
        try {
            return (List) u3Var.zzl().z(new l1(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e2) {
            u3Var.zzj().f21443g.c("Failed to get conditional user properties as", e2);
            return Collections.EMPTY_LIST;
        }
    }

    public final void q(zzp zzpVar) {
        com.google.android.gms.common.internal.c0.i(zzpVar);
        String str = zzpVar.f21758a;
        com.google.android.gms.common.internal.c0.f(str);
        k(str, false);
        this.f21450a.W().h0(zzpVar.b, zzpVar.q);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void q0(zzp zzpVar) {
        com.google.android.gms.common.internal.c0.f(zzpVar.f21758a);
        com.google.android.gms.common.internal.c0.i(zzpVar.v);
        d(new i1(this, zzpVar, 2));
    }

    public final void r(Runnable runnable) {
        u3 u3Var = this.f21450a;
        if (u3Var.zzl().G()) {
            runnable.run();
        } else {
            u3Var.zzl().E(runnable);
        }
    }

    public final void u(zzbh zzbhVar, zzp zzpVar) {
        u3 u3Var = this.f21450a;
        u3Var.X();
        u3Var.m(zzbhVar, zzpVar);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List v0(String str, String str2, boolean z, zzp zzpVar) {
        q(zzpVar);
        String str3 = zzpVar.f21758a;
        com.google.android.gms.common.internal.c0.i(str3);
        u3 u3Var = this.f21450a;
        try {
            List<y3> list = (List) u3Var.zzl().z(new l1(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (y3 y3Var : list) {
                if (z || !a4.B0(y3Var.f21727c)) {
                    arrayList.add(new zzok(y3Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            u3Var.zzj().f21443g.a(h0.z(str3), "Failed to query user properties. appId", e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e3) {
            e = e3;
            u3Var.zzj().f21443g.a(h0.z(str3), "Failed to query user properties. appId", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void x0(zzok zzokVar, zzp zzpVar) {
        com.google.android.gms.common.internal.c0.i(zzokVar);
        q(zzpVar);
        r(new androidx.core.provider.j(this, zzokVar, zzpVar, false, 8));
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void z0(zzp zzpVar) {
        com.google.android.gms.common.internal.c0.f(zzpVar.f21758a);
        com.google.android.gms.common.internal.c0.i(zzpVar.v);
        i1 i1Var = new i1();
        i1Var.f21469c = this;
        i1Var.b = zzpVar;
        d(i1Var);
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
        ArrayList arrayList;
        switch (i2) {
            case 1:
                zzbh zzbhVar = (zzbh) zzbw.zza(parcel, zzbh.CREATOR);
                zzp zzpVar = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                F(zzbhVar, zzpVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzok zzokVar = (zzok) zzbw.zza(parcel, zzok.CREATOR);
                zzp zzpVar2 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                x0(zzokVar, zzpVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            default:
                return false;
            case 4:
                zzp zzpVar3 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                N(zzpVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbh zzbhVar2 = (zzbh) zzbw.zza(parcel, zzbh.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                zzbw.zzb(parcel);
                com.google.android.gms.common.internal.c0.i(zzbhVar2);
                com.google.android.gms.common.internal.c0.f(string);
                k(string, true);
                r(new androidx.core.provider.j(this, zzbhVar2, string, false, 6));
                parcel2.writeNoException();
                return true;
            case 6:
                zzp zzpVar4 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                i0(zzpVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzp zzpVar5 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                boolean zZzc = zzbw.zzc(parcel);
                zzbw.zzb(parcel);
                q(zzpVar5);
                String str = zzpVar5.f21758a;
                com.google.android.gms.common.internal.c0.i(str);
                u3 u3Var = this.f21450a;
                try {
                    List<y3> list = (List) u3Var.zzl().z(new m1(1, this, str)).get();
                    arrayList = new ArrayList(list.size());
                    for (y3 y3Var : list) {
                        if (zZzc || !a4.B0(y3Var.f21727c)) {
                            arrayList.add(new zzok(y3Var));
                        }
                        break;
                    }
                } catch (InterruptedException e2) {
                    e = e2;
                    u3Var.zzj().f21443g.a(h0.z(str), "Failed to get user properties. appId", e);
                    arrayList = null;
                } catch (ExecutionException e3) {
                    e = e3;
                    u3Var.zzj().f21443g.a(h0.z(str), "Failed to get user properties. appId", e);
                    arrayList = null;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                zzbh zzbhVar3 = (zzbh) zzbw.zza(parcel, zzbh.CREATOR);
                String string2 = parcel.readString();
                zzbw.zzb(parcel);
                byte[] bArrD = D(zzbhVar3, string2);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrD);
                return true;
            case 10:
                long j2 = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                zzbw.zzb(parcel);
                n(j2, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                zzp zzpVar6 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                String strZ = Z(zzpVar6);
                parcel2.writeNoException();
                parcel2.writeString(strZ);
                return true;
            case 12:
                zzaf zzafVar = (zzaf) zzbw.zza(parcel, zzaf.CREATOR);
                zzp zzpVar7 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                K(zzafVar, zzpVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzaf zzafVar2 = (zzaf) zzbw.zza(parcel, zzaf.CREATOR);
                zzbw.zzb(parcel);
                com.google.android.gms.common.internal.c0.i(zzafVar2);
                com.google.android.gms.common.internal.c0.i(zzafVar2.f21736c);
                com.google.android.gms.common.internal.c0.f(zzafVar2.f21735a);
                k(zzafVar2.f21735a, true);
                r(new com.google.common.util.concurrent.h(this, new zzaf(zzafVar2), false, 12));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                boolean zZzc2 = zzbw.zzc(parcel);
                zzp zzpVar8 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                List listV0 = v0(string6, string7, zZzc2, zzpVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listV0);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                boolean zZzc3 = zzbw.zzc(parcel);
                zzbw.zzb(parcel);
                List listG = g(string8, string9, string10, zZzc3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listG);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                zzp zzpVar9 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                List listE = e(string11, string12, zzpVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listE);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                zzbw.zzb(parcel);
                List listO = o(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listO);
                return true;
            case 18:
                zzp zzpVar10 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                O(zzpVar10);
                parcel2.writeNoException();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Bundle bundle = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzp zzpVar11 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                mo237a(bundle, zzpVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzp zzpVar12 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                q0(zzpVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                zzp zzpVar13 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                zzak zzakVarR = R(zzpVar13);
                parcel2.writeNoException();
                zzbw.zzb(parcel2, zzakVarR);
                return true;
            case 24:
                zzp zzpVar14 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                Bundle bundle2 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzbw.zzb(parcel);
                List listA = a(bundle2, zzpVar14);
                parcel2.writeNoException();
                parcel2.writeTypedList(listA);
                return true;
            case 25:
                zzp zzpVar15 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                m0(zzpVar15);
                parcel2.writeNoException();
                return true;
            case 26:
                zzp zzpVar16 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                z0(zzpVar16);
                parcel2.writeNoException();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                zzp zzpVar17 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                G(zzpVar17);
                parcel2.writeNoException();
                return true;
            case 28:
                Bundle bundle3 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzp zzpVar18 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                c0(bundle3, zzpVar18);
                parcel2.writeNoException();
                return true;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c0
    /* JADX INFO: renamed from: a */
    public final void mo237a(Bundle bundle, zzp zzpVar) {
        q(zzpVar);
        String str = zzpVar.f21758a;
        com.google.android.gms.common.internal.c0.i(str);
        j1 j1Var = new j1(1);
        j1Var.b = this;
        j1Var.f21485c = bundle;
        j1Var.f21486d = str;
        r(j1Var);
    }
}
