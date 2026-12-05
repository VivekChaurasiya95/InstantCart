package com.moengage.pushamp.internal;

import android.content.Context;
import android.os.Bundle;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24626a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24628d;

    public /* synthetic */ b(Context context, boolean z, Bundle bundle) {
        this.f24626a = 1;
        this.b = context;
        this.f24627c = z;
        this.f24628d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24626a;
        boolean z = this.f24627c;
        Object obj = this.b;
        Object obj2 = this.f24628d;
        switch (i2) {
            case 0:
                ((androidx.work.impl.model.c) obj2).f((Context) obj, z);
                break;
            case 1:
                Context context = (Context) obj;
                boolean z2 = this.f24627c;
                Bundle bundle = (Bundle) obj2;
                try {
                    Map map = q.b;
                    map.getClass();
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        com.moengage.core.internal.initialisation.b.j(new com.moengage.core.internal.initialisation.b((t) it.next(), 4), context, z2, "dialog", bundle, false, 16);
                    }
                } catch (Throwable th) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new e(16), 4);
                    return;
                }
                break;
            default:
                ((CartService) obj2).lambda$internalCartSwitch$1((CartType) obj, z);
                break;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, boolean z, int i2) {
        this.f24626a = i2;
        this.f24628d = obj;
        this.b = obj2;
        this.f24627c = z;
    }
}
