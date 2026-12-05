package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14392a;
    public PointF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14393c;

    public l(PointF pointF, boolean z, List list) {
        this.b = pointF;
        this.f14393c = z;
        this.f14392a = new ArrayList(list);
    }

    public final void a(float f2, float f3) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f2, f3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        sb.append(this.f14392a.size());
        sb.append("closed=");
        return androidx.camera.camera2.internal.l.x(sb, this.f14393c, '}');
    }

    public l() {
        this.f14392a = new ArrayList();
    }
}
