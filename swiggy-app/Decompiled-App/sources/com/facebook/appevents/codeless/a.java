package com.facebook.appevents.codeless;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.facebook.appevents.codeless.internal.a f15966a;
    public WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f15967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View.OnClickListener f15968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15969e;

    public final boolean a() {
        return this.f15969e;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            view.getClass();
            View.OnClickListener onClickListener = this.f15968d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            View view2 = (View) this.f15967c.get();
            View view3 = (View) this.b.get();
            if (view2 == null || view3 == null) {
                return;
            }
            com.facebook.appevents.codeless.internal.a aVar = this.f15966a;
            aVar.getClass();
            c.c(aVar, view2, view3);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
