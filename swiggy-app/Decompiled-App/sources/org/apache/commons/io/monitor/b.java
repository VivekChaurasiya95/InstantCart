package org.apache.commons.io.monitor;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88993a;
    public final /* synthetic */ FileAlterationObserver b;

    public /* synthetic */ b(FileAlterationObserver fileAlterationObserver, int i2) {
        this.f88993a = i2;
        this.b = fileAlterationObserver;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f88993a;
        FileAlterationObserver fileAlterationObserver = this.b;
        switch (i2) {
            case 0:
                fileAlterationObserver.doCreate((FileEntry) obj);
                break;
            case 1:
                fileAlterationObserver.lambda$checkAndNotify$0((FileAlterationListener) obj);
                break;
            default:
                fileAlterationObserver.lambda$checkAndNotify$1((FileAlterationListener) obj);
                break;
        }
    }
}
