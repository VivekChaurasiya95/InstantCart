package androidx.core.splashscreen;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.dynamicanimation.animation.h;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.m;
import com.airbnb.lottie.LottieAnimationView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commonsui.utils.v;
import in.swiggy.android.doeventdetail.ui.EventsDetailFragment;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.track.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9837a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9838c;

    public b(View view, p pVar) {
        this.f9837a = 3;
        this.b = view;
        this.f9838c = pVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Integer intOrNull;
        int i2 = this.f9837a;
        int i3 = 0;
        Object obj = this.b;
        Object obj2 = this.f9838c;
        switch (i2) {
            case 0:
                if (((f) ((m) obj2).b).b()) {
                    return false;
                }
                ((View) obj).getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            case 1:
                EventsDetailFragment eventsDetailFragment = (EventsDetailFragment) obj2;
                View view = (View) obj;
                if (EventsDetailFragment.D1(view) == null) {
                    return false;
                }
                eventsDetailFragment.C1(view);
                eventsDetailFragment.H1();
                return true;
            case 2:
                ((RecyclerView) obj2).getViewTreeObserver().removeOnPreDrawListener(this);
                ((x) obj).invoke();
                return true;
            case 3:
                p pVar = (p) obj2;
                View view2 = (View) obj;
                view2.getViewTreeObserver().removeOnPreDrawListener(this);
                int height = view2.getHeight();
                if (height > 0) {
                    view2.setTranslationY(height);
                    view2.setAlpha(1.0f);
                    view2.setVisibility(0);
                    h hVar = new h(view2, h.o, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    hVar.f10512l.a(1.0f);
                    hVar.f10512l.c(200.0f);
                    in.swiggy.android.mxn.utils.e eVar = new in.swiggy.android.mxn.utils.e(view2, pVar);
                    ArrayList arrayList = hVar.f10510j;
                    if (!arrayList.contains(eVar)) {
                        arrayList.add(eVar);
                    }
                    view2.setTag(in.swiggy.android.mxn.utils.f.f60106a, hVar);
                    hVar.h();
                }
                return true;
            case 4:
                ImageView imageView = (ImageView) obj;
                in.swiggy.android.swiggylynx.usecase.f fVar = (in.swiggy.android.swiggylynx.usecase.f) obj2;
                FrameLayout frameLayoutB = fVar.b();
                if (frameLayoutB != null) {
                    frameLayoutB.setVisibility(0);
                }
                LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
                imageView.setImageDrawable(in.swiggy.android.swiggylynx.utils.e.a());
                int height2 = imageView.getHeight();
                String stringExtra = fVar.f66043a.getIntent().getStringExtra(ComposeSessionReplayConstants.CSS.HEIGHT);
                int iIntValue = (stringExtra == null || (intOrNull = StringsKt.toIntOrNull(stringExtra)) == null) ? -1 : intOrNull.intValue();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return false;
                }
                layoutParams.height = iIntValue;
                imageView.setLayoutParams(layoutParams);
                boolean z = height2 == iIntValue;
                if (z) {
                    imageView.getViewTreeObserver().removeOnPreDrawListener(this);
                    imageView.post(new in.swiggy.android.swiggylynx.usecase.e(fVar, i3));
                }
                return z;
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                if (lottieAnimationView.getGlobalVisibleRect(new Rect())) {
                    lottieAnimationView.getViewTreeObserver().removeOnPreDrawListener(this);
                    lottieAnimationView.setTag(j.lottie_play_once_tag, Boolean.TRUE);
                    ConcurrentHashMap concurrentHashMap = v.f32681a;
                    v.e((LottieAnimationView) obj2, (String) obj, 0, 1, null, true, "Lottie_Immersive_Ads_Banner", false, null, null);
                }
                return true;
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f9837a = i2;
        this.f9838c = obj;
        this.b = obj2;
    }
}
