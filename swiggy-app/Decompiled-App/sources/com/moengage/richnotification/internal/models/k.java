package com.moengage.richnotification.internal.models;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.mixpanel.android.mpmetrics.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24839d;

    public k(long j2, long j3, com.mixpanel.android.mpmetrics.m mVar) {
        super(mVar.b);
        this.f24838c = j2;
        this.f24839d = j3;
    }

    @Override // com.mixpanel.android.mpmetrics.m
    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressbarProperties(duration=");
        sb.append(this.f24838c);
        sb.append(", expiry=");
        sb.append(this.f24839d);
        sb.append(", widgetProperties=");
        return androidx.camera.camera2.internal.l.t(sb, super.toString(), ')');
    }
}
