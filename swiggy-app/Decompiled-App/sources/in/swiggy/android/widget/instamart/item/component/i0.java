package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.commonapp.databinding.y5;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 implements m0 {
    public static final in.swiggy.android.mxn.feature.floatingwidget.view.a r = new in.swiggy.android.mxn.feature.floatingwidget.view.a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f73960a;
    public final y5 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.utils.c f73961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f73962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f73965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f73966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f73967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f73968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f73969k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function0 f73970l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u0 f73971m;
    public LottieAnimationView n;
    public final in.swiggy.android.dinersone.dineoutHalfCard.f o;
    public final Lazy p;
    public final Lazy q;

    public i0(Context context, y5 y5Var) {
        context.getClass();
        this.f73960a = context;
        this.b = y5Var;
        this.f73962d = new ArrayList();
        this.f73965g = EmptyList.f87280a;
        final int i2 = 0;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.f0
            public final /* synthetic */ i0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                View view;
                in.swiggy.dls.im.componentkit.items.n0 n0Var;
                Function1 function1;
                int i3 = i2;
                i0 i0Var = this.b;
                switch (i3) {
                    case 0:
                        Resources resources = ((BaseItemV4Component) i0Var.b.f31332c).getResources();
                        return new in.swiggy.dls.im.componentkit.items.v(resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp));
                    default:
                        Function0 function0 = i0Var.f73970l;
                        if (function0 != null && (view = (View) function0.invoke()) != null && (n0Var = i0Var.f73963e) != null && (function1 = n0Var.s) != null) {
                            function1.invoke(view);
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.q = LazyKt.lazy(new in.swiggy.android.widget.dish.compose.kit.q(28));
        in.swiggy.android.dinersone.dineoutHalfCard.f fVar = new in.swiggy.android.dinersone.dineoutHalfCard.f(context.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 11);
        this.o = fVar;
        ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) y5Var.f31336g;
        listingMediaPagerView.setOutlineProvider(fVar);
        final int i3 = 1;
        listingMediaPagerView.setClipToOutline(true);
        listingMediaPagerView.setOnItemVisibilityHandle(new g0(this, i2));
        listingMediaPagerView.setOnPageClick(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.f0
            public final /* synthetic */ i0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                View view;
                in.swiggy.dls.im.componentkit.items.n0 n0Var;
                Function1 function1;
                int i4 = i3;
                i0 i0Var = this.b;
                switch (i4) {
                    case 0:
                        Resources resources = ((BaseItemV4Component) i0Var.b.f31332c).getResources();
                        return new in.swiggy.dls.im.componentkit.items.v(resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp));
                    default:
                        Function0 function0 = i0Var.f73970l;
                        if (function0 != null && (view = (View) function0.invoke()) != null && (n0Var = i0Var.f73963e) != null && (function1 = n0Var.s) != null) {
                            function1.invoke(view);
                        }
                        return Unit.f87273a;
                }
            }
        });
        listingMediaPagerView.setOnSettledIndexChanged(new g0(this, i3));
        ((ViewStub) y5Var.f31338i).setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(fVar, 9));
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final List a() {
        return this.f73962d;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void b() {
        j1 j1Var;
        ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) this.b.f31336g;
        if (listingMediaPagerView.D) {
            return;
        }
        listingMediaPagerView.D = true;
        in.swiggy.android.widget.instamart.item.component.carousel.c cVar = listingMediaPagerView.f73920l;
        if (cVar == null || (j1Var = (j1) cVar.f73930g) == null) {
            return;
        }
        j1Var.c();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0192  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void c(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        List list;
        int i2;
        boolean z;
        Iterator it;
        Float f2;
        Lazy lazy;
        TextColor textColor;
        Object obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f73963e = n0Var;
        y5 y5Var = this.b;
        DlsTextView dlsTextView = (DlsTextView) y5Var.f31333d;
        List list2 = n0Var.f83915e;
        int i3 = n0Var.p;
        int i4 = n0Var.o;
        Iterator it2 = list2.iterator();
        int i5 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i5 = -1;
                break;
            } else if (((in.swiggy.dls.im.componentkit.items.f0) it2.next()) instanceof in.swiggy.dls.im.componentkit.items.e0) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 <= 0) {
            list = list2;
        } else {
            ArrayList arrayList = new ArrayList(list2);
            arrayList.add(0, (in.swiggy.dls.im.componentkit.items.f0) arrayList.remove(i5));
            list = arrayList;
        }
        this.f73965g = list;
        if (list.isEmpty()) {
            ((ListingMediaPagerView) y5Var.f31336g).g();
            this.f73964f = 0;
            ((MediaDotsView) y5Var.f31335f).a(0, 0);
        } else {
            int i6 = n0Var.o;
            int i7 = (int) (i6 * n0Var.q);
            ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) y5Var.f31336g;
            in.swiggy.android.dls.imageloading.e eVar = n0Var.f83912a;
            if (listingMediaPagerView.v(list, eVar.b, eVar.f45174c, i6, n0Var.p, i7, (int) (((double) i7) * 1.1743d), n0Var.f83913c, n0Var.f83914d)) {
                this.f73964f = 0;
            }
            ((MediaDotsView) y5Var.f31335f).a(list.size(), this.f73964f);
        }
        String str = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams";
        if (i4 != ((ListingMediaPagerView) y5Var.f31336g).getWidth() || i3 != ((ListingMediaPagerView) y5Var.f31336g).getHeight()) {
            ListingMediaPagerView listingMediaPagerView2 = (ListingMediaPagerView) y5Var.f31336g;
            ViewGroup.LayoutParams layoutParams = listingMediaPagerView2.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = i3;
                layoutParams.width = i4;
                listingMediaPagerView2.setLayoutParams(layoutParams);
            }
        }
        List list3 = n0Var.n;
        ViewStub viewStub = (ViewStub) y5Var.f31338i;
        DlsTextView dlsTextView2 = (DlsTextView) y5Var.f31337h;
        AppCompatImageView appCompatImageView = (AppCompatImageView) y5Var.f31340k;
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) y5Var.f31334e;
        dlsTextView.setVisibility(8);
        dlsTextView2.setVisibility(8);
        appCompatImageView2.setVisibility(8);
        Context context = this.f73960a;
        int i8 = 1;
        if (list3 != null) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                in.swiggy.dls.im.componentkit.items.u uVar = (in.swiggy.dls.im.componentkit.items.u) it3.next();
                ItemBadgeType itemBadgeType = uVar.f84162d;
                float f3 = uVar.f84165g;
                if (itemBadgeType != ItemBadgeType.BADGE_TYPE_INVALID) {
                    int i9 = h0.f73958a[itemBadgeType.ordinal()];
                    it = it3;
                    Lazy lazy2 = this.p;
                    if (i9 == i8) {
                        dlsTextView.setVisibility(0);
                        lazy = lazy2;
                    } else {
                        in.swiggy.android.dls.imageloading.e eVar2 = uVar.f84163e;
                        if (eVar2 != null) {
                            float f4 = uVar.f84164f;
                            if (f4 <= r2 || f3 <= 0) {
                                lazy = lazy2;
                                dlsTextView2.setVisibility(0);
                                dlsTextView2.setText(uVar.f84160a);
                                textColor = uVar.b;
                                if (textColor != null) {
                                    dlsTextView2.setTextColor(textColor);
                                }
                                int iZ = in.swiggy.android.widget.grid.rxcards.view.di.b.Z(uVar.f84161c, -65281);
                                int iP0 = in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                                in.swiggy.dls.im.componentkit.items.v vVar = (in.swiggy.dls.im.componentkit.items.v) lazy.getF87262a();
                                vVar.a(iZ, iP0);
                                dlsTextView2.setBackground(vVar);
                                appCompatImageView2.setVisibility(8);
                            } else {
                                lazy = lazy2;
                                int iApplyDimension = (int) TypedValue.applyDimension(1, f4, context.getResources().getDisplayMetrics());
                                int iApplyDimension2 = (int) TypedValue.applyDimension(1, f3, context.getResources().getDisplayMetrics());
                                appCompatImageView2.setVisibility(0);
                                ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
                                if (layoutParams2.width != iApplyDimension || layoutParams2.height != iApplyDimension2) {
                                    ViewGroup.LayoutParams layoutParams3 = appCompatImageView2.getLayoutParams();
                                    if (layoutParams3 == null) {
                                        com.google.gson.internal.c.s(str);
                                        return;
                                    } else {
                                        layoutParams3.width = iApplyDimension;
                                        layoutParams3.height = iApplyDimension2;
                                        appCompatImageView2.setLayoutParams(layoutParams3);
                                    }
                                }
                                String strB = eVar2.b.b(iApplyDimension2 * 2, iApplyDimension * 2, eVar2.f45173a);
                                if (!Intrinsics.e(this.f73969k, strB)) {
                                    this.f73969k = strB;
                                    eVar2.f45174c.a(strB, appCompatImageView2, r);
                                }
                                dlsTextView2.setVisibility(8);
                            }
                        } else {
                            lazy = lazy2;
                            dlsTextView2.setVisibility(0);
                            dlsTextView2.setText(uVar.f84160a);
                            textColor = uVar.b;
                            if (textColor != null) {
                                dlsTextView2.setTextColor(textColor);
                            }
                            int iZ2 = in.swiggy.android.widget.grid.rxcards.view.di.b.Z(uVar.f84161c, -65281);
                            int iP1 = in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                            in.swiggy.dls.im.componentkit.items.v vVar2 = (in.swiggy.dls.im.componentkit.items.v) lazy.getF87262a();
                            vVar2.a(iZ2, iP1);
                            dlsTextView2.setBackground(vVar2);
                            appCompatImageView2.setVisibility(8);
                        }
                    }
                    if (((List) this.q.getF87262a()).contains(itemBadgeType)) {
                        if (appCompatImageView2.getVisibility() == 0) {
                            obj = appCompatImageView2;
                        } else if (dlsTextView2.getVisibility() == 0) {
                            obj = dlsTextView2;
                        }
                        CKToolTipType cKToolTipTypeD = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.D(itemBadgeType);
                        in.swiggy.dls.im.componentkit.items.v vVar3 = (in.swiggy.dls.im.componentkit.items.v) lazy.getF87262a();
                        f2 = fValueOf;
                        this.f73962d.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(cKToolTipTypeD, new CornerRadius(Float.valueOf(vVar3.f84167a), f2, f2, Float.valueOf(vVar3.b)), null, new in.swiggy.android.commonsui.bindingadapters.b0(obj, 3)));
                    }
                    fValueOf = f2;
                    it3 = it;
                    str = str;
                    i8 = 1;
                } else {
                    it = it3;
                }
                f2 = fValueOf;
                fValueOf = f2;
                it3 = it;
                str = str;
                i8 = 1;
            }
        }
        in.swiggy.dls.im.componentkit.items.c1 c1Var = n0Var.c0;
        if (c1Var == null) {
            appCompatImageView.setVisibility(8);
        } else {
            int i10 = c1Var.b;
            int i11 = c1Var.f83776a;
            int i12 = c1Var.f83777c;
            appCompatImageView.setVisibility(0);
            Integer num = this.f73968j;
            if (num == null || num.intValue() != i12) {
                this.f73968j = Integer.valueOf(i12);
                appCompatImageView.setBackgroundTintList(ColorStateList.valueOf(i12));
            }
            Integer num2 = this.f73966h;
            if (num2 == null || num2.intValue() != i11) {
                this.f73966h = Integer.valueOf(i11);
                appCompatImageView.setImageDrawable(com.bumptech.glide.e.q(context, i11));
            }
            Integer num3 = this.f73967i;
            if (num3 == null || num3.intValue() != i10) {
                this.f73967i = Integer.valueOf(i10);
                appCompatImageView.setBackground(com.bumptech.glide.e.q(context, i10));
            }
            appCompatImageView.setContentDescription(c1Var.f83778d);
        }
        if (n0Var.f83923m) {
            ((ListingMediaPagerView) y5Var.f31336g).setAlpha(1.0f);
            dlsTextView2.setAlpha(1.0f);
            appCompatImageView.setImageAlpha(255);
            viewStub.setVisibility(8);
            i2 = 0;
        } else {
            ((ListingMediaPagerView) y5Var.f31336g).setAlpha(0.5f);
            dlsTextView2.setAlpha(0.5f);
            appCompatImageView.setImageAlpha(125);
            i2 = 0;
            viewStub.setVisibility(0);
        }
        in.swiggy.dls.im.componentkit.models.k kVar = n0Var.U;
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) y5Var.f31341l;
        float elevation = ((ListingMediaPagerView) y5Var.f31336g).getElevation();
        if (kVar == null || !kVar.b) {
            dLSLottieAnimationView.setVisibility(8);
            return;
        }
        if (this.f73961c == null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73963e;
            if (n0Var2 != null) {
                z = !n0Var2.i0 ? i2 : 1;
            }
            this.f73961c = new in.swiggy.dls.im.componentkit.utils.c(dLSLottieAnimationView, z, 2);
        }
        dLSLottieAnimationView.setVisibility(this.f73961c != null ? i2 : 8);
        in.swiggy.dls.im.componentkit.utils.c cVar = this.f73961c;
        if (cVar != null) {
            cVar.e(elevation, kVar.f84234a);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void d() {
        u0 u0Var = this.f73971m;
        if (u0Var != null) {
            u0Var.d();
        }
        ((ListingMediaPagerView) this.b.f31336g).i();
        in.swiggy.dls.im.componentkit.utils.c cVar = this.f73961c;
        if (cVar != null) {
            cVar.b();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void e() {
        j1 j1Var;
        ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) this.b.f31336g;
        if (listingMediaPagerView.D) {
            listingMediaPagerView.D = false;
            in.swiggy.android.widget.instamart.item.component.carousel.c cVar = listingMediaPagerView.f73920l;
            if (cVar == null || (j1Var = (j1) cVar.f73930g) == null) {
                return;
            }
            j1Var.g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 A[PHI: r0
  0x0026: PHI (r0v1 com.airbnb.lottie.LottieAnimationView) = (r0v0 com.airbnb.lottie.LottieAnimationView), (r0v6 com.airbnb.lottie.LottieAnimationView) binds: [B:3:0x0007, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final boolean f(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        u0 u0Var;
        str.getClass();
        LottieAnimationView lottieAnimationViewY = this.n;
        y5 y5Var = this.b;
        if (lottieAnimationViewY == null) {
            lottieAnimationViewY = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.y((ViewStub) y5Var.f31339j, (BaseItemV4Component) y5Var.f31332c, new g0(this, 2));
            u0Var = null;
            if (lottieAnimationViewY != null) {
                this.n = lottieAnimationViewY;
            } else {
                lottieAnimationViewY = null;
            }
            if (lottieAnimationViewY != null) {
                u0Var = this.f73971m;
                if (u0Var == null) {
                    u0Var = new u0(lottieAnimationViewY, new OpenItemV4PriceFirstImageBinder$getSwitchItemAnimationController$1(1, (ListingMediaPagerView) y5Var.f31336g, ListingMediaPagerView.class, "setPlaybackPausedForOverlay", "setPlaybackPausedForOverlay(Z)V", 0));
                    this.f73971m = u0Var;
                }
            }
        } else {
            u0Var = this.f73971m;
            if (u0Var == null) {
                u0Var = new u0(lottieAnimationViewY, new OpenItemV4PriceFirstImageBinder$getSwitchItemAnimationController$1(1, (ListingMediaPagerView) y5Var.f31336g, ListingMediaPagerView.class, "setPlaybackPausedForOverlay", "setPlaybackPausedForOverlay(Z)V", 0));
                this.f73971m = u0Var;
            }
        }
        u0 u0Var2 = u0Var;
        return u0Var2 != null && u0Var2.c(str, function0, function1, function2, function3);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void g() {
        u0 u0Var = this.f73971m;
        if (u0Var != null) {
            u0Var.d();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void h(boolean z) {
        in.swiggy.dls.im.componentkit.models.k kVar;
        in.swiggy.dls.im.componentkit.utils.c cVar = this.f73961c;
        if (cVar != null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73963e;
            cVar.d((n0Var == null || (kVar = n0Var.U) == null) ? null : kVar.f84234a, z);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void i() {
        ((ListingMediaPagerView) this.b.f31336g).i();
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void reset() {
        ((ListingMediaPagerView) this.b.f31336g).i();
        this.f73962d.clear();
    }
}
