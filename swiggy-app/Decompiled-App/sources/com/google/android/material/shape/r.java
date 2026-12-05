package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r extends x {
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f22362c;

    public r(ArrayList arrayList, Matrix matrix) {
        this.b = arrayList;
        this.f22362c = matrix;
    }

    @Override // com.google.android.material.shape.x
    public final void a(Matrix matrix, com.google.android.material.shadow.a aVar, int i2, Canvas canvas) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((x) it.next()).a(this.f22362c, aVar, i2, canvas);
        }
    }
}
