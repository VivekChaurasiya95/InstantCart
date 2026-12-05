package in.swiggy.dls.componentkit.menuitem;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class PriceComparisonStripView extends FrameLayout {
    public static final /* synthetic */ int p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f80953a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f80954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LottieAnimationView f80955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f80957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f80958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f80959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f80960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f80961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f80962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f80963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.dls.imageloading.d f80964m;
    public int n;
    public final com.google.android.material.snackbar.g o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceComparisonStripView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f80957f = new Handler(Looper.getMainLooper());
        this.f80958g = EmptyList.f87280a;
        this.o = new com.google.android.material.snackbar.g(this, 14);
        LayoutInflater.from(context).inflate(in.swiggy.dls.componentkit.i.dls_ck_price_comparison_strip_standalone, (ViewGroup) this, true);
        View viewFindViewById = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        viewFindViewById.getClass();
        this.f80953a = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
        viewFindViewById2.getClass();
        this.b = viewFindViewById2;
        View viewFindViewById3 = findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
        viewFindViewById3.getClass();
        this.f80954c = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
        viewFindViewById4.getClass();
        this.f80955d = (LottieAnimationView) viewFindViewById4;
        View viewFindViewById5 = findViewById(in.swiggy.dls.componentkit.g.price_comparison_text);
        viewFindViewById5.getClass();
        this.f80956e = (DlsTextView) viewFindViewById5;
    }

    public final void a(TextColor textColor) {
        int i2 = this.n;
        DlsTextView dlsTextView = this.f80956e;
        if (i2 == 0) {
            dlsTextView.setTextColor(textColor);
            return;
        }
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(getContext().getApplicationContext(), this.n);
        Resources.Theme theme = dVar.getTheme();
        theme.getClass();
        int iO = kotlin.jvm.internal.m.O(theme, textColor.getColorAttr());
        dlsTextView.getClass();
        dlsTextView.setTextColor(dVar.getColor(iO));
    }

    public final void b() {
        if (!this.f80959h || this.f80958g.size() < 2) {
            f();
            return;
        }
        if (!this.f80961j) {
            f();
            return;
        }
        Handler handler = this.f80957f;
        com.google.android.material.snackbar.g gVar = this.o;
        handler.removeCallbacks(gVar);
        this.f80963l = 0;
        handler.postDelayed(gVar, 400L);
    }

    public final void c(u uVar, in.swiggy.android.dls.imageloading.d dVar) {
        Object failure;
        String str = uVar.f81155c;
        String str2 = uVar.f81154a;
        DlsTextView dlsTextView = this.f80956e;
        dlsTextView.setText(str);
        dlsTextView.setMaxLines(uVar.f81159g);
        dlsTextView.setTextStyleV2(uVar.f81158f);
        a(uVar.f81157e);
        boolean zE = e();
        LottieAnimationView lottieAnimationView = this.f80955d;
        ImageView imageView = this.f80954c;
        if (!zE) {
            imageView.setVisibility(8);
            lottieAnimationView.f();
            lottieAnimationView.setVisibility(8);
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
        try {
            kotlin.k kVar = Result.b;
            failure = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = str2;
        if (Result.a(failure) == null) {
            obj = failure;
        }
        String str3 = (String) obj;
        in.swiggy.android.dls.imageloading.h hVar = dVar.f45172a;
        str3.getClass();
        final int i2 = 0;
        String strB = hVar.b(dimensionPixelSize, 0, str3);
        if (!uVar.b) {
            lottieAnimationView.f();
            lottieAnimationView.setVisibility(8);
            imageView.setVisibility(0);
            dVar.b.a(strB, imageView, new e(2));
            return;
        }
        imageView.setVisibility(8);
        lottieAnimationView.setVisibility(0);
        com.bumptech.glide.c.e(imageView).m(imageView);
        com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(getContext(), strB);
        d0VarK.b(new com.airbnb.lottie.z(this) { // from class: in.swiggy.dls.componentkit.menuitem.w
            public final /* synthetic */ PriceComparisonStripView b;

            {
                this.b = this;
            }

            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj2) {
                int i3 = i2;
                PriceComparisonStripView priceComparisonStripView = this.b;
                switch (i3) {
                    case 0:
                        com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj2;
                        int i4 = PriceComparisonStripView.p;
                        boolean zE2 = priceComparisonStripView.e();
                        LottieAnimationView lottieAnimationView2 = priceComparisonStripView.f80955d;
                        if (zE2) {
                            lottieAnimationView2.setComposition(jVar);
                            lottieAnimationView2.setRepeatCount(0);
                            lottieAnimationView2.j();
                            break;
                        }
                        break;
                    default:
                        priceComparisonStripView.f80955d.setVisibility(8);
                        break;
                }
            }
        });
        final int i3 = 1;
        d0VarK.a(new com.airbnb.lottie.z(this) { // from class: in.swiggy.dls.componentkit.menuitem.w
            public final /* synthetic */ PriceComparisonStripView b;

            {
                this.b = this;
            }

            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj2) {
                int i4 = i3;
                PriceComparisonStripView priceComparisonStripView = this.b;
                switch (i4) {
                    case 0:
                        com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj2;
                        int i5 = PriceComparisonStripView.p;
                        boolean zE2 = priceComparisonStripView.e();
                        LottieAnimationView lottieAnimationView2 = priceComparisonStripView.f80955d;
                        if (zE2) {
                            lottieAnimationView2.setComposition(jVar);
                            lottieAnimationView2.setRepeatCount(0);
                            lottieAnimationView2.j();
                            break;
                        }
                        break;
                    default:
                        priceComparisonStripView.f80955d.setVisibility(8);
                        break;
                }
            }
        });
    }

    public final void d(u uVar) {
        String str = uVar.f81155c;
        DlsTextView dlsTextView = this.f80956e;
        dlsTextView.setText(str);
        dlsTextView.setMaxLines(uVar.f81159g);
        dlsTextView.setTextStyleV2(uVar.f81158f);
        a(uVar.f81157e);
        this.f80954c.setVisibility(8);
        LottieAnimationView lottieAnimationView = this.f80955d;
        lottieAnimationView.f();
        lottieAnimationView.setVisibility(8);
    }

    public final boolean e() {
        Context context = getContext();
        context.getClass();
        Activity activityC = androidx.work.impl.utils.a.c(context);
        if (activityC == null) {
            return true;
        }
        return (activityC.isFinishing() || activityC.isDestroyed()) ? false : true;
    }

    public final void f() {
        this.f80957f.removeCallbacks(this.o);
        this.f80955d.f();
        this.b.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        f();
        super.onDetachedFromWindow();
    }

    public final void setPlayPriceComparisonStrip(boolean z) {
        if (this.f80961j == z) {
            return;
        }
        this.f80961j = z;
        b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PriceComparisonStripView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ PriceComparisonStripView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
