package org.apache.commons.io.output;

import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.Utils;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import org.apache.commons.io.function.IOTriConsumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements IOTriConsumer, com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f88999a;

    public /* synthetic */ d(Object obj) {
        this.f88999a = obj;
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public void accept(Object obj, Object obj2, Object obj3) throws IOException {
        ((UncheckedFilterOutputStream) this.f88999a).lambda$write$3((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        return Utils.lambda$awaitEvenIfOnMainThread$0((CountDownLatch) this.f88999a, task);
    }
}
