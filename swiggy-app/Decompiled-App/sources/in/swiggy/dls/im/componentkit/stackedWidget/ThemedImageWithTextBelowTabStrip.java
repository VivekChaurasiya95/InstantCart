package in.swiggy.dls.im.componentkit.stackedWidget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.ui.f0;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class ThemedImageWithTextBelowTabStrip extends FrameLayout {
    public static final float w = 438.64908f;
    public static final float x = 0.85f;
    public static final float y = 246.74011f;
    public static final float z = 0.7f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84266a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f84269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f84270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f84271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f84272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f84273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f84274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f84275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f84276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f84277m;
    public final FrameLayout n;
    public final j o;
    public final LinearLayout p;
    public m q;
    public int r;
    public boolean s;
    public boolean t;
    public final LinkedHashSet u;
    public final ArrayList v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedImageWithTextBelowTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f84266a = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_width);
        int iB = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_height);
        this.b = iB;
        int iB2 = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_strip_height);
        this.f84267c = iB2;
        this.f84268d = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_image_size);
        this.f84269e = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_top_padding);
        this.f84270f = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_image_title_gap);
        this.f84271g = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_text_horizontal_margin);
        this.f84272h = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_gap);
        int iB3 = b(in.swiggy.dls.im.componentkit.b.im_ck_themed_tab_horizontal_padding);
        this.f84273i = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_themed_ribbon_stroke_width);
        this.f84274j = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_themed_ribbon_notch_radius);
        this.f84275k = getResources().getDimension(in.swiggy.android.dls.h.corner_radius_small);
        this.f84276l = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_themed_ribbon_corner_radius);
        l lVar = new l(context, this);
        this.f84277m = lVar;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setMinimumWidth(frameLayout.getResources().getDisplayMetrics().widthPixels);
        this.n = frameLayout;
        j jVar = new j(context, this);
        this.o = jVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(iB3, 0, iB3, 0);
        this.p = linearLayout;
        this.t = true;
        this.u = new LinkedHashSet();
        this.v = new ArrayList();
        setClipChildren(false);
        setClipToPadding(false);
        frameLayout.addView(jVar, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, iB, 48));
        lVar.addView(frameLayout, new FrameLayout.LayoutParams(-2, iB2));
        addView(lVar, new FrameLayout.LayoutParams(-1, iB2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z2) {
        int iArgb;
        int iIntValue;
        m mVar = this.q;
        if (mVar != null) {
            ArrayList arrayList = mVar.f84328a;
            e eVar = (e) CollectionsKt.W(this.r, arrayList);
            if (eVar == null) {
                return;
            }
            Integer numD = d(eVar.f84303g);
            int i2 = 0;
            setBackgroundColor(numD != null ? numD.intValue() : 0);
            int i3 = 0;
            for (Object obj : this.v) {
                int i4 = i3 + 1;
                GradientDrawable gradientDrawableD = null;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                k kVar = (k) obj;
                boolean z3 = i3 == this.r ? 1 : i2;
                e eVar2 = (e) arrayList.get(i3);
                Integer numD2 = d(z3 != 0 ? eVar2.f84300d : eVar2.f84301e);
                if (numD2 == null) {
                    Context context = getContext();
                    context.getClass();
                    numD2 = in.swiggy.android.widget.list.label.di.a.D(context, z3 != 0 ? in.swiggy.android.dls.f.textColorButtonSecondary : in.swiggy.android.dls.f.textColorMedEmphasis);
                }
                DlsTextView dlsTextView = kVar.f84323d;
                kVar.setSelected(z3);
                ImageView imageView = kVar.f84322c;
                if (z3 == 0) {
                    gradientDrawableD = x0.d(i2);
                    gradientDrawableD.setCornerRadius(kVar.b);
                    int color = Color.parseColor("#F6F6F9");
                    ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip = kVar.f84326g;
                    e eVar3 = kVar.f84321a;
                    Integer numD3 = themedImageWithTextBelowTabStrip.d(eVar3.f84303g);
                    if (!StringsKt.T(eVar3.f84303g) && numD3 != null && numD3.intValue() != -1) {
                        color = -1;
                    }
                    gradientDrawableD.setColor(color);
                }
                imageView.setBackground(gradientDrawableD);
                float f2 = z3 != 0 ? 1.1f : 1.0f;
                androidx.dynamicanimation.animation.h hVar = kVar.f84324e;
                if (z2) {
                    kVar.f84324e = in.swiggy.android.widget.list.label.di.a.I(imageView, hVar, f2, true);
                    kVar.f84325f = in.swiggy.android.widget.list.label.di.a.I(imageView, kVar.f84325f, f2, false);
                } else {
                    if (hVar != null) {
                        hVar.c();
                    }
                    androidx.dynamicanimation.animation.h hVar2 = kVar.f84325f;
                    if (hVar2 != null) {
                        hVar2.c();
                    }
                    imageView.setScaleX(f2);
                    imageView.setScaleY(f2);
                }
                dlsTextView.setTextStyleV2(z3 != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
                if (numD2 != null) {
                    dlsTextView.setTextColor(numD2.intValue());
                }
                i3 = i4;
                i2 = 0;
            }
            Integer numD4 = d(eVar.f84302f);
            if (numD4 != null) {
                iArgb = numD4.intValue();
            } else {
                Context context2 = getContext();
                context2.getClass();
                Integer numD5 = in.swiggy.android.widget.list.label.di.a.D(context2, in.swiggy.android.dls.f.colorPrimary);
                int iIntValue2 = numD5 != null ? numD5.intValue() : 0;
                iArgb = Color.argb(r.d((int) (Color.alpha(iIntValue2) * 0.1f), 0, 255), Color.red(iIntValue2), Color.green(iIntValue2), Color.blue(iIntValue2));
            }
            Integer numD6 = d(eVar.f84304h);
            if (numD6 != null) {
                iIntValue = numD6.intValue();
            } else {
                Context context3 = getContext();
                context3.getClass();
                Integer numD7 = in.swiggy.android.widget.list.label.di.a.D(context3, in.swiggy.android.dls.f.colorPrimary);
                iIntValue = numD7 != null ? numD7.intValue() : 0;
            }
            j jVar = this.o;
            jVar.f84314e = iArgb;
            jVar.f84315f = iIntValue;
            jVar.invalidate();
            c(z2);
            e(this.r, 0, z2);
        }
    }

    public final int b(int i2) {
        return getResources().getDimensionPixelSize(i2);
    }

    public final void c(boolean z2) {
        k kVar = (k) CollectionsKt.W(this.r, this.v);
        if (kVar == null) {
            return;
        }
        final int i2 = 1;
        if (kVar.getWidth() == 0) {
            this.t = true;
            return;
        }
        float left = kVar.getLeft() + this.p.getLeft();
        float width = kVar.getWidth();
        final j jVar = this.o;
        androidx.dynamicanimation.animation.h hVar = jVar.f84312c;
        if (hVar != null) {
            hVar.c();
        }
        androidx.dynamicanimation.animation.h hVar2 = jVar.f84313d;
        if (hVar2 != null) {
            hVar2.c();
        }
        final int i3 = 0;
        if (z2) {
            float f2 = jVar.f84311a;
            Function1 function1 = new Function1() { // from class: in.swiggy.dls.im.componentkit.stackedWidget.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i3;
                    j jVar2 = jVar;
                    float fFloatValue = ((Float) obj).floatValue();
                    switch (i4) {
                        case 0:
                            jVar2.f84311a = fFloatValue;
                            jVar2.invalidate();
                            break;
                        default:
                            jVar2.b = fFloatValue;
                            jVar2.invalidate();
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            float f3 = w;
            float f4 = x;
            jVar.f84312c = in.swiggy.android.widget.list.label.di.a.H(f2, left, f3, f4, function1);
            jVar.f84313d = in.swiggy.android.widget.list.label.di.a.H(jVar.b, width, f3, f4, new Function1() { // from class: in.swiggy.dls.im.componentkit.stackedWidget.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i2;
                    j jVar2 = jVar;
                    float fFloatValue = ((Float) obj).floatValue();
                    switch (i4) {
                        case 0:
                            jVar2.f84311a = fFloatValue;
                            jVar2.invalidate();
                            break;
                        default:
                            jVar2.b = fFloatValue;
                            jVar2.invalidate();
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        } else {
            jVar.f84311a = left;
            jVar.b = width;
            jVar.invalidate();
        }
        this.t = false;
    }

    public final Integer d(String str) {
        int iF;
        Object failure;
        if (this.q != null) {
            Context context = getContext();
            context.getClass();
            str.getClass();
            String string = StringsKt.u0(str).toString();
            if (string.length() != 0) {
                if (in.swiggy.android.dlsutils.e.h(string)) {
                    if (!x.x(string, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
                        string = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(string);
                    }
                    try {
                        kotlin.k kVar = Result.b;
                        failure = Integer.valueOf(Color.parseColor(string));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    return (Integer) (failure instanceof Result.Failure ? null : failure);
                }
                if (in.swiggy.android.dlsutils.e.i(string) && (iF = in.swiggy.android.dlsutils.e.f(string, "button_background_primary")) != 0) {
                    TypedValue typedValue = new TypedValue();
                    if (context.getTheme().resolveAttribute(iF, typedValue, true)) {
                        int i2 = typedValue.resourceId;
                        return i2 != 0 ? Integer.valueOf(context.getColor(i2)) : Integer.valueOf(typedValue.data);
                    }
                }
            }
        }
        return null;
    }

    public final void e(int i2, int i3, boolean z2) {
        k kVar = (k) CollectionsKt.W(i2, this.v);
        if (kVar == null) {
            return;
        }
        if (getWidth() == 0 || kVar.getWidth() == 0) {
            if (i3 < 5) {
                post(new in.swiggy.android.view.i(this, i2, z2, i3));
                return;
            }
            return;
        }
        int width = ((kVar.getWidth() / 2) + (kVar.getLeft() + this.p.getLeft())) - (getWidth() / 2);
        if (width < 0) {
            width = 0;
        }
        l lVar = this.f84277m;
        if (z2) {
            lVar.smoothScrollTo(width, 0);
        } else {
            lVar.scrollTo(width, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        int width = this.p.getWidth();
        int width2 = getWidth();
        if (width < width2) {
            width = width2;
        }
        int height = this.n.getHeight();
        int i6 = this.f84267c;
        if (height < i6) {
            height = i6;
        }
        if (width > 0 && height > 0) {
            j jVar = this.o;
            if (jVar.getWidth() != width || jVar.getHeight() != height) {
                jVar.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
                jVar.layout(0, 0, width, height);
            }
        }
        if (this.t) {
            c(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(this.f84267c, 1073741824));
    }

    public final void setThemedSelectedIndex(int i2) {
        m mVar = this.q;
        ArrayList arrayList = mVar != null ? mVar.f84328a : null;
        boolean z2 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            i2 = r.d(i2, 0, a0.i(arrayList));
        } else if (i2 < 0) {
            i2 = 0;
        }
        boolean z3 = i2 != this.r;
        this.r = i2;
        if (this.v.isEmpty()) {
            return;
        }
        if (z3 || !this.s || this.t) {
            if (this.s && z3) {
                z2 = true;
            }
            this.s = true;
            a(z2);
        }
    }

    public final void setThemedTabStripModel(m mVar) throws Throwable {
        if (this.q == mVar) {
            return;
        }
        this.q = mVar;
        this.s = false;
        this.t = true;
        this.u.clear();
        j jVar = this.o;
        androidx.dynamicanimation.animation.h hVar = jVar.f84312c;
        if (hVar != null) {
            hVar.c();
        }
        androidx.dynamicanimation.animation.h hVar2 = jVar.f84313d;
        if (hVar2 != null) {
            hVar2.c();
        }
        Throwable th = null;
        jVar.f84312c = null;
        jVar.f84313d = null;
        jVar.f84311a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        jVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        jVar.invalidate();
        this.f84277m.scrollTo(0, 0);
        LinearLayout linearLayout = this.p;
        linearLayout.removeAllViews();
        ArrayList arrayList = this.v;
        arrayList.clear();
        m mVar2 = this.q;
        List list = mVar2 != null ? mVar2.f84328a : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        List list2 = list;
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Throwable th2 = th;
                a0.p();
                throw th2;
            }
            e eVar = (e) obj;
            final int i4 = i2;
            Context context = getContext();
            context.getClass();
            Throwable th3 = th;
            final k kVar = new k(this, context, eVar, this.f84268d, this.f84275k, this.f84270f, this.f84269e, this.f84271g);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f84266a, this.b);
            if (i4 != a0.i(list2)) {
                layoutParams.setMarginEnd(this.f84272h);
            }
            kVar.setLayoutParams(layoutParams);
            kVar.setOnClickListener(new f0(this, i4, 3));
            kVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: in.swiggy.dls.im.componentkit.stackedWidget.g
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                    m mVar3;
                    float f2 = ThemedImageWithTextBelowTabStrip.w;
                    int width = kVar.getWidth();
                    ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip = this;
                    int i13 = i4;
                    if (width > 0 && themedImageWithTextBelowTabStrip.u.add(Integer.valueOf(i13)) && (mVar3 = themedImageWithTextBelowTabStrip.q) != null) {
                        mVar3.f84329c.invoke(Integer.valueOf(i13));
                    }
                    if (i13 == themedImageWithTextBelowTabStrip.r && themedImageWithTextBelowTabStrip.t) {
                        themedImageWithTextBelowTabStrip.c(false);
                    }
                    j jVar2 = themedImageWithTextBelowTabStrip.o;
                    int width2 = themedImageWithTextBelowTabStrip.p.getWidth();
                    int width3 = themedImageWithTextBelowTabStrip.getWidth();
                    if (width2 < width3) {
                        width2 = width3;
                    }
                    if (width2 <= 0 || jVar2.getLayoutParams().width == width2) {
                        return;
                    }
                    jVar2.getLayoutParams().width = width2;
                    jVar2.requestLayout();
                }
            });
            linearLayout.addView(kVar);
            arrayList.add(kVar);
            th = th3;
            i2 = i3;
        }
        if (!arrayList.isEmpty()) {
            a(false);
            this.s = true;
        }
        if (this.t) {
            post(new f(this, 0, 0));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ThemedImageWithTextBelowTabStrip(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ThemedImageWithTextBelowTabStrip(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
