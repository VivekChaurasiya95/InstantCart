package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.animation.TimeInterpolator;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.cardview.widget.CardView;
import androidx.core.view.x0;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.databinding.b2;
import in.swiggy.android.fragments.quickoverlay.v;
import in.swiggy.android.widget.instamart.item.kit.SharedTransitionKeys;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.b0;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final QuickOverlayActivity f29915a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f29916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f29917d;

    public l(QuickOverlayActivity quickOverlayActivity, b2 b2Var, v vVar) {
        b2Var.getClass();
        vVar.getClass();
        this.f29915a = quickOverlayActivity;
        this.b = b2Var;
        this.f29916c = vVar;
        this.f29917d = LazyKt.lazy(new d(this, 1));
    }

    public static ArrayList a(View view) {
        ArrayList arrayList = new ArrayList();
        if (view.getTransitionName() != null) {
            arrayList.add(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                arrayList.addAll(a(childAt));
            }
        }
        return arrayList;
    }

    public final void b() {
        if (this.f29916c.p0) {
            return;
        }
        kotlin.enums.a entries = SharedTransitionKeys.getEntries();
        int iA = o0.a(b0.q(entries, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : entries) {
            linkedHashMap.put(obj, j.f29913a[((SharedTransitionKeys) obj).ordinal()] == 1 ? this.b.w : null);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            SharedTransitionKeys sharedTransitionKeys = (SharedTransitionKeys) entry.getKey();
            CardView cardView = (CardView) entry.getValue();
            if (cardView != null) {
                String strName = sharedTransitionKeys.name();
                WeakHashMap weakHashMap = x0.f10008a;
                androidx.core.view.o0.n(cardView, strName);
            }
        }
        for (View view : (List) this.f29917d.getF87262a()) {
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setTranslationY(180.0f);
        }
        QuickOverlayActivity quickOverlayActivity = this.f29915a;
        Window window = quickOverlayActivity.getWindow();
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new AutoTransition());
        transitionSet.setDuration(300L);
        transitionSet.setInterpolator((TimeInterpolator) new in.swiggy.android.commons.utils.interpolator.a(0.5f, 1.0f, 0.89f, 1.0f));
        transitionSet.addListener((Transition.TransitionListener) new k(this, quickOverlayActivity));
        window.setSharedElementEnterTransition(transitionSet);
    }

    public final void c() {
        View decorView = this.f29915a.getWindow().getDecorView();
        decorView.getClass();
        for (View view : a(decorView)) {
            WeakHashMap weakHashMap = x0.f10008a;
            androidx.core.view.o0.n(view, null);
        }
    }
}
