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
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 implements m0 {
    public static final in.swiggy.android.mxn.feature.dineout.entityTile.ui.f s = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f73877a;
    public final in.swiggy.android.widget_instamart_item.databinding.b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.utils.c f73878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f73881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f73882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f73883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f73884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f73885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.view.filtergroup.s f73886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u0 f73887l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LottieAnimationView f73888m;
    public final com.google.android.material.chip.b n;
    public View o;
    public float p;
    public final com.google.android.material.chip.b q;
    public final Lazy r;

    public a1(Context context, in.swiggy.android.widget_instamart_item.databinding.b0 b0Var) {
        context.getClass();
        this.f73877a = context;
        this.b = b0Var;
        this.f73881f = EmptyList.f87280a;
        this.p = context.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        com.google.android.material.chip.b bVar = new com.google.android.material.chip.b(this, 2);
        this.q = bVar;
        final int i2 = 0;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.z0
            public final /* synthetic */ a1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                View view;
                in.swiggy.dls.im.componentkit.items.n0 n0Var;
                Function1 function1;
                int i3 = i2;
                a1 a1Var = this.b;
                switch (i3) {
                    case 0:
                        Resources resources = ((ThemedOpenItemV4ComponentPriceFirst) a1Var.b.f79027d).getResources();
                        return new in.swiggy.dls.im.componentkit.items.v(resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp));
                    default:
                        in.swiggy.android.view.filtergroup.s sVar = a1Var.f73886k;
                        if (sVar != null && (view = (View) sVar.invoke()) != null && (n0Var = a1Var.f73879d) != null && (function1 = n0Var.s) != null) {
                            function1.invoke(view);
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.n = bVar;
        ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) b0Var.f79030g;
        listingMediaPagerView.setOutlineProvider(bVar);
        final int i3 = 1;
        listingMediaPagerView.setClipToOutline(true);
        listingMediaPagerView.setOnItemVisibilityHandle(new y0(this, i3));
        listingMediaPagerView.setOnPageClick(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.z0
            public final /* synthetic */ a1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                View view;
                in.swiggy.dls.im.componentkit.items.n0 n0Var;
                Function1 function1;
                int i4 = i3;
                a1 a1Var = this.b;
                switch (i4) {
                    case 0:
                        Resources resources = ((ThemedOpenItemV4ComponentPriceFirst) a1Var.b.f79027d).getResources();
                        return new in.swiggy.dls.im.componentkit.items.v(resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp));
                    default:
                        in.swiggy.android.view.filtergroup.s sVar = a1Var.f73886k;
                        if (sVar != null && (view = (View) sVar.invoke()) != null && (n0Var = a1Var.f73879d) != null && (function1 = n0Var.s) != null) {
                            function1.invoke(view);
                        }
                        return Unit.f87273a;
                }
            }
        });
        listingMediaPagerView.setOnSettledIndexChanged(new y0(this, 2));
        ((ViewStub) b0Var.f79031h).setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(this, 10));
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final List a() {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void b() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0136  */
    /* JADX WARN: Code duplicated, block: B:48:0x0142  */
    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void c(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        TextColor textColor;
        this.f73879d = n0Var;
        List list = n0Var.f83915e;
        int i2 = n0Var.p;
        int i3 = n0Var.o;
        this.f73881f = list;
        boolean zIsEmpty = list.isEmpty();
        in.swiggy.android.widget_instamart_item.databinding.b0 b0Var = this.b;
        if (zIsEmpty) {
            ((ListingMediaPagerView) b0Var.f79030g).g();
            this.f73880e = 0;
            ((MediaDotsView) b0Var.f79029f).a(0, 0);
        } else {
            int i4 = n0Var.o;
            int i5 = (int) (i4 * n0Var.q);
            ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) b0Var.f79030g;
            in.swiggy.android.dls.imageloading.e eVar = n0Var.f83912a;
            if (listingMediaPagerView.v(list, eVar.b, eVar.f45174c, i4, n0Var.p, i5, (int) (((double) i5) * 1.1743d), n0Var.f83913c, n0Var.f83914d)) {
                this.f73880e = 0;
            }
            ((MediaDotsView) b0Var.f79029f).a(list.size(), this.f73880e);
        }
        if (i3 != ((ListingMediaPagerView) b0Var.f79030g).getWidth() || i2 != ((ListingMediaPagerView) b0Var.f79030g).getHeight()) {
            ListingMediaPagerView listingMediaPagerView2 = (ListingMediaPagerView) b0Var.f79030g;
            ViewGroup.LayoutParams layoutParams = listingMediaPagerView2.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = i2;
                layoutParams.width = i3;
                listingMediaPagerView2.setLayoutParams(layoutParams);
            }
        }
        List<in.swiggy.dls.im.componentkit.items.u> list2 = n0Var.n;
        DlsTextView dlsTextView = b0Var.f79026c;
        ViewStub viewStub = (ViewStub) b0Var.f79031h;
        AppCompatImageView appCompatImageView = (AppCompatImageView) b0Var.f79028e;
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) b0Var.b;
        int i6 = 8;
        dlsTextView.setVisibility(8);
        appCompatImageView2.setVisibility(8);
        int i7 = 1;
        Context context = this.f73877a;
        if (list2 != null) {
            for (in.swiggy.dls.im.componentkit.items.u uVar : list2) {
                ItemBadgeType itemBadgeType = uVar.f84162d;
                float f2 = uVar.f84165g;
                if (itemBadgeType == ItemBadgeType.BADGE_TYPE_INVALID || itemBadgeType == ItemBadgeType.BADGE_TYPE_AD) {
                    i6 = 8;
                } else {
                    in.swiggy.android.dls.imageloading.e eVar2 = uVar.f84163e;
                    if (eVar2 != null) {
                        float f3 = uVar.f84164f;
                        if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            dlsTextView.setVisibility(0);
                            dlsTextView.setText(uVar.f84160a);
                            textColor = uVar.b;
                            if (textColor != null) {
                                dlsTextView.setTextColor(textColor);
                            }
                            int iZ = in.swiggy.android.widget.grid.rxcards.view.di.b.Z(uVar.f84161c, -65281);
                            int iP0 = in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                            in.swiggy.dls.im.componentkit.items.v vVar = (in.swiggy.dls.im.componentkit.items.v) this.r.getF87262a();
                            vVar.a(iZ, iP0);
                            dlsTextView.setBackground(vVar);
                            i6 = 8;
                            appCompatImageView2.setVisibility(8);
                        } else {
                            int iApplyDimension = (int) TypedValue.applyDimension(i7, f3, context.getResources().getDisplayMetrics());
                            int iApplyDimension2 = (int) TypedValue.applyDimension(i7, f2, context.getResources().getDisplayMetrics());
                            appCompatImageView2.setVisibility(0);
                            ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
                            if (layoutParams2.width != iApplyDimension || layoutParams2.height != iApplyDimension2) {
                                ViewGroup.LayoutParams layoutParams3 = appCompatImageView2.getLayoutParams();
                                if (layoutParams3 == null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    return;
                                } else {
                                    layoutParams3.width = iApplyDimension;
                                    layoutParams3.height = iApplyDimension2;
                                    appCompatImageView2.setLayoutParams(layoutParams3);
                                }
                            }
                            String strB = eVar2.b.b(iApplyDimension2 * 2, iApplyDimension * 2, eVar2.f45173a);
                            if (!Intrinsics.e(this.f73885j, strB)) {
                                this.f73885j = strB;
                                eVar2.f45174c.a(strB, appCompatImageView2, s);
                            }
                            i6 = 8;
                            dlsTextView.setVisibility(8);
                        }
                    } else {
                        dlsTextView.setVisibility(0);
                        dlsTextView.setText(uVar.f84160a);
                        textColor = uVar.b;
                        if (textColor != null) {
                            dlsTextView.setTextColor(textColor);
                        }
                        int iZ2 = in.swiggy.android.widget.grid.rxcards.view.di.b.Z(uVar.f84161c, -65281);
                        int iP1 = in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                        in.swiggy.dls.im.componentkit.items.v vVar2 = (in.swiggy.dls.im.componentkit.items.v) this.r.getF87262a();
                        vVar2.a(iZ2, iP1);
                        dlsTextView.setBackground(vVar2);
                        i6 = 8;
                        appCompatImageView2.setVisibility(8);
                    }
                }
                i7 = 1;
            }
        }
        in.swiggy.dls.im.componentkit.items.c1 c1Var = n0Var.c0;
        if (c1Var == null) {
            appCompatImageView.setVisibility(i6);
        } else {
            int i8 = c1Var.b;
            int i9 = c1Var.f83776a;
            int i10 = c1Var.f83777c;
            appCompatImageView.setVisibility(0);
            Integer num = this.f73884i;
            if (num == null || num.intValue() != i10) {
                this.f73884i = Integer.valueOf(i10);
                appCompatImageView.setBackgroundTintList(ColorStateList.valueOf(i10));
            }
            Integer num2 = this.f73882g;
            if (num2 == null || num2.intValue() != i9) {
                this.f73882g = Integer.valueOf(i9);
                appCompatImageView.setImageDrawable(com.bumptech.glide.e.q(context, i9));
            }
            Integer num3 = this.f73883h;
            if (num3 == null || num3.intValue() != i8) {
                this.f73883h = Integer.valueOf(i8);
                appCompatImageView.setBackground(com.bumptech.glide.e.q(context, i8));
            }
            appCompatImageView.setContentDescription(c1Var.f83778d);
        }
        if (n0Var.f83923m) {
            ((ListingMediaPagerView) b0Var.f79030g).setAlpha(1.0f);
            dlsTextView.setAlpha(1.0f);
            appCompatImageView.setImageAlpha(255);
            viewStub.setVisibility(8);
        } else {
            ((ListingMediaPagerView) b0Var.f79030g).setAlpha(0.5f);
            dlsTextView.setAlpha(0.5f);
            appCompatImageView.setImageAlpha(125);
            viewStub.setVisibility(0);
        }
        in.swiggy.dls.im.componentkit.models.k kVar = n0Var.U;
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) b0Var.f79033j;
        float elevation = ((ListingMediaPagerView) b0Var.f79030g).getElevation();
        if (kVar == null || !kVar.b) {
            dLSLottieAnimationView.setVisibility(8);
            return;
        }
        if (this.f73878c == null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73879d;
            this.f73878c = new in.swiggy.dls.im.componentkit.utils.c(dLSLottieAnimationView, n0Var2 != null && n0Var2.i0, 2);
        }
        dLSLottieAnimationView.setVisibility(this.f73878c == null ? 8 : 0);
        in.swiggy.dls.im.componentkit.utils.c cVar = this.f73878c;
        if (cVar != null) {
            cVar.e(elevation, kVar.f84234a);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void d() {
        u0 u0Var = this.f73887l;
        if (u0Var != null) {
            u0Var.d();
        }
        in.swiggy.dls.im.componentkit.utils.c cVar = this.f73878c;
        if (cVar != null) {
            cVar.b();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void e() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 A[PHI: r0
  0x0026: PHI (r0v1 com.airbnb.lottie.LottieAnimationView) = (r0v0 com.airbnb.lottie.LottieAnimationView), (r0v7 com.airbnb.lottie.LottieAnimationView) binds: [B:3:0x0006, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final boolean f(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        u0 u0Var;
        str.getClass();
        LottieAnimationView lottieAnimationViewY = this.f73888m;
        int i2 = 0;
        if (lottieAnimationViewY == null) {
            in.swiggy.android.widget_instamart_item.databinding.b0 b0Var = this.b;
            lottieAnimationViewY = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.y((ViewStub) b0Var.f79032i, (ThemedOpenItemV4ComponentPriceFirst) b0Var.f79027d, new y0(this, i2));
            u0Var = null;
            if (lottieAnimationViewY != null) {
                this.f73888m = lottieAnimationViewY;
            } else {
                lottieAnimationViewY = null;
            }
            if (lottieAnimationViewY != null) {
                u0Var = this.f73887l;
                if (u0Var == null) {
                    u0Var = new u0(lottieAnimationViewY, new in.swiggy.android.widget.grid.dish.first.compose.b0(17));
                    this.f73887l = u0Var;
                }
            }
        } else {
            u0Var = this.f73887l;
            if (u0Var == null) {
                u0Var = new u0(lottieAnimationViewY, new in.swiggy.android.widget.grid.dish.first.compose.b0(17));
                this.f73887l = u0Var;
            }
        }
        u0 u0Var2 = u0Var;
        return u0Var2 != null && u0Var2.c(str, function0, function1, function2, function3);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void g() {
        u0 u0Var = this.f73887l;
        if (u0Var != null) {
            u0Var.d();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void h(boolean z) {
        in.swiggy.dls.im.componentkit.models.k kVar;
        in.swiggy.dls.im.componentkit.utils.c cVar = this.f73878c;
        if (cVar != null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73879d;
            cVar.d((n0Var == null || (kVar = n0Var.U) == null) ? null : kVar.f84234a, z);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void i() {
    }

    @Override // in.swiggy.android.widget.instamart.item.component.m0
    public final void reset() {
    }
}
