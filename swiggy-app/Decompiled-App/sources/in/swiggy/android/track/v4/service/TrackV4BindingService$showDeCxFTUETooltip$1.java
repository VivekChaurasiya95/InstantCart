package in.swiggy.android.track.v4.service;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.dls.im.componentkit.items.tooltip.DECXChatTooltipConfig;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackV4BindingService$showDeCxFTUETooltip$1", f = "TrackV4BindingService.kt", l = {1227}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackV4BindingService$showDeCxFTUETooltip$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67125a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeakReference f67126c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackV4BindingService$showDeCxFTUETooltip$1(d0 d0Var, WeakReference weakReference, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f67126c = weakReference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackV4BindingService$showDeCxFTUETooltip$1(this.b, this.f67126c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackV4BindingService$showDeCxFTUETooltip$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentManager supportFragmentManager;
        DECXChatTooltipConfig dECXChatTooltipConfig;
        d0 d0Var = this.b;
        TrackOrderFragmentV4 trackOrderFragmentV4 = d0Var.f67151c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67125a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlin.time.e eVar = kotlin.time.f.b;
            long jK0 = com.google.android.play.core.appupdate.b.K0(200L, DurationUnit.MILLISECONDS);
            this.f67125a = 1;
            if (kotlinx.coroutines.n.m(jK0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (!trackOrderFragmentV4.isVisible() || !trackOrderFragmentV4.isResumed() || trackOrderFragmentV4.isRemoving()) {
            return Unit.f87273a;
        }
        View view = (View) this.f67126c.get();
        if (view != null) {
            FragmentActivity activity = trackOrderFragmentV4.getActivity();
            SharedPreferences sharedPreferences = d0Var.f67155g;
            Object obj2 = d0Var.e().get();
            obj2.getClass();
            IFeatureFlags iFeatureFlags = (IFeatureFlags) obj2;
            String str = d0Var.b;
            String str2 = d0Var.f67150a.f66964a;
            sharedPreferences.getClass();
            str.getClass();
            str2.getClass();
            boolean z = in.swiggy.android.menupage.fragment.g.f56307c;
            if (!z && !z) {
                int i3 = 4;
                if (in.swiggy.android.menupage.fragment.g.p(sharedPreferences) < com.facebook.appevents.j.S(4, iFeatureFlags.getValue("decx_freq_cap")) && activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    if (in.swiggy.android.menupage.fragment.g.p(sharedPreferences) < 2) {
                        float dimensionPixelSize = activity.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_308dp);
                        float dimensionPixelSize2 = activity.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_104dp);
                        RectF rectF = new RectF(-5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        String string = activity.getString(in.swiggy.android.track.n.de_cx_ftue_title_1);
                        string.getClass();
                        String string2 = activity.getString(in.swiggy.android.track.n.de_cx_ftue_description_1);
                        string2.getClass();
                        dECXChatTooltipConfig = new DECXChatTooltipConfig(dimensionPixelSize, dimensionPixelSize2, "https://media-assets.swiggy.com/android/static-assets/images/decx/DE-CX-img1.png", rectF, string, string2);
                    } else {
                        float dimensionPixelSize3 = activity.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_308dp);
                        float dimensionPixelSize4 = activity.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_104dp);
                        RectF rectF2 = new RectF(-5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        String string3 = activity.getString(in.swiggy.android.track.n.de_cx_ftue_title_2);
                        string3.getClass();
                        String string4 = activity.getString(in.swiggy.android.track.n.de_cx_ftue_description_2);
                        string4.getClass();
                        dECXChatTooltipConfig = new DECXChatTooltipConfig(dimensionPixelSize3, dimensionPixelSize4, "https://media-assets.swiggy.com/android/static-assets/images/decx/DE-CX-img2.png", rectF2, string3, string4);
                    }
                    DECXChatTooltipConfig dECXChatTooltipConfig2 = dECXChatTooltipConfig;
                    String str3 = TooltipHighlightFragment.C0;
                    ToolTipTargetData toolTipTargetData = new ToolTipTargetData(ToolTipType.DE_CX_CHAT_FTUE, "DeCxChatFTUETooltipManager", "", dECXChatTooltipConfig2, new in.swiggy.android.food.utils.a(view, i3), null, new AnalyticsData(str, str2, in.swiggy.android.feature.egregiouscart.d.f("{}", "subtext", dECXChatTooltipConfig2.f84056g), "impression-chat-tooltip", null, 9999, null, null, 208, null), null, com.facebook.appevents.j.O(iFeatureFlags.getValue("decx_responsive_size_enabled_and"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)), 160);
                    toolTipTargetData.e(view);
                    in.swiggy.android.nux.fragments.b.H(toolTipTargetData).show(supportFragmentManager, "DeCxChatFTUETooltipManager");
                    com.facebook.appevents.internal.e.P(sharedPreferences, "DeCXFTUETooltipShownCountV2", Integer.valueOf(in.swiggy.android.menupage.fragment.g.p(sharedPreferences) + 1));
                    in.swiggy.android.menupage.fragment.g.f56307c = true;
                }
            }
        }
        return Unit.f87273a;
    }
}
