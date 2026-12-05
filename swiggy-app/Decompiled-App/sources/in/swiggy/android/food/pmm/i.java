package in.swiggy.android.food.pmm;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextGradient;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.u;
import in.swiggy.android.food.databinding.t;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends FrameLayout {
    public static final PathInterpolator s = new PathInterpolator(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f51035a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f51036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function1 f51037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f51038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.food.fragment.c f51039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f51040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f51041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f51042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f51043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueAnimator f51044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f51045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f51046m;
    public final int n;
    public final int o;
    public final h p;
    public final e q;
    public final e r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context, null);
        context.getClass();
        final int i2 = 0;
        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(context, q.Theme_Swiggy_Storefront_Light)).inflate(in.swiggy.android.food.e.view_ai_search_pmm_overlay, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = in.swiggy.android.food.d.btn_close;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) com.facebook.appevents.c.u(viewInflate, i3);
        if (appCompatImageButton != null) {
            i3 = in.swiggy.android.food.d.btn_search_with_ai;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i3);
            if (frameLayout != null) {
                i3 = in.swiggy.android.food.d.iv_title_arrow;
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewInflate, i3);
                if (dLSLottieAnimationView != null) {
                    i3 = in.swiggy.android.food.d.pmm_background;
                    if (((AiSearchPmmBackgroundView) com.facebook.appevents.c.u(viewInflate, i3)) != null) {
                        i3 = in.swiggy.android.food.d.pmm_content;
                        if (((ConstraintLayout) com.facebook.appevents.c.u(viewInflate, i3)) != null) {
                            i3 = in.swiggy.android.food.d.search_bar;
                            AiSearchPmmSearchBarView aiSearchPmmSearchBarView = (AiSearchPmmSearchBarView) com.facebook.appevents.c.u(viewInflate, i3);
                            if (aiSearchPmmSearchBarView != null) {
                                i3 = in.swiggy.android.food.d.search_bar_glow;
                                AiSearchPmmSearchBarGlowView aiSearchPmmSearchBarGlowView = (AiSearchPmmSearchBarGlowView) com.facebook.appevents.c.u(viewInflate, i3);
                                if (aiSearchPmmSearchBarGlowView != null) {
                                    i3 = in.swiggy.android.food.d.search_bar_neon_border;
                                    AiSearchPmmNeonBorderView aiSearchPmmNeonBorderView = (AiSearchPmmNeonBorderView) com.facebook.appevents.c.u(viewInflate, i3);
                                    if (aiSearchPmmNeonBorderView != null) {
                                        i3 = in.swiggy.android.food.d.tv_cta;
                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                                        if (dlsTextView != null) {
                                            i3 = in.swiggy.android.food.d.tv_title;
                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                                            if (dlsTextView2 != null) {
                                                this.f51035a = new t((FrameLayout) viewInflate, appCompatImageButton, frameLayout, dLSLottieAnimationView, aiSearchPmmSearchBarView, aiSearchPmmSearchBarGlowView, aiSearchPmmNeonBorderView, dlsTextView, dlsTextView2);
                                                this.f51045l = getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                                                this.f51046m = getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                                                this.n = getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_36dp);
                                                this.o = getResources().getDimensionPixelSize(in.swiggy.android.food.c.ai_search_pmm_neon_inset);
                                                ViewGroup.LayoutParams layoutParams = aiSearchPmmSearchBarView.getLayoutParams();
                                                layoutParams.getClass();
                                                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                                                this.p = new h(eVar.getMarginStart(), eVar.getMarginEnd(), ((ViewGroup.MarginLayoutParams) eVar).topMargin, ((ViewGroup.MarginLayoutParams) eVar).height);
                                                this.q = new e(this, i2);
                                                final int i4 = 1;
                                                this.r = new e(this, i4);
                                                setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                                setClickable(true);
                                                setFocusable(true);
                                                setOutlineProvider(new androidx.compose.ui.graphics.layer.k(3));
                                                setClipToOutline(true);
                                                dLSLottieAnimationView.setRepeatCount(0);
                                                frameLayout.setBackground(new c(getResources().getDisplayMetrics().density));
                                                appCompatImageButton.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.food.pmm.f
                                                    public final /* synthetic */ i b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i5 = i2;
                                                        i iVar = this.b;
                                                        switch (i5) {
                                                            case 0:
                                                                iVar.d(AiSearchPmmAction.CLOSE);
                                                                break;
                                                            default:
                                                                iVar.d(AiSearchPmmAction.CTA);
                                                                break;
                                                        }
                                                    }
                                                });
                                                frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.food.pmm.f
                                                    public final /* synthetic */ i b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i5 = i4;
                                                        i iVar = this.b;
                                                        switch (i5) {
                                                            case 0:
                                                                iVar.d(AiSearchPmmAction.CLOSE);
                                                                break;
                                                            default:
                                                                iVar.d(AiSearchPmmAction.CTA);
                                                                break;
                                                        }
                                                    }
                                                });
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
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        throw null;
    }

    public static void f(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar == null) {
            return;
        }
        if (((ViewGroup.MarginLayoutParams) eVar).width == 0 && ((ViewGroup.MarginLayoutParams) eVar).height == i5 && eVar.getMarginStart() == i2 && ((ViewGroup.MarginLayoutParams) eVar).topMargin == i3 && eVar.getMarginEnd() == i4) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) eVar).width = 0;
        ((ViewGroup.MarginLayoutParams) eVar).height = i5;
        eVar.setMarginStart(i2);
        ((ViewGroup.MarginLayoutParams) eVar).topMargin = i3;
        eVar.setMarginEnd(i4);
        view.setLayoutParams(eVar);
    }

    public final void a(h hVar, long j2) {
        h hVar2 = this.f51043j;
        if (hVar2 == null || hVar2.equals(hVar)) {
            return;
        }
        ValueAnimator valueAnimator = this.f51044k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(j2);
        valueAnimatorOfFloat.setInterpolator(s);
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.dls.filterchip.active.a(3, this, hVar2, hVar));
        valueAnimatorOfFloat.addListener(new com.google.android.material.transformation.b(this, hVar));
        this.f51044k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void b(h hVar) {
        this.f51043j = hVar;
        t tVar = this.f51035a;
        AiSearchPmmSearchBarView aiSearchPmmSearchBarView = (AiSearchPmmSearchBarView) tVar.f50790g;
        int i2 = hVar.f51032a;
        int i3 = hVar.f51034d;
        int i4 = hVar.b;
        int i5 = hVar.f51033c;
        f(aiSearchPmmSearchBarView, i2, i5, i4, i3);
        AiSearchPmmSearchBarGlowView aiSearchPmmSearchBarGlowView = (AiSearchPmmSearchBarGlowView) tVar.f50791h;
        int i6 = hVar.f51032a;
        int i7 = this.f51045l;
        int i8 = i6 - i7;
        if (i8 < 0) {
            i8 = 0;
        }
        int i9 = i5 - this.f51046m;
        if (i9 < 0) {
            i9 = 0;
        }
        int i10 = i4 - i7;
        if (i10 < 0) {
            i10 = 0;
        }
        f(aiSearchPmmSearchBarGlowView, i8, i9, i10, this.n + i3);
        AiSearchPmmNeonBorderView aiSearchPmmNeonBorderView = (AiSearchPmmNeonBorderView) tVar.f50792i;
        int i11 = this.o;
        int i12 = i6 - i11;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = i5 - i11;
        if (i13 < 0) {
            i13 = 0;
        }
        int i14 = i4 - i11;
        f(aiSearchPmmNeonBorderView, i12, i13, i14 >= 0 ? i14 : 0, (i11 * 2) + i3);
    }

    public final void c(m mVar, Function1 function1) {
        mVar.getClass();
        removeCallbacks(this.q);
        removeCallbacks(this.r);
        this.f51036c = false;
        this.f51037d = function1;
        this.b = mVar.f51068d;
        t tVar = this.f51035a;
        tVar.f50786c.setText(mVar.f51066a);
        tVar.f50786c.setGradientDataModel(new u(TextGradient.SWIGGY_AI));
        DlsTextView dlsTextView = tVar.b;
        String str = mVar.b;
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        dlsTextView.setText(upperCase);
        ((FrameLayout) tVar.f50788e).setContentDescription(str);
        List listC = mVar.f51067c;
        if (listC.isEmpty()) {
            listC = z.c("");
        }
        List list = listC;
        AiSearchPmmSearchBarView aiSearchPmmSearchBarView = (AiSearchPmmSearchBarView) tVar.f50790g;
        in.swiggy.dls.componentkit.searchbar.a aVar = new in.swiggy.dls.componentkit.searchbar.a(new g(0), in.swiggy.dls.componentkit.searchbar.f.b, new in.swiggy.android.dls.a((String) CollectionsKt.U(list), ""), new in.swiggy.dls.componentkit.searchbar.hint.b(list.size() > 1, new in.swiggy.dls.componentkit.searchbar.hint.a(false, (String) CollectionsKt.U(list), null, list, false, null, 53), TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, 0L, mVar.f51069e, 192), null, false, null, null, false, true, 1088);
        float dimension = getResources().getDimension(in.swiggy.android.food.c.ai_search_pmm_corner_radius);
        SearchBarItem searchBarItem = aiSearchPmmSearchBarView.f51014a;
        if (dimension > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            searchBarItem.f81985g = dimension;
        } else {
            Context context = searchBarItem.getContext();
            context.getClass();
            searchBarItem.f81985g = kotlin.jvm.internal.m.T(context, in.swiggy.android.dls.f.cornerRadiusS);
        }
        searchBarItem.setDataModel(aVar);
        searchBarItem.o(true);
        searchBarItem.setClickable(false);
        searchBarItem.setFocusable(false);
        requestFocus();
    }

    public final void d(AiSearchPmmAction aiSearchPmmAction) {
        if (this.f51036c) {
            return;
        }
        this.f51036c = true;
        removeCallbacks(this.q);
        removeCallbacks(this.r);
        animate().cancel();
        ValueAnimator valueAnimator = this.f51044k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        t tVar = this.f51035a;
        tVar.f50786c.animate().cancel();
        ((FrameLayout) tVar.f50788e).animate().cancel();
        ((DLSLottieAnimationView) tVar.f50789f).f();
        if (!isAttachedToWindow()) {
            Function1 function1 = this.f51037d;
            if (function1 == null) {
                return;
            }
            this.f51037d = null;
            function1.invoke(aiSearchPmmAction);
            return;
        }
        h hVar = this.f51041h;
        if (hVar != null) {
            a(hVar, 300L);
        }
        if (isAttachedToWindow()) {
            animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(s).withEndAction(new in.swiggy.android.commonsui.bindingadapters.b(25, this, aiSearchPmmAction)).start();
            return;
        }
        Function1 function2 = this.f51037d;
        if (function2 == null) {
            return;
        }
        this.f51037d = null;
        function2.invoke(aiSearchPmmAction);
    }

    public final void e() {
        animate().cancel();
        ValueAnimator valueAnimator = this.f51044k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        t tVar = this.f51035a;
        tVar.f50786c.animate().cancel();
        ((FrameLayout) tVar.f50788e).animate().cancel();
        ((DLSLottieAnimationView) tVar.f50789f).f();
        removeCallbacks(this.q);
        removeCallbacks(this.r);
        in.swiggy.dls.componentkit.searchbar.a aVarM408getDataModel = ((AiSearchPmmSearchBarView) tVar.f50790g).f51014a.m408getDataModel();
        if (aVarM408getDataModel != null) {
            aVarM408getDataModel.a();
        }
        this.f51038e = null;
        this.f51039f = null;
        this.f51037d = null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fd  */
    public final void g() {
        View view;
        h hVar;
        Integer numValueOf;
        int dimensionPixelSize;
        int width;
        if (getWidth() <= 0) {
            return;
        }
        Function0 function0 = this.f51038e;
        h hVar2 = null;
        if (function0 == null || (view = (View) function0.invoke()) == null || !view.isAttachedToWindow() || view.getWidth() <= 0 || view.getHeight() <= 0) {
            view = null;
        }
        in.swiggy.android.food.fragment.c cVar = this.f51039f;
        boolean z = cVar != null && ((Boolean) cVar.invoke()).booleanValue();
        Object parent = view != null ? view.getParent() : null;
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null || !view2.isAttachedToWindow() || view2.getWidth() <= 0) {
            view2 = null;
        }
        if (view != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            view.getLocationInWindow(iArr);
            getLocationInWindow(iArr2);
            int[] iArr3 = new int[2];
            if (view2 != null) {
                view2.getLocationInWindow(iArr3);
            }
            int paddingLeft = view2 != null ? view2.getPaddingLeft() + iArr3[0] : iArr[0];
            int width2 = view2 != null ? (view2.getWidth() + iArr3[0]) - view2.getPaddingRight() : view.getWidth() + iArr[0];
            int i2 = iArr[1] - iArr2[1];
            int height = view.getHeight();
            int i3 = iArr2[0];
            int i4 = paddingLeft - i3;
            int width3 = (getWidth() + i3) - width2;
            int i5 = getLayoutDirection() == 1 ? width3 : i4;
            if (getLayoutDirection() != 1) {
                i4 = width3;
            }
            hVar = new h(i5, i4, i2, height);
            if (i5 < 0 || i4 < 0 || i2 < 0 || height <= 0) {
                hVar = null;
            }
        } else {
            hVar = null;
        }
        if (hVar == null) {
            hVar = this.p;
        }
        View viewFindViewById = view2 != null ? view2.findViewById(in.swiggy.android.food.d.veg_mode_view) : null;
        if (viewFindViewById != null) {
            int measuredWidth = viewFindViewById.getMeasuredWidth();
            Integer numValueOf2 = Integer.valueOf(measuredWidth);
            if (measuredWidth <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                dimensionPixelSize = numValueOf2.intValue();
            } else {
                if (viewFindViewById != null) {
                    width = viewFindViewById.getWidth();
                    numValueOf = Integer.valueOf(width);
                    if (width <= 0) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    dimensionPixelSize = numValueOf.intValue();
                } else {
                    dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_54dp);
                }
            }
        } else {
            if (viewFindViewById != null) {
                width = viewFindViewById.getWidth();
                numValueOf = Integer.valueOf(width);
                if (width <= 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                dimensionPixelSize = numValueOf.intValue();
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_54dp);
            }
        }
        h hVarA = h.a(hVar, 0, hVar.b + dimensionPixelSize + getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), 13);
        if (z && getWidth() > hVarA.f51032a + hVarA.b) {
            hVar2 = hVarA;
        }
        this.f51041h = hVar2;
        this.f51042i = hVar;
        if (hVar2 != null) {
            hVar = hVar2;
        }
        b(hVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        e();
        super.onDetachedFromWindow();
    }
}
