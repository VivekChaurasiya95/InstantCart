package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class SupportRequestManagerFragment extends Fragment implements TraceFieldInterface {
    public final a N;
    public final HashSet O;
    public SupportRequestManagerFragment P;

    public SupportRequestManagerFragment() {
        a aVar = new a();
        this.O = new HashSet();
        this.N = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        Fragment parentFragment = this;
        while (parentFragment.getParentFragment() != null) {
            parentFragment = parentFragment.getParentFragment();
        }
        FragmentManager fragmentManager = parentFragment.getFragmentManager();
        if (fragmentManager == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                LogInstrumentation.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                u1(getF30397e(), fragmentManager);
            } catch (IllegalStateException e2) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    LogInstrumentation.w("SupportRMFragment", "Unable to register fragment with root", e2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.N.b();
        SupportRequestManagerFragment supportRequestManagerFragment = this.P;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.O.remove(this);
            this.P = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        SupportRequestManagerFragment supportRequestManagerFragment = this.P;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.O.remove(this);
            this.P = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        a aVar = this.N;
        aVar.f15496a = true;
        Iterator it = com.bumptech.glide.util.n.e((Set) aVar.f15497c).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        a aVar = this.N;
        aVar.f15496a = false;
        Iterator it = com.bumptech.glide.util.n.e((Set) aVar.f15497c).iterator();
        while (it.hasNext()) {
            ((i) it.next()).b();
        }
    }

    public final a t1() {
        return this.N;
    }

    @Override // androidx.fragment.app.Fragment
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = null;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }

    public final void u1(Context context, FragmentManager fragmentManager) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.P;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.O.remove(this);
            this.P = null;
        }
        l lVar = com.bumptech.glide.c.a(context).f14983e;
        HashMap map = lVar.f15503c;
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) map.get(fragmentManager);
        if (supportRequestManagerFragment2 == null) {
            SupportRequestManagerFragment supportRequestManagerFragment3 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
            if (supportRequestManagerFragment3 == null) {
                supportRequestManagerFragment3 = new SupportRequestManagerFragment();
                map.put(fragmentManager, supportRequestManagerFragment3);
                q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
                q1VarBeginTransaction.g(0, supportRequestManagerFragment3, "com.bumptech.glide.manager", 1);
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                lVar.f15504d.obtainMessage(2, fragmentManager).sendToTarget();
            }
            supportRequestManagerFragment2 = supportRequestManagerFragment3;
        }
        this.P = supportRequestManagerFragment2;
        if (equals(supportRequestManagerFragment2)) {
            return;
        }
        this.P.O.add(this);
    }
}
