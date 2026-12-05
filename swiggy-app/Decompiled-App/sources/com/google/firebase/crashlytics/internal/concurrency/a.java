package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.c;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23199a;
    public final /* synthetic */ Callable b;

    public /* synthetic */ a(Callable callable, int i2) {
        this.f23199a = i2;
        this.b = callable;
    }

    @Override // com.google.android.gms.tasks.c
    public final Object then(Task task) {
        int i2 = this.f23199a;
        Callable callable = this.b;
        switch (i2) {
            case 0:
                return CrashlyticsWorker.lambda$submit$0(callable, task);
            case 1:
                return CrashlyticsWorker.lambda$submitTask$2(callable, task);
            case 2:
                return CrashlyticsWorker.lambda$submitTask$3(callable, task);
            default:
                return CrashlyticsWorker.lambda$submitTaskOnSuccess$4(callable, task);
        }
    }
}
