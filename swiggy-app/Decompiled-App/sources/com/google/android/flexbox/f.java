package com.google.android.flexbox;

import androidx.camera.camera2.internal.l;
import androidx.recyclerview.widget.n0;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20001a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20003d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlexboxLayoutManager f20007h;

    public f(FlexboxLayoutManager flexboxLayoutManager) {
        this.f20007h = flexboxLayoutManager;
    }

    public static void a(f fVar) {
        FlexboxLayoutManager flexboxLayoutManager = fVar.f20007h;
        if (!flexboxLayoutManager.k() && flexboxLayoutManager.u) {
            fVar.f20002c = fVar.f20004e ? flexboxLayoutManager.C.i() : flexboxLayoutManager.n - flexboxLayoutManager.C.m();
            return;
        }
        boolean z = fVar.f20004e;
        n0 n0Var = flexboxLayoutManager.C;
        fVar.f20002c = z ? n0Var.i() : n0Var.m();
    }

    public static void b(f fVar) {
        fVar.f20001a = -1;
        fVar.b = -1;
        fVar.f20002c = Integer.MIN_VALUE;
        fVar.f20005f = false;
        fVar.f20006g = false;
        FlexboxLayoutManager flexboxLayoutManager = fVar.f20007h;
        boolean zK = flexboxLayoutManager.k();
        int i2 = flexboxLayoutManager.q;
        if (zK) {
            if (i2 == 0) {
                fVar.f20004e = flexboxLayoutManager.p == 1;
                return;
            } else {
                fVar.f20004e = i2 == 2;
                return;
            }
        }
        if (i2 == 0) {
            fVar.f20004e = flexboxLayoutManager.p == 3;
        } else {
            fVar.f20004e = i2 == 2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.f20001a);
        sb.append(", mFlexLinePosition=");
        sb.append(this.b);
        sb.append(", mCoordinate=");
        sb.append(this.f20002c);
        sb.append(", mPerpendicularCoordinate=");
        sb.append(this.f20003d);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.f20004e);
        sb.append(", mValid=");
        sb.append(this.f20005f);
        sb.append(", mAssignedFromSavedState=");
        return l.x(sb, this.f20006g, '}');
    }
}
