package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
@Deprecated
public class RequestManagerFragment extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f15491a;
    public final i.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f15492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.bumptech.glide.o f15493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RequestManagerFragment f15494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fragment f15495f;

    public RequestManagerFragment() {
        a aVar = new a();
        this.b = new i.c(this, 23);
        this.f15492c = new HashSet();
        this.f15491a = aVar;
    }

    public final a a() {
        return this.f15491a;
    }

    public final com.bumptech.glide.o b() {
        return this.f15493d;
    }

    public final i.c c() {
        return this.b;
    }

    public final void d(Activity activity) {
        RequestManagerFragment requestManagerFragment = this.f15494e;
        if (requestManagerFragment != null) {
            requestManagerFragment.f15492c.remove(this);
            this.f15494e = null;
        }
        l lVar = com.bumptech.glide.c.a(activity).f14983e;
        lVar.getClass();
        RequestManagerFragment requestManagerFragmentI = lVar.i(activity.getFragmentManager(), null);
        this.f15494e = requestManagerFragmentI;
        if (equals(requestManagerFragmentI)) {
            return;
        }
        this.f15494e.f15492c.add(this);
    }

    public final void e(Fragment fragment) {
        this.f15495f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        d(fragment.getActivity());
    }

    public final void f(com.bumptech.glide.o oVar) {
        this.f15493d = oVar;
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            d(activity);
        } catch (IllegalStateException e2) {
            if (Log.isLoggable("RMFragment", 5)) {
                LogInstrumentation.w("RMFragment", "Unable to register fragment with root", e2);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f15491a.b();
        RequestManagerFragment requestManagerFragment = this.f15494e;
        if (requestManagerFragment != null) {
            requestManagerFragment.f15492c.remove(this);
            this.f15494e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        RequestManagerFragment requestManagerFragment = this.f15494e;
        if (requestManagerFragment != null) {
            requestManagerFragment.f15492c.remove(this);
            this.f15494e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        a aVar = this.f15491a;
        aVar.f15496a = true;
        Iterator it = com.bumptech.glide.util.n.e((Set) aVar.f15497c).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a aVar = this.f15491a;
        aVar.f15496a = false;
        Iterator it = com.bumptech.glide.util.n.e((Set) aVar.f15497c).iterator();
        while (it.hasNext()) {
            ((i) it.next()).b();
        }
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f15495f;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
