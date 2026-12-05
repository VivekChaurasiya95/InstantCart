package org.apache.commons.io.file;

import java.nio.file.Path;
import java.nio.file.spi.FileSystemProvider;
import java.util.function.Predicate;
import org.apache.commons.io.file.spi.FileSystemProviders;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88931a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f88931a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f88931a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return PathUtils.lambda$filterPaths$1((PathFilter) obj2, (Path) obj);
            default:
                return FileSystemProviders.lambda$getFileSystemProvider$0((String) obj2, (FileSystemProvider) obj);
        }
    }
}
