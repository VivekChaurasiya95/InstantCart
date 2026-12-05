package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements com.google.android.gms.tasks.c {
    public static final /* synthetic */ c b = new c(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c f20536c = new c(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20537a;

    public /* synthetic */ c(int i2) {
        this.f20537a = i2;
    }

    @Override // com.google.android.gms.tasks.c
    public final Object then(Task task) throws IOException {
        switch (this.f20537a) {
            case 0:
                if (task.r()) {
                    return (Bundle) task.n();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    LogInstrumentation.d("Rpc", "Error making request: ".concat(String.valueOf(task.m())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.m());
            default:
                Intent intent = (Intent) ((Bundle) task.n()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
        }
    }
}
