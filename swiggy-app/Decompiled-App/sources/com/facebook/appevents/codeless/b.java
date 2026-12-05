package com.facebook.appevents.codeless;

import android.view.View;
import android.widget.AdapterView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.facebook.appevents.codeless.internal.a f15970a;
    public WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f15971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AdapterView.OnItemClickListener f15972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15973e;

    public final boolean a() {
        return this.f15973e;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        view.getClass();
        AdapterView.OnItemClickListener onItemClickListener = this.f15972d;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i2, j2);
        }
        View view2 = (View) this.f15971c.get();
        AdapterView adapterView2 = (AdapterView) this.b.get();
        if (view2 == null || adapterView2 == null) {
            return;
        }
        c.c(this.f15970a, view2, adapterView2);
    }
}
