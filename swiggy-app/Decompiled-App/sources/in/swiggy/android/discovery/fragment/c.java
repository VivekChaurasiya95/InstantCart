package in.swiggy.android.discovery.fragment;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.ComposeView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.discovery.pageviewmodels.i0;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.header_widget.tooltip_manager.DiscoveryTooltipType;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.h1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41910a;

    public /* synthetic */ c(int i2) {
        this.f41910a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41910a) {
            case 0:
                int i2 = DiscoveryFragment.v2;
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            case 1:
                q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                in.swiggy.android.header_widget.tooltip_manager.b.a(DiscoveryTooltipType.GIFTING);
                ComposeView composeView = in.swiggy.android.instamart_widgets.di.b.b;
                if (composeView != null) {
                    in.swiggy.android.instamart_widgets.di.b.b = null;
                    ViewParent parent = composeView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.post(new in.swiggy.android.commonsui.bindingadapters.b(8, composeView, viewGroup));
                    }
                }
                return Unit.f87273a;
            case 2:
                h1 h1VarD = in.swiggy.android.commons.utils.f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case 3:
                return Unit.f87273a;
            case 4:
                return new x0();
            case 5:
                return new in.swiggy.android.clusterwidget.usecase.a();
            case 6:
                return Unit.f87273a;
            case 7:
                return new in.swiggy.android.feature.bottombar.a();
            case 8:
                return Unit.f87273a;
            case 9:
                return Unit.f87273a;
            case 10:
                return new in.swiggy.android.clusterwidget.usecase.a();
            case 11:
                return new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
            case 12:
                return new x0();
            case 13:
                ArrayList arrayList = i0.t;
                return Boolean.FALSE;
            case 14:
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                q0 q0Var2 = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                in.swiggy.android.header_widget.tooltip_manager.b.a(DiscoveryTooltipType.ADDRESS_DEFAULTING);
                return Unit.f87273a;
            case 18:
                return new in.swiggy.android.feature.menuv2.viewmodel.shimmer.c();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                h1 h1VarD2 = in.swiggy.android.commons.utils.f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD2, h1VarD2).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case 20:
                return (HashMap) in.swiggy.android.commonapp.a.f31298a.getF87262a();
            case 21:
                return Unit.f87273a;
            case 22:
                return new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
            case 23:
                return io.reactivex.android.schedulers.b.a();
            case 24:
                return Unit.f87273a;
            case 25:
                AtomicBoolean atomicBoolean = o0.T4;
                return 0;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.clusterwidget.usecase.a();
            case 28:
                in.swiggy.android.commoninterfaces.e eVar = in.swiggy.android.discovery.utils.o.f43217a;
                String strD = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                if (eVar != null) {
                    strD = ((in.swiggy.android.config.c) eVar).d("android_enable_nr_pageload", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(strD, false));
            default:
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f41910a = i2;
    }
}
