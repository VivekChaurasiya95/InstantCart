package com.swiggy.android.dw.renderer.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.work.impl.model.p;
import com.swiggy.android.dw.renderer.view.ui.view.j;
import com.swiggy.android.dw.renderer.view.ui.view.s;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.b0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.i;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.android.dw.schema.model.v2.l;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.o;
import com.swiggy.android.dw.schema.model.v2.r;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.u;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.model.v2.y;
import com.swiggy.android.dw.schema.properties.e0;
import com.swiggy.android.dw.schema.properties.e5;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class DynamicWidget extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IdentityHashMap f25679a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25683f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f25679a = new IdentityHashMap();
        this.b = new Paint(1);
        this.f25680c = getClipChildren();
        this.f25681d = getClipToPadding();
        setWillNotDraw(true);
    }

    public static String f(float f2) {
        int i2 = (int) f2;
        if (f2 == i2) {
            return i2 + "dp";
        }
        return f2 + "dp";
    }

    public static void h(DynamicWidget dynamicWidget) {
        dynamicWidget.getClass();
        Context context = dynamicWidget.getContext();
        context.getClass();
        dynamicWidget.setView(new b(context));
    }

    private final void setView(View view) {
        removeAllViews();
        addView(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        boolean zBooleanValue;
        float f2 = getResources().getDisplayMetrics().density;
        for (Map.Entry entry : this.f25679a.entrySet()) {
            View view = (View) entry.getKey();
            a aVar = (a) entry.getValue();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (this.f25682e) {
                    zBooleanValue = false;
                } else {
                    Boolean bool = aVar.f25686d;
                    zBooleanValue = bool != null ? bool.booleanValue() : true;
                }
                viewGroup.setClipChildren(zBooleanValue);
            }
            view.setClipToOutline(this.f25682e ? false : aVar.f25687e);
            com.swiggy.android.dw.renderer.view.ui.behaviour.d dVar = view instanceof com.swiggy.android.dw.renderer.view.ui.behaviour.d ? (com.swiggy.android.dw.renderer.view.ui.behaviour.d) view : null;
            if (dVar != null) {
                dVar.setDebugMode(this.f25682e);
            }
            float f3 = aVar.f25684a;
            int i2 = aVar.f25685c;
            boolean z = this.f25682e;
            float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            view.setTranslationX(f3 + ((!z || i2 <= 0) ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * f2));
            view.setTranslationY(aVar.b + ((!this.f25682e || i2 <= 0) ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * f2));
            if (this.f25682e) {
                f4 = i2 * f2;
            }
            view.setTranslationZ(f4);
        }
        invalidate();
    }

    public final String b(com.google.android.material.snackbar.e eVar, ViewGroup viewGroup, int i2, m1 m1Var, w wVar, int i3) {
        View hVar;
        View viewN;
        View iVar;
        String strM;
        int i4;
        int i5;
        View childAt = viewGroup.getChildAt(i2);
        com.google.android.material.snackbar.e eVar2 = eVar;
        h hVar2 = (h) eVar2.b;
        m1Var.getClass();
        boolean z = m1Var instanceof i;
        int i6 = 0;
        if (z) {
            i iVar2 = (i) m1Var;
            List list = iVar2.f26044d.r;
            e0.Companion.getClass();
            if (!list.contains(new e0(1)) || com.google.android.material.snackbar.e.c(iVar2)) {
                iVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.layout.a ? childAt : new com.swiggy.android.dw.renderer.view.ui.layout.a(hVar2);
                com.swiggy.android.dw.renderer.view.ui.layout.a aVar = (com.swiggy.android.dw.renderer.view.ui.layout.a) iVar;
                com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = aVar.f25734a;
                bVar.getClass();
                aVar.setClipToPadding(false);
                bVar.b.m(aVar, iVar2, wVar);
                viewN = iVar;
            } else {
                viewN = com.google.android.material.snackbar.e.n(hVar2);
            }
        } else if (m1Var instanceof t0) {
            t0 t0Var = (t0) m1Var;
            List list2 = t0Var.f26113d.r;
            e0.Companion.getClass();
            if (!list2.contains(new e0(1)) || com.google.android.material.snackbar.e.g(t0Var)) {
                iVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.layout.b ? childAt : new com.swiggy.android.dw.renderer.view.ui.layout.b(hVar2);
                com.swiggy.android.dw.renderer.view.ui.layout.b bVar2 = (com.swiggy.android.dw.renderer.view.ui.layout.b) iVar;
                bVar2.a(bVar2, t0Var, wVar);
                viewN = iVar;
            } else {
                viewN = com.google.android.material.snackbar.e.n(hVar2);
            }
        } else if (m1Var instanceof a1) {
            a1 a1Var = (a1) m1Var;
            List list3 = a1Var.f25992c.r;
            e0.Companion.getClass();
            if (list3.contains(new e0(1)) && ((strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var.f25993d)) == null || StringsKt.T(strM))) {
                viewN = com.google.android.material.snackbar.e.n(hVar2);
            } else {
                iVar = childAt instanceof j ? childAt : new j(hVar2);
                j jVar = (j) iVar;
                jVar.q(jVar, a1Var, wVar);
                viewN = iVar;
            }
        } else if (m1Var instanceof r) {
            r rVar = (r) m1Var;
            List list4 = rVar.f26093c.r;
            e0.Companion.getClass();
            if (!list4.contains(new e0(1)) || com.google.android.material.snackbar.e.e(rVar)) {
                iVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.view.b ? childAt : new com.swiggy.android.dw.renderer.view.ui.view.b(hVar2);
                com.swiggy.android.dw.renderer.view.ui.view.b bVar3 = (com.swiggy.android.dw.renderer.view.ui.view.b) iVar;
                bVar3.c(bVar3, rVar, wVar);
                viewN = iVar;
            } else {
                viewN = com.google.android.material.snackbar.e.n(hVar2);
            }
        } else if (m1Var instanceof w0) {
            w0 w0Var = (w0) m1Var;
            List list5 = w0Var.f26121c.r;
            e0.Companion.getClass();
            if (!list5.contains(new e0(1)) || com.google.android.material.snackbar.e.i(w0Var)) {
                iVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.view.i ? childAt : new com.swiggy.android.dw.renderer.view.ui.view.i(hVar2);
                com.swiggy.android.dw.renderer.view.ui.view.i iVar3 = (com.swiggy.android.dw.renderer.view.ui.view.i) iVar;
                iVar3.c(iVar3, w0Var, wVar);
                viewN = iVar;
            } else {
                viewN = com.google.android.material.snackbar.e.n(hVar2);
            }
        } else {
            if (m1Var instanceof h0) {
                hVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.view.g ? childAt : new com.swiggy.android.dw.renderer.view.ui.view.g(hVar2);
                com.swiggy.android.dw.renderer.view.ui.view.g gVar = (com.swiggy.android.dw.renderer.view.ui.view.g) hVar;
                gVar.c(gVar, (h0) m1Var, wVar);
            } else if (m1Var instanceof o) {
                hVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.view.a ? childAt : new com.swiggy.android.dw.renderer.view.ui.view.a(hVar2);
                com.swiggy.android.dw.renderer.view.ui.view.a aVar2 = (com.swiggy.android.dw.renderer.view.ui.view.a) hVar;
                aVar2.c(aVar2, (o) m1Var, wVar);
            } else if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                hVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.view.f ? childAt : new com.swiggy.android.dw.renderer.view.ui.view.f(hVar2);
                com.swiggy.android.dw.renderer.view.ui.view.f fVar = (com.swiggy.android.dw.renderer.view.ui.view.f) hVar;
                fVar.r(fVar, (com.swiggy.android.dw.schema.model.v2.e0) m1Var, wVar);
            } else if (m1Var instanceof g1) {
                hVar = childAt instanceof s ? childAt : new s(hVar2);
                s sVar = (s) hVar;
                sVar.d(sVar, (g1) m1Var, wVar);
            } else if (m1Var instanceof b0) {
                hVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.view.c ? childAt : new com.swiggy.android.dw.renderer.view.ui.view.c(hVar2);
                com.swiggy.android.dw.renderer.view.ui.view.c cVar = (com.swiggy.android.dw.renderer.view.ui.view.c) hVar;
                cVar.d(cVar, (b0) m1Var, wVar);
            } else {
                if (!(m1Var instanceof k0)) {
                    p.j();
                    return null;
                }
                hVar = childAt instanceof com.swiggy.android.dw.renderer.view.ui.view.h ? childAt : new com.swiggy.android.dw.renderer.view.ui.view.h(hVar2);
                com.swiggy.android.dw.renderer.view.ui.view.h hVar3 = (com.swiggy.android.dw.renderer.view.ui.view.h) hVar;
                hVar3.a(hVar3, (k0) m1Var, wVar);
            }
            viewN = hVar;
        }
        boolean z2 = viewN == childAt;
        if (z) {
            i5 = 1;
        } else {
            if (m1Var instanceof t0) {
                i4 = 2;
            } else if (m1Var instanceof a1) {
                i4 = 3;
            } else if (m1Var instanceof r) {
                i4 = 4;
            } else if (m1Var instanceof h0) {
                i4 = 5;
            } else if (m1Var instanceof o) {
                i4 = 6;
            } else if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                i4 = 8;
            } else if (m1Var instanceof g1) {
                i4 = 9;
            } else if (m1Var instanceof b0) {
                i5 = 10;
            } else if (m1Var instanceof w0) {
                i4 = 11;
            } else {
                if (!(m1Var instanceof k0)) {
                    p.j();
                    return null;
                }
                i4 = 12;
            }
            i5 = i4;
        }
        float translationX = viewN.getTranslationX();
        float translationY = viewN.getTranslationY();
        boolean z3 = viewN instanceof ViewGroup;
        ViewGroup viewGroup2 = z3 ? (ViewGroup) viewN : null;
        Boolean boolValueOf = viewGroup2 != null ? Boolean.valueOf(viewGroup2.getClipChildren()) : null;
        DynamicWidget dynamicWidget = this;
        dynamicWidget.f25679a.put(viewN, new a(translationX, translationY, i3, boolValueOf, viewN.getClipToOutline(), m1Var.b().f26059j, m1Var.b().f26058i));
        if (childAt == null) {
            viewGroup.addView(viewN);
        } else if (!z2) {
            viewGroup.removeViewAt(i2);
            viewGroup.addView(viewN, i2);
        }
        if (!(m1Var instanceof y) || !z3) {
            return String.valueOf(i5);
        }
        ViewGroup viewGroup3 = (ViewGroup) viewN;
        if (viewGroup3.getChildCount() > 0 && viewGroup3.getChildCount() != ((y) m1Var).c().size()) {
            viewGroup3.removeAllViews();
        }
        List listC = ((y) m1Var).c();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listC, 10));
        for (Object obj : listC) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                a0.p();
                throw null;
            }
            u uVar = (u) obj;
            arrayList.add(dynamicWidget.b(eVar2, viewGroup3, i6, uVar.a(), uVar.b(), i3 + 1));
            dynamicWidget = this;
            eVar2 = eVar;
            i6 = i7;
        }
        return i5 + "(" + CollectionsKt.b0(arrayList, ",", null, null, null, 62) + ")";
    }

    public final void c(Canvas canvas, View view) {
        Canvas canvas2 = canvas;
        if (view.getVisibility() != 0) {
            return;
        }
        canvas2.save();
        canvas2.translate(view.getTranslationX() + view.getLeft(), view.getTranslationY() + view.getTop());
        a aVar = (a) this.f25679a.get(view);
        Paint paint = this.b;
        if (aVar != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(872349951);
            canvas2.drawRect(-(marginLayoutParams != null ? marginLayoutParams.leftMargin : 0), -(marginLayoutParams != null ? marginLayoutParams.topMargin : 0), view.getWidth() + (marginLayoutParams != null ? marginLayoutParams.rightMargin : 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paint);
            canvas.drawRect(-(marginLayoutParams != null ? marginLayoutParams.leftMargin : 0), view.getHeight(), (marginLayoutParams != null ? marginLayoutParams.rightMargin : 0) + view.getWidth(), (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) + view.getHeight(), paint);
            canvas.drawRect(-(marginLayoutParams != null ? marginLayoutParams.leftMargin : 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getHeight(), paint);
            canvas.drawRect(view.getWidth(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getWidth() + (marginLayoutParams != null ? marginLayoutParams.rightMargin : 0), view.getHeight(), paint);
            paint.setColor(855703296);
            canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getWidth(), view.getPaddingTop(), paint);
            canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getPaddingLeft(), view.getHeight(), paint);
            canvas.drawRect(view.getWidth() - view.getPaddingRight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getWidth(), view.getHeight(), paint);
            canvas2 = canvas;
            canvas2.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getHeight() - view.getPaddingBottom(), view.getWidth(), view.getHeight(), paint);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                c(canvas2, childAt);
            }
        }
        if (this.f25683f && aVar != null) {
            float f2 = getResources().getDisplayMetrics().density;
            float width = view.getWidth();
            float height = view.getHeight();
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            float f3 = width / 2.0f;
            int i3 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
            e5 e5Var = aVar.f25688f;
            e5 e5Var2 = aVar.f25689g;
            e(canvas2, f3, -i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, e5Var.b, -65536, f2);
            e(canvas, f3, height, height + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0), e5Var.f26157d, -65536, f2);
            float f4 = height / 2.0f;
            d(canvas, -(marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, e5Var.f26155a, -65536, f2);
            d(canvas, width, width + (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0), f4, e5Var.f26156c, -65536, f2);
            e(canvas, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getPaddingTop(), e5Var2.b, -16711936, f2);
            e(canvas, f3, height - view.getPaddingBottom(), height, e5Var2.f26157d, -16711936, f2);
            d(canvas, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getPaddingLeft(), f4, e5Var2.f26155a, -16711936, f2);
            d(canvas, width - view.getPaddingRight(), width, f4, e5Var2.f26156c, -16711936, f2);
        }
        if (aVar != null && view.getWidth() >= 1 && view.getHeight() >= 1) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(1.0f);
            paint.setColor(-65536);
            canvas.drawRect(0.5f, 0.5f, view.getWidth() - 0.5f, view.getHeight() - 0.5f, paint);
        }
        canvas.restore();
    }

    public final void d(Canvas canvas, float f2, float f3, float f4, float f5, int i2, float f6) {
        if (f5 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 == f3) {
            return;
        }
        float f7 = 3.0f * f6;
        Paint paint = this.b;
        paint.setColor(i2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        canvas.drawLine(f2, f4, f3, f4, paint);
        float f8 = f4 - f7;
        float f9 = f4 + f7;
        canvas.drawLine(f2, f8, f2, f9, paint);
        canvas.drawLine(f3, f8, f3, f9, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(f6 * 10.0f);
        canvas.drawText(f(f5), (f3 + f2) / 2.0f, f8, paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        if (this.f25682e) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.getClass();
                c(canvas, childAt);
            }
        }
    }

    public final void e(Canvas canvas, float f2, float f3, float f4, float f5, int i2, float f6) {
        if (f5 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 == f4) {
            return;
        }
        float f7 = 3.0f * f6;
        Paint paint = this.b;
        paint.setColor(i2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        canvas.drawLine(f2, f3, f2, f4, paint);
        float f8 = f2 - f7;
        float f9 = f2 + f7;
        canvas.drawLine(f8, f3, f9, f3, paint);
        canvas.drawLine(f8, f4, f9, f4, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTextSize(f6 * 10.0f);
        canvas.drawText(f(f5), (f7 * 2.0f) + f2, (paint.getTextSize() + (f3 + f4)) / 2.0f, paint);
    }

    public final void g(h hVar, l lVar, Map map) {
        lVar.getClass();
        map.getClass();
        com.google.android.exoplayer2.text.cea.i iVar = new com.google.android.exoplayer2.text.cea.i(lVar);
        com.google.android.material.snackbar.e eVar = new com.google.android.material.snackbar.e(hVar, 8);
        l lVarZ = iVar.z(map);
        this.f25679a.clear();
        b(eVar, this, 0, lVarZ.f26066d, new com.swiggy.android.dw.schema.model.v2.f(), 0);
        a();
    }

    public final boolean getShowDebugSpacingValues() {
        return this.f25683f;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public final void setDebugMode(boolean z) {
        if (this.f25682e == z) {
            return;
        }
        if (z) {
            this.f25680c = getClipChildren();
            this.f25681d = getClipToPadding();
        }
        this.f25682e = z;
        setClipChildren(z ? false : this.f25680c);
        setClipToPadding(z ? false : this.f25681d);
        a();
        invalidate();
    }

    public final void setShowDebugSpacingValues(boolean z) {
        this.f25683f = z;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicWidget(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DynamicWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
