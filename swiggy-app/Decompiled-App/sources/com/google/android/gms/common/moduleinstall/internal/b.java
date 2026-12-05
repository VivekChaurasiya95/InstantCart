package com.google.android.gms.common.moduleinstall.internal;

import android.os.IInterface;
import android.os.Parcel;
import androidx.work.impl.model.p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends zab implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20839a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i2, i iVar) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
        this.f20839a = i2;
        this.b = iVar;
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i2, Parcel parcel, Parcel parcel2, int i3) {
        i iVar = this.b;
        int i4 = this.f20839a;
        if (i2 == 1) {
            Status status = (Status) zac.zaa(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) zac.zaa(parcel, ModuleAvailabilityResponse.CREATOR);
            zac.zad(parcel);
            switch (i4) {
                case 0:
                    com.google.android.play.core.appupdate.b.M0(status, moduleAvailabilityResponse, iVar);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i2 == 2) {
            Status status2 = (Status) zac.zaa(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) zac.zaa(parcel, ModuleInstallResponse.CREATOR);
            zac.zad(parcel);
            switch (i4) {
                case 1:
                    com.google.android.play.core.appupdate.b.M0(status2, moduleInstallResponse, iVar);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i2 == 3) {
            zac.zad(parcel);
            p.k();
            return false;
        }
        if (i2 != 4) {
            return false;
        }
        zac.zad(parcel);
        p.k();
        return false;
    }
}
