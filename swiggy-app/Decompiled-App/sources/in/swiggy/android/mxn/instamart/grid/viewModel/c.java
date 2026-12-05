package in.swiggy.android.mxn.instamart.grid.viewModel;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.Build;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.instamart_tooltip_kit.d;
import in.swiggy.android.instamart_tooltip_kit.m0;
import in.swiggy.android.instamart_tooltip_kit.n;
import in.swiggy.android.instamart_tooltip_kit.o1;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.mndutils.datamodel.ToolTipClassification;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.MaxsaverrTooltipConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f59821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f59823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f59824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d0 f59825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ToolTipTargetData f59826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f59827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f59828m;
    public final ObservableField n;
    public final ObservableField o;
    public LabelViewAttributes p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public boolean s;

    public c(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, k kVar, in.swiggy.android.mvvm.services.k kVar2) {
        cVar.getClass();
        aVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        this.f59819d = cVar;
        this.f59820e = aVar;
        this.f59821f = kVar;
        this.f59822g = kVar2;
        this.f59827l = new ObservableField();
        this.f59828m = new ObservableField();
        this.n = new ObservableField();
        this.o = new ObservableField(Boolean.TRUE);
        Boolean bool = Boolean.FALSE;
        this.q = new MutableLiveData(bool);
        this.r = new MutableLiveData(bool);
    }

    public final LabelViewAttributes R3() {
        return this.p;
    }

    public final MutableLiveData S3() {
        return this.q;
    }

    public final MutableLiveData T3() {
        return this.r;
    }

    public final ArrayList U3() {
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        BusinessLine businessLine = BusinessLine.Instamart;
        ToolTipTargetData toolTipTargetData = this.f59826k;
        ArrayList arrayList = null;
        ArrayList arrayList2 = toolTipTargetData != null ? toolTipTargetData.f57111h : null;
        Map<String, String> extraData = (toolTipTargetData == null || (analyticsData2 = toolTipTargetData.f57110g) == null) ? null : analyticsData2.getExtraData();
        ToolTipTargetData toolTipTargetData2 = this.f59826k;
        String screenName = (toolTipTargetData2 == null || (analyticsData = toolTipTargetData2.f57110g) == null) ? null : analyticsData.getScreenName();
        businessLine.getClass();
        if (businessLine == BusinessLine.Instamart && extraData != null) {
            HashMap mapR = a1.r(extraData);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayList = new ArrayList();
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayList.add(mapR);
        }
        return arrayList;
    }

    public final boolean V3(LabelViewAttributes labelViewAttributes) {
        int i2;
        int i3;
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f59819d;
        int iD = bVar.b.d();
        int iC = bVar.b.c();
        if (Build.VERSION.SDK_INT >= 35) {
            in.swiggy.android.mvvm.services.k kVar = this.f59822g;
            iC = kVar.e() + kVar.p() + iC;
        }
        return labelViewAttributes != null && (i2 = labelViewAttributes.f57102a) > 0 && (i3 = labelViewAttributes.b) > 0 && labelViewAttributes.f57103c > 0 && labelViewAttributes.f57104d > 0 && i2 < iD && i3 < iC;
    }

    public final void W3() {
        AnalyticsData analyticsData;
        try {
            ToolTipTargetData toolTipTargetData = this.f59826k;
            if (toolTipTargetData == null || (analyticsData = toolTipTargetData.f57110g) == null) {
                return;
            }
            in.swiggy.android.analytics.interfaces.a aVar = this.f59820e;
            String screenName = analyticsData.getScreenName();
            String clickObjectName = analyticsData.getClickObjectName();
            String value = analyticsData.getValue();
            String context = analyticsData.getContext();
            if (context == null) {
                context = "-";
            }
            Map<String, String> extraData = analyticsData.getExtraData();
            in.swiggy.android.tejas.commons.utils.a.a().c(U3());
            aVar.d(aVar.s(screenName, clickObjectName, value, 9999, context, extraData));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void X3(ToolTipTargetData toolTipTargetData) {
        this.f59826k = toolTipTargetData;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0161  */
    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ToolTipTargetData toolTipTargetData;
        ToolTipType toolTipType;
        LabelViewAttributes labelViewAttributes;
        Object obj;
        AnalyticsData analyticsData;
        ToolTipType toolTipType2;
        ToolTipConfig toolTipConfig;
        float fS;
        CornerRadius cornerRadius;
        CornerRadius cornerRadius2;
        boolean z;
        Object nVar;
        Function0 function0;
        Function0 function1;
        ToolTipTargetData toolTipTargetData2 = this.f59826k;
        MutableLiveData mutableLiveData = this.q;
        int i2 = 1;
        if (toolTipTargetData2 == null || toolTipTargetData2.f57107d == null) {
            toolTipTargetData = this.f59826k;
            if (toolTipTargetData != null) {
                toolTipType = toolTipTargetData.f57105a;
            } else {
                toolTipType = null;
            }
            if (toolTipType == ToolTipType.SWITCH) {
                this.s = true;
            }
            mutableLiveData.postValue(Boolean.TRUE);
        } else {
            Function0 function2 = toolTipTargetData2.f57108e;
            if (!V3(function2 != null ? (LabelViewAttributes) function2.invoke() : null)) {
                toolTipTargetData = this.f59826k;
                if (toolTipTargetData != null) {
                    toolTipType = toolTipTargetData.f57105a;
                } else {
                    toolTipType = null;
                }
                if (toolTipType == ToolTipType.SWITCH) {
                    this.s = true;
                }
                mutableLiveData.postValue(Boolean.TRUE);
            }
        }
        Boolean bool = Boolean.TRUE;
        this.b.postValue(new l(bool));
        if (this.s) {
            return;
        }
        ToolTipTargetData toolTipTargetData3 = this.f59826k;
        int i3 = 0;
        if (toolTipTargetData3 == null || (function1 = toolTipTargetData3.f57108e) == null || (labelViewAttributes = (LabelViewAttributes) function1.invoke()) == null) {
            labelViewAttributes = new LabelViewAttributes(0, 0, 0, 0);
        }
        this.p = V3(labelViewAttributes) ? labelViewAttributes : null;
        ToolTipTargetData toolTipTargetData4 = this.f59826k;
        ToolTipConfig toolTipConfig2 = toolTipTargetData4 != null ? toolTipTargetData4.f57107d : null;
        boolean f84124d = toolTipConfig2 != null ? toolTipConfig2.getF84076d() : false;
        int i4 = 3;
        if (V3(labelViewAttributes)) {
            in.swiggy.android.mvvm.services.k kVar = this.f59822g;
            if (f84124d) {
                ToolTipTargetData toolTipTargetData5 = this.f59826k;
                ToolTipType toolTipType3 = toolTipTargetData5 != null ? toolTipTargetData5.f57105a : null;
                int i5 = toolTipType3 == null ? -1 : b.f59818a[toolTipType3.ordinal()];
                if (i5 == 1 || i5 == 2 || i5 == 3 || i5 == 4) {
                    fS = kVar.s(g.dimen_8dp);
                } else {
                    fS = i5 != 5 ? kVar.s(g.dimen_24dp) : kVar.s(g.dimen_4dp);
                }
            } else {
                fS = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if (toolTipConfig2 == null || (cornerRadius = toolTipConfig2.getW()) == null || !cornerRadius.a()) {
                cornerRadius = null;
            }
            float f2 = labelViewAttributes.f57102a;
            float f3 = labelViewAttributes.b;
            obj = null;
            int i6 = labelViewAttributes.f57103c;
            float f4 = i6;
            int i7 = labelViewAttributes.f57104d;
            float f5 = i7;
            if (cornerRadius != null) {
                cornerRadius2 = cornerRadius;
            } else if (f84124d) {
                float fMin = Math.min(fS, Math.min(i6, i7) / 2.0f);
                cornerRadius = new CornerRadius(Float.valueOf(fMin), Float.valueOf(fMin), Float.valueOf(fMin), Float.valueOf(fMin));
                cornerRadius2 = cornerRadius;
            } else {
                cornerRadius2 = null;
            }
            int iA = kVar.a(f.darker_dialog_bg_color);
            ToolTipTargetData toolTipTargetData6 = this.f59826k;
            boolean zE = Intrinsics.e(toolTipTargetData6 != null ? Boolean.valueOf(toolTipTargetData6.f57112i) : null, bool);
            ToolTipTargetData toolTipTargetData7 = this.f59826k;
            in.swiggy.dls.im.componentkit.items.tooltip.a aVar = new in.swiggy.dls.im.componentkit.items.tooltip.a(f2, f3, f4, f5, cornerRadius2, iA, 0.8f, zE, (toolTipTargetData7 == null || (function0 = toolTipTargetData7.f57109f) == null) ? null : (RectF) function0.invoke());
            ToolTipTargetData toolTipTargetData8 = this.f59826k;
            ToolTipConfig toolTipConfig3 = toolTipTargetData8 != null ? toolTipTargetData8.f57107d : null;
            if (toolTipConfig3 != null) {
                this.f59828m.f(toolTipConfig3);
                ToolTipTargetData toolTipTargetData9 = this.f59826k;
                if ((toolTipTargetData9 != null ? toolTipTargetData9.f57105a : null) == ToolTipType.MENU_DYNAMIC_FILTER) {
                    z = false;
                } else {
                    if ((toolTipTargetData9 != null ? toolTipTargetData9.f57105a : null) != ToolTipType.SWITCH) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                this.o.f(Boolean.valueOf(z));
                ToolTipTargetData toolTipTargetData10 = this.f59826k;
                ToolTipType toolTipType4 = toolTipTargetData10 != null ? toolTipTargetData10.f57105a : null;
                switch (toolTipType4 == null ? -1 : b.f59818a[toolTipType4.ordinal()]) {
                    case 3:
                        nVar = new n(i2);
                        break;
                    case 4:
                        nVar = new n(i2);
                        break;
                    case 5:
                        nVar = new in.swiggy.android.instamart_tooltip_kit.b(i2);
                        break;
                    case 6:
                        nVar = new in.swiggy.android.instamart_tooltip_kit.b(2);
                        break;
                    case 7:
                        nVar = new in.swiggy.android.instamart_tooltip_kit.b(i3);
                        break;
                    case 8:
                        m0 m0Var = new m0();
                        m0Var.b = new a(this, 0);
                        nVar = m0Var;
                        break;
                    case 9:
                        nVar = new in.swiggy.android.instamart_tooltip_kit.b(4);
                        break;
                    case 10:
                        nVar = new in.swiggy.android.instamart_tooltip_kit.b(i4);
                        break;
                    case 11:
                    case 12:
                        d0 d0Var = this.f59825j;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        d dVar = new d(d0Var.b());
                        dVar.f54327c = new a(this, 1);
                        nVar = dVar;
                        break;
                        break;
                    default:
                        nVar = new n(i3);
                        break;
                }
                this.n.f(nVar);
                aVar.f84134a += toolTipConfig3.getF84077e().left;
                aVar.b += toolTipConfig3.getF84077e().top;
                aVar.f84135c = (toolTipConfig3.getF84077e().right - toolTipConfig3.getF84077e().left) + aVar.f84135c;
                aVar.f84136d = (toolTipConfig3.getF84077e().bottom - toolTipConfig3.getF84077e().top) + aVar.f84136d;
            }
            this.f59827l.f(aVar);
        } else {
            obj = null;
            ToolTipTargetData toolTipTargetData11 = this.f59826k;
            if ((toolTipTargetData11 != null ? toolTipTargetData11.f57105a : null) == ToolTipType.SWITCH) {
                this.s = true;
            }
            mutableLiveData.postValue(bool);
        }
        if (this.s) {
            return;
        }
        ToolTipTargetData toolTipTargetData12 = this.f59826k;
        if (toolTipTargetData12 != null && (toolTipConfig = toolTipTargetData12.f57107d) != null && (toolTipConfig instanceof MaxsaverrTooltipConfig)) {
            ?? r4 = obj;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r4, r4, new TooltipHighlightFragmentViewModel$listenForMaxSaverUnlockUpdate$1$1(this, toolTipConfig, r4), 3);
        }
        ToolTipTargetData toolTipTargetData13 = this.f59826k;
        if (toolTipTargetData13 != null && (toolTipType2 = toolTipTargetData13.f57105a) != null && toolTipType2 != ToolTipType.TOING_PRICE_COMPARISON_DISH_FIRST) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            dagger.a aVar2 = this.f59823h;
            if (aVar2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            SharedPreferences sharedPreferences = (SharedPreferences) obj2;
            ToolTipTargetData toolTipTargetData14 = this.f59826k;
            String str = toolTipTargetData14 != null ? toolTipTargetData14.b : null;
            u.f54443c.put(ToolTipClassification.INSTAMART, Boolean.FALSE);
            o1.d(toolTipType2, sharedPreferences, str);
        }
        ToolTipTargetData toolTipTargetData15 = this.f59826k;
        if (toolTipTargetData15 == null || (analyticsData = toolTipTargetData15.f57110g) == null) {
            return;
        }
        String screenName = analyticsData.getScreenName();
        String impressionObjectName = analyticsData.getImpressionObjectName();
        String value = analyticsData.getValue();
        String context = analyticsData.getContext();
        if (context == null) {
            context = "-";
        }
        String str2 = context;
        Map<String, String> extraData = analyticsData.getExtraData();
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f59820e;
        aVar3.a(aVar3.s(screenName, impressionObjectName, value, 9999, str2, extraData));
    }
}
