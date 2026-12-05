package org.apache.commons.io;

import java.nio.file.Path;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88923a;

    public /* synthetic */ e(int i2) {
        this.f88923a = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Path path = (Path) obj;
        switch (this.f88923a) {
            case 0:
                return path.toFile();
            default:
                return Objects.toString(path);
        }
    }
}
