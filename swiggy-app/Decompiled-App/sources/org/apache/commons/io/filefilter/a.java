package org.apache.commons.io.filefilter;

import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88935a;
    public final /* synthetic */ Path b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BasicFileAttributes f88936c;

    public /* synthetic */ a(Path path, BasicFileAttributes basicFileAttributes, int i2) {
        this.f88935a = i2;
        this.b = path;
        this.f88936c = basicFileAttributes;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f88935a) {
            case 0:
                return AndFileFilter.lambda$accept$2(this.b, this.f88936c, (IOFileFilter) obj);
            default:
                return OrFileFilter.lambda$accept$2(this.b, this.f88936c, (IOFileFilter) obj);
        }
    }
}
