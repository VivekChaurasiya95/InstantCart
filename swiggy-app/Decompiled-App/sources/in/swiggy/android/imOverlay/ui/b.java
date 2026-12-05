package in.swiggy.android.imOverlay.ui;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.f;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commoninterfaces.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.mvvm.services.g;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.feature.dineout.featureAds.ui.AnimatedFeaturedDineoutWidget;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;
import in.swiggy.android.nux.fragments.V2ForgotPasswordOtpFragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.pageconfigs.d;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.screenshotcapture.kit.c0;
import in.swiggy.android.smart_filters.i;
import in.swiggy.android.splashrevamped.view.AggregatedSkeletonTilesShimmerView;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.view.filtergroup.FilterGroup;
import in.swiggy.android.view.snowfall.SnowCollectionView;
import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;
import in.swiggy.android.widget.instamart.item.component.u0;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.f0;
import in.swiggy.dls.im.componentkit.items.j1;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52679a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f52679a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        in.swiggy.android.widget.instamart.item.component.carousel.c cVar;
        Function1 function1;
        int i2 = this.f52679a;
        int i3 = 3;
        float fMax = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        PlayerView playerView = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i4 = MiniMxnFragment.f2;
                Dialog dialog = ((MiniMxnFragment) obj).getDialog();
                View viewFindViewById = dialog != null ? dialog.findViewById(f.design_bottom_sheet) : null;
                if (viewFindViewById != null) {
                    viewFindViewById.requestLayout();
                    BottomSheetBehavior.y(viewFindViewById).L(3);
                }
                break;
            case 1:
                Fragment fragment = (SplitPageOverlayFragment) obj;
                e eVar = SplitPageOverlayFragment.W1;
                if (fragment.isAdded()) {
                    q1 q1VarBeginTransaction = fragment.getParentFragmentManager().beginTransaction();
                    q1VarBeginTransaction.i(fragment);
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
                break;
            case 2:
                ((k) obj).a();
                break;
            case 3:
                SwiggyEditText swiggyEditText = (SwiggyEditText) obj;
                swiggyEditText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0));
                swiggyEditText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0));
                break;
            case 4:
                in.swiggy.android.mndutils.litemode.e eVar2 = (in.swiggy.android.mndutils.litemode.e) obj;
                eVar2.p = null;
                ValueAnimator valueAnimator = eVar2.o;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimatorOfFloat.setDuration(450L);
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.mndutils.litemode.c(eVar2, 2));
                valueAnimatorOfFloat.addListener(new v(eVar2, i3));
                valueAnimatorOfFloat.start();
                eVar2.o = valueAnimatorOfFloat;
                break;
            case 5:
                ((Function1) obj).invoke(Boolean.TRUE);
                break;
            case 6:
                ((SnowCollectionView) obj).setVisibility(8);
                break;
            case 7:
                ((g) obj).r = false;
                break;
            case 8:
                in.swiggy.android.mxn.bindingadapters.e eVar3 = (in.swiggy.android.mxn.bindingadapters.e) obj;
                boolean z = eVar3.f58311i;
                View view2 = eVar3.f58304a;
                if (z) {
                    float f2 = eVar3.f58310h;
                    if (z && view2.getWidth() != 0) {
                        view2.setPivotX(view2.getWidth() / 2.0f);
                        view2.setPivotY(view2.getHeight() / 2.0f);
                        view2.setCameraDistance(view2.getWidth() * 6.0f);
                        view2.animate().rotationY(f2).setDuration(150L).start();
                    }
                    float f3 = eVar3.f58310h;
                    if (eVar3.f58311i && (view = eVar3.f58306d) != null) {
                        if (f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            if (view != null) {
                                view.setBackground(null);
                                view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                androidx.work.impl.utils.a.f(view, false);
                            }
                            break;
                        } else if (view2.getWidth() != 0 && view2.getHeight() != 0) {
                            view.setVisibility(0);
                            float fC = (r.c(Math.abs(f3) / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * 1.5f) - 0.3f;
                            LinearGradient linearGradient = new LinearGradient(view2.getWidth(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view2.getHeight(), new int[]{0, 452984831, 872415231, 452984831, 0}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, r.c(fC - 0.12f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), r.c(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), r.c(fC + 0.12f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), 1.0f}, Shader.TileMode.CLAMP);
                            ShapeDrawable shapeDrawable = new ShapeDrawable();
                            shapeDrawable.getPaint().setShader(linearGradient);
                            view.setBackground(shapeDrawable);
                            view.setAlpha(0.3f);
                            break;
                        }
                    }
                }
                break;
            case 9:
                TextView textView = (TextView) obj;
                Layout layout = textView.getLayout();
                if (layout != null) {
                    int lineCount = layout.getLineCount();
                    for (int i5 = 0; i5 < lineCount; i5++) {
                        fMax = Math.max(fMax, layout.getLineWidth(i5));
                    }
                    int iCeil = (int) Math.ceil(fMax + textView.getPaddingLeft() + textView.getPaddingRight());
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    if (layoutParams.width != iCeil) {
                        layoutParams.width = iCeil;
                    }
                    textView.setLayoutParams(layoutParams);
                    textView.requestLayout();
                    break;
                }
                break;
            case 10:
                ((x) obj).invoke();
                break;
            case 11:
                ((x) obj).invoke();
                break;
            case 12:
                AnimatedFeaturedDineoutWidget.setupDotIndicator$lambda$0$0((AnimatedFeaturedDineoutWidget) obj);
                break;
            case 13:
                String str = TooltipHighlightFragment.C0;
                AnimatorSet animatorSetE1 = ((TooltipHighlightFragment) obj).E1(true);
                if (animatorSetE1 != null) {
                    animatorSetE1.start();
                }
                break;
            case 14:
                in.swiggy.android.mxn.grid.helpers.a aVar = (in.swiggy.android.mxn.grid.helpers.a) obj;
                aVar.f59392f = false;
                if (aVar.f59397k) {
                    aVar.f59398l.run();
                }
                break;
            case 15:
                GridScrollBarView gridScrollBarView = (GridScrollBarView) obj;
                int i6 = GridScrollBarView.f59423e;
                gridScrollBarView.invalidate();
                View view3 = gridScrollBarView.b;
                view3.invalidate();
                if (gridScrollBarView.f59425c > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && gridScrollBarView.getWidth() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    view3.setLayoutParams(new FrameLayout.LayoutParams((int) ((gridScrollBarView.getWidth() * gridScrollBarView.f59425c) / 100.0f), -1));
                    break;
                }
                break;
            case 16:
                k kVar = ((in.swiggy.android.mxn_common.common.a) obj).f60135m;
                if (kVar != null) {
                    kVar.a();
                }
                break;
            case 17:
                SwiggyTextView swiggyTextView = (SwiggyTextView) obj;
                int i7 = V2ForgotPasswordOtpFragment.C0;
                in.swiggy.android.analytics.mixpanel.b.d(swiggyTextView, "otp_phone_number");
                c0.b(swiggyTextView);
                break;
            case 18:
                DlsTextView dlsTextView = (DlsTextView) obj;
                int i8 = OtpFragmentV3.y1;
                in.swiggy.android.analytics.mixpanel.b.d(dlsTextView, "otp_phone_number");
                c0.b(dlsTextView);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((d) obj).p.f(true);
                break;
            case 20:
                ((in.swiggy.android.composer.feature.voiceSearch.ui.f) obj).invoke();
                break;
            case 21:
                int i9 = ReelsFragment.V1;
                ((in.swiggy.android.reels.databinding.b) ((ReelsFragment) obj).t1()).C.setVisibility(8);
                break;
            case 22:
                ((i) obj).a();
                break;
            case 23:
                ((AggregatedSkeletonTilesShimmerView) obj).f64648a.setVisibility(0);
                break;
            case 24:
                in.swiggy.android.swiggylynx.state.b bVar = (in.swiggy.android.swiggylynx.state.b) obj;
                bVar.b = null;
                androidx.compose.ui.unit.a.s(bVar.f65912a, "webview_last_state");
                break;
            case 25:
                in.swiggy.android.swiggylynx.webviewclient.e eVar4 = (in.swiggy.android.swiggylynx.webviewclient.e) obj;
                in.swiggy.android.swiggylynx.webviewclient.b bVar2 = eVar4.f66103k;
                if (bVar2 != null) {
                    bVar2.b1(false);
                }
                eVar4.u = true;
                break;
            case 26:
                ComposeView composeView = (ComposeView) obj;
                composeView.e();
                ViewParent parent = composeView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(composeView);
                }
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                FilterGroup filterGroup = (FilterGroup) obj;
                filterGroup.b.f50695i.f(true);
                filterGroup.b.f50695i.b();
                break;
            case 28:
                u0 u0Var = (u0) obj;
                LottieAnimationView lottieAnimationView = u0Var.f74104a;
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.setAlpha(1.0f);
                if (u0Var.f74108f) {
                    u0Var.f74108f = false;
                    u0Var.b.invoke(Boolean.FALSE);
                    break;
                }
                break;
            default:
                ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) obj;
                in.swiggy.android.mxn_common.helpers.b bVar3 = ListingMediaPagerView.K;
                if (listingMediaPagerView.isAttachedToWindow() && listingMediaPagerView.isShown()) {
                    listingMediaPagerView.C = false;
                    if (!listingMediaPagerView.f73912d.isEmpty() && (((f0) CollectionsKt.W(listingMediaPagerView.f73919k, listingMediaPagerView.f73912d)) instanceof e0) && (cVar = listingMediaPagerView.f73920l) != null && cVar.f73925a == listingMediaPagerView.f73919k && (function1 = listingMediaPagerView.f73910a) != null) {
                        boolean z2 = listingMediaPagerView.D;
                        boolean z3 = listingMediaPagerView.E;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) cVar.f73927d;
                        e0 e0Var = (e0) cVar.f73929f;
                        if (e0Var != null) {
                            j1 j1Var = (j1) cVar.f73930g;
                            if (j1Var != null) {
                                PlayerView playerView2 = (PlayerView) cVar.f73928e;
                                if ((playerView2 != null ? playerView2.getPlayer() : null) != null) {
                                    if (z2) {
                                        j1Var.c();
                                    }
                                    if (z3) {
                                        j1Var.e();
                                    }
                                    function1.invoke(j1Var);
                                } else {
                                    cVar.f73930g = null;
                                }
                            }
                            if (((PlayerView) cVar.f73928e) == null) {
                                ViewStub viewStub = (ViewStub) cVar.f73926c;
                                if (viewStub == null || viewStub.getParent() == null) {
                                    playerView = (PlayerView) ((View) cVar.b).findViewById(in.swiggy.dls.im.componentkit.d.playerViewLayout);
                                } else {
                                    View viewInflate = viewStub.inflate();
                                    if (viewInflate instanceof PlayerView) {
                                        playerView = (PlayerView) viewInflate;
                                    }
                                }
                                cVar.f73928e = playerView;
                            }
                            PlayerView playerView3 = (PlayerView) cVar.f73928e;
                            if (playerView3 != null) {
                                playerView3.setVisibility(0);
                            }
                            appCompatImageView.setVisibility(0);
                            PlayerView playerView4 = (PlayerView) cVar.f73928e;
                            if (playerView4 != null) {
                                if (playerView4.getWidth() <= 0 || playerView4.getHeight() <= 0) {
                                    listingMediaPagerView.C = true;
                                    listingMediaPagerView.postOnAnimation(listingMediaPagerView.F);
                                } else {
                                    j1 j1Var2 = new j1(playerView4, appCompatImageView, e0Var);
                                    cVar.f73930g = j1Var2;
                                    if (z2) {
                                        j1Var2.c();
                                    }
                                    if (z3) {
                                        j1Var2.e();
                                    }
                                    function1.invoke(j1Var2);
                                }
                                break;
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
