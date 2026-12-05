package org.apache.commons.io.filefilter;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88937a;
    public final /* synthetic */ File b;

    public /* synthetic */ b(File file, int i2) {
        this.f88937a = i2;
        this.b = file;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f88937a;
        File file = this.b;
        switch (i2) {
            case 0:
                return AndFileFilter.lambda$accept$0(file, (IOFileFilter) obj);
            case 1:
                return OrFileFilter.lambda$accept$0(file, (IOFileFilter) obj);
            default:
                return WildcardFilter.lambda$accept$0(file, (String) obj);
        }
    }
}
