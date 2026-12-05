package in.swiggy.android.track.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.TextSwitcher;
import androidx.camera.view.l;
import com.google.android.gms.measurement.internal.u;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class SavingsFlipTextView extends TextSwitcher {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PathInterpolator f67883k = new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f67884a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f67885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f67886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f67888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f67889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u f67890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f67891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DlsTextView f67892j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavingsFlipTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f67884a = EmptyList.f87280a;
        setMeasureAllChildren(false);
        setClipChildren(false);
        setClipToPadding(false);
        setInAnimation(null);
        setOutAnimation(null);
        setFactory(new in.swiggy.android.menu.adapter.b(context, 1));
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    public final void a(in.swiggy.android.track.v4.data.savingswidget.model.b bVar, boolean z) {
        float dimension;
        int iIntValue;
        String string;
        int paddingRight;
        int width;
        PathInterpolator pathInterpolator;
        String str = bVar.b;
        String str2 = bVar.f66582a;
        TextColor textColorC = (str == null || StringsKt.T(str)) ? null : in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
        if (textColorC == null) {
            textColorC = TextColor.COLOR_POSITIVE;
        }
        if (!z) {
            View currentView = getCurrentView();
            DlsTextView dlsTextView = currentView instanceof DlsTextView ? (DlsTextView) currentView : null;
            if (dlsTextView != null) {
                dlsTextView.setTextColor(textColorC);
            } else {
                View nextView = getNextView();
                DlsTextView dlsTextView2 = nextView instanceof DlsTextView ? (DlsTextView) nextView : null;
                if (dlsTextView2 != null) {
                    dlsTextView2.setTextColor(textColorC);
                }
            }
            setCurrentText(str2);
            requestLayout();
            return;
        }
        View currentView2 = getCurrentView();
        DlsTextView dlsTextView3 = currentView2 instanceof DlsTextView ? (DlsTextView) currentView2 : null;
        if (dlsTextView3 == null) {
            return;
        }
        View nextView2 = getNextView();
        DlsTextView dlsTextView4 = nextView2 instanceof DlsTextView ? (DlsTextView) nextView2 : null;
        if (dlsTextView4 == null) {
            return;
        }
        int height = getHeight();
        Integer numValueOf = Integer.valueOf(height);
        if (height <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            int measuredHeight = dlsTextView4.getMeasuredHeight();
            Integer numValueOf2 = Integer.valueOf(measuredHeight);
            if (measuredHeight <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            } else {
                dimension = getResources().getDimension(g.dimen_16dp);
            }
            dlsTextView3.animate().cancel();
            dlsTextView4.animate().cancel();
            dlsTextView4.setTextColor(textColorC);
            dlsTextView4.setText(str2);
            dlsTextView4.setVisibility(0);
            dlsTextView3.setVisibility(0);
            dlsTextView4.setTranslationY(dimension);
            dlsTextView4.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            CharSequence text = dlsTextView4.getText();
            string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            paddingRight = getPaddingRight() + getPaddingLeft() + dlsTextView4.getPaddingRight() + dlsTextView4.getPaddingLeft() + ((int) dlsTextView4.getPaint().measureText(string));
            width = getWidth();
            pathInterpolator = f67883k;
            if (width > 0 && getWidth() != paddingRight) {
                d(false);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getWidth(), paddingRight);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.setInterpolator(pathInterpolator);
                valueAnimatorOfInt.addUpdateListener(new l(this, 27));
                valueAnimatorOfInt.start();
                this.f67891i = valueAnimatorOfInt;
            }
            this.f67892j = dlsTextView4;
            dlsTextView4.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setDuration(300L).setInterpolator(pathInterpolator).withEndAction(new in.swiggy.android.splashrevamped.helper.e(6, this, dlsTextView4)).start();
            dlsTextView3.animate().translationY(-dimension).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(pathInterpolator).start();
        }
        iIntValue = numValueOf.intValue();
        dimension = iIntValue;
        dlsTextView3.animate().cancel();
        dlsTextView4.animate().cancel();
        dlsTextView4.setTextColor(textColorC);
        dlsTextView4.setText(str2);
        dlsTextView4.setVisibility(0);
        dlsTextView3.setVisibility(0);
        dlsTextView4.setTranslationY(dimension);
        dlsTextView4.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        CharSequence text2 = dlsTextView4.getText();
        if (text2 != null) {
        }
        if (string == null) {
            string = "";
        }
        paddingRight = getPaddingRight() + getPaddingLeft() + dlsTextView4.getPaddingRight() + dlsTextView4.getPaddingLeft() + ((int) dlsTextView4.getPaint().measureText(string));
        width = getWidth();
        pathInterpolator = f67883k;
        if (width > 0) {
            d(false);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(getWidth(), paddingRight);
            valueAnimatorOfInt2.setDuration(300L);
            valueAnimatorOfInt2.setInterpolator(pathInterpolator);
            valueAnimatorOfInt2.addUpdateListener(new l(this, 27));
            valueAnimatorOfInt2.start();
            this.f67891i = valueAnimatorOfInt2;
        }
        this.f67892j = dlsTextView4;
        dlsTextView4.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setDuration(300L).setInterpolator(pathInterpolator).withEndAction(new in.swiggy.android.splashrevamped.helper.e(6, this, dlsTextView4)).start();
        dlsTextView3.animate().translationY(-dimension).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(pathInterpolator).start();
    }

    public final void b() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        u uVar = this.f67890h;
        if (uVar != null) {
            removeCallbacks(uVar);
        }
        this.f67890h = null;
        d(true);
        DlsTextView dlsTextView = this.f67892j;
        this.f67892j = null;
        View currentView = getCurrentView();
        if (currentView != null && (viewPropertyAnimatorAnimate2 = currentView.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        View nextView = getNextView();
        if (nextView != null && (viewPropertyAnimatorAnimate = nextView.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        View currentView2 = getCurrentView();
        if (currentView2 != null) {
            currentView2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            currentView2.setAlpha(1.0f);
        }
        View nextView2 = getNextView();
        if (nextView2 != null) {
            nextView2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            nextView2.setAlpha(1.0f);
        }
        if (dlsTextView != null) {
            int iIndexOfChild = indexOfChild(dlsTextView);
            Integer numValueOf = iIndexOfChild >= 0 ? Integer.valueOf(iIndexOfChild) : null;
            if (numValueOf != null) {
                setDisplayedChild(numValueOf.intValue());
            }
        }
    }

    public final void c() {
        b();
        if (!this.b || this.f67884a.size() < 2 || this.f67886d <= 0 || !isAttachedToWindow()) {
            return;
        }
        Integer num = this.f67889g;
        if (num != null && num.intValue() == 0) {
            return;
        }
        long j2 = this.f67885c;
        Long lValueOf = Long.valueOf(j2);
        if (j2 <= 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : this.f67886d;
        u uVar = new u(this, Math.max(this.f67886d, 300L), 3);
        postDelayed(uVar, jLongValue);
        this.f67890h = uVar;
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.f67891i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f67891i = null;
        if (!z || getLayoutParams().width == -2) {
            return;
        }
        getLayoutParams().width = -2;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SavingsFlipTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SavingsFlipTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
