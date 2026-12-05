package androidx.databinding;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import in.swiggy.android.fragments.locationgps.LocationPermissionSettingPopupFragment;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements Observer, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10136a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10137c;

    public w(z zVar, int i2, ReferenceQueue referenceQueue) {
        this.f10136a = 0;
        this.f10137c = null;
        this.b = new d0(zVar, i2, this, referenceQueue);
    }

    @Override // androidx.databinding.s
    public void a(LifecycleOwner lifecycleOwner) {
        WeakReference weakReference = (WeakReference) this.f10137c;
        LifecycleOwner lifecycleOwner2 = weakReference == null ? null : (LifecycleOwner) weakReference.get();
        LiveData liveData = (LiveData) ((d0) this.b).f10123c;
        if (liveData != null) {
            if (lifecycleOwner2 != null) {
                liveData.removeObserver(this);
            }
            if (lifecycleOwner != null) {
                liveData.observe(lifecycleOwner, this);
            }
        }
        if (lifecycleOwner != null) {
            this.f10137c = new WeakReference(lifecycleOwner);
        }
    }

    @Override // androidx.databinding.s
    public void b(Object obj) {
        ((LiveData) obj).removeObserver(this);
    }

    @Override // androidx.databinding.s
    public void c(Object obj) {
        LiveData liveData = (LiveData) obj;
        WeakReference weakReference = (WeakReference) this.f10137c;
        LifecycleOwner lifecycleOwner = weakReference == null ? null : (LifecycleOwner) weakReference.get();
        if (lifecycleOwner != null) {
            liveData.observe(lifecycleOwner, this);
        }
    }

    public d0 d() {
        return (d0) this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.f10136a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                d0 d0Var = (d0) obj2;
                z zVar = (z) d0Var.get();
                if (zVar == null) {
                    d0Var.a();
                }
                if (zVar != null) {
                    zVar.o(d0Var.b, 0, d0Var.f10123c);
                }
                break;
            case 1:
                if (((Boolean) ((Function1) obj2).invoke(obj)).booleanValue()) {
                    ((LiveData) this.f10137c).removeObserver(this);
                }
                break;
            default:
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) obj2;
                in.swiggy.android.swiggylynx.plugin.addressplugin.d dVar = (in.swiggy.android.swiggylynx.plugin.addressplugin.d) this.f10137c;
                jVar.getClass();
                if (jVar.equals(in.swiggy.android.permission.g.f62162a)) {
                    if (mVar.x()) {
                        kotlin.k kVar = Result.b;
                        mVar.resumeWith(Boolean.TRUE);
                    }
                    dVar.f64977g.f62156f.removeObserver(this);
                    dVar.f64977g.h();
                    break;
                } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                    in.swiggy.android.dependencyconfig.g gVar = dVar.f64974d;
                    in.swiggy.android.permission.d dVar2 = dVar.f64977g;
                    AppCompatActivity appCompatActivity = dVar.b;
                    in.swiggy.android.swiggylynx.plugin.addressplugin.a aVar = new in.swiggy.android.swiggylynx.plugin.addressplugin.a(mVar, 0);
                    in.swiggy.android.swiggylynx.plugin.addressplugin.a aVar2 = new in.swiggy.android.swiggylynx.plugin.addressplugin.a(mVar, 1);
                    gVar.getClass();
                    appCompatActivity.getClass();
                    if (appCompatActivity.getSupportFragmentManager().findFragmentByTag("LocationPermissionSettingPopupFragment") == null) {
                        in.swiggy.android.dash.tracking.cards.viewmodels.l lVar = new in.swiggy.android.dash.tracking.cards.viewmodels.l(2, appCompatActivity, aVar);
                        LocationPermissionSettingPopupFragment locationPermissionSettingPopupFragment = new LocationPermissionSettingPopupFragment();
                        locationPermissionSettingPopupFragment.N = lVar;
                        locationPermissionSettingPopupFragment.O = aVar2;
                        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        in.swiggy.android.dodineoutwidgets.di.a.M(locationPermissionSettingPopupFragment, supportFragmentManager, "LocationPermissionSettingPopupFragment", true);
                    }
                    dVar2.f62156f.removeObserver(this);
                    dVar2.h();
                    break;
                } else if (!(jVar instanceof in.swiggy.android.permission.f)) {
                    androidx.work.impl.model.p.j();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ w(int i2, Object obj, Object obj2) {
        this.f10136a = i2;
        this.b = obj;
        this.f10137c = obj2;
    }
}
