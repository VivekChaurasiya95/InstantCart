package in.swiggy.android.utils.toolargetool;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.a1;
import defpackage.w;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68098a;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68099c = true;

    public b(in.swiggy.android.mxn_common.helpers.b bVar, in.swiggy.android.analytics.newrelic.b bVar2) {
        this.f68098a = bVar2;
    }

    @Override // androidx.fragment.app.a1
    public final void b(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager.getClass();
        fragment.getClass();
        j(fragmentManager, fragment);
    }

    @Override // androidx.fragment.app.a1
    public final void f(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        fragmentManager.getClass();
        fragment.getClass();
        if (this.f68099c) {
            this.b.put(fragment, bundle);
        }
    }

    @Override // androidx.fragment.app.a1
    public final void g(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager.getClass();
        fragment.getClass();
        j(fragmentManager, fragment);
    }

    public final void j(FragmentManager fragmentManager, Fragment fragment) {
        try {
            Bundle bundle = (Bundle) this.b.remove(fragment);
            if (bundle == null || in.swiggy.android.notificationkit.processors.b.K(bundle).b <= 50000) {
                return;
            }
            fragmentManager.getClass();
            fragment.getClass();
            String strM = w.m(fragment.getClass().getSimpleName(), ".onSaveInstanceState wrote: ", d.i(bundle));
            Bundle arguments = fragment.getArguments();
            if (arguments != null) {
                strM = w.m(strM, "\n* fragment arguments = ", d.i(arguments));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("activity_too_large_event", strM);
            this.f68098a.a("too_large_event", linkedHashMap);
            in.swiggy.android.commons.utils.w.e("FragmentSavedStateLogge", String.valueOf(m.r().c(linkedHashMap)));
        } catch (RuntimeException e2) {
            in.swiggy.android.commons.utils.w.l("FragmentSavedStateLogge", e2);
        }
    }
}
