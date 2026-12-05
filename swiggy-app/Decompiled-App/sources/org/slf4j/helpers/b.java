package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90822a;
    public final org.slf4j.a b;

    public b(int i2) {
        this.f90822a = i2;
        switch (i2) {
            case 1:
                this.b = new e();
                new ConcurrentHashMap();
                new ThreadLocal();
                new a();
                break;
            default:
                this.b = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(17);
                new ConcurrentHashMap();
                break;
        }
    }
}
