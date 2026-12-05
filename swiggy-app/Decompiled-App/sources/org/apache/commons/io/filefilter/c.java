package org.apache.commons.io.filefilter;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88938a;
    public final /* synthetic */ File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f88939c;

    public /* synthetic */ c(File file, int i2, String str) {
        this.f88938a = i2;
        this.b = file;
        this.f88939c = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f88938a) {
            case 0:
                return AndFileFilter.lambda$accept$1(this.b, this.f88939c, (IOFileFilter) obj);
            default:
                return OrFileFilter.lambda$accept$1(this.b, this.f88939c, (IOFileFilter) obj);
        }
    }
}
