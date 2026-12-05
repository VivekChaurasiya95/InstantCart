package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements IOSupplier, com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88969a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f88970c;

    public /* synthetic */ g(Object obj, long j2, int i2) {
        this.f88969a = i2;
        this.b = obj;
        this.f88970c = j2;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        int i2 = this.f88969a;
        long j2 = this.f88970c;
        File file = (File) this.b;
        switch (i2) {
            case 0:
                return FileUtils.lambda$isFileNewer$3(file, j2);
            default:
                return FileUtils.lambda$isFileOlder$6(file, j2);
        }
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        ((com.google.android.exoplayer2.analytics.c) obj).onAudioPositionAdvancing((com.google.android.exoplayer2.analytics.a) this.b, this.f88970c);
    }
}
