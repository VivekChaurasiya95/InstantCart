package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.x0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f21892a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21894d;

    public l(View view) {
        this.f21892a = view;
    }

    public final void a() {
        int i2 = this.f21894d;
        View view = this.f21892a;
        int top = i2 - (view.getTop() - this.b);
        WeakHashMap weakHashMap = x0.f10008a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f21893c));
    }

    public final boolean b(int i2) {
        if (this.f21894d == i2) {
            return false;
        }
        this.f21894d = i2;
        a();
        return true;
    }
}
