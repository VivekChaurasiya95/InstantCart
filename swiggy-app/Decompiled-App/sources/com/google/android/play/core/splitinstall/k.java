package com.google.android.play.core.splitinstall;

import com.google.android.gms.tasks.Task;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.splitinstall.internal.m f22819a;
    public final com.google.android.play.core.splitinstall.internal.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.play.core.splitinstall.internal.m f22820c;

    public k(com.google.android.play.core.splitinstall.internal.m mVar, com.google.android.play.core.splitinstall.internal.m mVar2, com.google.android.play.core.splitinstall.internal.m mVar3) {
        this.f22819a = mVar;
        this.b = mVar2;
        this.f22820c = mVar3;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final void a(in.swiggy.android.feature.kycDownloader.k kVar) {
        e().a(kVar);
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final Task b(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        return e().b(jVar);
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final Set c() {
        return e().c();
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final void d(in.swiggy.android.feature.kycDownloader.k kVar) {
        e().d(kVar);
    }

    public final a e() {
        return this.f22820c.mo238zza() != null ? (a) this.b.mo238zza() : (a) this.f22819a.mo238zza();
    }
}
