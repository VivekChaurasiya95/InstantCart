package com.google.firebase.messaging;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements com.google.android.gms.tasks.f, FirebaseInstanceIdInternal.NewTokenListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23234a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ i(FirebaseMessaging firebaseMessaging, int i2) {
        this.f23234a = i2;
        this.b = firebaseMessaging;
    }

    @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal.NewTokenListener
    public void onNewToken(String str) {
        this.b.lambda$new$1(str);
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        int i2 = this.f23234a;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (i2) {
            case 0:
                firebaseMessaging.lambda$new$3((TopicsSubscriber) obj);
                break;
            default:
                firebaseMessaging.lambda$handleProxiedNotificationData$5((CloudMessage) obj);
                break;
        }
    }
}
