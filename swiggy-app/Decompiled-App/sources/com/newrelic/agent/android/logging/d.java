package com.newrelic.agent.android.logging;

import java.io.Closeable;
import java.io.File;
import java.util.function.Consumer;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.monitor.FileAlterationObserver;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24911a;

    public /* synthetic */ d(int i2) {
        this.f24911a = i2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f24911a) {
            case 0:
                LogReporter.lambda$cleanup$7((File) obj);
                break;
            case 1:
                LogReporter.lambda$recover$9((File) obj);
                break;
            case 2:
                IOUtils.closeQuietly((Closeable) obj);
                break;
            default:
                ((FileAlterationObserver) obj).checkAndNotify();
                break;
        }
    }
}
