package defpackage;

import androidx.datastore.preferences.a;
import androidx.datastore.preferences.b;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ k[] f88782a;
    public static final b b;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(n1.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        q.f87457a.getClass();
        f88782a = new k[]{propertyReference1Impl};
        b = a.a("device_fingerprint_prefs", null, 14);
    }
}
