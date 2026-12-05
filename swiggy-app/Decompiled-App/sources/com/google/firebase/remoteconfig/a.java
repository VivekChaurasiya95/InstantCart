package com.google.firebase.remoteconfig;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements com.google.android.gms.tasks.c, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseRemoteConfig f23254a;

    public /* synthetic */ a(FirebaseRemoteConfig firebaseRemoteConfig) {
        this.f23254a = firebaseRemoteConfig;
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        return Boolean.valueOf(this.f23254a.processActivatePutTask(task));
    }

    @Override // com.google.android.gms.tasks.h
    public Task then(Object obj) {
        return this.f23254a.lambda$fetchAndActivate$1((Void) obj);
    }
}
