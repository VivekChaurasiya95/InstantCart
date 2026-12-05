package androidx.appcompat.view;

import android.view.View;
import androidx.appcompat.widget.d3;
import androidx.core.view.g1;
import androidx.core.view.h1;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f395f;

    public k(d3 d3Var, int i2) {
        this.f392c = 1;
        this.f395f = d3Var;
        this.f394e = i2;
        this.f393d = false;
    }

    @Override // androidx.core.view.h1, androidx.core.view.g1
    public void onAnimationCancel(View view) {
        switch (this.f392c) {
            case 1:
                this.f393d = true;
                break;
            default:
                super.onAnimationCancel(view);
                break;
        }
    }

    @Override // androidx.core.view.g1
    public final void onAnimationEnd(View view) {
        int i2 = this.f392c;
        Object obj = this.f395f;
        switch (i2) {
            case 0:
                int i3 = this.f394e + 1;
                this.f394e = i3;
                l lVar = (l) obj;
                if (i3 == lVar.f396a.size()) {
                    g1 g1Var = (g1) lVar.f399e;
                    if (g1Var != null) {
                        g1Var.onAnimationEnd(null);
                    }
                    this.f394e = 0;
                    this.f393d = false;
                    lVar.f397c = false;
                }
                break;
            default:
                if (!this.f393d) {
                    ((d3) obj).f659a.setVisibility(this.f394e);
                }
                break;
        }
    }

    @Override // androidx.core.view.h1, androidx.core.view.g1
    public final void onAnimationStart(View view) {
        int i2 = this.f392c;
        Object obj = this.f395f;
        switch (i2) {
            case 0:
                if (!this.f393d) {
                    this.f393d = true;
                    g1 g1Var = (g1) ((l) obj).f399e;
                    if (g1Var != null) {
                        g1Var.onAnimationStart(null);
                    }
                    break;
                }
                break;
            default:
                ((d3) obj).f659a.setVisibility(0);
                break;
        }
    }

    public k(l lVar) {
        this.f392c = 0;
        this.f395f = lVar;
        this.f393d = false;
        this.f394e = 0;
    }
}
