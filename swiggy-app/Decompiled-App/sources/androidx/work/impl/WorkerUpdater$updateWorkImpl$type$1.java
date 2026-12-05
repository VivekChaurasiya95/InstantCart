package androidx.work.impl;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/impl/model/s;", "spec", "", "invoke", "(Landroidx/work/impl/model/s;)Ljava/lang/String;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WorkerUpdater$updateWorkImpl$type$1 extends Lambda implements Function1<androidx.work.impl.model.s, String> {
    public static final WorkerUpdater$updateWorkImpl$type$1 b = new WorkerUpdater$updateWorkImpl$type$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.work.impl.model.s sVar = (androidx.work.impl.model.s) obj;
        sVar.getClass();
        return sVar.d() ? "Periodic" : "OneTime";
    }
}
