package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f20643a;

    public k(l lVar) {
        this.f20643a = lVar;
    }

    public static l b(Activity activity) {
        zzd zzdVar;
        com.google.android.gms.common.internal.c0.j(activity, "Activity must not be null");
        if (!(activity instanceof FragmentActivity)) {
            return zza.a(activity);
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        WeakHashMap weakHashMap = zzd.O;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        WeakHashMap weakHashMap2 = zzd.O;
        WeakReference weakReference = (WeakReference) weakHashMap2.get(fragmentActivity);
        if (weakReference != null && (zzdVar = (zzd) weakReference.get()) != null) {
            return zzdVar;
        }
        try {
            zzd zzdVar2 = (zzd) supportFragmentManager.findFragmentByTag("SLifecycleFragmentImpl");
            if (zzdVar2 == null || zzdVar2.isRemoving()) {
                zzdVar2 = new zzd();
                q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
                q1VarBeginTransaction.g(0, zzdVar2, "SLifecycleFragmentImpl", 1);
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            }
            weakHashMap2.put(fragmentActivity, new WeakReference(zzdVar2));
            return zzdVar2;
        } catch (ClassCastException e2) {
            kotlinx.io.a.l("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public final Activity a() {
        Activity activityY0 = this.f20643a.Y0();
        com.google.android.gms.common.internal.c0.i(activityY0);
        return activityY0;
    }

    public void c(int i2, int i3, Intent intent) {
    }

    public void d(Bundle bundle) {
    }

    public void e() {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public abstract void h();
}
