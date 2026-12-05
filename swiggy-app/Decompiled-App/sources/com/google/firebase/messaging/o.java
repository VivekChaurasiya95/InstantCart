package com.google.firebase.messaging;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements com.google.android.gms.tasks.c, OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23241a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i2) {
        this.f23241a = i2;
        this.b = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i2 = this.f23241a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                ((WithinAppServiceConnection.BindRequest) obj).finish();
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        return ((GmsRpc) this.b).lambda$extractResponseWhenComplete$0(task);
    }
}
