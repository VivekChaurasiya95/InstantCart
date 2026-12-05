package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements OnCompleteListener, com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f23251a;

    public /* synthetic */ v(Object obj) {
        this.f23251a = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        WakeLockHolder.completeWakefulIntent((Intent) this.f23251a);
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.f23251a).lambda$setNotificationDelegationEnabled$6((Void) obj);
    }
}
