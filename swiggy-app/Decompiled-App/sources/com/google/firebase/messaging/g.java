package com.google.firebase.messaging;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23231a;
    public final /* synthetic */ FirebaseMessaging b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.tasks.i f23232c;

    public /* synthetic */ g(FirebaseMessaging firebaseMessaging, com.google.android.gms.tasks.i iVar, int i2) {
        this.f23231a = i2;
        this.b = firebaseMessaging;
        this.f23232c = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23231a;
        com.google.android.gms.tasks.i iVar = this.f23232c;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (i2) {
            case 0:
                firebaseMessaging.lambda$deleteToken$9(iVar);
                break;
            case 1:
                firebaseMessaging.lambda$getToken$7(iVar);
                break;
            default:
                firebaseMessaging.lambda$deleteToken$8(iVar);
                break;
        }
    }
}
