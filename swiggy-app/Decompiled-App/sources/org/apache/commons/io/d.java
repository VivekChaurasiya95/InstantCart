package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.function.IOFunction;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88921a;
    public final /* synthetic */ IOFileFilter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IOFileFilter f88922c;

    public /* synthetic */ d(IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2, int i2) {
        this.f88921a = i2;
        this.b = iOFileFilter;
        this.f88922c = iOFileFilter2;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        switch (this.f88921a) {
            case 0:
                return FileUtils.lambda$listFiles$9(this.b, this.f88922c, (File) obj);
            default:
                return FileUtils.lambda$listFilesAndDirs$11(this.b, this.f88922c, (File) obj);
        }
    }
}
