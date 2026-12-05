package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.content.SharedPreferences;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingTooltipHandler$scheduleTooltipShow$1", f = "InstamartDiscoveryLandingTooltipHandler.kt", l = {309}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingTooltipHandler$scheduleTooltipShow$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53607a;
    public final /* synthetic */ z1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingTooltipHandler$scheduleTooltipShow$1(z1 z1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingTooltipHandler$scheduleTooltipShow$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingTooltipHandler$scheduleTooltipShow$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:94:0x021d  */
    /* JADX WARN: Code duplicated, block: B:97:0x022e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0232  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i2 i2Var;
        in.swiggy.android.widget.instamart.tooltip.compose.kit.d aVar;
        float f2;
        float f3;
        float fMin;
        in.swiggy.android.widget.tooltip.compose.kit.d cVar;
        String strK;
        in.swiggy.android.instamart_tooltip_kit.z0 z0VarB;
        Integer numV;
        Integer numV2;
        Integer numV3;
        in.swiggy.android.widget.instamart.tooltip.compose.kit.d bVar;
        in.swiggy.android.instamart_tooltip_kit.z0 z0VarB2;
        z1 z1Var = this.b;
        in.swiggy.android.track.views.c cVar2 = z1Var.f53933a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53607a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            cVar2.getClass();
            this.f53607a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        LinkedHashMap linkedHashMap = z1Var.f53942k;
        kotlinx.coroutines.flow.q0 q0Var = z1Var.f53938g;
        if (q0Var.getValue() == null) {
            androidx.compose.ui.geometry.c cVar3 = z1Var.f53944m;
            if (cVar3 != null) {
                Iterator it = linkedHashMap.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2Var = null;
                        break;
                    }
                    Object next = it.next();
                    next.getClass();
                    i2Var = (i2) next;
                    androidx.compose.ui.geometry.c cVarA = i2Var.a();
                    if (cVarA.f6993a >= cVar3.f6993a && cVarA.b >= cVar3.b && cVarA.f6994c <= cVar3.f6994c && cVarA.f6995d <= cVar3.f6995d) {
                        break;
                    }
                    it.remove();
                }
            } else {
                i2Var = null;
                break;
            }
            if (i2Var != null) {
                ToolTipType toolTipType = i2Var.b;
                View view = i2Var.f53759d;
                k2 k2VarK = in.swiggy.android.discovery.b.k(i2Var.f53757a);
                if (k2VarK != null) {
                    cVar2.getClass();
                    IFeatureFlags iFeatureFlags = (IFeatureFlags) cVar2.b;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                    InstamartToolTipUrls instamartToolTipUrlsH = in.swiggy.android.instamart_tooltip_kit.u.h((SharedPreferences) cVar2.f67897a);
                    int[] iArr = y1.b;
                    int i3 = iArr[toolTipType.ordinal()];
                    in.swiggy.android.instamart_tooltip_kit.a1 a1Var = in.swiggy.android.instamart_tooltip_kit.a1.f54317a;
                    if (i3 == 1) {
                        aVar = new in.swiggy.android.widget.instamart.tooltip.compose.kit.a(instamartToolTipUrlsH.f57095a, 240.0f, 157.06807f);
                    } else if (i3 == 2) {
                        aVar = new in.swiggy.android.widget.instamart.tooltip.compose.kit.a(instamartToolTipUrlsH.b, 240.0f, 157.06807f);
                    } else if (i3 == 3) {
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar = k2VarK.f53782d.f72727k;
                        if (rVar != null) {
                            bVar = new in.swiggy.android.widget.instamart.tooltip.compose.kit.b(instamartToolTipUrlsH.f57096c, rVar.b, rVar.f72686c);
                            aVar = bVar;
                        } else {
                            aVar = null;
                        }
                    } else if (i3 == 4) {
                        float f4 = view.getResources().getConfiguration().screenWidthDp * 0.8f;
                        bVar = new in.swiggy.android.widget.instamart.tooltip.compose.kit.a(instamartToolTipUrlsH.f57097d, f4, f4 / 3.8502f);
                        aVar = bVar;
                    } else if (i3 == 5 && (z0VarB2 = a1Var.b(iFeatureFlags)) != null) {
                        String str = instamartToolTipUrlsH.f57100g;
                        String str2 = instamartToolTipUrlsH.f57101h;
                        String str3 = z0VarB2.b;
                        Integer numV4 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB2.f54476d);
                        if (numV4 != null) {
                            int iIntValue = numV4.intValue();
                            Integer numV5 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB2.f54477e);
                            if (numV5 != null) {
                                int iIntValue2 = numV5.intValue();
                                Integer numV6 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB2.f54478f);
                                if (numV6 != null) {
                                    aVar = new in.swiggy.android.widget.instamart.tooltip.compose.kit.c(str, str2, str3, iIntValue, iIntValue2, numV6.intValue());
                                } else {
                                    aVar = null;
                                }
                            } else {
                                aVar = null;
                            }
                        } else {
                            aVar = null;
                        }
                    } else {
                        aVar = null;
                    }
                    if (aVar != null) {
                        androidx.compose.ui.geometry.c cVarA2 = i2Var.a();
                        ToolTipType toolTipType2 = ToolTipType.SWITCH;
                        if (toolTipType == toolTipType2) {
                            float f5 = 5.0f * view.getResources().getDisplayMetrics().density;
                            cVarA2 = new androidx.compose.ui.geometry.c(cVarA2.f6993a - f5, cVarA2.b - f5, cVarA2.f6994c + f5, cVarA2.f6995d + f5);
                        }
                        int i4 = iArr[toolTipType.ordinal()];
                        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (i4 == 1 || i4 == 2) {
                            f2 = view.getResources().getDisplayMetrics().density;
                            f3 = 4.0f;
                        } else {
                            if (i4 == 3 || i4 == 4) {
                                fMin = Math.min(24.0f * view.getResources().getDisplayMetrics().density, Math.min((cVarA2.f6994c - cVarA2.f6993a) / 2.0f, (cVarA2.f6995d - cVarA2.b) / 2.0f));
                            } else if (i4 != 5) {
                                fMin = 0.0f;
                            } else {
                                f2 = view.getResources().getDisplayMetrics().density;
                                f3 = 10.0f;
                            }
                            z1Var.f53940i = toolTipType;
                            linkedHashMap.clear();
                            in.swiggy.android.widget.tooltip.compose.kit.a aVar2 = new in.swiggy.android.widget.tooltip.compose.kit.a(cVarA2, fMin);
                            cVar = in.swiggy.android.widget.tooltip.compose.kit.b.f78919a;
                            if (toolTipType == toolTipType2 && (z0VarB = a1Var.b(iFeatureFlags)) != null) {
                                numV = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54476d);
                                numV2 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54477e);
                                numV3 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54478f);
                                if (numV != null && numV2 != null && numV3 != null) {
                                    cVar = new in.swiggy.android.widget.tooltip.compose.kit.c(androidx.compose.ui.graphics.i0.b(numV.intValue()), androidx.compose.ui.graphics.i0.b(numV2.intValue()), androidx.compose.ui.graphics.i0.b(numV3.intValue()));
                                }
                            }
                            if (toolTipType != toolTipType2) {
                                f6 = 30.0f;
                            }
                            q0Var.l(null, new in.swiggy.android.widget.tooltip.compose.kit.e(aVar2, aVar, f6, cVar));
                            z1Var.c(toolTipType, false);
                            if (toolTipType == toolTipType2) {
                                strK = k2VarK.f53780a;
                                if (strK == null) {
                                    strK = i2Var.f53757a.k();
                                }
                                z1Var.f53941j = strK;
                                z1Var.b.f69854a.a(new in.swiggy.android.widget.compose.kit.x1(strK, true));
                            }
                        }
                        fMin = f3 * f2;
                        z1Var.f53940i = toolTipType;
                        linkedHashMap.clear();
                        in.swiggy.android.widget.tooltip.compose.kit.a aVar3 = new in.swiggy.android.widget.tooltip.compose.kit.a(cVarA2, fMin);
                        cVar = in.swiggy.android.widget.tooltip.compose.kit.b.f78919a;
                        if (toolTipType == toolTipType2) {
                            numV = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54476d);
                            numV2 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54477e);
                            numV3 = in.swiggy.android.dish.dishviewmodels.s.V(z0VarB.f54478f);
                            if (numV != null) {
                                cVar = new in.swiggy.android.widget.tooltip.compose.kit.c(androidx.compose.ui.graphics.i0.b(numV.intValue()), androidx.compose.ui.graphics.i0.b(numV2.intValue()), androidx.compose.ui.graphics.i0.b(numV3.intValue()));
                            }
                        }
                        if (toolTipType != toolTipType2) {
                            f6 = 30.0f;
                        }
                        q0Var.l(null, new in.swiggy.android.widget.tooltip.compose.kit.e(aVar3, aVar, f6, cVar));
                        z1Var.c(toolTipType, false);
                        if (toolTipType == toolTipType2) {
                            strK = k2VarK.f53780a;
                            if (strK == null) {
                                strK = i2Var.f53757a.k();
                            }
                            z1Var.f53941j = strK;
                            z1Var.b.f69854a.a(new in.swiggy.android.widget.compose.kit.x1(strK, true));
                        }
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
