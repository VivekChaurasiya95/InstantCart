package androidx.camera.core.impl;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o1 f1540a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f1541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1543e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1544f = false;

    public u1(o1 o1Var, w1 w1Var, g gVar, List list) {
        this.f1540a = o1Var;
        this.b = w1Var;
        this.f1541c = gVar;
        this.f1542d = list;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UseCaseAttachInfo{mSessionConfig=");
        sb.append(this.f1540a);
        sb.append(", mUseCaseConfig=");
        sb.append(this.b);
        sb.append(", mStreamSpec=");
        sb.append(this.f1541c);
        sb.append(", mCaptureTypes=");
        sb.append(this.f1542d);
        sb.append(", mAttached=");
        sb.append(this.f1543e);
        sb.append(", mActive=");
        return androidx.camera.camera2.internal.l.x(sb, this.f1544f, '}');
    }
}
