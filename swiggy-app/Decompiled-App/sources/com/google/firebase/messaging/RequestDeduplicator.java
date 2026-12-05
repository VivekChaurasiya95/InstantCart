package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
class RequestDeduplicator {
    private final Executor executor;
    private final Map<String, Task<String>> getTokenRequests = new androidx.collection.g(0);

    public interface GetTokenRequest {
        Task<String> start();
    }

    public RequestDeduplicator(Executor executor) {
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$getOrStartGetTokenRequest$0(String str, Task task) throws Exception {
        synchronized (this) {
            this.getTokenRequests.remove(str);
        }
        return task;
    }

    public synchronized Task<String> getOrStartGetTokenRequest(final String str, GetTokenRequest getTokenRequest) {
        Task<String> task = this.getTokenRequests.get(str);
        if (task != null) {
            if (Log.isLoggable(Constants.TAG, 3)) {
                LogInstrumentation.d(Constants.TAG, "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable(Constants.TAG, 3)) {
            LogInstrumentation.d(Constants.TAG, "Making new request for: " + str);
        }
        Task<String> taskL = getTokenRequest.start().l(this.executor, new com.google.android.gms.tasks.c() { // from class: com.google.firebase.messaging.s
            @Override // com.google.android.gms.tasks.c
            public final Object then(Task task2) {
                return this.f23245a.lambda$getOrStartGetTokenRequest$0(str, task2);
            }
        });
        this.getTokenRequests.put(str, taskL);
        return taskL;
    }
}
