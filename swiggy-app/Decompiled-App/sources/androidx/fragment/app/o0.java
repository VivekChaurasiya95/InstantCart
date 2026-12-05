package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f10754a = new CopyOnWriteArrayList();
    public final FragmentManager b;

    public o0(FragmentManager fragmentManager) {
        this.b = fragmentManager;
    }

    public final void a(boolean z) {
        Fragment parent = this.b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().a(true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.getClass();
            }
        }
    }

    public final void b(boolean z) {
        FragmentManager fragmentManager = this.b;
        FragmentActivity fragmentActivity = fragmentManager.getHost().b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().b(true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.getClass();
            }
        }
    }

    public final void c(Fragment fragment, Bundle bundle, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().c(fragment, bundle, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.a(fragmentManager, fragment);
            }
        }
    }

    public final void d(Fragment fragment, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().d(fragment, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.b(fragmentManager, fragment);
            }
        }
    }

    public final void e(boolean z) {
        Fragment parent = this.b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().e(true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.getClass();
            }
        }
    }

    public final void f(Fragment fragment, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().f(fragment, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.c(fragmentManager, fragment);
            }
        }
    }

    public final void g(Fragment fragment, boolean z) {
        FragmentManager fragmentManager = this.b;
        FragmentActivity fragmentActivity = fragmentManager.getHost().b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().g(fragment, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.d(fragmentManager, fragment, fragmentActivity);
            }
        }
    }

    public final void h(boolean z) {
        Fragment parent = this.b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().h(true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.getClass();
            }
        }
    }

    public final void i(Fragment fragment, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().i(fragment, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.e(fragmentManager, fragment);
            }
        }
    }

    public final void j(Fragment fragment, Bundle bundle, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().j(fragment, bundle, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.f(fragmentManager, fragment, bundle);
            }
        }
    }

    public final void k(boolean z) {
        Fragment parent = this.b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().k(true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.getClass();
            }
        }
    }

    public final void l(Fragment fragment, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().l(fragment, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.g(fragmentManager, fragment);
            }
        }
    }

    public final void m(Fragment fragment, View view, Bundle bundle, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().m(fragment, view, bundle, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.h(fragmentManager, fragment, view);
            }
        }
    }

    public final void n(Fragment fragment, boolean z) {
        FragmentManager fragmentManager = this.b;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().n(fragment, true);
        }
        for (n0 n0Var : this.f10754a) {
            if (!z || n0Var.b) {
                n0Var.f10751a.i(fragmentManager, fragment);
            }
        }
    }
}
