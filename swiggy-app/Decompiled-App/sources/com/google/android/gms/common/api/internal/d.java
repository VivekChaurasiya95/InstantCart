package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends BasePendingResult implements e {
    private final com.google.android.gms.common.api.i api;
    private final com.google.android.gms.common.api.c clientKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.google.android.gms.common.api.i iVar, com.google.android.gms.common.api.n nVar) {
        super(nVar);
        com.google.android.gms.common.internal.c0.j(nVar, "GoogleApiClient must not be null");
        com.google.android.gms.common.internal.c0.j(iVar, "Api must not be null");
        this.clientKey = iVar.b;
        this.api = iVar;
    }

    public abstract void doExecute(@NonNull com.google.android.gms.common.api.b bVar) throws RemoteException;

    public final com.google.android.gms.common.api.i getApi() {
        return this.api;
    }

    @NonNull
    public final com.google.android.gms.common.api.c getClientKey() {
        return this.clientKey;
    }

    public void onSetFailedResult(@NonNull com.google.android.gms.common.api.r rVar) {
    }

    public final void run(@NonNull com.google.android.gms.common.api.b bVar) throws DeadObjectException {
        try {
            doExecute(bVar);
        } catch (DeadObjectException e2) {
            setFailedResult(new Status(8, e2.getLocalizedMessage(), null, null));
            throw e2;
        } catch (RemoteException e3) {
            setFailedResult(new Status(8, e3.getLocalizedMessage(), null, null));
        }
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final void setFailedResult(@NonNull Status status) {
        com.google.android.gms.common.internal.c0.b(!status.a(), "Failed result must not be success");
        com.google.android.gms.common.api.r rVarCreateFailedResult = createFailedResult(status);
        setResult(rVarCreateFailedResult);
        onSetFailedResult(rVarCreateFailedResult);
    }

    public /* bridge */ /* synthetic */ void setResult(@NonNull Object obj) {
        setResult((com.google.android.gms.common.api.r) obj);
    }
}
