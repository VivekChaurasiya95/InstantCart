package i;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.WorkflowSupportFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f27506a;

    public i(Fragment fragment) {
        if (fragment != null) {
            this.f27506a = new WeakReference(fragment);
        } else {
            com.google.gson.internal.c.t("fragment must be non-null");
            throw null;
        }
    }

    @Override // i.e
    public final void a(InteractiveRequestRecord interactiveRequestRecord) {
        Fragment fragment = (Fragment) this.f27506a.get();
        if (fragment != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            try {
                String str = d.f1;
                d dVar = (d) fragmentManager.findFragmentByTag(str);
                d dVar2 = dVar;
                if (dVar == null) {
                    WorkflowSupportFragment workflowSupportFragment = new WorkflowSupportFragment();
                    q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
                    q1VarBeginTransaction.g(0, workflowSupportFragment, str, 1);
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
                    dVar2 = workflowSupportFragment;
                }
                Bundle bundle = new Bundle();
                fragmentManager.putFragment(bundle, "wrappedFragment", fragment);
                interactiveRequestRecord.f14823c = bundle;
                dVar2.a().a(interactiveRequestRecord);
            } catch (ClassCastException unused) {
                String str2 = d.f1;
            }
        }
    }

    @Override // i.e
    public final Object b() {
        return this.f27506a.get();
    }

    @Override // i.e
    public final b c() {
        Fragment fragment = (Fragment) this.f27506a.get();
        if (fragment == null) {
            return null;
        }
        FragmentManager fragmentManager = fragment.getFragmentManager();
        try {
            String str = d.f1;
            d dVar = (d) fragmentManager.findFragmentByTag(str);
            d dVar2 = dVar;
            if (dVar == null) {
                WorkflowSupportFragment workflowSupportFragment = new WorkflowSupportFragment();
                q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
                q1VarBeginTransaction.g(0, workflowSupportFragment, str, 1);
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
                dVar2 = workflowSupportFragment;
            }
            return dVar2.a();
        } catch (ClassCastException unused) {
            String str2 = d.f1;
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        WeakReference weakReference = ((i) obj).f27506a;
        WeakReference weakReference2 = this.f27506a;
        if (weakReference2 == null) {
            if (weakReference != null) {
                return false;
            }
        } else {
            if (weakReference == null) {
                return false;
            }
            if (weakReference2.get() == null) {
                if (weakReference.get() != null) {
                    return false;
                }
            } else if (!((Fragment) weakReference2.get()).equals(weakReference.get())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        WeakReference weakReference = this.f27506a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : ((Fragment) weakReference.get()).hashCode());
    }

    @Override // i.e
    public final Context a() {
        return ((Fragment) this.f27506a.get()).getActivity();
    }
}
