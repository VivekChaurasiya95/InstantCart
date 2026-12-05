package com.google.firebase.messaging;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements com.google.android.gms.tasks.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23230a;
    public final /* synthetic */ String b;

    public /* synthetic */ f(String str, int i2) {
        this.f23230a = i2;
        this.b = str;
    }

    @Override // com.google.android.gms.tasks.h
    public final Task then(Object obj) {
        int i2 = this.f23230a;
        String str = this.b;
        TopicsSubscriber topicsSubscriber = (TopicsSubscriber) obj;
        switch (i2) {
            case 0:
                return FirebaseMessaging.lambda$subscribeToTopic$10(str, topicsSubscriber);
            default:
                return FirebaseMessaging.lambda$unsubscribeFromTopic$11(str, topicsSubscriber);
        }
    }
}
