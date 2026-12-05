package in.swiggy.android.mndutils.tooltip;

import android.content.SharedPreferences;
import android.view.View;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commonsui.model.e;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.tooltip.DineCashTooltipConfig;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.mndutils.tooltip.DineCashTooltipHelper$startIdleTimer$1", f = "DineCashTooltipHelper.kt", l = {64, 65}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineCashTooltipHelper$startIdleTimer$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57455a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f57456c;

    /* JADX INFO: renamed from: in.swiggy.android.mndutils.tooltip.DineCashTooltipHelper$startIdleTimer$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.mndutils.tooltip.DineCashTooltipHelper$startIdleTimer$1$1", f = "DineCashTooltipHelper.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f57457a;
        public final /* synthetic */ Function0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, Function0 function0, d dVar) {
            super(2, dVar);
            this.f57457a = bVar;
            this.b = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f57457a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0217  */
        /* JADX WARN: Code duplicated, block: B:101:0x0219  */
        /* JADX WARN: Code duplicated, block: B:64:0x010f  */
        /* JADX WARN: Code duplicated, block: B:66:0x011e  */
        /* JADX WARN: Code duplicated, block: B:67:0x0134  */
        /* JADX WARN: Code duplicated, block: B:70:0x0163  */
        /* JADX WARN: Code duplicated, block: B:73:0x016a A[Catch: Exception -> 0x0183, TRY_LEAVE, TryCatch #1 {Exception -> 0x0183, blocks: (B:71:0x0164, B:73:0x016a), top: B:111:0x0164 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x0183  */
        /* JADX WARN: Code duplicated, block: B:80:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:88:0x01d6  */
        /* JADX WARN: Code duplicated, block: B:92:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:94:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:97:0x0206  */
        /* JADX WARN: Instruction removed from duplicated block: B:101:0x0219, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DynamicTooltipV2Entity dynamicTooltipV2Entity;
            float f2;
            CornerRadius cornerRadius;
            String thumbnailImage;
            DynamicTooltipV2Entity dynamicTooltipV2Entity2;
            in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a frequencyCapping;
            String str;
            AnalyticsData analytics;
            AnalyticsData analyticsData;
            in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a frequencyCapping2;
            boolean z;
            String strB;
            FrequencyCapping frequencyCappingA;
            boolean z2;
            String strB2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            b bVar = this.f57457a;
            boolean z3 = bVar.o;
            Function0 function0 = bVar.n;
            if (((Boolean) function0.invoke()).booleanValue()) {
                return Unit.f87273a;
            }
            View view = (View) this.b.invoke();
            if (view == null) {
                return Unit.f87273a;
            }
            if (!view.isAttachedToWindow()) {
                return Unit.f87273a;
            }
            if (z3 && !view.hasWindowFocus()) {
                return Unit.f87273a;
            }
            if (view.isAttachedToWindow() && view.isShown()) {
                int i2 = view.getResources().getDisplayMetrics().heightPixels;
                int i3 = i2 / 4;
                int i4 = i2 - i3;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i5 = iArr[1];
                int height = view.getHeight() + i5;
                if (i5 >= i3 && height <= i4) {
                    if (!((Boolean) bVar.f57469l.invoke(view)).booleanValue()) {
                        return Unit.f87273a;
                    }
                    bVar.f57470m.invoke();
                    SharedPreferences sharedPreferences = bVar.f57462e;
                    ToolTipType toolTipType = bVar.f57468k;
                    if (!((Boolean) function0.invoke()).booleanValue() && view.isAttachedToWindow() && ((!z3 || view.hasWindowFocus()) && (dynamicTooltipV2Entity = (DynamicTooltipV2Entity) bVar.f57459a.invoke()) != null && (dynamicTooltipV2Entity.getTitle() != null || dynamicTooltipV2Entity.getDescription() != null))) {
                        in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a frequencyCapping3 = dynamicTooltipV2Entity.getFrequencyCapping();
                        if (frequencyCapping3 == null) {
                            float f3 = bVar.f57460c;
                            float f4 = bVar.f57461d;
                            boolean z4 = bVar.f57466i;
                            f2 = bVar.f57467j;
                            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                cornerRadius = new CornerRadius(Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2));
                            } else {
                                cornerRadius = null;
                            }
                            DoTextInfoV2 doTextInfoV2C = g0.c(dynamicTooltipV2Entity.getTitle());
                            DoTextInfoV2 doTextInfoV2C2 = g0.c(dynamicTooltipV2Entity.getDescription());
                            thumbnailImage = dynamicTooltipV2Entity.getThumbnailImage();
                            in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(bVar.f57463f, bVar.f57464g, null, null, false, false, 1022);
                            if (thumbnailImage == null) {
                                thumbnailImage = "";
                            }
                            try {
                                if (StringsKt.K(thumbnailImage, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                    dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
                                    try {
                                        thumbnailImage = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(thumbnailImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
                                }
                            } catch (Exception unused2) {
                            }
                            DineCashTooltipConfig dineCashTooltipConfig = new DineCashTooltipConfig(f3, f4, z4, cornerRadius, doTextInfoV2C, doTextInfoV2C2, aVarA.b(-1, -1, thumbnailImage));
                            e eVarQ = in.swiggy.android.dovoucher.di.a.q(view);
                            ToolTipType toolTipType2 = bVar.f57468k;
                            frequencyCapping = dynamicTooltipV2Entity2.getFrequencyCapping();
                            if (frequencyCapping != null || (strB2 = frequencyCapping.b()) == null) {
                                str = "";
                            } else {
                                str = strB2;
                            }
                            in.swiggy.android.instamart_widgets.pdp.infocard.d dVar = new in.swiggy.android.instamart_widgets.pdp.infocard.d(eVarQ, 24);
                            analytics = dynamicTooltipV2Entity2.getAnalytics();
                            if (analytics == null) {
                                analyticsData = new AnalyticsData(bVar.b, null, null, null, null, null, null, null, 254, null);
                            } else {
                                analyticsData = analytics;
                            }
                            ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType2, str, "", dineCashTooltipConfig, dVar, null, analyticsData, null, false, 416);
                            toolTipTargetData.e(view);
                            frequencyCapping2 = dynamicTooltipV2Entity2.getFrequencyCapping();
                            if (frequencyCapping2 == null) {
                                z = true;
                            } else {
                                LinkedHashSet linkedHashSet = a.f57458a;
                                strB = frequencyCapping2.b();
                                frequencyCappingA = frequencyCapping2.a();
                                if (frequencyCappingA == null && frequencyCappingA.getCappingEnabled()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                toolTipType.getClass();
                                strB.getClass();
                                sharedPreferences.getClass();
                                a.f57458a.add(toolTipType);
                                if (z2) {
                                    String str2 = toolTipType + "_" + strB;
                                    int i6 = sharedPreferences.getInt(str2, 0);
                                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                    z = true;
                                    editorEdit.putInt(str2, i6 + 1);
                                    editorEdit.apply();
                                } else {
                                    z = true;
                                }
                            }
                            bVar.f57465h.invoke(toolTipTargetData);
                            bVar.q = z;
                        } else {
                            LinkedHashSet linkedHashSet2 = a.f57458a;
                            String strB3 = frequencyCapping3.b();
                            int iC = frequencyCapping3.c();
                            FrequencyCapping frequencyCappingA2 = frequencyCapping3.a();
                            boolean z5 = frequencyCappingA2 != null && frequencyCappingA2.getCappingEnabled();
                            toolTipType.getClass();
                            strB3.getClass();
                            sharedPreferences.getClass();
                            if (!a.f57458a.contains(toolTipType)) {
                                if (z5) {
                                    if (sharedPreferences.getInt(toolTipType + "_" + strB3, 0) < iC) {
                                        float f5 = bVar.f57460c;
                                        float f6 = bVar.f57461d;
                                        boolean z6 = bVar.f57466i;
                                        f2 = bVar.f57467j;
                                        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                            cornerRadius = new CornerRadius(Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2));
                                        } else {
                                            cornerRadius = null;
                                        }
                                        DoTextInfoV2 doTextInfoV2C3 = g0.c(dynamicTooltipV2Entity.getTitle());
                                        DoTextInfoV2 doTextInfoV2C4 = g0.c(dynamicTooltipV2Entity.getDescription());
                                        thumbnailImage = dynamicTooltipV2Entity.getThumbnailImage();
                                        in.swiggy.android.commonsui.utils.dls.a aVarA2 = j.a(bVar.f57463f, bVar.f57464g, null, null, false, false, 1022);
                                        if (thumbnailImage == null) {
                                            thumbnailImage = "";
                                        }
                                        if (StringsKt.K(thumbnailImage, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                            dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
                                            thumbnailImage = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(thumbnailImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                        } else {
                                            dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
                                        }
                                        DineCashTooltipConfig dineCashTooltipConfig2 = new DineCashTooltipConfig(f5, f6, z6, cornerRadius, doTextInfoV2C3, doTextInfoV2C4, aVarA2.b(-1, -1, thumbnailImage));
                                        e eVarQ2 = in.swiggy.android.dovoucher.di.a.q(view);
                                        ToolTipType toolTipType3 = bVar.f57468k;
                                        frequencyCapping = dynamicTooltipV2Entity2.getFrequencyCapping();
                                        if (frequencyCapping != null) {
                                            str = "";
                                        } else {
                                            str = "";
                                        }
                                        in.swiggy.android.instamart_widgets.pdp.infocard.d dVar2 = new in.swiggy.android.instamart_widgets.pdp.infocard.d(eVarQ2, 24);
                                        analytics = dynamicTooltipV2Entity2.getAnalytics();
                                        if (analytics == null) {
                                            analyticsData = new AnalyticsData(bVar.b, null, null, null, null, null, null, null, 254, null);
                                        } else {
                                            analyticsData = analytics;
                                        }
                                        ToolTipTargetData toolTipTargetData2 = new ToolTipTargetData(toolTipType3, str, "", dineCashTooltipConfig2, dVar2, null, analyticsData, null, false, 416);
                                        toolTipTargetData2.e(view);
                                        frequencyCapping2 = dynamicTooltipV2Entity2.getFrequencyCapping();
                                        if (frequencyCapping2 == null) {
                                            z = true;
                                        } else {
                                            LinkedHashSet linkedHashSet3 = a.f57458a;
                                            strB = frequencyCapping2.b();
                                            frequencyCappingA = frequencyCapping2.a();
                                            if (frequencyCappingA == null) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            toolTipType.getClass();
                                            strB.getClass();
                                            sharedPreferences.getClass();
                                            a.f57458a.add(toolTipType);
                                            if (z2) {
                                                z = true;
                                            } else {
                                                String str3 = toolTipType + "_" + strB;
                                                int i7 = sharedPreferences.getInt(str3, 0);
                                                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                                                z = true;
                                                editorEdit2.putInt(str3, i7 + 1);
                                                editorEdit2.apply();
                                            }
                                        }
                                        bVar.f57465h.invoke(toolTipTargetData2);
                                        bVar.q = z;
                                    }
                                } else {
                                    float f7 = bVar.f57460c;
                                    float f8 = bVar.f57461d;
                                    boolean z7 = bVar.f57466i;
                                    f2 = bVar.f57467j;
                                    if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        cornerRadius = new CornerRadius(Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2));
                                    } else {
                                        cornerRadius = null;
                                    }
                                    DoTextInfoV2 doTextInfoV2C5 = g0.c(dynamicTooltipV2Entity.getTitle());
                                    DoTextInfoV2 doTextInfoV2C6 = g0.c(dynamicTooltipV2Entity.getDescription());
                                    thumbnailImage = dynamicTooltipV2Entity.getThumbnailImage();
                                    in.swiggy.android.commonsui.utils.dls.a aVarA3 = j.a(bVar.f57463f, bVar.f57464g, null, null, false, false, 1022);
                                    if (thumbnailImage == null) {
                                        thumbnailImage = "";
                                    }
                                    if (StringsKt.K(thumbnailImage, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                        dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
                                        thumbnailImage = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(thumbnailImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                    } else {
                                        dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
                                    }
                                    DineCashTooltipConfig dineCashTooltipConfig3 = new DineCashTooltipConfig(f7, f8, z7, cornerRadius, doTextInfoV2C5, doTextInfoV2C6, aVarA3.b(-1, -1, thumbnailImage));
                                    e eVarQ3 = in.swiggy.android.dovoucher.di.a.q(view);
                                    ToolTipType toolTipType4 = bVar.f57468k;
                                    frequencyCapping = dynamicTooltipV2Entity2.getFrequencyCapping();
                                    if (frequencyCapping != null) {
                                        str = "";
                                    } else {
                                        str = "";
                                    }
                                    in.swiggy.android.instamart_widgets.pdp.infocard.d dVar3 = new in.swiggy.android.instamart_widgets.pdp.infocard.d(eVarQ3, 24);
                                    analytics = dynamicTooltipV2Entity2.getAnalytics();
                                    if (analytics == null) {
                                        analyticsData = new AnalyticsData(bVar.b, null, null, null, null, null, null, null, 254, null);
                                    } else {
                                        analyticsData = analytics;
                                    }
                                    ToolTipTargetData toolTipTargetData3 = new ToolTipTargetData(toolTipType4, str, "", dineCashTooltipConfig3, dVar3, null, analyticsData, null, false, 416);
                                    toolTipTargetData3.e(view);
                                    frequencyCapping2 = dynamicTooltipV2Entity2.getFrequencyCapping();
                                    if (frequencyCapping2 == null) {
                                        z = true;
                                    } else {
                                        LinkedHashSet linkedHashSet4 = a.f57458a;
                                        strB = frequencyCapping2.b();
                                        frequencyCappingA = frequencyCapping2.a();
                                        if (frequencyCappingA == null) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        toolTipType.getClass();
                                        strB.getClass();
                                        sharedPreferences.getClass();
                                        a.f57458a.add(toolTipType);
                                        if (z2) {
                                            z = true;
                                        } else {
                                            String str4 = toolTipType + "_" + strB;
                                            int i8 = sharedPreferences.getInt(str4, 0);
                                            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                                            z = true;
                                            editorEdit3.putInt(str4, i8 + 1);
                                            editorEdit3.apply();
                                        }
                                    }
                                    bVar.f57465h.invoke(toolTipTargetData3);
                                    bVar.q = z;
                                }
                            }
                        }
                    }
                    return Unit.f87273a;
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineCashTooltipHelper$startIdleTimer$1(b bVar, Function0 function0, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f57456c = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DineCashTooltipHelper$startIdleTimer$1(this.b, this.f57456c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineCashTooltipHelper$startIdleTimer$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (kotlinx.coroutines.n.D(r7, r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57455a;
        if (i2 == 0) {
            l.b(obj);
            this.f57455a = 1;
            if (n.l(1500L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f57456c, null);
        this.f57455a = 2;
    }
}
