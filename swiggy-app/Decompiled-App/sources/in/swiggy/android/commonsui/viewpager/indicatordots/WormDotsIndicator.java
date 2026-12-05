package in.swiggy.android.commonsui.viewpager.indicatordots;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.a2;
import androidx.dynamicanimation.animation.d;
import androidx.dynamicanimation.animation.h;
import androidx.dynamicanimation.animation.i;
import androidx.viewpager.widget.ViewPager;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.ui.p;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class WormDotsIndicator extends FrameLayout {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33031a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f33032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewPager f33033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f33036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33038i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f33040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f33041l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f33042m;
    public final LinearLayout n;
    public boolean o;
    public b p;

    public WormDotsIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f33031a = new ArrayList();
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int iC = c(24);
        this.f33040k = iC;
        layoutParams.setMargins(iC, 0, iC, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(0);
        addView(linearLayout);
        int iC2 = c(16);
        this.f33034e = iC2;
        int iC3 = c(4);
        this.f33035f = iC3;
        int iC4 = c(2);
        this.f33036g = iC4;
        this.f33037h = iC2 / 2;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(androidx.appcompat.a.colorPrimary, typedValue, true);
        int i3 = typedValue.data;
        this.f33038i = i3;
        this.f33039j = i3;
        this.o = true;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.WormDotsIndicator);
            int color = typedArrayObtainStyledAttributes.getColor(p.WormDotsIndicator_dotsColor, this.f33038i);
            this.f33038i = color;
            this.f33039j = typedArrayObtainStyledAttributes.getColor(p.WormDotsIndicator_dotsStrokeColor, color);
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(p.WormDotsIndicator_dotsSize, iC2);
            this.f33034e = dimension;
            this.f33035f = (int) typedArrayObtainStyledAttributes.getDimension(p.WormDotsIndicator_dotsSpacing, iC3);
            this.f33037h = (int) typedArrayObtainStyledAttributes.getDimension(p.WormDotsIndicator_dotsCornerRadius, dimension / 2);
            this.f33036g = (int) typedArrayObtainStyledAttributes.getDimension(p.WormDotsIndicator_dotsStrokeWidth, iC4);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (isInEditMode()) {
            a(5);
            addView(b(false));
        }
    }

    public final void a(int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            ViewGroup viewGroupB = b(true);
            viewGroupB.setOnClickListener(new a(this, i3));
            this.f33031a.add((ImageView) viewGroupB.findViewById(j.worm_dot));
            this.n.addView(viewGroupB);
        }
    }

    public final ViewGroup b(boolean z) {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(l.worm_dot_layout, (ViewGroup) this, false);
        View viewFindViewById = viewGroup.findViewById(j.worm_dot);
        viewFindViewById.setBackground(getContext().getDrawable(z ? in.swiggy.android.commonsui.ui.h.worm_dot_stroke_background : in.swiggy.android.commonsui.ui.h.worm_dot_background));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        int i2 = this.f33034e;
        layoutParams.height = i2;
        layoutParams.width = i2;
        layoutParams.addRule(15, -1);
        int i3 = this.f33035f;
        layoutParams.setMargins(i3, 0, i3, 0);
        e(viewFindViewById, z);
        return viewGroup;
    }

    public final int c(int i2) {
        return (int) (getContext().getResources().getDisplayMetrics().density * i2);
    }

    public final void d() {
        ArrayList arrayList;
        int i2 = 1;
        int i3 = 0;
        if (this.f33032c == null) {
            ViewGroup viewGroupB = b(false);
            this.f33032c = viewGroupB;
            this.b = (ImageView) viewGroupB.findViewById(j.worm_dot);
            addView(this.f33032c);
            this.f33041l = new h(this.f33032c, h.n);
            i iVar = new i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            iVar.a(1.0f);
            iVar.c(300.0f);
            this.f33041l.f10512l = iVar;
            this.f33042m = new h(this.f33032c, new d(this, i2));
            i iVar2 = new i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            iVar2.a(1.0f);
            iVar2.c(300.0f);
            this.f33042m.f10512l = iVar2;
        }
        ViewPager viewPager = this.f33033d;
        if (viewPager == null || viewPager.getAdapter() == null) {
            LogInstrumentation.e("WormDotsIndicator", "You have to set an adapter to the view pager before !");
            return;
        }
        ArrayList arrayList2 = this.f33031a;
        if (arrayList2.size() < this.f33033d.getAdapter().b()) {
            a(this.f33033d.getAdapter().b() - arrayList2.size());
        } else if (arrayList2.size() > this.f33033d.getAdapter().b()) {
            int size = arrayList2.size() - this.f33033d.getAdapter().b();
            for (int i4 = 0; i4 < size; i4++) {
                LinearLayout linearLayout = this.n;
                linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
                arrayList2.remove(arrayList2.size() - 1);
            }
        }
        ViewPager viewPager2 = this.f33033d;
        if (viewPager2 == null || viewPager2.getAdapter() == null || this.f33033d.getAdapter().b() <= 0) {
            return;
        }
        b bVar = this.p;
        if (bVar != null && (arrayList = this.f33033d.Q) != null) {
            arrayList.remove(bVar);
        }
        b bVar2 = new b(this, i3);
        this.p = bVar2;
        this.f33033d.b(bVar2);
    }

    public final void e(View view, boolean z) {
        GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
        if (z) {
            gradientDrawable.setStroke(this.f33036g, this.f33039j);
        } else {
            gradientDrawable.setColor(this.f33038i);
        }
        gradientDrawable.setCornerRadius(this.f33037h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
    }

    public void setDotIndicatorColor(int i2) {
        ImageView imageView = this.b;
        if (imageView != null) {
            this.f33038i = i2;
            e(imageView, false);
        }
    }

    public void setDotsClickable(boolean z) {
        this.o = z;
    }

    public void setStrokeDotsIndicatorColor(int i2) {
        ArrayList arrayList = this.f33031a;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f33039j = i2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e((ImageView) it.next(), true);
        }
    }

    public void setViewPager(ViewPager viewPager) {
        this.f33033d = viewPager;
        if (viewPager.getAdapter() != null) {
            androidx.viewpager.widget.a adapter = this.f33033d.getAdapter();
            adapter.f12244a.registerObserver(new a2(this, 3));
        }
        d();
    }

    public WormDotsIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WormDotsIndicator(Context context) {
        this(context, null);
    }
}
