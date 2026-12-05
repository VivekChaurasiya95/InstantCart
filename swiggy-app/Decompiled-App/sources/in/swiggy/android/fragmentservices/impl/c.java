package in.swiggy.android.fragmentservices.impl;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commonapp.databinding.g4;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.fragments.SearchFragment;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PathInterpolator f51548g = new PathInterpolator(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.1f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchFragment f51549a;
    public ValueAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AnimatorSet f51550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AnimatorSet f51551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c2 f51552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g4 f51553f;

    static {
        new PathInterpolator(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);
    }

    public c(SearchFragment searchFragment) {
        this.f51549a = searchFragment;
    }

    public final float a() {
        SearchFragment searchFragment = this.f51549a;
        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).b.d() - com.google.android.play.core.appupdate.b.Q(88.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).f31949a);
    }

    public final void b() {
        String name;
        SearchFragment searchFragment = this.f51549a;
        try {
            this.f51552e = (c2) searchFragment.t1();
            z zVar = (z) ((c2) searchFragment.t1()).j2.y.b;
            this.f51553f = zVar instanceof g4 ? (g4) zVar : null;
            LifecycleOwner viewLifecycleOwner = searchFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IMSearchEntryAnimUsecase$invoke$1$1(this, searchFragment, null), 3);
        } catch (Exception e2) {
            if (SearchFragment.class.isAnonymousClass()) {
                name = SearchFragment.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "SearchFragment";
            }
            w.l(name, e2);
        }
    }
}
