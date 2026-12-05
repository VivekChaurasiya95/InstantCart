package androidx.viewpager2.adapter;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.a1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12257a = 1;
    public final /* synthetic */ Fragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12258c;

    public c(Fragment fragment, Function0 function0) {
        this.b = fragment;
        this.f12258c = function0;
    }

    @Override // androidx.fragment.app.a1
    public void b(FragmentManager fragmentManager, Fragment fragment) {
        switch (this.f12257a) {
            case 1:
                fragmentManager.getClass();
                fragment.getClass();
                if (fragment == this.b) {
                    fragmentManager.unregisterFragmentLifecycleCallbacks(this);
                    ((Function0) this.f12258c).invoke();
                    break;
                }
                break;
        }
    }

    @Override // androidx.fragment.app.a1
    public void h(FragmentManager fragmentManager, Fragment fragment, View view) {
        switch (this.f12257a) {
            case 0:
                if (fragment == this.b) {
                    fragmentManager.unregisterFragmentLifecycleCallbacks(this);
                    i.w(view, (FrameLayout) this.f12258c);
                }
                break;
        }
    }

    public c(i iVar, Fragment fragment, FrameLayout frameLayout) {
        this.b = fragment;
        this.f12258c = frameLayout;
    }
}
