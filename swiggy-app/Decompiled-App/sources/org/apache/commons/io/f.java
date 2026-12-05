package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88924a;
    public final /* synthetic */ File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f88925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f88926d;

    public /* synthetic */ f(File file, boolean z, String[] strArr, int i2) {
        this.f88924a = i2;
        this.b = file;
        this.f88925c = z;
        this.f88926d = strArr;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        switch (this.f88924a) {
            case 0:
                return FileUtils.streamFiles(this.b, this.f88925c, this.f88926d);
            default:
                return FileUtils.streamFiles(this.b, this.f88925c, this.f88926d);
        }
    }
}
