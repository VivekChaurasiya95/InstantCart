package in.swiggy.android.discovery.usecases;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42965a;
    public final /* synthetic */ y b;

    public /* synthetic */ t(y yVar, int i2) {
        this.f42965a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.koordinates.core.e eVar;
        int i2 = this.f42965a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue() || !yVar.C1 || yVar.A1) {
                    yVar.Z1 = true;
                } else {
                    yVar.m4(false);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.tejas.feature.home.model.o oVar = (in.swiggy.android.tejas.feature.home.model.o) obj;
                if (oVar != null) {
                    ((in.swiggy.android.analytics.interfaces.a) yVar.X3().get()).a(((in.swiggy.android.analytics.interfaces.a) yVar.X3().get()).v(9999, yVar.f43012d.s(), "impression-instamart-compact-header", "-", kotlin.collections.p0.g(new Pair("storeId", yVar.f43018j.f(StoreType.PRIMARY)), new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, oVar.f()), new Pair("sla", yVar.f2), new Pair("bl", "IM"))));
                }
                return Unit.f87273a;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    yVar.Z1 = true;
                } else {
                    yVar.r.invoke();
                }
                return Unit.f87273a;
            case 3:
                yVar.f43013e.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.m.f57325a));
                ((in.swiggy.android.pageconfigs.d) yVar.U3().T.getF87262a()).f(VegModeToggleState.NONE);
                kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
                in.swiggy.android.vegmode.e.c(VegModeSelectType.VEG_MODE_TYPE_NONE);
                return Unit.f87273a;
            case 4:
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                eVar2.getClass();
                o0 o0Var = yVar.f43015g;
                if (yVar.Y != null) {
                    yVar.Y = eVar2;
                    o0Var.j3.f(true);
                    yVar.v.a();
                    yVar.f43014f.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                    if (o0Var.f42908d.o() == LayoutType.DINEOUT) {
                        ObservableBoolean observableBoolean = o0Var.j3;
                        observableBoolean.f(true);
                        observableBoolean.b();
                        ObservableInt observableInt = o0Var.D4;
                        observableInt.f(0);
                        observableInt.b();
                    }
                } else {
                    yVar.k4(eVar2);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.discovery.pageskeleton.datamanager.e eVar3 = (in.swiggy.android.discovery.pageskeleton.datamanager.e) obj;
                if ((eVar3 instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c) && (eVar = yVar.Y) != null) {
                    yVar.k4(eVar);
                }
                yVar.h4(eVar3);
                return Unit.f87273a;
            case 6:
                if (!((Boolean) obj).booleanValue() && yVar.C1) {
                    yVar.m4(true);
                }
                return Unit.f87273a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                if (!((in.swiggy.android.discovery.datamanager.c) yVar.Z3()).u()) {
                    in.swiggy.android.discovery.utils.s sVar = (in.swiggy.android.discovery.utils.s) yVar.e4().get();
                    if (!sVar.f43228g) {
                        sVar.f43229h = true;
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f43223a;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        sVar.f43227f = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z().intValue() + iIntValue;
                        in.swiggy.android.tejas.feature.home.model.o oVar2 = sVar.f43224c;
                        long jB = oVar2 != null ? ((long) oVar2.b()) * 1000 : 0L;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, sVar.f43227f);
                        valueAnimatorOfFloat.setDuration(600L);
                        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                        valueAnimatorOfFloat.setStartDelay(500L);
                        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.discovery.utils.q(sVar, 0));
                        valueAnimatorOfFloat.addListener(new in.swiggy.android.discovery.utils.r(sVar, jB));
                        valueAnimatorOfFloat.start();
                    }
                }
                return Unit.f87273a;
        }
    }
}
