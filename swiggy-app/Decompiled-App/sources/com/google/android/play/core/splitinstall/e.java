package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.play.core.appupdate.internal.d {
    public final com.google.android.gms.tasks.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f22778c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, com.google.android.gms.tasks.i iVar) {
        super(1);
        this.f22778c = fVar;
        attachInterface(this, "com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
        this.b = iVar;
    }
}
