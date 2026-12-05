package in.swiggy.android.track.views;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.track.j;
import in.swiggy.android.track.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class RefreshAnimationView extends LinearLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f67874j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f67875a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f67876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f67877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f67879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.track.v4.usecase.forceRefresh.a f67880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f67881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Haptic f67882i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshAnimationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f67880g = new in.swiggy.android.track.v4.usecase.forceRefresh.a(false, true);
        Haptic haptic = Haptic.Neutral;
        this.f67882i = haptic;
        LayoutInflater.from(context).inflate(k.track_refresh_layout, (ViewGroup) this, true);
        this.f67882i = m.v(context, attributeSet, haptic);
        View viewFindViewById = findViewById(j.refreshIcon);
        viewFindViewById.getClass();
        this.f67875a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(j.tickIcon);
        viewFindViewById2.getClass();
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(j.tvRefreshing);
        viewFindViewById3.getClass();
        TextView textView = (TextView) viewFindViewById3;
        this.f67876c = textView;
        View viewFindViewById4 = findViewById(j.tvRefreshed);
        viewFindViewById4.getClass();
        this.f67877d = (TextView) viewFindViewById4;
        textView.setVisibility(8);
        textView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void a() {
        int i2 = 0;
        if (this.f67880g.b && this.f67878e == 0) {
            TextView textView = this.f67876c;
            textView.setVisibility(4);
            measure(0, 0);
            int measuredWidth = getMeasuredWidth();
            textView.setVisibility(0);
            textView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getWidth(), measuredWidth);
            valueAnimatorOfInt.setDuration(500L);
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new e(this, 0));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            objectAnimatorOfFloat.setStartDelay(500L);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfInt).with(objectAnimatorOfFloat);
            animatorSet.start();
        }
        this.f67875a.animate().rotationBy(360.0f).setDuration(1000L).setInterpolator(new LinearInterpolator()).withEndAction(new d(this, i2)).start();
    }

    public final Function0<Unit> getOnAnimationComplete() {
        return this.f67881h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f67875a.animate().cancel();
        this.b.animate().cancel();
        this.f67877d.animate().cancel();
        this.f67879f = false;
        super.onDetachedFromWindow();
    }

    public final void setOnAnimationComplete(Function0<Unit> function0) {
        this.f67881h = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RefreshAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RefreshAnimationView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RefreshAnimationView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
