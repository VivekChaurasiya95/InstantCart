package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.r;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f12776a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f12777c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f12778d = new b(this, 0);

    public c(ExecutorService executorService) {
        r rVar = new r(executorService);
        this.f12776a = rVar;
        this.b = n.p(rVar);
    }
}
