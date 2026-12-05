package com.google.android.material.snackbar;

import android.os.Build;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f22408a;

    public h(l lVar) {
        this.f22408a = lVar;
    }

    public final void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            l lVar = this.f22408a;
            WindowInsets rootWindowInsets = lVar.f22417c.getRootWindowInsets();
            if (rootWindowInsets != null) {
                lVar.f22427m = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                lVar.j();
            }
        }
    }
}
