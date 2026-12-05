package com.google.android.material.transformation;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f22572a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.expandable.a f22573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableBehavior f22574d;

    public a(ExpandableBehavior expandableBehavior, View view, int i2, com.google.android.material.expandable.a aVar) {
        this.f22574d = expandableBehavior;
        this.f22572a = view;
        this.b = i2;
        this.f22573c = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f22572a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f22574d;
        if (expandableBehavior.f22562a == this.b) {
            Object obj = this.f22573c;
            expandableBehavior.s((View) obj, view, ((FloatingActionButton) obj).o.b, false);
        }
        return false;
    }
}
