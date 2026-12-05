package in.swiggy.android.mvvm.utils;

import android.view.View;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import defpackage.w;
import in.swiggy.android.activities.v;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements kotlin.properties.d, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f57947a;
    public LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f57948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f57949d;

    public a(Fragment fragment, Function0 function0) {
        this.f57948c = fragment;
        this.f57949d = function0;
        fragment.getViewLifecycleOwnerLiveData().observe(fragment, new v(this, 2));
    }

    @Override // kotlin.properties.d
    public final Object getValue(Object obj, k kVar) {
        View viewRequireView;
        Fragment fragment = (Fragment) obj;
        fragment.getClass();
        kVar.getClass();
        Fragment fragment2 = this.f57948c;
        Object tag = fragment2.requireView().getTag(kVar.getName().hashCode());
        z zVar = tag instanceof z ? (z) tag : null;
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = this.f57947a;
        if (zVar2 != null) {
            return zVar2;
        }
        Function0 function0 = this.f57949d;
        if (function0 == null || (viewRequireView = (View) function0.invoke()) == null) {
            viewRequireView = fragment2.requireView();
            viewRequireView.getClass();
        }
        z zVarA = androidx.databinding.h.a(viewRequireView);
        if (zVarA != null) {
            zVarA.J(fragment.getViewLifecycleOwner());
            zVarA.f10142e.setTag(kVar.getName().hashCode(), zVarA);
            this.f57947a = zVarA;
        } else {
            zVarA = null;
        }
        if (zVarA != null) {
            return zVarA;
        }
        defpackage.e.f(w.D("Property ", kVar.getName(), " could not be read"));
        return null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        super.onDestroy(lifecycleOwner);
        this.f57947a = null;
    }
}
