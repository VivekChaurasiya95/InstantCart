package org.apache.commons.io;

import j$.time.Instant;
import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88989a;
    public final /* synthetic */ File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Instant f88990c;

    public /* synthetic */ j(File file, Instant instant, int i2) {
        this.f88989a = i2;
        this.b = file;
        this.f88990c = instant;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        int i2 = this.f88989a;
        Instant instant = this.f88990c;
        File file = this.b;
        switch (i2) {
            case 0:
                return FileUtils.lambda$isFileOlder$5(file, instant);
            default:
                return FileUtils.lambda$isFileNewer$2(file, instant);
        }
    }
}
