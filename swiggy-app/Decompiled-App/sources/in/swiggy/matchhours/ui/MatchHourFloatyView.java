package in.swiggy.matchhours.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.camera.core.impl.utils.executor.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.e1;
import androidx.databinding.ObservableField;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.v;
import com.google.android.play.core.splitinstall.l;
import com.google.mlkit.common.MlKitException;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.widget_instamart_item.databinding.b0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.o;
import in.swiggy.dls.im.componentkit.croutons.cart.u;
import in.swiggy.matchhours.ui.animation.j;
import in.swiggy.matchhours.ui.viewstate.ViewState;
import in.swiggy.matchhours_kit.state.f;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchHourFloatyView extends ConstraintLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f85148l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f85149a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.matchhours.ui.interaction.a f85150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f85151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f85152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewState f85153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.dls.toing.componentkit.addButton.a f85154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.matchhours.ui.countdown.b f85155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f85156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f85157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f85158k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourFloatyView(Context context, AttributeSet attributeSet, int i2) {
        View viewU;
        super(context, attributeSet, i2);
        context.getClass();
        final int i3 = 0;
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.matchhours.d.view_match_hour_floaty, (ViewGroup) this, false);
        addView(viewInflate);
        int i4 = in.swiggy.matchhours.c.floatingIcon;
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewInflate, i4);
        if (dLSLottieAnimationView != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i4 = in.swiggy.matchhours.c.floatingIconTouchTarget))) != null) {
            i4 = in.swiggy.matchhours.c.ivClose;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewInflate, i4);
            if (imageView != null) {
                i4 = in.swiggy.matchhours.c.offerContainer;
                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i4);
                if (frameLayout != null) {
                    i4 = in.swiggy.matchhours.c.offerContainerBackgroudImage;
                    ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(viewInflate, i4);
                    if (imageView2 != null) {
                        i4 = in.swiggy.matchhours.c.offerDiscountLabel;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i4);
                        if (dlsTextView != null) {
                            i4 = in.swiggy.matchhours.c.offerMessagePrimary;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i4);
                            if (dlsTextView2 != null) {
                                i4 = in.swiggy.matchhours.c.offerMessageSecondary;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i4);
                                if (dlsTextView3 != null) {
                                    b0 b0Var = new b0((ConstraintLayout) viewInflate, dLSLottieAnimationView, viewU, imageView, frameLayout, imageView2, dlsTextView, dlsTextView2, dlsTextView3);
                                    this.f85149a = b0Var;
                                    this.b = new j(b0Var);
                                    this.f85151d = in.swiggy.matchhours_kit.state.b.f85357c;
                                    this.f85152e = LazyKt.lazy(new in.swiggy.dls.componentkit.searchbar.hint.c(13, this, context));
                                    this.f85153f = ViewState.ACTIVE;
                                    this.f85155h = new in.swiggy.matchhours.ui.countdown.b(dlsTextView, new a(this, i3));
                                    final int i5 = 1;
                                    this.f85156i = LazyKt.lazy(new a(this, i5));
                                    this.f85158k = new e(this);
                                    setClipChildren(false);
                                    setClipToOutline(false);
                                    viewU.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.matchhours.ui.b
                                        public final /* synthetic */ MatchHourFloatyView b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i6 = i3;
                                            MatchHourFloatyView matchHourFloatyView = this.b;
                                            switch (i6) {
                                                case 0:
                                                    MatchHourFloatyView.m(matchHourFloatyView);
                                                    break;
                                                default:
                                                    MatchHourFloatyView.l(matchHourFloatyView);
                                                    break;
                                            }
                                        }
                                    });
                                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.matchhours.ui.b
                                        public final /* synthetic */ MatchHourFloatyView b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i6 = i5;
                                            MatchHourFloatyView matchHourFloatyView = this.b;
                                            switch (i6) {
                                                case 0:
                                                    MatchHourFloatyView.m(matchHourFloatyView);
                                                    break;
                                                default:
                                                    MatchHourFloatyView.l(matchHourFloatyView);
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i4)));
        throw null;
    }

    private final in.swiggy.matchhours.ui.usecase.a getDynamicTextUseCase() {
        return (in.swiggy.matchhours.ui.usecase.a) this.f85152e.getF87262a();
    }

    private final in.swiggy.matchhours.analytics.a getMatchStateEventHandler() {
        in.swiggy.matchhours.ui.interaction.a aVar = this.f85150c;
        if (aVar == null) {
            return null;
        }
        Object obj = ((in.swiggy.matchhours.viewmodel.b) aVar).f85336f.get();
        obj.getClass();
        return (in.swiggy.matchhours.analytics.a) obj;
    }

    private final in.swiggy.matchhours.ui.animation.d getOnFullAnimationEnd() {
        return (in.swiggy.matchhours.ui.animation.d) this.f85156i.getF87262a();
    }

    private final String getScreenName() {
        in.swiggy.matchhours.ui.interaction.a aVar = this.f85150c;
        String str = aVar != null ? ((in.swiggy.matchhours.viewmodel.b) aVar).f85333c : null;
        return str == null ? "" : str;
    }

    public static void l(MatchHourFloatyView matchHourFloatyView) {
        in.swiggy.matchhours.ui.interaction.a aVar = matchHourFloatyView.f85150c;
        if (aVar != null) {
            in.swiggy.matchhours.viewmodel.b bVar = (in.swiggy.matchhours.viewmodel.b) aVar;
            in.swiggy.matchhours.state.a aVar2 = bVar.s;
            if (aVar2 != null) {
                ((in.swiggy.matchhours.state.b) aVar2).f85146g = true;
            }
            Function0 function0 = bVar.o;
            if (function0 != null) {
                function0.invoke();
            }
        }
        in.swiggy.matchhours.analytics.a matchStateEventHandler = matchHourFloatyView.getMatchStateEventHandler();
        if (matchStateEventHandler != null) {
            ((in.swiggy.matchhours.analytics.b) matchStateEventHandler).d(matchHourFloatyView.getScreenName(), matchHourFloatyView.f85151d);
        }
        matchHourFloatyView.t(null);
    }

    public static void m(MatchHourFloatyView matchHourFloatyView) {
        CTA ctaD;
        f fVar = matchHourFloatyView.f85151d;
        in.swiggy.matchhours.ui.interaction.a aVar = matchHourFloatyView.f85150c;
        if (aVar != null) {
            in.swiggy.matchhours.viewmodel.b bVar = (in.swiggy.matchhours.viewmodel.b) aVar;
            k kVar = bVar.f85340j;
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a aVar2 = bVar.q;
            k.v(kVar, "deeplink", (aVar2 == null || (ctaD = aVar2.d()) == null) ? null : ctaD.getLink(), null, 4);
        }
        in.swiggy.matchhours.analytics.a matchStateEventHandler = matchHourFloatyView.getMatchStateEventHandler();
        if (matchStateEventHandler != null) {
            ((in.swiggy.matchhours.analytics.b) matchStateEventHandler).c(matchHourFloatyView.getScreenName(), fVar);
        }
    }

    public static void n(DlsTextView dlsTextView) {
        dlsTextView.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.076923f);
        float fApplyDimension = TypedValue.applyDimension(1, -0.35f, dlsTextView.getResources().getDisplayMetrics());
        float textSize = dlsTextView.getTextSize();
        if (textSize > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            dlsTextView.setLetterSpacing(fApplyDimension / textSize);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    public static void s(DlsTextView dlsTextView, TextInfoV2 textInfoV2) {
        TextStyle textStyleL;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        DlsFont dlsFontZ;
        dlsTextView.setTextColor(in.swiggy.android.dlsutils.e.c(textInfoV2.getColor(), "text_color_high_emphasis"));
        LabelFont font2 = textInfoV2.getFont();
        TextStyleV2 textStyleV2L0 = null;
        if (font2 == null || (dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font2, null)) == null) {
            textStyleL = null;
        } else {
            if (dlsFontZ == DlsFont.NOT_FOUND) {
                dlsFontZ = null;
            }
            if (dlsFontZ != null) {
                textStyleL = in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ);
            } else {
                textStyleL = null;
            }
        }
        if (textStyleL == null && (font = textInfoV2.getFont()) != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) != null) {
            textStyleV2L0 = i.l0(dlsFontV2B0);
        }
        if (textStyleL != null) {
            dlsTextView.setTextStyle(textStyleL);
        } else if (textStyleV2L0 != null) {
            dlsTextView.setTextStyleV2(textStyleV2L0);
        }
        dlsTextView.setTypeface(dlsTextView.getTypeface(), 0);
    }

    public final IplFloatyWidget.FloatyType getFloatyType() {
        return this.f85151d.a().f85354l;
    }

    public final void o() {
        in.swiggy.android.widget.multisizemxn.item.d dVar;
        ObservableField observableField;
        t(null);
        this.b.getClass();
        in.swiggy.matchhours.ui.animation.b.f85178a.clear();
        in.swiggy.dls.toing.componentkit.addButton.a aVar = this.f85154g;
        if (aVar != null) {
            ((DLSLottieAnimationView) this.f85149a.f79033j).l(aVar);
        }
        this.f85154g = null;
        setInteractionListener(null);
        in.swiggy.matchhours.ui.usecase.a dynamicTextUseCase = getDynamicTextUseCase();
        m mVar = dynamicTextUseCase.f85306d;
        if (mVar != null && (dVar = dynamicTextUseCase.f85305c) != null && (observableField = dVar.f75923i) != null) {
            observableField.y3(mVar);
        }
        in.swiggy.android.widget.multisizemxn.item.d dVar2 = dynamicTextUseCase.f85305c;
        if (dVar2 != null) {
            dVar2.a();
        }
        dynamicTextUseCase.f85305c = null;
        dynamicTextUseCase.f85306d = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(this.f85158k);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.removeObserver(this.f85158k);
    }

    public final String p(String str, Integer num, Integer num2) {
        in.swiggy.matchhours.viewmodel.b bVar;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        in.swiggy.android.mvvm.services.k kVar;
        in.swiggy.matchhours.ui.interaction.a aVar = this.f85150c;
        if (aVar == null || (cVar = (bVar = (in.swiggy.matchhours.viewmodel.b) aVar).f85338h) == null || (kVar = bVar.f85339i) == null) {
            return "";
        }
        return in.swiggy.android.commons.utils.contextservice.c.l(cVar, num2 != null ? num2.intValue() : kVar.n(g.dimen_100dp), num != null ? num.intValue() : kVar.n(g.dimen_100dp), str, BusinessLine.Food, 48);
    }

    public final void q() {
        this.f85153f = ViewState.PAUSED;
        this.b.a();
        in.swiggy.matchhours.ui.countdown.b bVar = this.f85155h;
        com.wibmo.threeds2.sdk.ui.g gVar = bVar.f85298c;
        if (gVar != null) {
            gVar.cancel();
        }
        u1 u1Var = bVar.f85299d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        bVar.f85299d = null;
        bVar.f85298c = null;
    }

    public final void r() {
        Object obj;
        if (this.f85153f == ViewState.PAUSED) {
            this.f85153f = ViewState.RESUMED;
            in.swiggy.matchhours.ui.interaction.a aVar = this.f85150c;
            if (aVar != null) {
                in.swiggy.matchhours.viewmodel.b bVar = (in.swiggy.matchhours.viewmodel.b) aVar;
                Function1 function1 = bVar.f85341k;
                in.swiggy.matchhours.state.a aVar2 = bVar.s;
                if (aVar2 == null || (obj = ((in.swiggy.matchhours.state.b) aVar2).f85141a) == null) {
                    obj = in.swiggy.matchhours_kit.state.b.f85357c;
                }
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    return;
                }
                b0 b0Var = this.f85149a;
                if (b0Var.f79027d.getVisibility() != 8) {
                    b0Var.f79027d.setVisibility(8);
                }
            }
        }
    }

    public final void setInteractionListener(in.swiggy.matchhours.ui.interaction.a aVar) {
        this.f85150c = aVar;
    }

    public final void t(c cVar) {
        in.swiggy.matchhours.ui.animation.slide.a aVar = (in.swiggy.matchhours.ui.animation.slide.a) this.b.f85207g.getF87262a();
        View view = aVar.f85217a;
        ViewPropertyAnimator viewPropertyAnimator = aVar.b;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        aVar.f85218c = view.getWidth();
        ViewPropertyAnimator listener = view.animate().translationX(view.getWidth()).setDuration(500L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new e1(12, aVar, cVar));
        aVar.b = listener;
        if (listener != null) {
            listener.start();
        }
        this.f85155h.b();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x026b  */
    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    /* JADX WARN: Code duplicated, block: B:162:0x0338  */
    /* JADX WARN: Type inference failed for: r9v3, types: [in.swiggy.matchhours.ui.animation.f] */
    public final void u(f fVar) {
        boolean z;
        Long l2;
        Integer num;
        String strK;
        Object failure;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar;
        List listM;
        Pair pair;
        TextInfoV2 textInfoV2;
        in.swiggy.matchhours.ui.interaction.a aVar;
        List listF;
        in.swiggy.android.widget.multisizemxn.item.d dVar;
        ObservableField observableField;
        final boolean z2;
        String strL;
        fVar.getClass();
        Class<?> cls = this.f85151d.getClass();
        Class<?> cls2 = fVar.getClass();
        int i2 = 1;
        final b0 b0Var = this.f85149a;
        if (cls == cls2 && Intrinsics.e(this.f85151d.a().f85347e, fVar.a().f85347e) && this.f85153f == ViewState.RESUMED) {
            ConstraintLayout constraintLayout = b0Var.f79027d;
            constraintLayout.getClass();
            if (constraintLayout.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        in.swiggy.matchhours.analytics.a matchStateEventHandler = getMatchStateEventHandler();
        if (matchStateEventHandler != null) {
            ((in.swiggy.matchhours.analytics.b) matchStateEventHandler).e(getScreenName(), fVar);
        }
        boolean z3 = fVar instanceof in.swiggy.matchhours_kit.state.d;
        if (z3) {
            l2 = ((in.swiggy.matchhours_kit.state.d) fVar).f85359c.f85347e;
        } else {
            l2 = fVar instanceof in.swiggy.matchhours_kit.state.a ? ((in.swiggy.matchhours_kit.state.a) fVar).f85356c.f85347e : null;
        }
        boolean zE = Intrinsics.e(fVar.a().f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE);
        in.swiggy.dls.toing.componentkit.addButton.a aVar2 = this.f85154g;
        if (aVar2 != null) {
            ((DLSLottieAnimationView) b0Var.f79033j).l(aVar2);
        }
        this.f85154g = null;
        in.swiggy.matchhours.ui.countdown.b bVar = this.f85155h;
        if (l2 == null) {
            num = -1;
            bVar.b();
            b0Var.f79026c.setVisibility(8);
        } else if (fVar.a().f85355m) {
            bVar.b();
            b0Var.f79026c.setVisibility(8);
            num = -1;
        } else {
            num = -1;
            bVar.a(new in.swiggy.matchhours.ui.countdown.a(l2.longValue()));
            if (zE) {
                b0Var.f79026c.setVisibility(8);
                in.swiggy.dls.toing.componentkit.addButton.a aVar3 = new in.swiggy.dls.toing.componentkit.addButton.a(i2, this);
                this.f85154g = aVar3;
                ((DLSLottieAnimationView) b0Var.f79033j).c(aVar3);
            } else {
                b0Var.f79026c.setVisibility(0);
            }
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar2 = fVar.a().f85344a;
        if (eVar2 == null || (strK = eVar2.k()) == null) {
            strK = "text_color_highest_emphasis_inverse";
        }
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(strK, "text_color_highest_emphasis_inverse");
        DlsTextView dlsTextView = b0Var.f79026c;
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) b0Var.f79033j;
        DlsTextView dlsTextView2 = (DlsTextView) b0Var.f79032i;
        DlsTextView dlsTextView3 = (DlsTextView) b0Var.f79031h;
        dlsTextView.setTextColor(textColorC);
        try {
            kotlin.k kVar = Result.b;
            if (eVar2 == null || (strL = eVar2.l()) == null) {
                strL = "#000000";
            }
            failure = Integer.valueOf(Color.parseColor(strL));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        boolean z4 = failure instanceof Result.Failure;
        Object obj = failure;
        if (z4) {
            obj = -16777216;
        }
        dlsTextView.setShadowLayer(dlsTextView.getShadowRadius(), dlsTextView.getShadowDx(), dlsTextView.getShadowDy(), ((Number) obj).intValue());
        in.swiggy.matchhours_kit.data.a aVarA = fVar.a();
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar3 = aVarA.f85344a;
        MediaCreativeType mediaCreativeTypeA = eVar3 != null ? eVar3.a() : null;
        if ((mediaCreativeTypeA == null ? -1 : d.f85300a[mediaCreativeTypeA.ordinal()]) == 1) {
            try {
                dLSLottieAnimationView.setImageResource(in.swiggy.matchhours.b.ic_floaty_placeholder);
            } catch (Throwable th2) {
                kotlin.k kVar3 = Result.b;
                new Result.Failure(th2);
            }
            dLSLottieAnimationView.setAnimationFromUrl(eVar3.b());
            Context context = getContext();
            context.getClass();
            dLSLottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
            dLSLottieAnimationView.j();
            dLSLottieAnimationView.setRepeatCount(!Intrinsics.e(aVarA.f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE) ? 1 : 0);
        } else {
            l.M(dLSLottieAnimationView, p(eVar3 != null ? eVar3.b() : null, null, null), Integer.valueOf(in.swiggy.matchhours.b.ic_floaty_placeholder), Integer.valueOf(in.swiggy.matchhours.b.ic_floaty_placeholder), BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar4 = fVar.a().f85344a;
        String strI = eVar4 != null ? eVar4.i() : null;
        ImageView imageView = (ImageView) b0Var.f79030g;
        Integer num2 = num;
        String strP = p(strI, num2, num2);
        Integer numValueOf = Integer.valueOf(in.swiggy.matchhours.b.bg_ipl_floaty_expand);
        Integer numValueOf2 = Integer.valueOf(in.swiggy.matchhours.b.bg_ipl_floaty_expand);
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
        l.M(imageView, strP, numValueOf, numValueOf2, bucketKey$BucketKeyValue);
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar5 = fVar.a().f85344a;
        String strD = eVar5 != null ? eVar5.d() : null;
        if (!(strD == null || strD.length() == 0)) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar6 = fVar.a().f85344a;
            l.M((ImageView) b0Var.f79028e, p(eVar6 != null ? eVar6.d() : null, num2, num2), Integer.valueOf(in.swiggy.matchhours.b.ic_close_ipl), Integer.valueOf(in.swiggy.matchhours.b.ic_close_ipl), bucketKey$BucketKeyValue);
        }
        in.swiggy.matchhours_kit.data.a aVarA2 = fVar.a();
        boolean z5 = fVar instanceof in.swiggy.matchhours_kit.state.c;
        int i3 = ((z5 || (fVar instanceof in.swiggy.matchhours_kit.state.e)) && (Intrinsics.e(aVarA2.f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL.INSTANCE) || Intrinsics.e(aVarA2.f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE))) ? 100 : 0;
        com.airbnb.lottie.model.e eVar7 = new com.airbnb.lottie.model.e("overlay_icon");
        PointF pointF = com.airbnb.lottie.b0.f14127a;
        dLSLottieAnimationView.e(eVar7, 3, new v(i3, 5));
        if (z5) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar8 = ((in.swiggy.matchhours_kit.state.c) fVar).f85358c.f85344a;
            if (eVar8 != null) {
                listM = eVar8.g();
            } else {
                listM = null;
            }
        } else if (z3) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar9 = ((in.swiggy.matchhours_kit.state.d) fVar).f85359c.f85344a;
            if (eVar9 != null) {
                listM = eVar9.h();
            } else {
                listM = null;
            }
        } else if (fVar instanceof in.swiggy.matchhours_kit.state.a) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar10 = ((in.swiggy.matchhours_kit.state.a) fVar).f85356c.f85344a;
            if (eVar10 != null) {
                listM = eVar10.e();
            } else {
                listM = null;
            }
        } else if (!(fVar instanceof in.swiggy.matchhours_kit.state.e) || (eVar = ((in.swiggy.matchhours_kit.state.e) fVar).f85360c.f85344a) == null) {
            listM = null;
        } else {
            listM = eVar.m();
        }
        if (listM != null) {
            pair = new Pair(CollectionsKt.W(0, listM), CollectionsKt.W(1, listM));
            textInfoV2 = null;
        } else {
            textInfoV2 = null;
            pair = new Pair(null, null);
        }
        String str = (String) pair.f87263a;
        final String str2 = (String) pair.b;
        dlsTextView3.setText(str == null ? "" : str);
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar11 = fVar.a().f85344a;
        TextInfoV2 textInfoV2J = eVar11 != null ? eVar11.j() : textInfoV2;
        if (textInfoV2J != null) {
            s(dlsTextView3, textInfoV2J);
            s(dlsTextView2, textInfoV2J);
        } else {
            if (Intrinsics.e(fVar.a().f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE)) {
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BLACK;
                dlsTextView3.setTextStyleV2(textStyleV2);
                dlsTextView2.setTextStyleV2(textStyleV2);
                n(dlsTextView3);
                n(dlsTextView2);
            }
            dlsTextView3.setTypeface(dlsTextView3.getTypeface(), 2);
            dlsTextView2.setTypeface(dlsTextView2.getTypeface(), 2);
        }
        this.f85151d = fVar;
        IplFloatyWidget.FloatyType floatyType = fVar.a().f85354l;
        IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES floaty_type_ipl_im_sixes = IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE;
        boolean zE2 = Intrinsics.e(floatyType, floaty_type_ipl_im_sixes);
        final j jVar = this.b;
        if (!z) {
            if (str2 == null) {
                str2 = "";
            }
            if (fVar.a().f85350h) {
                if (str == null || str.length() == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            final in.swiggy.matchhours.ui.animation.d onFullAnimationEnd = getOnFullAnimationEnd();
            jVar.getClass();
            onFullAnimationEnd.getClass();
            jVar.a();
            final ?? r9 = new Function0() { // from class: in.swiggy.matchhours.ui.animation.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ConstraintLayout constraintLayout2 = b0Var.f79027d;
                    constraintLayout2.getClass();
                    d0 d0VarE = in.swiggy.android.widget.griddishfirst.view.di.a.E(constraintLayout2);
                    String str3 = str2;
                    j jVar2 = jVar;
                    u1 u1VarW = n.w(d0VarE, null, null, new MatchHourAnimationManager$startAnimationFlow$onExpandComplete$1$1(str3, jVar2, onFullAnimationEnd, null), 3);
                    jVar2.f85210j = u1VarW;
                    c.f85179a.add(u1VarW);
                    return Unit.f87273a;
                }
            };
            Function0 function0 = new Function0() { // from class: in.swiggy.matchhours.ui.animation.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean z6 = z2;
                    j jVar2 = jVar;
                    if (z6) {
                        ConstraintLayout constraintLayout2 = b0Var.f79027d;
                        constraintLayout2.getClass();
                        u1 u1VarW = n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(constraintLayout2), null, null, new MatchHourAnimationManager$startAnimationFlow$onSlideComplete$1$1(jVar2, r9, null), 3);
                        jVar2.f85211k = u1VarW;
                        c.f85179a.add(u1VarW);
                    } else {
                        ((in.swiggy.matchhours.ui.animation.crossIcon.a) jVar2.b.getF87262a()).c().start();
                    }
                    return Unit.f87273a;
                }
            };
            in.swiggy.matchhours.ui.animation.slide.a aVar4 = (in.swiggy.matchhours.ui.animation.slide.a) jVar.f85207g.getF87262a();
            in.swiggy.matchhours.ui.animation.i iVar = new in.swiggy.matchhours.ui.animation.i(function0);
            View view = aVar4.f85217a;
            ViewPropertyAnimator viewPropertyAnimator = aVar4.b;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            view.setVisibility(4);
            view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            aVar4.f85218c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            view.post(new u(1, aVar4, iVar));
        } else if (this.f85157j && zE2) {
            if (str2 == null) {
                str2 = "";
            }
            final in.swiggy.matchhours.ui.animation.d onFullAnimationEnd2 = getOnFullAnimationEnd();
            jVar.getClass();
            onFullAnimationEnd2.getClass();
            jVar.a();
            jVar.b().c(new in.swiggy.matchhours.ui.animation.i(new Function0() { // from class: in.swiggy.matchhours.ui.animation.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    j jVar2 = jVar;
                    ConstraintLayout constraintLayout2 = jVar2.f85202a.f79027d;
                    constraintLayout2.getClass();
                    u1 u1VarW = n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(constraintLayout2), null, null, new MatchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1(str2, jVar2, onFullAnimationEnd2, null), 3);
                    jVar2.f85210j = u1VarW;
                    c.f85179a.add(u1VarW);
                    return Unit.f87273a;
                }
            }));
        } else if ((fVar instanceof in.swiggy.matchhours_kit.state.e) && (aVar = this.f85150c) != null) {
            ((in.swiggy.matchhours.viewmodel.b) aVar).l();
        }
        this.f85157j = false;
        if (Intrinsics.e(fVar.a().f85354l, floaty_type_ipl_im_sixes)) {
            dlsTextView3.setLines(2);
            dlsTextView2.setLines(2);
            dlsTextView3.setGravity(16);
            dlsTextView2.setGravity(16);
            try {
                DlsTextView dlsTextView4 = b0Var.f79026c;
                ViewGroup.LayoutParams layoutParams = dlsTextView4.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                androidx.constraintlayout.widget.e eVar12 = (androidx.constraintlayout.widget.e) layoutParams;
                ((ViewGroup.MarginLayoutParams) eVar12).topMargin = (int) getResources().getDimension(g.dimen_28dp);
                dlsTextView4.setLayoutParams(eVar12);
            } catch (Exception unused) {
            }
        }
        in.swiggy.matchhours.ui.usecase.a dynamicTextUseCase = getDynamicTextUseCase();
        in.swiggy.matchhours_kit.data.a aVarA3 = fVar.a();
        dynamicTextUseCase.getClass();
        aVarA3.getClass();
        m mVar = dynamicTextUseCase.f85306d;
        if (mVar != null && (dVar = dynamicTextUseCase.f85305c) != null && (observableField = dVar.f75923i) != null) {
            observableField.y3(mVar);
        }
        in.swiggy.android.widget.multisizemxn.item.d dVar2 = dynamicTextUseCase.f85305c;
        if (dVar2 != null) {
            dVar2.a();
        }
        String str3 = aVarA3.f85351i;
        if (str3 == null) {
            return;
        }
        o oVar = dynamicTextUseCase.b;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar13 = aVarA3.f85344a;
        if (eVar13 == null || (listF = eVar13.f()) == null) {
            listF = EmptyList.f87280a;
        }
        in.swiggy.android.widget.multisizemxn.item.d dVar3 = new in.swiggy.android.widget.multisizemxn.item.d(null, str3, null, listF, oVar, null, null, MlKitException.CODE_SCANNER_CANCELLED);
        dynamicTextUseCase.f85305c = dVar3;
        m mVar2 = new m(26, dynamicTextUseCase, dVar3);
        dynamicTextUseCase.f85306d = mVar2;
        dVar3.f75923i.z(mVar2);
        dVar3.c();
        dynamicTextUseCase.a(dVar3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchHourFloatyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchHourFloatyView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MatchHourFloatyView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
