package com.bureau.backendconfig.data.local;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ k[] f15640a;
    public static final androidx.datastore.preferences.b b;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(b.class, "backendConfigDataStore", "getBackendConfigDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        q.f87457a.getClass();
        f15640a = new k[]{propertyReference1Impl};
        b = androidx.datastore.preferences.a.a("backend_config_prefs", null, 14);
    }
}
