package i;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import com.amazon.identity.auth.device.api.InvalidIntegrationException;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.WorkflowFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f27503a;

    public f(Activity activity) {
        if (activity != null) {
            this.f27503a = new WeakReference(activity);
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
        return this.f27503a.get();
    }

    @Override // i.e
    public final b c() {
        Activity activity = (Activity) this.f27503a.get();
        if (activity == null) {
            return null;
        }
        try {
            Class.forName("android.app.Fragment", false, f.class.getClassLoader());
            FragmentManager fragmentManager = activity.getFragmentManager();
            try {
                String str = d.f1;
                d dVar = (d) fragmentManager.findFragmentByTag(str);
                d dVar2 = dVar;
                if (dVar == null) {
                    WorkflowFragment workflowFragment = new WorkflowFragment();
                    fragmentManager.beginTransaction().add(workflowFragment, str).commit();
                    dVar2 = workflowFragment;
                }
                return dVar2.a();
            } catch (ClassCastException unused) {
                String str2 = d.f1;
                return null;
            }
        } catch (ClassNotFoundException e2) {
            throw new InvalidIntegrationException("android.app.Fragment not found. To make a request from an activity, use minSdkVersion of at least 11, or use FragmentActivity from Android Support Library v4", e2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        WeakReference weakReference = ((f) obj).f27503a;
        WeakReference weakReference2 = this.f27503a;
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
            } else if (!((Activity) weakReference2.get()).equals(weakReference.get())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        WeakReference weakReference = this.f27503a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : ((Activity) weakReference.get()).hashCode());
    }

    @Override // i.e
    public final Context a() {
        return (Context) this.f27503a.get();
    }
}
