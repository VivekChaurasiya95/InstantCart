package i;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.WorkflowSupportFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f27504a;

    public g(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            this.f27504a = new WeakReference(fragmentActivity);
        } else {
            com.google.gson.internal.c.t("activity must be non-null");
            throw null;
        }
    }

    @Override // i.e
    public final void a(InteractiveRequestRecord interactiveRequestRecord) {
        b bVarC = c();
        if (bVarC != null) {
            bVarC.a(interactiveRequestRecord);
        }
    }

    @Override // i.e
    public final Object b() {
        return this.f27504a.get();
    }

    @Override // i.e
    public final b c() {
        FragmentActivity fragmentActivity = (FragmentActivity) this.f27504a.get();
        if (fragmentActivity == null) {
            return null;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        try {
            String str = d.f1;
            d dVar = (d) supportFragmentManager.findFragmentByTag(str);
            d dVar2 = dVar;
            if (dVar == null) {
                WorkflowSupportFragment workflowSupportFragment = new WorkflowSupportFragment();
                q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
                q1VarBeginTransaction.g(0, workflowSupportFragment, str, 1);
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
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
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        WeakReference weakReference = ((g) obj).f27504a;
        WeakReference weakReference2 = this.f27504a;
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
            } else if (!((FragmentActivity) weakReference2.get()).equals(weakReference.get())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        WeakReference weakReference = this.f27504a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : ((FragmentActivity) weakReference.get()).hashCode());
    }

    @Override // i.e
    public final Context a() {
        return (Context) this.f27504a.get();
    }
}
