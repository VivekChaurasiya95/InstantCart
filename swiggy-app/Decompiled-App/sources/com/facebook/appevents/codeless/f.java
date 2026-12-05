package com.facebook.appevents.codeless;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import com.facebook.internal.o;
import com.facebook.internal.q;
import in.swiggy.android.network.interceptors.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f15983a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f15984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15985d;

    public f(View view, Handler handler, HashSet hashSet, String str) {
        handler.getClass();
        hashSet.getClass();
        this.f15983a = new WeakReference(view);
        this.f15984c = hashSet;
        this.f15985d = str;
        handler.postDelayed(this, 200L);
    }

    public final void a() {
        AdapterView adapterView;
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            WeakReference weakReference = this.f15983a;
            if (weakReference.get() != null) {
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    com.facebook.appevents.codeless.internal.a aVar = (com.facebook.appevents.codeless.internal.a) arrayList.get(i2);
                    View view = (View) weakReference.get();
                    if (aVar != null && view != null) {
                        String strA = aVar.a();
                        String str = this.f15985d;
                        if (strA == null || strA.length() == 0 || Intrinsics.e(aVar.a(), str)) {
                            List listC = aVar.c();
                            if (listC.size() <= 25) {
                                for (e eVar : v.n(view, listC, 0, -1, str)) {
                                    try {
                                        View viewA = eVar.a();
                                        if (viewA != null) {
                                            View viewA2 = com.facebook.appevents.codeless.internal.e.a(viewA);
                                            boolean z = true;
                                            HashSet hashSet = this.f15984c;
                                            if (viewA2 != null && com.facebook.appevents.codeless.internal.e.f16011a.m(viewA, viewA2)) {
                                                View viewA3 = eVar.a();
                                                if (viewA3 != null) {
                                                    String strB = eVar.b();
                                                    View.OnTouchListener onTouchListenerG = com.facebook.appevents.codeless.internal.e.g(viewA3);
                                                    if (!(onTouchListenerG instanceof h) || !((h) onTouchListenerG).a()) {
                                                        z = false;
                                                    }
                                                    if (!hashSet.contains(strB) && !z) {
                                                        viewA3.setOnTouchListener(i.x(aVar, view, viewA3));
                                                        hashSet.add(strB);
                                                    }
                                                }
                                            } else if (!x.x(viewA.getClass().getName(), "com.facebook.react", false)) {
                                                if (!(viewA instanceof AdapterView)) {
                                                    View viewA4 = eVar.a();
                                                    if (viewA4 != null) {
                                                        String strB2 = eVar.b();
                                                        View.OnClickListener onClickListenerF = com.facebook.appevents.codeless.internal.e.f(viewA4);
                                                        if (!(onClickListenerF instanceof a) || !((a) onClickListenerF).a()) {
                                                            z = false;
                                                        }
                                                        if (!hashSet.contains(strB2) && !z) {
                                                            viewA4.setOnClickListener(c.a(aVar, view, viewA4));
                                                            hashSet.add(strB2);
                                                        }
                                                    }
                                                } else if ((viewA instanceof ListView) && (adapterView = (AdapterView) eVar.a()) != null) {
                                                    String strB3 = eVar.b();
                                                    AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
                                                    if (!(onItemClickListener instanceof b) || !((b) onItemClickListener).a()) {
                                                        z = false;
                                                    }
                                                    if (!hashSet.contains(strB3) && !z) {
                                                        adapterView.setOnItemClickListener(c.b(aVar, view, adapterView));
                                                        hashSet.add(strB3);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                        com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class);
                                        com.facebook.k kVar = com.facebook.k.f16347a;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        a();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            o oVarB = q.b(com.facebook.k.b());
            if (oVarB != null && oVarB.f16314f) {
                this.b = _COROUTINE.a.A(oVarB.f16315g);
                View view = (View) this.f15983a.get();
                if (view == null) {
                    return;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    viewTreeObserver.addOnScrollChangedListener(this);
                }
                a();
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
