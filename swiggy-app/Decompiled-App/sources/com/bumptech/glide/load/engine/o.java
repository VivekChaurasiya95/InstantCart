package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final o b = new o(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f15274c = new o(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f15275d = new o(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f15276e = new o(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15277a;

    public /* synthetic */ o(int i2) {
        this.f15277a = i2;
    }

    public final boolean a(DataSource dataSource) {
        switch (this.f15277a) {
            case 0:
                return dataSource == DataSource.REMOTE;
            case 1:
                return false;
            case 2:
                return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
            default:
                return dataSource == DataSource.REMOTE;
        }
    }
}
