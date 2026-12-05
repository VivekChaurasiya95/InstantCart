package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements com.google.android.gms.tasks.c, com.google.android.gms.tasks.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f23227a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23228c;

    public /* synthetic */ d(Context context, Intent intent, boolean z) {
        this.b = context;
        this.f23228c = intent;
        this.f23227a = z;
    }

    @Override // com.google.android.gms.tasks.h
    public Task then(Object obj) {
        return ((ConfigCacheClient) this.b).lambda$put$1(this.f23227a, (ConfigContainer) this.f23228c, (Void) obj);
    }

    public /* synthetic */ d(ConfigCacheClient configCacheClient, boolean z, ConfigContainer configContainer) {
        this.b = configCacheClient;
        this.f23227a = z;
        this.f23228c = configContainer;
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        return FcmBroadcastProcessor.lambda$startMessagingService$2((Context) this.b, (Intent) this.f23228c, this.f23227a, task);
    }
}
