package in.swiggy.android.commonsui.swipeslider;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.a1;
import androidx.core.view.e1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commons.utils.z;
import in.swiggy.android.commonsui.ui.databinding.q;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.k;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeSliderView extends FrameLayout {
    public static final /* synthetic */ int F = 0;
    public float A;
    public float B;
    public final Lazy C;
    public View D;
    public MotionEvent E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f32363a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f32366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f32367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f32368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f32371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f32372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f32373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final GradientDrawable f32374m;
    public final GradientDrawable n;
    public boolean o;
    public boolean p;
    public Function0 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public String w;
    public String x;
    public b y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeSliderView(Context context, AttributeSet attributeSet, int i2) {
        View viewU;
        View viewU2;
        super(context, attributeSet, i2);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(l.view_swipe_slider, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = j.ballContainer;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i3);
        if (frameLayout != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i3 = j.divider))) != null) {
            i3 = j.ivBallImage;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewInflate, i3);
            if (imageView != null && (viewU2 = com.facebook.appevents.c.u(viewInflate, (i3 = j.progressOverlay))) != null) {
                i3 = j.right_image;
                ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(viewInflate, i3);
                if (imageView2 != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    i3 = j.sliderTrack;
                    FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i3);
                    if (frameLayout2 != null) {
                        i3 = j.swipeLoading;
                        ProgressBar progressBar = (ProgressBar) com.facebook.appevents.c.u(viewInflate, i3);
                        if (progressBar != null) {
                            i3 = j.trackContent;
                            LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(viewInflate, i3);
                            if (linearLayout2 != null) {
                                i3 = j.tvBottomText;
                                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                                if (dlsTextView != null) {
                                    i3 = j.tvRightText;
                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                                    if (dlsTextView2 != null) {
                                        i3 = j.tvTopText;
                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                                        if (dlsTextView3 != null) {
                                            this.f32363a = new q(linearLayout, frameLayout, viewU, imageView, viewU2, imageView2, linearLayout, frameLayout2, progressBar, linearLayout2, dlsTextView, dlsTextView2, dlsTextView3);
                                            this.f32364c = (int) f(56.0f);
                                            this.f32365d = (int) f(24.0f);
                                            this.f32366e = 1.1f;
                                            this.f32367f = 500L;
                                            this.f32368g = 0.9f;
                                            this.f32369h = -1;
                                            GradientDrawable gradientDrawable = new GradientDrawable();
                                            this.f32374m = gradientDrawable;
                                            this.n = new GradientDrawable();
                                            this.r = true;
                                            this.w = "";
                                            this.x = "";
                                            setLayoutDirection(0);
                                            gradientDrawable.setColor(Color.parseColor("#00FFFFFF"));
                                            gradientDrawable.setCornerRadius(f(32.0f));
                                            frameLayout2.setBackground(gradientDrawable);
                                            this.C = LazyKt.lazy(new z(context, 1));
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        throw null;
    }

    private final float getMaxBallTranslation() {
        FrameLayout frameLayout = (FrameLayout) this.f32363a.f32434k;
        float width = ((frameLayout.getWidth() - frameLayout.getPaddingLeft()) - frameLayout.getPaddingRight()) - this.f32364c;
        return width < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : width;
    }

    private final float getTouchSlopSq() {
        return ((Number) this.C.getF87262a()).floatValue();
    }

    private final void setPostDividerContent(c cVar) {
        String str = cVar.f32382i;
        String str2 = cVar.f32383j;
        q qVar = this.f32363a;
        if (str == null || StringsKt.T(str)) {
            ((ImageView) qVar.f32436m).setVisibility(8);
            ((ImageView) qVar.f32436m).setImageDrawable(null);
        } else {
            String str3 = cVar.f32382i;
            int i2 = this.f32365d;
            String strM = g.m(i2, i2, 480, null, str3, false, true, false, false);
            if (strM.length() == 0) {
                ((ImageView) qVar.f32436m).setVisibility(8);
                ((ImageView) qVar.f32436m).setImageDrawable(null);
            } else {
                ((ImageView) qVar.f32436m).setVisibility(0);
                com.google.android.play.core.splitinstall.l.M((ImageView) qVar.f32436m, strM, 0, 0, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
        }
        if (str2 == null || str2.length() == 0) {
            qVar.f32427d.setVisibility(8);
        } else {
            qVar.f32427d.setVisibility(0);
            qVar.f32427d.setText(str2);
        }
        qVar.b.setVisibility(cVar.f32384k ? 0 : 8);
    }

    public final void a(float f2, in.swiggy.android.accounts.components.ui.header.c cVar) {
        this.f32372k = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((FrameLayout) this.f32363a.f32433j).getTranslationX(), f2);
        valueAnimatorOfFloat.setDuration(this.f32367f);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new d(this, 1));
        valueAnimatorOfFloat.addListener(new e1(4, this, cVar));
        valueAnimatorOfFloat.start();
    }

    public final void b(c cVar, boolean z) {
        boolean z2;
        String str = cVar.f32375a;
        TextColor textColor = cVar.f32376c;
        List list = cVar.f32379f;
        this.w = str;
        String str2 = cVar.b;
        this.x = str2;
        boolean z3 = cVar.f32385l;
        this.s = z3;
        this.u = cVar.f32386m && z3;
        this.r = !z3;
        this.t = false;
        q qVar = this.f32363a;
        ProgressBar progressBar = (ProgressBar) qVar.n;
        DlsTextView dlsTextView = qVar.f32426c;
        DlsTextView dlsTextView2 = qVar.f32428e;
        FrameLayout frameLayout = (FrameLayout) qVar.f32433j;
        DlsTextView dlsTextView3 = qVar.f32427d;
        View view = qVar.f32429f;
        FrameLayout frameLayout2 = (FrameLayout) qVar.f32434k;
        LinearLayout linearLayout = (LinearLayout) qVar.f32431h;
        progressBar.setVisibility(8);
        ((LinearLayout) qVar.f32432i).setVisibility(0);
        if (z3) {
            setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setClipToOutline(false);
            setPadding(0, 0, 0, 0);
            setBackground(null);
            linearLayout.setBackground(null);
            linearLayout.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                frameLayout2.setLayoutParams(marginLayoutParams);
            }
        } else {
            List<String> list2 = cVar.f32380g;
            setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setClipToOutline(false);
            setBackground(null);
            setRootBackgroundColors(list2);
            linearLayout.setPadding(0, getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_30dp), 0, 0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp);
            ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(dimensionPixelSize);
                marginLayoutParams2.setMarginEnd(dimensionPixelSize);
                frameLayout2.setLayoutParams(marginLayoutParams2);
            }
        }
        if (this.u) {
            this.p = true;
            this.q = null;
            ImageView imageView = (ImageView) qVar.f32436m;
            frameLayout2.setOnClickListener(null);
            frameLayout.setVisibility(8);
            view.setVisibility(8);
            qVar.b.setVisibility(8);
            dlsTextView2.setVisibility(8);
            dlsTextView.setVisibility(8);
            ((ProgressBar) qVar.n).setVisibility(8);
            dlsTextView3.setVisibility(0);
            String str3 = cVar.f32383j;
            if (str3 == null) {
                str3 = "";
            }
            dlsTextView3.setText(str3);
            dlsTextView3.setTextColor(TextColor.TEXT_COLOR_DISABLED);
            String str4 = cVar.f32382i;
            if (str4 == null || StringsKt.T(str4)) {
                z2 = false;
                imageView.setVisibility(8);
            } else {
                int i2 = this.f32365d;
                String strM = g.m(i2, i2, 480, null, str4, false, true, false, false);
                if (strM.length() == 0) {
                    imageView.setVisibility(8);
                    z2 = false;
                } else {
                    z2 = false;
                    imageView.setVisibility(0);
                    com.google.android.play.core.splitinstall.l.M(imageView, strM, 0, 0, BucketKey$BucketKeyValue.AGGRESSIVE);
                }
            }
            c(list);
            this.o = z2;
            setCornerRadius(32.0f);
            return;
        }
        if (textColor != null) {
            dlsTextView3.setTextColor(textColor);
        }
        dlsTextView2.setVisibility(0);
        setTopText(cVar.f32375a);
        setPostDividerContent(cVar);
        if (textColor != null) {
            setTopTextColor(textColor);
        }
        setBottomText(str2);
        TextColor textColor2 = cVar.f32377d;
        if (textColor2 != null) {
            setBottomTextColor(textColor2);
        }
        dlsTextView.setVisibility(z3 ? 8 : 0);
        if (z) {
            frameLayout.setVisibility(0);
            view.setVisibility(this.o ? 0 : 8);
            setBallImageUrl(cVar.f32378e);
            List list3 = list;
            if (list3 != null && !list3.isEmpty()) {
                try {
                    k kVar = Result.b;
                    if (list.size() == 1) {
                        setBackgroundColor(Color.parseColor((String) CollectionsKt.U(list)));
                    } else {
                        List list4 = list;
                        ArrayList arrayList = new ArrayList(b0.q(list4, 10));
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
                        }
                        setBackgroundGradient(arrayList);
                    }
                    k kVar2 = Result.b;
                } catch (Throwable th) {
                    k kVar3 = Result.b;
                    new Result.Failure(th);
                }
            }
        } else {
            frameLayout.setVisibility(8);
            view.setVisibility(8);
            c(list);
        }
        setCornerRadius(32.0f);
    }

    public final void c(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        try {
            k kVar = Result.b;
            List list3 = list;
            ArrayList arrayList = new ArrayList(b0.q(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
            }
            int size = arrayList.size();
            GradientDrawable gradientDrawable = this.f32374m;
            if (size == 1) {
                gradientDrawable.setColor(((Number) arrayList.get(0)).intValue());
                gradientDrawable.setColors(null);
            } else {
                gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                gradientDrawable.setColors(CollectionsKt.D0(arrayList));
            }
            ((FrameLayout) this.f32363a.f32434k).setBackground(gradientDrawable);
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            new Result.Failure(th);
        }
    }

    public final String d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cta_text", this.w);
        jSONObject.put("subtext", this.x);
        return a1.o(jSONObject, jSONObject, "ctaType", this.p ? "static" : "swipe");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0155  */
    /* JADX WARN: Code duplicated, block: B:109:0x0187  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:124:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0101  */
    /* JADX WARN: Code duplicated, block: B:79:0x011a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:82:0x0127  */
    /* JADX WARN: Code duplicated, block: B:85:0x012b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:91:0x013f A[LOOP:0: B:86:0x0130->B:91:0x013f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x0144  */
    /* JADX WARN: Code duplicated, block: B:95:0x014a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0151  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        View view2;
        int actionMasked;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        float x;
        float y;
        float f2;
        float maxBallTranslation;
        float x2;
        float y2;
        ViewParent parent;
        ViewGroup viewGroup;
        MotionEvent motionEvent4;
        int iIndexOfChild;
        View childAt;
        MotionEvent motionEvent5;
        MotionEvent motionEvent6;
        motionEvent.getClass();
        if (this.p) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f32373l || this.t || this.u) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.f32372k) {
            if (this.f32371j) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (motionEvent.getActionMasked() == 0 && i(motionEvent)) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (this.z || this.D != null) {
                view = this.D;
                view2 = null;
                if (view != null) {
                    e(view, motionEvent);
                    if (motionEvent.getActionMasked() != 1 || motionEvent.getActionMasked() == 3) {
                        this.D = null;
                        motionEvent6 = this.E;
                        if (motionEvent6 != null) {
                            motionEvent6.recycle();
                        }
                        this.E = null;
                        return true;
                    }
                } else {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0) {
                        this.z = true;
                        this.A = motionEvent.getX();
                        this.B = motionEvent.getY();
                        motionEvent2 = this.E;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.E = MotionEvent.obtain(motionEvent);
                        return true;
                    }
                    if (actionMasked != 1) {
                        if (this.z) {
                            x = motionEvent.getX() - this.A;
                            y = motionEvent.getY() - this.B;
                            if ((y * y) + (x * x) < getTouchSlopSq() && !this.f32372k && !this.f32373l) {
                                this.f32372k = true;
                                f2 = f(20.0f);
                                maxBallTranslation = getMaxBallTranslation();
                                if (f2 > maxBallTranslation) {
                                    f2 = maxBallTranslation;
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                valueAnimatorOfFloat.setDuration(500L);
                                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                                valueAnimatorOfFloat.addUpdateListener(new d(this, 0));
                                valueAnimatorOfFloat.addListener(new androidx.appcompat.widget.c(this, 9));
                                valueAnimatorOfFloat.start();
                            }
                        }
                        this.z = false;
                        motionEvent3 = this.E;
                        if (motionEvent3 != null) {
                            motionEvent3.recycle();
                        }
                        this.E = null;
                        return true;
                    }
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            this.z = false;
                            motionEvent5 = this.E;
                            if (motionEvent5 != null) {
                                motionEvent5.recycle();
                            }
                            this.E = null;
                            return true;
                        }
                    } else if (this.z) {
                        x2 = motionEvent.getX() - this.A;
                        y2 = motionEvent.getY() - this.B;
                        if ((y2 * y2) + (x2 * x2) > getTouchSlopSq()) {
                            this.z = false;
                            parent = getParent();
                            if (parent instanceof ViewGroup) {
                                viewGroup = (ViewGroup) parent;
                            } else {
                                viewGroup = null;
                            }
                            if (viewGroup != null) {
                                for (iIndexOfChild = viewGroup.indexOfChild(this) - 1; -1 < iIndexOfChild; iIndexOfChild--) {
                                    childAt = viewGroup.getChildAt(iIndexOfChild);
                                    if (childAt.getVisibility() == 0) {
                                        view2 = childAt;
                                        break;
                                    }
                                }
                            }
                            if (view2 != null) {
                                this.D = view2;
                                motionEvent4 = this.E;
                                if (motionEvent4 != null) {
                                    e(view2, motionEvent4);
                                }
                                e(view2, motionEvent);
                            }
                        }
                    }
                }
            } else {
                int actionMasked2 = motionEvent.getActionMasked();
                q qVar = this.f32363a;
                if (actionMasked2 == 0) {
                    FrameLayout frameLayout = (FrameLayout) qVar.f32434k;
                    if (motionEvent.getX() >= frameLayout.getLeft() && motionEvent.getX() <= frameLayout.getRight() && motionEvent.getY() >= frameLayout.getTop() && motionEvent.getY() <= frameLayout.getBottom()) {
                        view = this.D;
                        view2 = null;
                        if (view != null) {
                            e(view, motionEvent);
                            if (motionEvent.getActionMasked() != 1) {
                            }
                            this.D = null;
                            motionEvent6 = this.E;
                            if (motionEvent6 != null) {
                                motionEvent6.recycle();
                            }
                            this.E = null;
                            return true;
                        }
                        actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 0) {
                            this.z = true;
                            this.A = motionEvent.getX();
                            this.B = motionEvent.getY();
                            motionEvent2 = this.E;
                            if (motionEvent2 != null) {
                                motionEvent2.recycle();
                            }
                            this.E = MotionEvent.obtain(motionEvent);
                            return true;
                        }
                        if (actionMasked != 1) {
                            if (this.z) {
                                x = motionEvent.getX() - this.A;
                                y = motionEvent.getY() - this.B;
                                if ((y * y) + (x * x) < getTouchSlopSq()) {
                                    this.f32372k = true;
                                    f2 = f(20.0f);
                                    maxBallTranslation = getMaxBallTranslation();
                                    if (f2 > maxBallTranslation) {
                                        f2 = maxBallTranslation;
                                    }
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(500L);
                                    valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                                    valueAnimatorOfFloat2.addUpdateListener(new d(this, 0));
                                    valueAnimatorOfFloat2.addListener(new androidx.appcompat.widget.c(this, 9));
                                    valueAnimatorOfFloat2.start();
                                }
                            }
                            this.z = false;
                            motionEvent3 = this.E;
                            if (motionEvent3 != null) {
                                motionEvent3.recycle();
                            }
                            this.E = null;
                            return true;
                        }
                        if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                this.z = false;
                                motionEvent5 = this.E;
                                if (motionEvent5 != null) {
                                    motionEvent5.recycle();
                                }
                                this.E = null;
                                return true;
                            }
                        } else if (this.z) {
                            x2 = motionEvent.getX() - this.A;
                            y2 = motionEvent.getY() - this.B;
                            if ((y2 * y2) + (x2 * x2) > getTouchSlopSq()) {
                                this.z = false;
                                parent = getParent();
                                if (parent instanceof ViewGroup) {
                                    viewGroup = (ViewGroup) parent;
                                } else {
                                    viewGroup = null;
                                }
                                if (viewGroup != null) {
                                    while (-1 < iIndexOfChild) {
                                        childAt = viewGroup.getChildAt(iIndexOfChild);
                                        if (childAt.getVisibility() == 0) {
                                            view2 = childAt;
                                            break;
                                        }
                                    }
                                }
                                if (view2 != null) {
                                    this.D = view2;
                                    motionEvent4 = this.E;
                                    if (motionEvent4 != null) {
                                        e(view2, motionEvent4);
                                    }
                                    e(view2, motionEvent);
                                }
                            }
                        }
                    }
                }
                DlsTextView dlsTextView = qVar.f32426c;
                if (motionEvent.getX() < dlsTextView.getLeft() || motionEvent.getX() > dlsTextView.getRight() || motionEvent.getY() < dlsTextView.getTop() || motionEvent.getY() > dlsTextView.getBottom()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return true;
    }

    public final void e(View view, MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(getLeft() - view.getLeft(), getTop() - view.getTop());
        view.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final float f(float f2) {
        return TypedValue.applyDimension(1, f2, getResources().getDisplayMetrics());
    }

    public final void g() {
        b bVar;
        if (this.v || getVisibility() != 0 || !isAttachedToWindow() || (bVar = this.y) == null) {
            return;
        }
        this.v = true;
        bVar.a(d());
    }

    public final b getAnalyticsDelegate() {
        return this.y;
    }

    public final void h() {
        float maxBallTranslation = getMaxBallTranslation();
        if (maxBallTranslation <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        if (((FrameLayout) this.f32363a.f32433j).getTranslationX() / maxBallTranslation >= this.f32368g) {
            a(maxBallTranslation, new in.swiggy.android.accounts.components.ui.header.c(this, 23));
        } else {
            a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null);
        }
    }

    public final boolean i(MotionEvent motionEvent) {
        q qVar = this.f32363a;
        FrameLayout frameLayout = (FrameLayout) qVar.f32434k;
        float translationX = ((FrameLayout) qVar.f32433j).getTranslationX() + frameLayout.getPaddingLeft() + frameLayout.getLeft();
        float top = frameLayout.getTop() + frameLayout.getPaddingTop();
        float f2 = this.f32364c;
        return motionEvent.getX() >= translationX && motionEvent.getX() <= translationX + f2 && motionEvent.getY() >= top && motionEvent.getY() <= f2 + top;
    }

    public final void j() {
        this.f32373l = false;
        this.f32372k = false;
        this.f32371j = false;
        this.p = false;
        this.r = true;
        this.t = false;
        this.u = false;
        this.v = false;
        this.q = null;
        q qVar = this.f32363a;
        ((ProgressBar) qVar.n).setVisibility(8);
        ((LinearLayout) qVar.f32432i).setVisibility(0);
        FrameLayout frameLayout = (FrameLayout) qVar.f32433j;
        frameLayout.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout.setScaleX(1.0f);
        frameLayout.setScaleY(1.0f);
        frameLayout.setVisibility(0);
        ((FrameLayout) qVar.f32434k).setOnClickListener(null);
        setVisibility(0);
        l();
    }

    public final void k(float f2) {
        ((FrameLayout) this.f32363a.f32433j).animate().scaleX(f2).scaleY(f2).setDuration(150L).start();
    }

    public final void l() {
        if (this.o) {
            q qVar = this.f32363a;
            View view = qVar.f32429f;
            int translationX = (int) (((FrameLayout) qVar.f32433j).getTranslationX() + this.f32364c);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (translationX < 0) {
                translationX = 0;
            }
            layoutParams.width = translationX;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
        this.q = null;
        MotionEvent motionEvent = this.E;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.E = null;
        this.D = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.p || this.f32373l || this.f32372k || this.t || this.u || motionEvent.getActionMasked() != 0) {
            return false;
        }
        return i(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i2;
        int iFindPointerIndex;
        motionEvent.getClass();
        if (!this.p && !this.f32373l && !this.f32372k && !this.t && !this.u) {
            int actionMasked = motionEvent.getActionMasked();
            q qVar = this.f32363a;
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    if (this.f32371j) {
                        this.f32371j = false;
                        this.f32369h = -1;
                        k(1.0f);
                        h();
                        return true;
                    }
                } else if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 6) {
                            return super.onTouchEvent(motionEvent);
                        }
                        if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.f32369h) {
                            this.f32371j = false;
                            this.f32369h = -1;
                            k(1.0f);
                            h();
                        }
                        return true;
                    }
                    if (this.f32371j) {
                        this.f32371j = false;
                        this.f32369h = -1;
                        k(1.0f);
                        h();
                        return true;
                    }
                } else if (this.f32371j && (i2 = this.f32369h) != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i2)) != -1) {
                    ((FrameLayout) qVar.f32433j).setTranslationX(r.c(motionEvent.getX(iFindPointerIndex) - this.f32370i, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getMaxBallTranslation()));
                    l();
                    return true;
                }
            } else if (i(motionEvent)) {
                int pointerId = motionEvent.getPointerId(0);
                this.f32369h = pointerId;
                this.f32370i = motionEvent.getX(motionEvent.findPointerIndex(pointerId)) - ((FrameLayout) qVar.f32433j).getTranslationX();
                this.f32371j = true;
                k(this.f32366e);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            g();
        }
    }

    public final void setAnalyticsDelegate(b bVar) {
        this.y = bVar;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        GradientDrawable gradientDrawable = this.f32374m;
        gradientDrawable.setColor(i2);
        gradientDrawable.setColors(null);
        ((FrameLayout) this.f32363a.f32434k).setBackground(gradientDrawable);
    }

    public final void setBackgroundGradient(@NotNull List<Integer> list) {
        list.getClass();
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable = this.f32374m;
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setColors(CollectionsKt.D0(list));
        ((FrameLayout) this.f32363a.f32434k).setBackground(gradientDrawable);
    }

    public final void setBallImage(@NotNull Drawable drawable) {
        drawable.getClass();
        ((ImageView) this.f32363a.f32435l).setImageDrawable(drawable);
    }

    public final void setBallImageUrl(String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        int i2 = this.f32364c;
        com.google.android.play.core.splitinstall.l.M((ImageView) this.f32363a.f32435l, g.m(i2, i2, 480, null, str, false, true, false, false), 0, 0, BucketKey$BucketKeyValue.AGGRESSIVE);
    }

    public final void setBottomText(@NotNull String str) {
        str.getClass();
        this.f32363a.f32426c.setText(str);
    }

    public final void setBottomTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        this.f32363a.f32426c.setTextColor(textColor);
    }

    public final void setCornerRadius(float f2) {
        float f3 = f(f2);
        GradientDrawable gradientDrawable = this.f32374m;
        gradientDrawable.setCornerRadius(f3);
        this.n.setCornerRadius(f3);
        ((FrameLayout) this.f32363a.f32434k).setBackground(gradientDrawable);
    }

    public final void setDataModel(@NotNull c cVar) {
        cVar.getClass();
        this.p = false;
        b(cVar, true);
        try {
            k kVar = Result.b;
            setProgressBackgroundColor(Color.parseColor("#00FFFFFF"));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public final void setLoading(boolean z) {
        if (!this.s || this.u || this.t == z) {
            return;
        }
        this.t = z;
        q qVar = this.f32363a;
        ProgressBar progressBar = (ProgressBar) qVar.n;
        View view = qVar.f32429f;
        progressBar.setVisibility(z ? 0 : 8);
        int i2 = 4;
        ((LinearLayout) qVar.f32432i).setVisibility(z ? 4 : 0);
        FrameLayout frameLayout = (FrameLayout) qVar.f32433j;
        if (!z) {
            i2 = this.p ? 8 : 0;
        }
        frameLayout.setVisibility(i2);
        if (z) {
            view.setVisibility(8);
        } else {
            if (!this.o || this.p) {
                return;
            }
            view.setVisibility(0);
        }
    }

    public final void setOnSlideCompleteListener(@NotNull a aVar) {
        aVar.getClass();
        this.b = aVar;
    }

    public final void setProgressBackgroundColor(int i2) {
        this.o = true;
        GradientDrawable gradientDrawable = this.n;
        gradientDrawable.setColor(i2);
        q qVar = this.f32363a;
        qVar.f32429f.setBackground(gradientDrawable);
        qVar.f32429f.setVisibility(0);
        l();
    }

    public final void setRootBackgroundColors(List<String> list) {
        GradientDrawable gradientDrawable;
        Object failure;
        List<String> list2 = list;
        q qVar = this.f32363a;
        if (list2 == null || list2.isEmpty()) {
            ((LinearLayout) qVar.f32431h).setBackground(null);
            setBackground(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                k kVar = Result.b;
                failure = Integer.valueOf(Color.parseColor(str));
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            Integer num = (Integer) failure;
            if (num != null) {
                arrayList.add(num);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(((Number) arrayList.get(0)).intValue());
        } else {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CollectionsKt.D0(arrayList));
        }
        setBackground(null);
        ((LinearLayout) qVar.f32431h).setBackground(gradientDrawable);
    }

    public final void setTopText(@NotNull String str) {
        str.getClass();
        this.f32363a.f32428e.setText(str);
    }

    public final void setTopTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        this.f32363a.f32428e.setTextColor(textColor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeSliderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeSliderView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SwipeSliderView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
