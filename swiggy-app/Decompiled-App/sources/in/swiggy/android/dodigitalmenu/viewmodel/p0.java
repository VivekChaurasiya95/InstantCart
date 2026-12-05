package in.swiggy.android.dodigitalmenu.viewmodel;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperData;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.ParentType;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.StrokeConfig;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.GradientType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.dodigitalmenu.manager.observer.a {

    @NotNull
    public static final o0 Companion = new o0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CategoryParentTypeMapperEntity f46467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f46470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f46471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f46473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f f46474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b f46475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AnalyticsData f46476m;
    public Map n;
    public final LinkedHashSet o;
    public String p;
    public String q;
    public String r;
    public String s;

    public p0(CategoryParentTypeMapperEntity categoryParentTypeMapperEntity, String str, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mndutils.interfaces.p pVar, in.swiggy.android.analytics.interfaces.a aVar) {
        categoryParentTypeMapperEntity.getClass();
        str.getClass();
        businessLine.getClass();
        cVar.getClass();
        pVar.getClass();
        aVar.getClass();
        this.f46467d = categoryParentTypeMapperEntity;
        this.f46468e = str;
        this.f46469f = cVar;
        this.f46470g = jVar;
        this.f46471h = iVar;
        this.f46472i = aVar;
        this.n = kotlin.collections.p0.c();
        this.o = new LinkedHashSet();
        in.swiggy.android.dodigitalmenu.manager.j.a(this);
    }

    public final AnalyticsData R3(in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar) {
        Object next;
        AnalyticsData analytics;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar2 = this.f46475l;
        if (bVar2 != null && (Intrinsics.e(bVar.f83207a, bVar2.f83207a) || kotlin.text.x.q(bVar.b, bVar2.b, true))) {
            return this.f46476m;
        }
        String str = bVar.f83207a;
        List<ParentType> parentTypes = this.f46467d.getData().getParentTypes();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = parentTypes.iterator();
        while (it.hasNext()) {
            kotlin.collections.f0.u(((ParentType) it.next()).getCategories(), arrayList);
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.e(((CategoryItem) next).getId(), str));
        CategoryItem categoryItem = (CategoryItem) next;
        if (categoryItem == null || (analytics = categoryItem.getAnalytics()) == null) {
            return null;
        }
        return analytics;
    }

    public final in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f S3() {
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c cVar;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.e eVar;
        GradientType gradientType;
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(this.f46471h, in.swiggy.dls.dodigitalmenu.b.ic_dm_default_dish, false, null, false, 30);
        final int i2 = 0;
        Function1 function1 = new Function1(this) { // from class: in.swiggy.android.dodigitalmenu.viewmodel.n0
            public final /* synthetic */ p0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                p0 p0Var = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj;
                        bVar.getClass();
                        in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
                        String str = bVar.f83207a;
                        in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.e(str));
                        AnalyticsData analyticsDataR3 = p0Var.R3(bVar);
                        if (analyticsDataR3 != null) {
                            try {
                                String strT3 = p0Var.T3(analyticsDataR3.getContext());
                                in.swiggy.android.analytics.interfaces.a aVar = p0Var.f46472i;
                                String screenName = analyticsDataR3.getScreenName();
                                if (screenName == null) {
                                    screenName = p0Var.f46468e;
                                }
                                String str2 = screenName;
                                String clickObjectName = analyticsDataR3.getClickObjectName();
                                if (clickObjectName == null && (clickObjectName = analyticsDataR3.getImpressionObjectName()) == null) {
                                    clickObjectName = "";
                                }
                                String str3 = clickObjectName;
                                String value = analyticsDataR3.getValue();
                                String str4 = value == null ? str : value;
                                Integer position = analyticsDataR3.getPosition();
                                p0Var.f46472i.d(aVar.f(position != null ? position.intValue() : 0, str2, str3, str4, strT3));
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.l("SideNavBarViewModel", e2);
                            }
                        }
                        break;
                    default:
                        List list = (List) obj;
                        list.getClass();
                        p0Var.U3(list);
                        break;
                }
                return Unit.f87273a;
            }
        };
        yf yfVar = new yf(27);
        final int i3 = 1;
        Function1 function2 = new Function1(this) { // from class: in.swiggy.android.dodigitalmenu.viewmodel.n0
            public final /* synthetic */ p0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                p0 p0Var = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj;
                        bVar.getClass();
                        in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
                        String str = bVar.f83207a;
                        in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.e(str));
                        AnalyticsData analyticsDataR3 = p0Var.R3(bVar);
                        if (analyticsDataR3 != null) {
                            try {
                                String strT3 = p0Var.T3(analyticsDataR3.getContext());
                                in.swiggy.android.analytics.interfaces.a aVar = p0Var.f46472i;
                                String screenName = analyticsDataR3.getScreenName();
                                if (screenName == null) {
                                    screenName = p0Var.f46468e;
                                }
                                String str2 = screenName;
                                String clickObjectName = analyticsDataR3.getClickObjectName();
                                if (clickObjectName == null && (clickObjectName = analyticsDataR3.getImpressionObjectName()) == null) {
                                    clickObjectName = "";
                                }
                                String str3 = clickObjectName;
                                String value = analyticsDataR3.getValue();
                                String str4 = value == null ? str : value;
                                Integer position = analyticsDataR3.getPosition();
                                p0Var.f46472i.d(aVar.f(position != null ? position.intValue() : 0, str2, str3, str4, strT3));
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.l("SideNavBarViewModel", e2);
                            }
                        }
                        break;
                    default:
                        List list = (List) obj;
                        list.getClass();
                        p0Var.U3(list);
                        break;
                }
                return Unit.f87273a;
            }
        };
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = this.f46467d;
        categoryParentTypeMapperEntity.getClass();
        this.f46469f.getClass();
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f46470g;
        jVar.getClass();
        CategoryParentTypeMapperData data = categoryParentTypeMapperEntity.getData();
        List<ParentType> parentTypes = data.getParentTypes();
        int i4 = 10;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(parentTypes, 10));
        Iterator<T> it = parentTypes.iterator();
        while (true) {
            cVar = null;
            if (!it.hasNext()) {
                break;
            }
            ParentType parentType = (ParentType) it.next();
            String id = parentType.getId();
            String info = parentType.getParentName().getInfo();
            List<CategoryItem> categories = parentType.getCategories();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(categories, i4));
            for (CategoryItem categoryItem : categories) {
                String id2 = categoryItem.getId();
                String info2 = categoryItem.getName().getInfo();
                String imageUrl = categoryItem.getImageUrl();
                CTA cta = categoryItem.getCta();
                arrayList2.add(new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b(id2, info2, imageUrl, null, cta != null ? new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.a(cta.getLink()) : null, 40));
            }
            arrayList.add(new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d(id, info, arrayList2));
            i4 = 10;
        }
        StrokeConfig selectedStrokeConfig = data.getSelectedStrokeConfig();
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g gVar = selectedStrokeConfig != null ? new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g(selectedStrokeConfig.getStrokeDefaultColor(), selectedStrokeConfig.getStrokeProgressColor(), Float.valueOf(selectedStrokeConfig.getStrokeWidth())) : null;
        StrokeConfig unselectedStrokeConfig = data.getUnselectedStrokeConfig();
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g gVar2 = unselectedStrokeConfig != null ? new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g(unselectedStrokeConfig.getStrokeDefaultColor(), unselectedStrokeConfig.getStrokeProgressColor(), Float.valueOf(unselectedStrokeConfig.getStrokeWidth())) : null;
        ContainerStyleV2 containerStyle = data.getContainerStyle();
        if (containerStyle != null) {
            GradientStyle gradientStyle = containerStyle.getGradientStyle();
            if (gradientStyle != null) {
                List colors = gradientStyle.getColors();
                int angle = gradientStyle.getAngle();
                int type = gradientStyle.getType();
                if (type == com.swiggy.gandalf.widgets.v2.GradientType.GRADIENT_TYPE_OVERALL.INSTANCE.f26736a) {
                    gradientType = GradientType.GRADIENT_TYPE_OVERALL;
                } else if (type == com.swiggy.gandalf.widgets.v2.GradientType.GRADIENT_TYPE_TOP.INSTANCE.f26736a) {
                    gradientType = GradientType.GRADIENT_TYPE_TOP;
                } else {
                    gradientType = type == com.swiggy.gandalf.widgets.v2.GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.f26736a ? GradientType.GRADIENT_TYPE_BOTTOM : GradientType.GRADIENT_TYPE_INVALID;
                }
                cVar = new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c(colors, angle, gradientType);
            }
            eVar = new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.e(cVar);
        } else {
            eVar = null;
        }
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVarV3 = V3(new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f(arrayList, gVar, gVar2, eVar, jVar, gVarC, function1, yfVar, function2));
        this.f46474k = fVarV3;
        return fVarV3;
    }

    public final String T3(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = StringsKt.T(str) ? new JSONObject() : new JSONObject(str);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("SideNavBarViewModel", e2);
                return str == null ? "{}" : str;
            }
        }
        String str2 = this.p;
        if (str2 != null) {
            jSONObject.put("table_id", str2);
        }
        String str3 = this.q;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("table_no", str3);
        String str5 = this.r;
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("pin", str5);
        String str6 = this.s;
        if (str6 != null) {
            str4 = str6;
        }
        jSONObject.put("parentOrderId", str4);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final void U3(List list) {
        int iIntValue = 0;
        for (Object obj : list) {
            int i2 = iIntValue + 1;
            if (iIntValue < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj;
            String str = bVar.f83207a;
            LinkedHashSet linkedHashSet = this.o;
            if (!linkedHashSet.contains(str)) {
                linkedHashSet.add(str);
                AnalyticsData analyticsDataR3 = R3(bVar);
                if (analyticsDataR3 != null) {
                    try {
                        String strT3 = T3(analyticsDataR3.getContext());
                        in.swiggy.android.analytics.interfaces.a aVar = this.f46472i;
                        String screenName = analyticsDataR3.getScreenName();
                        String impressionObjectName = analyticsDataR3.getImpressionObjectName();
                        String value = analyticsDataR3.getValue();
                        String str2 = value == null ? str : value;
                        Integer position = analyticsDataR3.getPosition();
                        if (position != null) {
                            iIntValue = position.intValue();
                        }
                        this.f46472i.a(aVar.f(iIntValue, screenName, impressionObjectName, str2, strT3));
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("SideNavBarViewModel", e2);
                    }
                }
            }
            iIntValue = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8 A[LOOP:2: B:30:0x009a->B:35:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6 A[SYNTHETIC] */
    public final in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f V3(in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVar) {
        int i2;
        Iterator it;
        int i3;
        int i4;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar = this.f46475l;
        if (bVar == null) {
            return fVar;
        }
        List<in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d> list = fVar.f83216a;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
        for (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d dVarA : list) {
            List list2 = dVarA.f83214c;
            Iterator it2 = list2.iterator();
            int i5 = 0;
            while (true) {
                i2 = -1;
                if (!it2.hasNext()) {
                    i5 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) it2.next()).f83207a, bVar.f83207a)) {
                    break;
                }
                i5++;
            }
            if (i5 >= 0) {
                ArrayList arrayList2 = new ArrayList(list2);
                ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) list2.get(i5)).getClass();
                arrayList2.set(i5, in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b.a(bVar));
                dVarA = in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d.a(dVarA, arrayList2);
            } else {
                List list3 = list2;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    it = list2.iterator();
                    i3 = 0;
                    while (it.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) it.next()).f83207a, this.n.get(dVarA.f83213a))) {
                            i2 = i3;
                            break;
                        }
                        i3++;
                    }
                    if (i2 >= 0) {
                        i4 = i2 + 1;
                    } else {
                        i4 = 0;
                    }
                    ArrayList arrayList3 = new ArrayList(list2);
                    arrayList3.add(kotlin.ranges.r.d(i4, 0, arrayList3.size()), in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b.a(bVar));
                    dVarA = in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d.a(dVarA, arrayList3);
                } else {
                    Iterator it3 = list3.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            it = list2.iterator();
                            i3 = 0;
                            while (it.hasNext()) {
                                if (Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) it.next()).f83207a, this.n.get(dVarA.f83213a))) {
                                    i2 = i3;
                                    break;
                                }
                                i3++;
                            }
                            if (i2 >= 0) {
                                i4 = i2 + 1;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList4 = new ArrayList(list2);
                            arrayList4.add(kotlin.ranges.r.d(i4, 0, arrayList4.size()), in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b.a(bVar));
                            dVarA = in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d.a(dVarA, arrayList4);
                        } else if (kotlin.text.x.q(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) it3.next()).b, bVar.b, true)) {
                        }
                    }
                }
            }
            arrayList.add(dVarA);
        }
        return in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f.a(fVar, arrayList);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        in.swiggy.android.dodigitalmenu.manager.j.b.remove(this);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    @Override // in.swiggy.android.dodigitalmenu.manager.observer.a
    public final void x2(in.swiggy.android.widget.grid.rxcards.view.di.b bVar) {
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVar;
        Object obj;
        Object next;
        Object next2;
        if (!(bVar instanceof in.swiggy.android.dodigitalmenu.manager.b) || (fVar = this.f46474k) == null) {
            return;
        }
        List list = fVar.f83216a;
        String str = ((in.swiggy.android.dodigitalmenu.manager.b) bVar).b;
        str.getClass();
        Iterator it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d) next).f83213a, str));
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d dVar = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d) next;
        List list2 = dVar != null ? dVar.f83214c : null;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        this.f46473j = list2;
        if (!list2.isEmpty()) {
            String str2 = (String) this.n.get(str);
            List list3 = list2;
            Iterator it2 = list3.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) next2).f83207a, str2));
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar2 = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) next2;
            if (bVar2 == null) {
                in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar3 = this.f46475l;
                if (bVar3 != null) {
                    for (Object obj2 : list3) {
                        if (Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj2).f83207a, bVar3.f83207a)) {
                            obj = obj2;
                            break;
                        }
                    }
                    bVar2 = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj;
                    if (bVar2 == null) {
                        bVar2 = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) CollectionsKt.U(list2);
                    }
                } else {
                    bVar2 = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) CollectionsKt.U(list2);
                }
            }
            fVar.f83221g.invoke(bVar2);
        }
        if (dVar != null) {
            Iterator it3 = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d) it3.next()).f83213a, str)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 >= 0) {
                fVar.f83222h.invoke(Integer.valueOf(i2), dVar);
            }
        }
    }
}
