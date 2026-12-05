package in.swiggy.android.commonsui.ui.binding;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleObserver;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends u implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f32414a;
    public final Lazy b = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 24));

    public e(Fragment fragment) {
        this.f32414a = fragment;
    }
}
