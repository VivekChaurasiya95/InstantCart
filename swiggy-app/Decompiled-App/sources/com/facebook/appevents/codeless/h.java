package com.facebook.appevents.codeless;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.appevents.codeless.internal.a f15992a;
    public final WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f15993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View.OnTouchListener f15994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15995e = true;

    public h(com.facebook.appevents.codeless.internal.a aVar, View view, View view2) {
        this.f15992a = aVar;
        this.b = new WeakReference(view2);
        this.f15993c = new WeakReference(view);
        this.f15994d = com.facebook.appevents.codeless.internal.e.g(view2);
    }

    public final boolean a() {
        return this.f15995e;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        view.getClass();
        motionEvent.getClass();
        View view2 = (View) this.f15993c.get();
        View view3 = (View) this.b.get();
        if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
            c.c(this.f15992a, view2, view3);
        }
        View.OnTouchListener onTouchListener = this.f15994d;
        return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
    }
}
