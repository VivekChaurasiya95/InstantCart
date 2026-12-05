package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88919a;
    public final /* synthetic */ File b;

    public /* synthetic */ c(File file, int i2) {
        this.f88919a = i2;
        this.b = file;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        int i2 = this.f88919a;
        File file = this.b;
        switch (i2) {
            case 0:
                return FileUtils.lambda$sizeOf$13(file);
            case 1:
                return FileUtils.lambda$sizeOfDirectoryAsBigInteger$16(file);
            case 2:
                return FileUtils.lambda$sizeOfDirectory$15(file);
            case 3:
                return FileUtils.lambda$sizeOfAsBigInteger$14(file);
            default:
                return FileUtils.lambda$readFileToString$12(file);
        }
    }
}
