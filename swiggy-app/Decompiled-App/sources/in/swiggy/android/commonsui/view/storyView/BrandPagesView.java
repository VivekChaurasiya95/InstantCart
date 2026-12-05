package in.swiggy.android.commonsui.view.storyView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.swiperefreshlayout.widget.i;
import androidx.viewpager.widget.ViewPager;
import androidx.work.impl.model.p;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.j;
import com.airbnb.lottie.n;
import com.bumptech.glide.f;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.databinding.k;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.view.storyView.model.BrandPageMediaType;
import in.swiggy.android.commonsui.view.storyView.model.g;
import in.swiggy.android.commonsui.view.storyView.progress.StoriesProgressView;
import in.swiggy.android.commonsui.view.storyView.progress.c;
import in.swiggy.android.commonsui.view.storyView.progress.d;
import in.swiggy.android.dls.DLSLottieAnimationView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class BrandPagesView extends ConstraintLayout implements d, in.swiggy.android.commonsui.view.storyView.callback.a {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f32942a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f32943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f32944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f32945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.storyView.callback.a f32946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.storyView.utils.b f32947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f32951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f32952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32953m;
    public int n;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/commonsui/view/storyView/BrandPagesView$BrandPagesStates;", "", "<init>", "(Ljava/lang/String;I)V", "PLAY_ANIMATION", "PAUSE_ANIMATION", "RESUME_ANIMATION", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum BrandPagesStates {
        PLAY_ANIMATION,
        PAUSE_ANIMATION,
        RESUME_ANIMATION;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrandPagesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = k.A;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        k kVar = (k) z.s(layoutInflaterFrom, l.menu_header_stories, this, true, null);
        kVar.getClass();
        this.f32942a = kVar;
        this.b = new ArrayList();
        this.f32943c = new ArrayList();
        this.f32944d = new ArrayList();
        this.f32945e = new ArrayList();
        this.f32949i = context.getResources().getDisplayMetrics().widthPixels;
        this.f32952l = 5000L;
        this.n = -1;
    }

    private final LottieAnimationView getLottieAnimationView() {
        DLSLottieAnimationView dLSLottieAnimationView = this.f32942a.x;
        dLSLottieAnimationView.getClass();
        return dLSLottieAnimationView;
    }

    private final StoriesProgressView getStoriesProgressView() {
        StoriesProgressView storiesProgressView = this.f32942a.y;
        storiesProgressView.getClass();
        return storiesProgressView;
    }

    private final ViewPager getViewPager() {
        ViewPager viewPager = this.f32942a.z;
        viewPager.getClass();
        return viewPager;
    }

    public static Unit l(BrandPagesView brandPagesView, ArrayList arrayList) {
        in.swiggy.android.commonsui.view.storyView.utils.b bVar;
        brandPagesView.getStoriesProgressView().setStoriesCountWithDurations(brandPagesView.f32944d);
        ViewPager viewPager = brandPagesView.getViewPager();
        Context context = brandPagesView.getContext();
        if (context != null) {
            bVar = new in.swiggy.android.commonsui.view.storyView.utils.b(arrayList, context, brandPagesView);
            brandPagesView.f32947g = bVar;
        } else {
            bVar = null;
        }
        viewPager.setAdapter(bVar);
        return Unit.f87273a;
    }

    public static void m(BrandPagesView brandPagesView, long j2, int i2, in.swiggy.android.commonsui.view.storyView.model.d dVar, j jVar) {
        brandPagesView.getLottieAnimationView().setComposition(jVar);
        long duration = brandPagesView.getLottieAnimationView().getDuration();
        long j3 = j2 * 1000;
        ArrayList arrayList = brandPagesView.f32944d;
        if (duration >= j3) {
            arrayList.set(i2, Long.valueOf(j3));
        } else {
            arrayList.set(i2, Long.valueOf(brandPagesView.getLottieAnimationView().getDuration()));
        }
        dVar.f32962d = String.valueOf(brandPagesView.getLottieAnimationView().getDuration());
    }

    private final void setTouchCallbacks(in.swiggy.android.commonsui.view.storyView.callback.a aVar) {
        this.f32946f = aVar;
    }

    @NotNull
    public final String getAnalyticsData() {
        r rVar = t.f32023a;
        g gVar = new g(this.f32943c);
        r rVar2 = t.f32023a;
        rVar2.getClass();
        return rVar2.d(g.Companion.serializer(), gVar);
    }

    public final void n(ArrayList arrayList, final long j2, long j3, ArrayList arrayList2) {
        String str;
        StoriesProgressView storiesProgressView = getStoriesProgressView();
        storiesProgressView.f32968d = -1;
        storiesProgressView.f32969e = -1;
        storiesProgressView.f32970f = null;
        this.b = new ArrayList();
        this.f32943c = new ArrayList();
        this.f32944d = new ArrayList();
        this.f32945e = new ArrayList();
        this.f32946f = null;
        this.f32947g = null;
        this.f32948h = 0;
        this.f32949i = getContext().getResources().getDisplayMetrics().widthPixels;
        this.f32950j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.n = -1;
        this.b = arrayList;
        if (arrayList2 != null) {
            this.f32943c = arrayList2;
        }
        int size = arrayList.size();
        int size2 = arrayList.size();
        ArrayList arrayList3 = new ArrayList(size2);
        for (int i2 = 0; i2 < size2; i2++) {
            arrayList3.add(Long.valueOf(this.f32952l));
        }
        this.f32944d = arrayList3;
        int size3 = arrayList.size();
        ArrayList arrayList4 = new ArrayList(size3);
        for (int i3 = 0; i3 < size3; i3++) {
            arrayList4.add(0L);
        }
        this.f32945e = arrayList4;
        getStoriesProgressView().setStoriesCount(size);
        int size4 = arrayList.size();
        for (final int i4 = 0; i4 < size4; i4++) {
            Object obj = arrayList.get(i4);
            obj.getClass();
            final in.swiggy.android.commonsui.view.storyView.model.d dVar = (in.swiggy.android.commonsui.view.storyView.model.d) obj;
            dVar.f32962d = String.valueOf(((Number) this.f32944d.get(i4)).longValue());
            dVar.f32961c = String.valueOf(((Number) this.f32945e.get(i4)).longValue());
            BrandPageMediaType brandPageMediaType = dVar.f32960a;
            if (brandPageMediaType == BrandPageMediaType.LOTTIE && (str = dVar.b) != null) {
                try {
                    n.k(getLottieAnimationView().getContext(), str).b(new com.airbnb.lottie.z() { // from class: in.swiggy.android.commonsui.view.storyView.a
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj2) {
                            BrandPagesView.m(this.f32954a, j2, i4, dVar, (j) obj2);
                        }
                    });
                } catch (Throwable th) {
                    w.e("BrandPagesView", String.valueOf(th.getMessage()));
                }
            } else if (brandPageMediaType == BrandPageMediaType.IMAGE) {
                ArrayList arrayList5 = this.f32944d;
                if (j3 == 0) {
                    arrayList5.set(i4, 5000L);
                } else {
                    arrayList5.set(i4, Long.valueOf(1000 * j3));
                }
            }
        }
        int size5 = this.f32943c.size();
        for (int i5 = 0; i5 < size5; i5++) {
            ((in.swiggy.android.commonsui.view.storyView.model.d) this.f32943c.get(i5)).f32962d = String.valueOf(((Number) this.f32944d.get(i5)).longValue());
        }
        f.n(300L, new in.swiggy.android.commonapp.search.compose.result.r(3, this, arrayList));
        setTouchCallbacks(this);
        getViewPager().setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 1));
        getStoriesProgressView().setStoriesListener(this);
    }

    public final void o() {
        if (this.f32948h + 1 >= this.b.size()) {
            ArrayList arrayList = getStoriesProgressView().f32967c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((c) arrayList.get(i2)).a();
            }
            p();
            return;
        }
        ArrayList arrayList2 = this.f32945e;
        int i3 = this.f32948h;
        long jLongValue = ((Number) arrayList2.get(i3)).longValue();
        Object obj = this.f32944d.get(this.f32948h);
        obj.getClass();
        arrayList2.set(i3, Long.valueOf(((Number) obj).longValue() + jLongValue));
        ViewPager viewPager = getViewPager();
        int i4 = this.f32948h + 1;
        this.f32948h = i4;
        viewPager.w(i4, false);
        getStoriesProgressView().d(this.f32948h);
        x(BrandPagesStates.PLAY_ANIMATION);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.b.clear();
        this.f32943c.clear();
        for (c cVar : getStoriesProgressView().f32967c) {
            in.swiggy.android.commonsui.view.storyView.progress.b bVar = cVar.f32974c;
            if (bVar != null) {
                bVar.setAnimationListener(null);
                in.swiggy.android.commonsui.view.storyView.progress.b bVar2 = cVar.f32974c;
                if (bVar2 != null) {
                    bVar2.cancel();
                }
                cVar.f32974c = null;
            }
        }
        super.onDetachedFromWindow();
    }

    public final void p() {
        ArrayList arrayList = this.f32945e;
        int i2 = this.f32948h;
        long jLongValue = ((Number) arrayList.get(i2)).longValue();
        Object obj = this.f32944d.get(this.f32948h);
        obj.getClass();
        arrayList.set(i2, Long.valueOf(((Number) obj).longValue() + jLongValue));
        getStoriesProgressView().setStoriesCountWithDurations(this.f32944d);
        this.f32948h = 0;
        getStoriesProgressView().d(0);
        getViewPager().w(0, false);
        x(BrandPagesStates.PLAY_ANIMATION);
    }

    public final void q() {
        ArrayList arrayList = this.f32945e;
        int i2 = this.f32948h;
        long jLongValue = ((Number) arrayList.get(i2)).longValue();
        Object obj = this.f32944d.get(this.f32948h);
        obj.getClass();
        arrayList.set(i2, Long.valueOf(((Number) obj).longValue() + jLongValue));
        ViewPager viewPager = getViewPager();
        int i3 = this.f32948h + 1;
        this.f32948h = i3;
        viewPager.w(i3, false);
        getStoriesProgressView().setStoriesCount(this.b.size());
        getStoriesProgressView().setStoriesCountWithDurations(this.f32944d);
        getStoriesProgressView().d(this.f32948h);
        x(BrandPagesStates.PLAY_ANIMATION);
    }

    public final void r() {
        in.swiggy.android.commonsui.view.storyView.progress.b bVar;
        StoriesProgressView storiesProgressView = getStoriesProgressView();
        storiesProgressView.getClass();
        if (storiesProgressView.c(null) && (bVar = ((c) storiesProgressView.f32967c.get(storiesProgressView.f32969e)).f32974c) != null && !bVar.f32972c) {
            bVar.f32971a = 0L;
            bVar.b = 0L;
            bVar.f32972c = true;
        }
        x(BrandPagesStates.PAUSE_ANIMATION);
        int size = this.f32943c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((in.swiggy.android.commonsui.view.storyView.model.d) this.f32943c.get(i2)).f32961c = String.valueOf(((Number) this.f32945e.get(i2)).longValue());
        }
    }

    public final void s(int i2) {
        int i3;
        in.swiggy.android.commonsui.view.storyView.utils.b bVar;
        Integer num;
        if (this.n == i2 || !this.f32953m || i2 != (i3 = this.f32948h) || (bVar = this.f32947g) == null || (num = (Integer) bVar.f32983f.get(Integer.valueOf(i3))) == null || num.intValue() != 1) {
            return;
        }
        this.n = this.f32948h;
        StoriesProgressView storiesProgressView = getStoriesProgressView();
        int i4 = this.f32948h;
        if (storiesProgressView.c(Integer.valueOf(i4))) {
            c cVar = (c) storiesProgressView.f32967c.get(i4);
            View view = cVar.b;
            if (view != null) {
                view.setVisibility(8);
            }
            in.swiggy.android.commonsui.view.storyView.progress.b bVar2 = new in.swiggy.android.commonsui.view.storyView.progress.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, 1.0f, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            cVar.f32974c = bVar2;
            bVar2.setDuration(cVar.f32975d);
            in.swiggy.android.commonsui.view.storyView.progress.b bVar3 = cVar.f32974c;
            if (bVar3 != null) {
                bVar3.setInterpolator(new LinearInterpolator());
            }
            in.swiggy.android.commonsui.view.storyView.progress.b bVar4 = cVar.f32974c;
            if (bVar4 != null) {
                bVar4.setAnimationListener(new i(cVar, 5));
            }
            in.swiggy.android.commonsui.view.storyView.progress.b bVar5 = cVar.f32974c;
            if (bVar5 != null) {
                bVar5.setFillAfter(true);
            }
            View view2 = cVar.f32973a;
            if (view2 != null) {
                view2.startAnimation(cVar.f32974c);
            }
        }
    }

    public final void setStoriesProgressViewBottomMargin(int i2) {
        ViewGroup.LayoutParams layoutParams = getStoriesProgressView().getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, i2);
        getStoriesProgressView().setLayoutParams(marginLayoutParams);
    }

    public final void t() {
        if (this.f32948h - 1 < 0) {
            getStoriesProgressView().b();
            return;
        }
        ViewPager viewPager = getViewPager();
        int i2 = this.f32948h - 1;
        this.f32948h = i2;
        viewPager.w(i2, false);
        getStoriesProgressView().setStoriesCount(this.b.size());
        getStoriesProgressView().setStoriesCountWithDurations(this.f32944d);
        getStoriesProgressView().d(this.f32948h);
        x(BrandPagesStates.PLAY_ANIMATION);
    }

    public final void u() {
        x(BrandPagesStates.RESUME_ANIMATION);
        getStoriesProgressView().b();
    }

    public final void v(float f2) {
        this.f32950j = f2;
        r();
        this.f32951k = System.currentTimeMillis();
    }

    public final void w(float f2) {
        if (Math.abs(System.currentTimeMillis() - this.f32951k) >= ViewConfiguration.getLongPressTimeout()) {
            u();
            return;
        }
        if (Math.abs(f2 - this.f32950j) < 10.0f) {
            if (f2 < this.f32949i / 2) {
                t();
                return;
            } else {
                o();
                return;
            }
        }
        if (f2 <= this.f32950j) {
            o();
        } else {
            t();
        }
    }

    public final void x(BrandPagesStates brandPagesStates) {
        View viewFindViewWithTag;
        in.swiggy.android.commonsui.view.storyView.utils.b bVar;
        int i2 = this.f32948h;
        if (i2 < 0 || i2 >= this.b.size() || (viewFindViewWithTag = getViewPager().findViewWithTag(String.valueOf(this.f32948h))) == null) {
            return;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewWithTag.findViewById(in.swiggy.android.commonsui.ui.j.lottie_layer_name);
        if (((in.swiggy.android.commonsui.view.storyView.model.d) this.b.get(this.f32948h)).f32960a != BrandPageMediaType.LOTTIE) {
            if (((in.swiggy.android.commonsui.view.storyView.model.d) this.b.get(this.f32948h)).f32960a != BrandPageMediaType.IMAGE || (bVar = this.f32947g) == null) {
                return;
            }
            Integer num = (Integer) bVar.f32983f.get(Integer.valueOf(this.f32948h));
            if (num != null && num.intValue() == 1 && brandPagesStates == BrandPagesStates.PLAY_ANIMATION) {
                s(this.f32948h);
                return;
            }
            return;
        }
        int i3 = b.f32957a[brandPagesStates.ordinal()];
        if (i3 == 1) {
            if (lottieAnimationView != null) {
                lottieAnimationView.i();
            }
            getViewPager().setKeepScreenOn(false);
        } else if (i3 == 2) {
            if (lottieAnimationView != null) {
                lottieAnimationView.j();
            }
            getViewPager().setKeepScreenOn(true);
        } else {
            if (i3 != 3) {
                p.j();
                return;
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.m();
            }
            getViewPager().setKeepScreenOn(true);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BrandPagesView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ BrandPagesView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
