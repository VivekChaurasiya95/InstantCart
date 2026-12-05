package com.moengage.richnotification.internal.models;

import androidx.camera.core.impl.utils.o;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24830a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f24831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f24837i;

    public j(long j2, o oVar) {
        oVar.getClass();
        this.f24830a = j2;
        this.b = oVar;
        this.f24831c = -1L;
        this.f24832d = -1;
        this.f24833e = -1;
        this.f24834f = -1;
        this.f24835g = -1;
        this.f24836h = -1;
        this.f24837i = -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressProperties(timerProperties=");
        sb.append(this.b);
        sb.append(", timerEndTime=");
        sb.append(this.f24830a);
        sb.append(", updateInterval=");
        sb.append(this.f24831c);
        sb.append(", progressUpdateValue=");
        sb.append(this.f24832d);
        sb.append(", currentProgress=");
        sb.append(this.f24833e);
        sb.append(", maxUpdatesCount=");
        sb.append(this.f24834f);
        sb.append(", currentUpdatesCount=");
        sb.append(this.f24835g);
        sb.append(", timerAlarmId=");
        sb.append(this.f24836h);
        sb.append(", progressAlarmId=");
        return w.o(sb, this.f24837i, ')');
    }
}
