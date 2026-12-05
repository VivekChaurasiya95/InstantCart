package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88971a;
    public final /* synthetic */ File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f88972c;

    public /* synthetic */ h(File file, File file2, int i2) {
        this.f88971a = i2;
        this.b = file;
        this.f88972c = file2;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        switch (this.f88971a) {
            case 0:
                return FileUtils.lambda$isFileNewer$1(this.b, this.f88972c);
            default:
                return FileUtils.lambda$isFileOlder$4(this.b, this.f88972c);
        }
    }
}
