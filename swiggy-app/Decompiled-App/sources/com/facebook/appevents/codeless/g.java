package com.facebook.appevents.codeless;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.facebook.FacebookException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.material.shape.e f15986f = new com.google.android.material.shape.e(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static g f15987g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f15988a = new Handler(Looper.getMainLooper());
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f15989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f15990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f15991e;

    public g() {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        setNewSetFromMap.getClass();
        this.b = setNewSetFromMap;
        this.f15989c = new LinkedHashSet();
        this.f15990d = new HashSet();
        this.f15991e = new HashMap();
    }

    public final void a(Activity activity) {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.b.add(activity);
            this.f15990d.clear();
            HashSet hashSet = (HashSet) this.f15991e.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.f15990d = hashSet;
            }
            if (set.contains(this)) {
                return;
            }
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    b();
                } else {
                    this.f15988a.post(new defpackage.i(this, 12));
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
        }
    }

    public final void b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            for (Activity activity : this.b) {
                if (activity != null) {
                    this.f15989c.add(new f(com.facebook.appevents.internal.e.A(activity), this.f15988a, this.f15990d, activity.getClass().getSimpleName()));
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void c(Activity activity) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.b.remove(activity);
            this.f15989c.clear();
            HashMap map = this.f15991e;
            Integer numValueOf = Integer.valueOf(activity.hashCode());
            Object objClone = this.f15990d.clone();
            objClone.getClass();
            map.put(numValueOf, (HashSet) objClone);
            this.f15990d.clear();
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
