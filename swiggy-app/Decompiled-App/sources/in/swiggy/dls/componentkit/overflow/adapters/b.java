package in.swiggy.dls.componentkit.overflow.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.databinding.q;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowSize;
import in.swiggy.dls.componentkit.view.recycler.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f81443d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f81444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f81445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Serializable f81446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f81447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f81448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f81449j;

    public b(ThemeColorMode themeColorMode, ArrayList arrayList, OverflowSize overflowSize, q0 q0Var, TextColor textColor) {
        themeColorMode.getClass();
        overflowSize.getClass();
        this.f81445f = themeColorMode;
        this.f81444e = true;
        this.f81446g = arrayList;
        this.f81447h = overflowSize;
        this.f81448i = q0Var;
        this.f81449j = textColor;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        switch (this.f81443d) {
            case 0:
                return ((ArrayList) this.f81446g).size();
            default:
                List list = (List) this.f81449j;
                if (!this.f81444e || list.size() <= 1) {
                    return list.size();
                }
                return Integer.MAX_VALUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        FrameLayout frameLayout;
        DlsTextView dlsTextView;
        Drawable drawable;
        OverflowSize overflowSize;
        boolean z;
        int iIntValue;
        float fFloatValue;
        int iIntValue2;
        int size = i2;
        int i3 = this.f81443d;
        int i4 = 8;
        boolean z2 = this.f81444e;
        Object obj = this.f81449j;
        switch (i3) {
            case 0:
                in.swiggy.dls.componentkit.overflow.viewholders.b bVar = (in.swiggy.dls.componentkit.overflow.viewholders.b) w1Var;
                ArrayList arrayList = (ArrayList) this.f81446g;
                in.swiggy.dls.componentkit.overflow.datamodels.a aVar = (in.swiggy.dls.componentkit.overflow.datamodels.a) arrayList.get(size);
                int i5 = 1;
                boolean z3 = z2 && size != arrayList.size() - 1;
                TextColor textColor = (TextColor) obj;
                OverflowSize overflowSize2 = bVar.w;
                q qVar = bVar.u;
                View view = qVar.f10142e;
                FrameLayout frameLayout2 = qVar.z;
                DlsTextView dlsTextView2 = qVar.w;
                ConstraintLayout constraintLayout = qVar.x;
                view.setOnClickListener(new d0(i5, bVar, aVar));
                if (aVar != null) {
                    in.swiggy.dls.componentkit.overflow.datamodels.b bVar2 = aVar.f81451c;
                    Drawable drawable2 = aVar.b;
                    OverflowSize overflowSize3 = OverflowSize.LARGE;
                    boolean z4 = overflowSize2 == overflowSize3;
                    ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                    layoutParams.height = z4 ? view.getContext().getResources().getDimensionPixelSize(e.dls_ck_big_overflow_ht) : view.getContext().getResources().getDimensionPixelSize(e.dls_ck_small_overflow_ht);
                    constraintLayout.setLayoutParams(layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
                    layoutParams2.getClass();
                    ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(view.getContext().getResources().getDimensionPixelSize(drawable2 == null ? z4 ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_12dp : z4 ? e.dls_ck_dimen_12dp : e.dls_ck_dimen_8dp), 0, view.getContext().getResources().getDimensionPixelSize(bVar2 == null ? z4 ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_12dp : z4 ? e.dls_ck_dimen_12dp : e.dls_ck_dimen_8dp), 0);
                    in.swiggy.android.dls.a aVar2 = aVar.f81452d;
                    if (aVar2 != null) {
                        view.setContentDescription(aVar2.f43904a);
                        String str = aVar2.b;
                        frameLayout = frameLayout2;
                        overflowSize = overflowSize3;
                        drawable = drawable2;
                        dlsTextView = dlsTextView2;
                        in.swiggy.android.discovery.b.O(view, str, null, null, null, null, 126);
                    } else {
                        frameLayout = frameLayout2;
                        dlsTextView = dlsTextView2;
                        drawable = drawable2;
                        overflowSize = overflowSize3;
                    }
                    qVar.Z(bVar);
                    bVar.y.f(z3);
                    bVar.z.f(aVar.f81450a);
                    boolean z5 = aVar.f81454f;
                    boolean z6 = overflowSize2 == overflowSize;
                    if (drawable != null) {
                        AppCompatImageView appCompatImageView = qVar.A;
                        appCompatImageView.setVisibility(0);
                        ViewGroup.LayoutParams layoutParams3 = appCompatImageView.getLayoutParams();
                        layoutParams3.height = bVar.Q(z6);
                        layoutParams3.width = bVar.Q(z6);
                        appCompatImageView.setLayoutParams(layoutParams3);
                        ViewGroup.LayoutParams layoutParams4 = appCompatImageView.getLayoutParams();
                        layoutParams4.getClass();
                        ((ViewGroup.MarginLayoutParams) layoutParams4).setMargins(view.getContext().getResources().getDimensionPixelSize(z6 ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_12dp), 0, 0, 0);
                        if (z5) {
                            ThemeColorMode themeColorMode = bVar.v;
                            z = true;
                            drawable.setTint((themeColorMode == null ? -1 : in.swiggy.dls.componentkit.overflow.viewholders.a.f81467a[themeColorMode.ordinal()]) == 1 ? -16777216 : -1);
                        } else {
                            z = true;
                        }
                        appCompatImageView.setImageDrawable(drawable);
                    } else {
                        z = true;
                    }
                    boolean z7 = overflowSize2 == overflowSize ? z : false;
                    if (bVar2 != null) {
                        AppCompatImageView appCompatImageView2 = qVar.B;
                        frameLayout.setVisibility(0);
                        ViewGroup.LayoutParams layoutParams5 = frameLayout.getLayoutParams();
                        layoutParams5.getClass();
                        ((ViewGroup.MarginLayoutParams) layoutParams5).setMargins(0, 0, view.getContext().getResources().getDimensionPixelSize(z7 ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_12dp), 0);
                        if (!(bVar2 instanceof in.swiggy.dls.componentkit.overflow.datamodels.b)) {
                            p.j();
                        } else {
                            appCompatImageView2.setVisibility(0);
                            Drawable drawable3 = bVar2.f81455a;
                            if (bVar2.b) {
                                int intrinsicWidth = drawable3.getIntrinsicWidth();
                                int intrinsicHeight = drawable3.getIntrinsicHeight();
                                ViewGroup.LayoutParams layoutParams6 = appCompatImageView2.getLayoutParams();
                                layoutParams6.width = intrinsicWidth;
                                layoutParams6.height = intrinsicHeight;
                                appCompatImageView2.setLayoutParams(layoutParams6);
                            } else {
                                ViewGroup.LayoutParams layoutParams7 = appCompatImageView2.getLayoutParams();
                                layoutParams7.height = bVar.Q(z7);
                                layoutParams7.width = bVar.Q(z7);
                                appCompatImageView2.setLayoutParams(layoutParams7);
                            }
                            appCompatImageView2.setImageDrawable(drawable3);
                        }
                    }
                    TextColor textColor2 = aVar.f81453e;
                    if (textColor2 != null) {
                        dlsTextView.setTextColor(textColor2);
                    }
                    if (textColor != 0) {
                        Context context = view.getContext();
                        Resources.Theme theme = view.getContext().getTheme();
                        theme.getClass();
                        qVar.y.setBackgroundColor(context.getColor(m.O(theme, textColor.getColorAttr())));
                    }
                } else {
                    view.setVisibility(8);
                }
                break;
            default:
                d dVar = (d) w1Var;
                List list = (List) obj;
                if (z2) {
                    size %= list.size();
                }
                in.swiggy.android.dls.imageloading.e eVar = (in.swiggy.android.dls.imageloading.e) list.get(size);
                eVar.getClass();
                in.swiggy.dls.componentkit.databinding.m mVar = dVar.u;
                View view2 = mVar.f10142e;
                AppCompatImageView appCompatImageView3 = mVar.w;
                int dimensionPixelSize = view2.getResources().getDimensionPixelSize(e.dls_ck_dimen_32dp);
                b bVar3 = dVar.x;
                Integer num = (Integer) bVar3.f81446g;
                if (num == null) {
                    iIntValue = view2.getResources().getDisplayMetrics().widthPixels - dimensionPixelSize;
                } else {
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = view2.getResources().getDisplayMetrics().widthPixels - dimensionPixelSize;
                    }
                }
                Float f2 = dVar.v;
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                    if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fFloatValue = 1.7777778f;
                    }
                } else {
                    fFloatValue = 1.7777778f;
                }
                Integer num2 = (Integer) bVar3.f81447h;
                if (num2 == null) {
                    iIntValue2 = (int) (iIntValue / fFloatValue);
                } else {
                    Integer num3 = num2.intValue() > 0 ? num2 : null;
                    if (num3 != null) {
                        iIntValue2 = num3.intValue();
                    } else {
                        iIntValue2 = (int) (iIntValue / fFloatValue);
                    }
                }
                appCompatImageView3.getLayoutParams().height = iIntValue2;
                eVar.f45174c.a(eVar.b.b(iIntValue2, iIntValue, eVar.f45173a), appCompatImageView3, dVar.w);
                view2.setOnClickListener(new in.swiggy.dls.componentkit.restaurantlist.datamodels.q(bVar3, i4));
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        int i3 = this.f81443d;
        Object obj = this.f81445f;
        switch (i3) {
            case 0:
                Context context = viewGroup.getContext();
                ThemeColorMode themeColorMode = (ThemeColorMode) obj;
                int i4 = a.f81442a[themeColorMode.ordinal()];
                int i5 = (i4 == 1 || i4 != 2) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                q qVar = (q) h.d(LayoutInflater.from(new androidx.appcompat.view.d(context, i5)), i.dls_ck_extra_action_item, viewGroup, false, null);
                qVar.getClass();
                return new in.swiggy.dls.componentkit.overflow.viewholders.b(qVar, themeColorMode, (OverflowSize) this.f81447h, (q0) this.f81448i);
            default:
                in.swiggy.dls.componentkit.databinding.m mVar = (in.swiggy.dls.componentkit.databinding.m) h.d(LayoutInflater.from(viewGroup.getContext()), i.dls_ck_dineout_restaurant_image_item, viewGroup, false, null);
                mVar.getClass();
                return new d(this, mVar, (Float) obj);
        }
    }

    public b(List list, Float f2, Integer num, Integer num2, Function0 function0) {
        list.getClass();
        this.f81445f = f2;
        this.f81446g = num;
        this.f81447h = num2;
        this.f81448i = function0;
        this.f81444e = true;
        this.f81449j = list;
    }
}
