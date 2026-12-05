package in.swiggy.android.commonsui.ui.arch;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.l;
import androidx.compose.ui.semantics.b0;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.compose.screen.host.h2;
import in.swiggy.android.compose.screen.host.r2;
import in.swiggy.android.tejas.r;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32393a;

    public /* synthetic */ b(int i2) {
        this.f32393a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Window window;
        View decorView;
        switch (this.f32393a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                int i2 = BaseDialogFragment.c0;
                throw null;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                int i3 = BaseFullScreenDialogFragment.Y;
                throw null;
            case 2:
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj;
                appCompatActivity.getClass();
                appCompatActivity.finish();
                return Unit.f87273a;
            case 3:
                return ExoPlayerVideoViewHandler.startTimer$lambda$2((Throwable) obj);
            case 4:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 5:
                ((in.swiggy.android.compose.instamart.error.e) obj).getClass();
                return Unit.f87273a;
            case 6:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 7:
                ThemeMap themeMap = (ThemeMap) obj;
                themeMap.getClass();
                return themeMap.f34605a;
            case 8:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 9:
                l0 l0Var = (l0) obj;
                l0Var.getClass();
                l0Var.f2591a = r.ERROR_CODE_BAD_REQUEST;
                Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                l0Var.a(0, fValueOf);
                Float fValueOf2 = Float.valueOf(4.0f);
                l0Var.a(50, fValueOf2);
                Float fValueOf3 = Float.valueOf(-4.0f);
                l0Var.a(150, fValueOf3);
                l0Var.a(200, fValueOf);
                l0Var.a(AnalyticsEvent.EVENT_TYPE_LIMIT, fValueOf2);
                l0Var.a(AnalyticsEvent.EVENT_TYPE_LIMIT, fValueOf3);
                l0Var.a(r.ERROR_CODE_BAD_REQUEST, fValueOf);
                return Unit.f87273a;
            case 10:
                GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) obj;
                giftCardOrdersRoute.getClass();
                return giftCardOrdersRoute.f33929c;
            case 11:
                GiftCardOrdersRoute giftCardOrdersRoute2 = (GiftCardOrdersRoute) obj;
                giftCardOrdersRoute2.getClass();
                return h2.a(giftCardOrdersRoute2);
            case 12:
                InstamartPrintUploadRoute instamartPrintUploadRoute = (InstamartPrintUploadRoute) obj;
                instamartPrintUploadRoute.getClass();
                return instamartPrintUploadRoute.f33965g;
            case 13:
                InstamartPrintUploadRoute instamartPrintUploadRoute2 = (InstamartPrintUploadRoute) obj;
                instamartPrintUploadRoute2.getClass();
                return h2.a(instamartPrintUploadRoute2);
            case 14:
                InstamartPrintPreviewRoute instamartPrintPreviewRoute = (InstamartPrintPreviewRoute) obj;
                instamartPrintPreviewRoute.getClass();
                return instamartPrintPreviewRoute.f33958f;
            case 15:
                InstamartPrintPreviewRoute instamartPrintPreviewRoute2 = (InstamartPrintPreviewRoute) obj;
                instamartPrintPreviewRoute2.getClass();
                return h2.a(instamartPrintPreviewRoute2);
            case 16:
                Context context = (Context) obj;
                context.getClass();
                final FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setId(View.generateViewId());
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setElevation(24.0f);
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                    WeakHashMap weakHashMap = x0.f10008a;
                    k2 k2VarA = p0.a(decorView);
                    if (k2VarA != null) {
                        frameLayout.setPadding(0, 0, 0, k2VarA.f9964a.g(519).f9753d);
                    }
                }
                frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: in.swiggy.android.compose.screen.host.h
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                        Window window2;
                        View decorView2;
                        androidx.core.graphics.c cVarG;
                        Context context2 = view.getContext();
                        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                        if (activity2 == null || (window2 = activity2.getWindow()) == null || (decorView2 = window2.getDecorView()) == null) {
                            return;
                        }
                        WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
                        androidx.core.view.k2 k2VarA2 = androidx.core.view.p0.a(decorView2);
                        if (k2VarA2 == null || (cVarG = k2VarA2.f9964a.g(519)) == null) {
                            return;
                        }
                        int i12 = cVarG.f9753d;
                        if (frameLayout.getBottom() == i10 || view.getPaddingBottom() == i12) {
                            return;
                        }
                        view.setPadding(0, 0, 0, i12);
                    }
                });
                return frameLayout;
            case 17:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 18:
                w.l("ComposeCollectionViewModel", (Throwable) obj);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                l lVar = (l) obj;
                lVar.getClass();
                return r2.h(lVar, r2.c(lVar, 0));
            case 20:
                l lVar2 = (l) obj;
                lVar2.getClass();
                return r2.h(lVar2, r2.c(lVar2, 1));
            case 21:
                l lVar3 = (l) obj;
                lVar3.getClass();
                return r2.i(lVar3, r2.c(lVar3, 0));
            case 22:
                l lVar4 = (l) obj;
                lVar4.getClass();
                return r2.i(lVar4, r2.c(lVar4, 1));
            case 23:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 24:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 25:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 26:
                in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
                fVar.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.u(fVar));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.matchhours_kit.state.f fVar2 = (in.swiggy.matchhours_kit.state.f) obj;
                fVar2.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.u(fVar2));
            case 28:
                LandingCollectionRoute landingCollectionRoute = (LandingCollectionRoute) obj;
                landingCollectionRoute.getClass();
                return landingCollectionRoute.N;
            default:
                LandingCollectionRoute landingCollectionRoute2 = (LandingCollectionRoute) obj;
                landingCollectionRoute2.getClass();
                return h2.a(landingCollectionRoute2);
        }
    }
}
