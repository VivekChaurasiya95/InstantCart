package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f20798a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f20799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f20801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f20802f;

    public x(f fVar, int i2, Bundle bundle) {
        this.f20802f = fVar;
        Boolean bool = Boolean.TRUE;
        this.f20799c = fVar;
        this.f20798a = bool;
        this.b = false;
        this.f20800d = i2;
        this.f20801e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ConnectionResult connectionResult);
}
