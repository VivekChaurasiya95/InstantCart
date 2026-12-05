package androidx.work.impl;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/WorkerStoppedException;", "Ljava/util/concurrent/CancellationException;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WorkerStoppedException extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12401a;

    public WorkerStoppedException(int i2) {
        this.f12401a = i2;
    }
}
