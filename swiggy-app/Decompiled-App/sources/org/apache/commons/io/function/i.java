package org.apache.commons.io.function;

import java.util.Comparator;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88948a;
    public final /* synthetic */ IOComparator b;

    public /* synthetic */ i(IOComparator iOComparator, int i2) {
        this.f88948a = i2;
        this.b = iOComparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.f88948a;
        IOComparator iOComparator = this.b;
        switch (i2) {
            case 0:
                return iOComparator.lambda$asComparator$0(obj, obj2);
            case 1:
                return Erase.compare(iOComparator, obj, obj2);
            case 2:
                return Erase.compare(iOComparator, obj, obj2);
            default:
                return Erase.compare(iOComparator, obj, obj2);
        }
    }
}
