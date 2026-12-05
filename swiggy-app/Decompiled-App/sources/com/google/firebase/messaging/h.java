package com.google.firebase.messaging;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23233a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f23233a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23233a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((FirebaseMessaging) obj).lambda$new$2();
                break;
            case 1:
                ((FirebaseMessaging) obj).lambda$new$4();
                break;
            default:
                ((WithinAppServiceConnection.BindRequest) obj).lambda$arrangeTimeout$0();
                break;
        }
    }
}
