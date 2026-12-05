package in.swiggy.android.compose.screen.host;

import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class be implements kotlinx.coroutines.flow.h, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34702a;
    public final /* synthetic */ ig b;

    public /* synthetic */ be(ig igVar, int i2) {
        this.f34702a = i2;
        this.b = igVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        View view;
        kotlinx.coroutines.u1 u1Var;
        View view2;
        switch (this.f34702a) {
            case 0:
                ng ngVar = (ng) obj;
                ig igVar = this.b;
                igVar.getClass();
                ngVar.getClass();
                if (ngVar instanceof lg) {
                    lg lgVar = (lg) ngVar;
                    fg fgVar = new fg(lgVar.f35218a, lgVar.b);
                    in.swiggy.android.widget.menu.filter.badge.compose.kit.a aVar = lgVar.f35219c;
                    LinkedHashMap linkedHashMap = igVar.f35077i;
                    if (aVar == null) {
                        linkedHashMap.remove(fgVar);
                    } else {
                        linkedHashMap.put(fgVar, aVar);
                    }
                } else if (ngVar instanceof kg) {
                    kg kgVar = (kg) ngVar;
                    View view3 = igVar.f35080l;
                    if (view3 != null) {
                        ImageTooltipConfig imageTooltipConfigA = new in.swiggy.android.instamart_tooltip_kit.z(kgVar.b, igVar.f35071c, igVar.f35070a, in.swiggy.android.commonsui.utils.dls.j.b(igVar.f35072d, false, null, null, false, false, 511), 0).a(CKToolTipType.MENU_DYNAMIC_FILTER);
                        ToolTipType toolTipType = ToolTipType.MENU_DYNAMIC_FILTER;
                        String str = kgVar.f35168a;
                        ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType, str, "", imageTooltipConfigA, new lc(12, igVar, kgVar), null, new AnalyticsData("menu", o6.o(str), "-", "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null), null, false, 416);
                        toolTipTargetData.e(view3);
                        igVar.f35076h.b(toolTipTargetData, new gg(view3, igVar, toolTipTargetData, igVar.p), new yf(1));
                    }
                } else if (ngVar instanceof mg) {
                    in.swiggy.android.widget.dish.compose.kit.s0 s0Var = ((mg) ngVar).f35272a;
                    if (s0Var.f70955c == null) {
                        igVar.f35078j.remove(s0Var.f70954a);
                        in.swiggy.android.instamart_tooltip_kit.e1 e1Var = igVar.f35076h;
                        ToolTipType toolTipType2 = ToolTipType.VALUESAVER;
                        String str2 = s0Var.f70954a;
                        e1Var.getClass();
                        toolTipType2.getClass();
                        synchronized (e1Var.f54342d) {
                            e1Var.f54343e.remove(new in.swiggy.android.instamart_tooltip_kit.c1(toolTipType2, str2));
                            if (e1Var.f54343e.isEmpty()) {
                                e1Var.f54345g++;
                                u1Var = e1Var.f54344f;
                                e1Var.f54344f = null;
                            } else {
                                u1Var = null;
                            }
                            break;
                        }
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        if (Intrinsics.e(igVar.o, s0Var.f70954a)) {
                            igVar.f();
                        }
                    } else if (((Boolean) igVar.z.getF87262a()).booleanValue()) {
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                        CKToolTipType cKToolTipType = CKToolTipType.VALUESAVER;
                        if (in.swiggy.android.instamart_tooltip_kit.u.b(cKToolTipType) && (view = igVar.f35080l) != null) {
                            igVar.f35078j.put(s0Var.f70954a, s0Var);
                            ToolTipTargetData toolTipTargetData2 = new ToolTipTargetData(ToolTipType.VALUESAVER, s0Var.f70954a, "", new in.swiggy.android.instamart_tooltip_kit.t1(igVar.f35071c, igVar.f35070a, s0Var.f70957e, s0Var.f70956d, in.swiggy.android.commonsui.utils.dls.j.b(igVar.f35072d, false, null, null, false, false, 511)).c(cKToolTipType), new lc(13, igVar, s0Var), null, new AnalyticsData(s0Var.f70958f, s0Var.f70959g, null, "impression-food-extraoffer-popup", "click-food-extraoffer-popup", null, null, null, 228, null), null, false, 416);
                            toolTipTargetData2.e(view);
                            igVar.f35076h.b(toolTipTargetData2, new hg(view, igVar, s0Var, toolTipTargetData2, igVar.p), new yf(2));
                        }
                    }
                } else {
                    if (!ngVar.equals(jg.f35138a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    igVar.f();
                }
                Unit unit = Unit.f87273a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            default:
                Boolean bool = (Boolean) obj;
                ig igVar2 = this.b;
                igVar2.getClass();
                igVar2.v = bool != null;
                igVar2.w = Intrinsics.e(bool, Boolean.TRUE);
                if (bool == null && igVar2.n) {
                    igVar2.f();
                }
                if (Intrinsics.e(bool, Boolean.FALSE) && (view2 = igVar2.f35080l) != null) {
                    view2.post(new cg(igVar2, 0));
                }
                Unit unit2 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit2;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f34702a) {
            case 0:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        switch (this.f34702a) {
            case 0:
                return new AdaptedFunctionReference(2, this.b, ig.class, "onEffect", "onEffect(Lin/swiggy/android/compose/screen/host/MenuTooltipEffect;)V", 4);
            default:
                return new AdaptedFunctionReference(2, this.b, ig.class, "onCartFtueExclusivityExpected", "onCartFtueExclusivityExpected(Ljava/lang/Boolean;)V", 4);
        }
    }

    public final int hashCode() {
        switch (this.f34702a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
