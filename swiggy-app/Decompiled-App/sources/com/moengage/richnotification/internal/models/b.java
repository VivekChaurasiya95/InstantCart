package com.moengage.richnotification.internal.models;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.mixpanel.android.mpmetrics.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24822e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j2, long j3, String str, com.mixpanel.android.mpmetrics.m mVar) {
        super(mVar.b);
        str.getClass();
        this.f24820c = j2;
        this.f24821d = j3;
        this.f24822e = str;
    }

    @Override // com.mixpanel.android.mpmetrics.m
    public final String toString() {
        StringBuilder sb = new StringBuilder("ChronometerProperties(duration='");
        sb.append(this.f24820c);
        sb.append("', expiry=");
        sb.append(this.f24821d);
        sb.append(", format=");
        sb.append(this.f24822e);
        sb.append(", widgetProperties=");
        return androidx.camera.camera2.internal.l.t(sb, super.toString(), ')');
    }
}
