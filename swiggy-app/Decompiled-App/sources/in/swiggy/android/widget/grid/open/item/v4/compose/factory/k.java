package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.content.res.Resources;
import android.util.Log;
import com.google.common.collect.ImmutableSet;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.g2;
import in.swiggy.android.widget.compose.kit.h2;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.j2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements in.swiggy.android.widget.compose.kit.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f72548a;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.compose.factory.j f72549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f72550d;

    public k(ImmutableSet immutableSet, in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, in.swiggy.android.widget.compact.item.compose.factory.j jVar2, in.swiggy.android.imCart.y yVar) {
        immutableSet.getClass();
        yVar.getClass();
        this.f72548a = immutableSet;
        this.b = jVar;
        this.f72549c = jVar2;
        this.f72550d = yVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x0.b(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.commons.instamart.grid.models.a.class));
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0224 A[PHI: r20
  0x0224: PHI (r20v16 boolean) = (r20v14 boolean), (r20v18 boolean) binds: [B:129:0x025c, B:119:0x0222] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x033f  */
    /* JADX WARN: Code duplicated, block: B:205:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:237:0x0441  */
    /* JADX WARN: Code duplicated, block: B:238:0x0444  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, in.swiggy.android.widget.compose.kit.m mVar) {
        ItemStyle style;
        int i2;
        Integer numValueOf;
        boolean z;
        float f2;
        ArrayList arrayList;
        Object obj;
        e2 e2Var;
        in.swiggy.android.view.filtergroup.s sVar;
        in.swiggy.android.widget.im.cross.sell.compose.factory.k kVar;
        int i3;
        boolean z2;
        Integer numValueOf2;
        boolean z3;
        float left;
        float right;
        int iIntValue;
        e2 e2Var2;
        in.swiggy.android.widget.compose.kit.o oVarB;
        in.swiggy.android.widget.compose.kit.h hVar = mVar.f69926a;
        gridWidgetItem.getClass();
        gridLayout.getClass();
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = gridWidgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) gridWidgetItem : null;
        if (aVar == null || ((aVar.k() != ItemWidgetType.VIEW_TYPE_OIC_V4 && aVar.k() != ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST) || (style = aVar.getStyle()) == null)) {
            return null;
        }
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(style.getWidth());
        List items = aVar.getItems();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(items, 10));
        Iterator it = items.iterator();
        int i4 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            l2 l2Var = l2.b;
            if (!zHasNext) {
                ArrayList arrayListS = CollectionsKt.S(arrayList2);
                ArrayList<j> arrayList3 = new ArrayList();
                for (Object obj2 : arrayListS) {
                    if (obj2 instanceof j) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList<n> arrayList4 = new ArrayList();
                for (Object obj3 : arrayListS) {
                    if (obj3 instanceof n) {
                        arrayList4.add(obj3);
                    }
                }
                androidx.camera.view.c cVar = new androidx.camera.view.c(this.f72550d);
                for (j jVar : arrayList3) {
                    if (jVar.f72531j) {
                        defpackage.e.f("Section state must be attached before init");
                        return null;
                    }
                    jVar.q = cVar;
                }
                for (n nVar : arrayList4) {
                    if (nVar.f72531j) {
                        defpackage.e.f("Section state must be attached before init");
                        return null;
                    }
                    nVar.q = cVar;
                }
                if (aVar.k() == ItemWidgetType.VIEW_TYPE_OIC_V4) {
                    in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = this.b;
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) jVar2.b;
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        Object value = ((j) it2.next()).C.f87960a.getValue();
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar2 = value instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.k ? (in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) value : null;
                        if (kVar2 != null) {
                            arrayList5.add(kVar2);
                        }
                    }
                    float f3 = hVar.v;
                    if (arrayList5.isEmpty()) {
                        e2Var2 = null;
                    } else {
                        int i5 = Resources.getSystem().getDisplayMetrics().widthPixels;
                        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar2;
                        float fN = bVar.N(i5);
                        int iJ = f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? _COROUTINE.a.j() : 0;
                        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            i3 = i5 - iJ;
                            if (i3 < 0) {
                                i3 = 0;
                            }
                        } else {
                            i3 = i5;
                        }
                        float fN2 = i3 == i5 ? fN : bVar.N(i3);
                        if (aVarN0 instanceof e2) {
                            numValueOf2 = Integer.valueOf(kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) cVar2).t() * ((e2) aVarN0).b));
                        } else {
                            if (aVarN0 instanceof k2) {
                                numValueOf2 = Integer.valueOf(kotlin.math.c.b(i3 * ((k2) aVarN0).b));
                            } else if (aVarN0 instanceof f2) {
                                AutoscrollConfig autoscrollConfig = gridLayout.getAutoscrollConfig();
                                if (autoscrollConfig != null) {
                                    int rows = gridLayout.getRows();
                                    if (rows < 1) {
                                        rows = 1;
                                    }
                                    if (rows == 1 && autoscrollConfig.isEnabled() && autoscrollConfig.getAutoScollType() != AutoscrollType.CONTINUOUS) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else {
                                    z3 = false;
                                }
                                int columns = z3 ? 0 : gridLayout.getColumns();
                                float f4 = ((f2) aVarN0).b;
                                Padding widgetPadding = gridLayout.getWidgetPadding();
                                Padding containerPadding = gridLayout.getContainerStyle().getContainerPadding();
                                if (gridLayout.getHorizontalScrollEnabled()) {
                                    left = (fN2 - widgetPadding.getLeft()) - containerPadding.getLeft();
                                    z2 = true;
                                    int i6 = (int) (1.0f / f4);
                                    if (i6 < columns) {
                                        right = gridLayout.getItemSpacing() * i6;
                                    } else if (i6 == columns) {
                                        right = containerPadding.getRight() + widgetPadding.getRight() + (gridLayout.getItemSpacing() * (i6 - 1));
                                    } else if (left < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        left = 0.0f;
                                    }
                                    left -= right;
                                    if (left < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        left = 0.0f;
                                    }
                                } else {
                                    float left2 = (((fN2 - widgetPadding.getLeft()) - widgetPadding.getRight()) - containerPadding.getLeft()) - containerPadding.getRight();
                                    if (columns < 1) {
                                        columns = 1;
                                    }
                                    left = left2 - (gridLayout.getItemSpacing() * (columns - 1));
                                    if (left < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        z2 = true;
                                        left = 0.0f;
                                    } else {
                                        z2 = true;
                                    }
                                }
                                numValueOf2 = Integer.valueOf(kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) cVar2).t() * left * f4));
                            } else {
                                z2 = true;
                                if (!(aVarN0 instanceof i2) && !(aVarN0 instanceof h2) && !(aVarN0 instanceof j2) && !(aVarN0 instanceof g2) && !aVarN0.equals(l2Var)) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null || (iIntValue = numValueOf2.intValue()) <= 0) {
                                e2Var2 = null;
                            } else {
                                boolean z4 = fN > 410.0f ? z2 : false;
                                Iterator it3 = arrayList5.iterator();
                                if (!it3.hasNext()) {
                                    retrofit2.b.a();
                                    return null;
                                }
                                int iP = jVar2.p((in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) it3.next(), iIntValue, z4);
                                while (it3.hasNext()) {
                                    int iP2 = jVar2.p((in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) it3.next(), iIntValue, z4);
                                    if (iP < iP2) {
                                        iP = iP2;
                                    }
                                }
                                e2Var2 = new e2(bVar.N(iP));
                            }
                        }
                        z2 = true;
                        if (numValueOf2 != null) {
                            e2Var2 = null;
                        } else {
                            e2Var2 = null;
                        }
                    }
                    if (e2Var2 != null) {
                        for (j jVar3 : arrayList3) {
                            jVar3.o = e2Var2;
                            q0 q0Var = jVar3.f72529h;
                            q0Var.l(null, ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) q0Var.getValue()).d(e2Var2));
                        }
                    }
                    aVar = aVar;
                    arrayList = arrayListS;
                } else {
                    boolean z5 = true;
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        Object value2 = ((n) it4.next()).C.f87960a.getValue();
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar4 = value2 instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.j ? (in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) value2 : null;
                        if (jVar4 != null) {
                            arrayList6.add(jVar4);
                        }
                    }
                    float f5 = hVar.v;
                    in.swiggy.android.widget.compact.item.compose.factory.j jVar5 = this.f72549c;
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) jVar5.b;
                    if (arrayList6.isEmpty()) {
                        arrayList = arrayListS;
                        e2Var = null;
                        obj = null;
                    } else {
                        int i7 = Resources.getSystem().getDisplayMetrics().widthPixels;
                        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar3;
                        float fN3 = bVar2.N(i7);
                        int iJ2 = f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? _COROUTINE.a.j() : 0;
                        if (f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            i2 = i7 - iJ2;
                            if (i2 < 0) {
                                i2 = 0;
                            }
                        } else {
                            i2 = i7;
                        }
                        float fN4 = i2 == i7 ? fN3 : bVar2.N(i2);
                        if (aVarN0 instanceof e2) {
                            numValueOf = Integer.valueOf(jVar5.p(((e2) aVarN0).b));
                        } else if (aVarN0 instanceof k2) {
                            numValueOf = Integer.valueOf(kotlin.math.c.b(i2 * ((k2) aVarN0).b));
                        } else if (aVarN0 instanceof f2) {
                            AutoscrollConfig autoscrollConfig2 = gridLayout.getAutoscrollConfig();
                            if (autoscrollConfig2 != null) {
                                int rows2 = gridLayout.getRows();
                                if (rows2 < 1) {
                                    rows2 = 1;
                                }
                                if (rows2 == 1 && autoscrollConfig2.isEnabled() && autoscrollConfig2.getAutoScollType() != AutoscrollType.CONTINUOUS) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            int columns2 = z ? 0 : gridLayout.getColumns();
                            float f6 = ((f2) aVarN0).b;
                            Padding widgetPadding2 = gridLayout.getWidgetPadding();
                            Padding containerPadding2 = gridLayout.getContainerStyle().getContainerPadding();
                            if (gridLayout.getHorizontalScrollEnabled()) {
                                float left3 = (fN4 - widgetPadding2.getLeft()) - containerPadding2.getLeft();
                                int i8 = (int) (1.0f / f6);
                                if (i8 < columns2) {
                                    left3 -= gridLayout.getItemSpacing() * i8;
                                } else {
                                    if (i8 == columns2) {
                                        z5 = true;
                                        left3 -= containerPadding2.getRight() + (widgetPadding2.getRight() + (gridLayout.getItemSpacing() * (i8 - 1)));
                                    }
                                    if (left3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        f2 = 0.0f;
                                    } else {
                                        f2 = left3;
                                    }
                                }
                                z5 = true;
                                if (left3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = left3;
                                }
                            } else {
                                float left4 = ((((fN4 - widgetPadding2.getLeft()) - widgetPadding2.getRight()) - containerPadding2.getLeft()) - containerPadding2.getRight()) - (gridLayout.getItemSpacing() * ((columns2 < 1 ? 1 : columns2) - 1));
                                f2 = left4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : left4;
                                z5 = true;
                            }
                            numValueOf = Integer.valueOf(jVar5.p(f2 * f6));
                        } else {
                            if (!(aVarN0 instanceof i2) && !(aVarN0 instanceof h2) && !(aVarN0 instanceof j2) && !(aVarN0 instanceof g2) && !aVarN0.equals(l2Var)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            int iIntValue2 = numValueOf.intValue();
                            if (iIntValue2 <= 0) {
                                arrayList = arrayListS;
                                e2Var = null;
                                obj = null;
                            } else {
                                boolean z6 = fN3 > 410.0f ? z5 : false;
                                Iterator it5 = arrayList6.iterator();
                                if (!it5.hasNext()) {
                                    retrofit2.b.a();
                                    return null;
                                }
                                in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar6 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) it5.next();
                                int iG = jVar5.g(jVar6, iIntValue2, z6);
                                obj = null;
                                if (Log.isLoggable("ComposeOICHeight", 3)) {
                                    StringBuilder sbR = androidx.activity.a.r(iIntValue2, "item=", jVar6.f72639c, " widthPx=", " heightPx=");
                                    sbR.append(iG);
                                    LogInstrumentation.d("ComposeOICHeight", sbR.toString());
                                }
                                while (it5.hasNext()) {
                                    in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar7 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) it5.next();
                                    arrayListS = arrayListS;
                                    int iG2 = jVar5.g(jVar7, iIntValue2, z6);
                                    jVar5 = jVar5;
                                    if (Log.isLoggable("ComposeOICHeight", 3)) {
                                        StringBuilder sbR2 = androidx.activity.a.r(iIntValue2, "item=", jVar7.f72639c, " widthPx=", " heightPx=");
                                        sbR2.append(iG2);
                                        LogInstrumentation.d("ComposeOICHeight", sbR2.toString());
                                    }
                                    if (iG < iG2) {
                                        iG = iG2;
                                    }
                                }
                                arrayList = arrayListS;
                                if (Log.isLoggable("ComposeOICHeight", 3)) {
                                    int size = arrayList6.size();
                                    StringBuilder sbU = defpackage.w.u("sectionMax widthPx=", " heightPx=", iIntValue2, iG, " items=");
                                    sbU.append(size);
                                    LogInstrumentation.d("ComposeOICHeight", sbU.toString());
                                }
                                e2Var = new e2(bVar2.N(iG));
                            }
                        } else {
                            arrayList = arrayListS;
                            obj = null;
                            e2Var = null;
                        }
                    }
                    if (e2Var != null) {
                        for (n nVar2 : arrayList4) {
                            nVar2.o = e2Var;
                            q0 q0Var2 = nVar2.f72529h;
                            q0Var2.l(obj, ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) q0Var2.getValue()).d(e2Var));
                        }
                    }
                }
                List items2 = aVar.getItems();
                ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q(items2, 10));
                Iterator it6 = items2.iterator();
                while (it6.hasNext()) {
                    arrayList7.add(((IMProductWithAnalytics) it6.next()).getItem().getUniqueItemId());
                }
                if (!hVar.w && (sVar = in.swiggy.android.instamart_widgets.di.b.f54525d) != null) {
                    p pVar = new p(arrayList7, arrayList2);
                    if (sVar != null && (kVar = ((in.swiggy.android.widget.im.cross.sell.compose.factory.b) sVar.b).f73465d) != null) {
                        in.swiggy.android.widget.im.cross.sell.compose.factory.b bVar3 = (in.swiggy.android.widget.im.cross.sell.compose.factory.b) kVar.f73499a;
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj4 : arrayList7) {
                            if (!StringsKt.T((String) obj4)) {
                                arrayList8.add(obj4);
                            }
                        }
                        Set setI0 = CollectionsKt.I0(arrayList8);
                        if (!setI0.isEmpty()) {
                            bVar3.b.put(setI0, pVar);
                            bVar3.a();
                        }
                    }
                }
                return arrayList;
            }
            Object next = it.next();
            int i9 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) next;
            in.swiggy.android.widget.compose.kit.q qVar = new in.swiggy.android.widget.compose.kit.q(mVar, i4, mVar.f69927c);
            Iterator it7 = this.f72548a.iterator();
            do {
                if (!it7.hasNext()) {
                    oVarB = null;
                    break;
                }
                in.swiggy.android.widget.compose.kit.n nVar3 = (in.swiggy.android.widget.compose.kit.n) it7.next();
                oVarB = !nVar3.a(iMProductWithAnalytics) ? null : nVar3.b(iMProductWithAnalytics, aVarN0, l2Var, qVar);
            } while (oVarB == null);
            arrayList2.add(oVarB);
            i4 = i9;
        }
    }
}
