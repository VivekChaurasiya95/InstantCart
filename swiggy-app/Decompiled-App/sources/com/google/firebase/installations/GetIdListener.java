package com.google.firebase.installations;

import com.google.android.gms.tasks.i;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes.dex */
class GetIdListener implements StateListener {
    final i taskCompletionSource;

    public GetIdListener(i iVar) {
        this.taskCompletionSource = iVar;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onException(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onStateReached(PersistedInstallationEntry persistedInstallationEntry) {
        if (!persistedInstallationEntry.isUnregistered() && !persistedInstallationEntry.isRegistered() && !persistedInstallationEntry.isErrored()) {
            return false;
        }
        this.taskCompletionSource.d(persistedInstallationEntry.getFirebaseInstallationId());
        return true;
    }
}
