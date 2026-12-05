package com.facebook.appevents.aam;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f15946e = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f15948c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f15947a = new LinkedHashSet();
    public final Handler b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f15949d = new AtomicBoolean(false);

    public d(Activity activity) {
        this.f15948c = new WeakReference(activity);
    }

    /* JADX INFO: Removed unreachable split cross block B:23:0x0033 */
    public final void a(View view) {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            androidx.work.impl.utils.c cVar = new androidx.work.impl.utils.c(4, view, this);
            if (!set.contains(this)) {
                try {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        cVar.run();
                    } else {
                        this.b.post(cVar);
                    }
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                }
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce A[SYNTHETIC] */
    public final void b(View view) {
        String str;
        String str2;
        boolean zF;
        LinkedHashSet linkedHashSet = this.f15947a;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            String lowerCase = StringsKt.u0(((EditText) view).getText().toString()).toString().toLowerCase();
            lowerCase.getClass();
            if (lowerCase.length() != 0 && !linkedHashSet.contains(lowerCase) && lowerCase.length() <= 100) {
                linkedHashSet.add(lowerCase);
                HashMap map = new HashMap();
                ArrayList arrayListC = b.c(view);
                CopyOnWriteArraySet copyOnWriteArraySet = c.f15943d;
                ArrayList arrayListB = null;
                for (c cVar : new HashSet(c.a())) {
                    String strReplace = "r2".equals(cVar.c()) ? new Regex("[^\\d.]").replace(lowerCase, "") : lowerCase;
                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(cVar)) {
                        str = null;
                    } else {
                        try {
                            str = cVar.b;
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, cVar);
                            str = null;
                        }
                    }
                    if (str.length() > 0) {
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(cVar)) {
                            str2 = null;
                            zF = false;
                            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
                                try {
                                    strReplace.getClass();
                                    str2.getClass();
                                    zF = new Regex(str2).f(strReplace);
                                } catch (Throwable th2) {
                                    com.facebook.internal.instrument.crashshield.a.a(th2, b.class);
                                }
                            }
                            if (!zF) {
                            }
                        } else {
                            try {
                                str2 = cVar.b;
                            } catch (Throwable th3) {
                                com.facebook.internal.instrument.crashshield.a.a(th3, cVar);
                                str2 = null;
                            }
                            zF = false;
                            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
                                strReplace.getClass();
                                str2.getClass();
                                zF = new Regex(str2).f(strReplace);
                            }
                            if (!zF) {
                            }
                        }
                    }
                    if (b.e(arrayListC, cVar.b())) {
                        b.a(map, cVar.c(), strReplace);
                    } else {
                        if (arrayListB == null) {
                            arrayListB = b.b(view);
                        }
                        if (b.e(arrayListB, cVar.b())) {
                            b.a(map, cVar.c(), strReplace);
                        }
                    }
                }
                in.swiggy.android.feature.logout.a.h0(map);
            }
        } catch (Throwable th4) {
            com.facebook.internal.instrument.crashshield.a.a(th4, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        if (view != null) {
            try {
                a(view);
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return;
            }
        }
        if (view2 != null) {
            a(view2);
        }
    }
}
