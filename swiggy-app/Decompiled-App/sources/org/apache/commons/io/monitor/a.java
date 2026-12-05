package org.apache.commons.io.monitor;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88992a;
    public final /* synthetic */ FileEntry b;

    public /* synthetic */ a(FileEntry fileEntry, int i2) {
        this.f88992a = i2;
        this.b = fileEntry;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f88992a;
        FileEntry fileEntry = this.b;
        FileAlterationListener fileAlterationListener = (FileAlterationListener) obj;
        switch (i2) {
            case 0:
                FileAlterationObserver.lambda$doCreate$2(fileEntry, fileAlterationListener);
                break;
            default:
                FileAlterationObserver.lambda$doDelete$3(fileEntry, fileAlterationListener);
                break;
        }
    }
}
