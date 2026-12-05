package krrvc;

import android.net.Uri;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class jmbjl implements jmjou.rmqfk {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final ThreadPoolExecutor f88732irjuc = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors() * 2, 100, TimeUnit.SECONDS, new ArrayBlockingQueue(100));

    public static class irjuc {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public static final Uri f88733irjuc = Uri.parse("upi://pay");
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }
}
