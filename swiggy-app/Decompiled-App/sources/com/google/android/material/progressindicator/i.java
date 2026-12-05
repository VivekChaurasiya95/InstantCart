package com.google.android.material.progressindicator;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends in.swiggy.android.widget.clustercard.di.a {
    public final /* synthetic */ int b;

    public /* synthetic */ i(int i2) {
        this.b = i2;
    }

    @Override // in.swiggy.android.widget.clustercard.di.a
    public final void I(Object obj, float f2) {
        switch (this.b) {
            case 0:
                j jVar = (j) obj;
                jVar.o = f2 / 10000.0f;
                jVar.invalidateSelf();
                break;
            default:
                View view = (View) obj;
                view.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    layoutParams.width = (int) f2;
                    view.setLayoutParams(layoutParams);
                }
                break;
        }
    }

    @Override // in.swiggy.android.widget.clustercard.di.a
    public final float r(Object obj) {
        switch (this.b) {
            case 0:
                return ((j) obj).o * 10000.0f;
            default:
                View view = (View) obj;
                view.getClass();
                return view.getWidth();
        }
    }
}
