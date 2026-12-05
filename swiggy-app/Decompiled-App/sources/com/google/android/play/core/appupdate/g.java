package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends com.google.android.play.core.appupdate.internal.d implements IInterface {
    public final com.google.android.play.core.appupdate.internal.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f22629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f22630d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, com.google.android.play.core.appupdate.internal.l lVar, com.google.android.gms.tasks.i iVar) {
        super(0);
        this.f22630d = jVar;
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
        this.b = lVar;
        this.f22629c = iVar;
    }

    public void d(Bundle bundle) {
        this.f22630d.f22663a.c(this.f22629c);
        this.b.d("onCompleteUpdate", new Object[0]);
    }

    public void k(Bundle bundle) {
        this.f22630d.f22663a.c(this.f22629c);
        this.b.d("onRequestInfo", new Object[0]);
    }
}
