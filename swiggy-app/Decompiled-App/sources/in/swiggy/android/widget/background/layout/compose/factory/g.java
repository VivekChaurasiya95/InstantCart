package in.swiggy.android.widget.background.layout.compose.factory;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.j;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.widget.compose.kit.b0;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.collections.z;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f68999a;
    public final in.swiggy.android.imshoppinglist.databinding.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f69000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.service.a f69001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f69002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f69004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f69005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f69007j;

    public g(dagger.a aVar, in.swiggy.android.imshoppinglist.databinding.f fVar, c cVar, in.swiggy.android.tejas.feature.home.grid.service.a aVar2, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, String str, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        aVar2.getClass();
        b2Var.getClass();
        aVar3.getClass();
        bVar.getClass();
        bVar2.getClass();
        str.getClass();
        iFeatureFlags.getClass();
        this.f68999a = aVar;
        this.b = fVar;
        this.f69000c = cVar;
        this.f69001d = aVar2;
        this.f69002e = b2Var;
        this.f69003f = aVar3;
        this.f69004g = bVar;
        this.f69005h = bVar2;
        this.f69006i = str;
        this.f69007j = iFeatureFlags;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0251  */
    /* JADX WARN: Code duplicated, block: B:94:0x022d  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        float start;
        float end;
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b ? (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        HashMap mapE = p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_TYPE, x.U(new CardListType[]{CardListType.MASTHEAD, CardListType.STORIES}).contains(bVar.a().i()) ? in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD : in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_CLUSTERED), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_ID, bVar.a().t()), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CLUSTER_WIDGET_ID, bVar.a().t()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = this.f68999a.get();
        obj.getClass();
        ArrayList<in.swiggy.android.widget.compose.kit.f> arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (((in.swiggy.android.widget.compose.kit.f) obj2) != this) {
                arrayList.add(obj2);
            }
        }
        for (in.swiggy.android.widget.compose.kit.f fVar : arrayList) {
            for (kotlin.reflect.c cVar : fVar.a()) {
                Object arrayList2 = linkedHashMap.get(cVar);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(cVar, arrayList2);
                }
                ((List) arrayList2).add(fVar);
            }
        }
        kotlinx.collections.immutable.b bVarE = e(bVar.a().g(), hVar, bVar, mapE, "primary", linkedHashMap);
        List listS = bVar.a().s();
        if (listS == null) {
            listS = EmptyList.f87280a;
        }
        kotlinx.collections.immutable.b bVarE2 = e(listS, hVar, bVar, mapE, "toggled", linkedHashMap);
        ArrayList<h0> arrayListJ0 = CollectionsKt.j0(bVarE2, bVarE);
        SetBuilder setBuilder = new SetBuilder();
        String strT = bVar.a().t();
        if (StringsKt.T(strT) || strT.equals("null")) {
            strT = null;
        }
        if (strT != null) {
            setBuilder.add(strT);
        }
        for (h0 h0Var : arrayListJ0) {
            String str = h0Var.f69896i;
            if (StringsKt.T(str) || str.equals("null")) {
                str = null;
            }
            if (str != null) {
                setBuilder.add(str);
            }
            Set set = h0Var.f69893f;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : set) {
                String str2 = (String) obj3;
                if (!StringsKt.T(str2) && !str2.equals("null")) {
                    arrayList3.add(obj3);
                }
            }
            setBuilder.addAll(arrayList3);
        }
        SetBuilder setBuilderA = x0.a(setBuilder);
        ListBuilder listBuilderB = z.b();
        String strT2 = bVar.a().t();
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        listBuilderB.add(new b0(w.m(strT2, "-", requestId), 6, (Set) null));
        String strT3 = bVar.a().t();
        if (StringsKt.T(strT3) || strT3.equals("null")) {
            strT3 = null;
        }
        if (strT3 != null) {
            listBuilderB.add(new b0(strT3, 6, (Set) null));
        }
        Iterator it = arrayListJ0.iterator();
        while (it.hasNext()) {
            listBuilderB.addAll(((h0) it.next()).f69897j);
        }
        ListBuilder listBuilderA = z.a(listBuilderB);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        in.swiggy.android.imshoppinglist.databinding.f fVar2 = this.b;
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) fVar2.b);
        j jVar = bVar2.b;
        Context context = bVar2.f31949a;
        int iD = jVar.d();
        if (iD < 1) {
            iD = 1;
        }
        BusinessLine businessLineR = bVar2.r();
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarE3 = bVar.a().e();
        if (bVarE3 instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) {
            CardListStyle cardListStyleH = bVar.a().h();
            Padding padding = cardListStyleH != null ? cardListStyleH.getPadding() : null;
            if (padding != null) {
                float left = padding.getLeft();
                Float fValueOf = Float.valueOf(left);
                if (left == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    start = fValueOf.floatValue();
                } else {
                    start = bVar.a().u().getStart();
                }
            } else {
                start = bVar.a().u().getStart();
            }
            if (padding != null) {
                float right = padding.getRight();
                Float fValueOf2 = Float.valueOf(right);
                if (right == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf2 = null;
                }
                if (fValueOf2 != null) {
                    end = fValueOf2.floatValue();
                } else {
                    end = bVar.a().u().getEnd();
                }
            } else {
                end = bVar.a().u().getEnd();
            }
            int iQ = (iD - com.google.android.play.core.appupdate.b.Q(start, context)) - com.google.android.play.core.appupdate.b.Q(end, context);
            if (iQ < 1) {
                iQ = 1;
            }
            String strB = ((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) bVarE3).b();
            int iC = (int) (bVar.a().c() * iQ);
            if (iC < 1) {
                iC = 1;
            }
            linkedHashSet.add(in.swiggy.android.imshoppinglist.databinding.f.Q(strB, iQ, iC, businessLineR));
        } else if (bVarE3 instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) {
            String strB2 = ((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) bVarE3).b();
            if (StringsKt.T(strB2)) {
                strB2 = null;
            }
            if (strB2 != null) {
                linkedHashSet2.add(strB2);
            }
        }
        Iterator it2 = bVar.a().g().iterator();
        while (it2.hasNext()) {
            fVar2.g((ListingCardEntity) it2.next(), iD, businessLineR, linkedHashSet);
        }
        List listS2 = bVar.a().s();
        if (listS2 == null) {
            listS2 = EmptyList.f87280a;
        }
        Iterator it3 = listS2.iterator();
        while (it3.hasNext()) {
            fVar2.g((ListingCardEntity) it3.next(), iD, businessLineR, linkedHashSet);
        }
        a aVar = new a(linkedHashSet, linkedHashSet2);
        String value = this.f69007j.getValue("grid_item_rive_use_swiggy_file_v2");
        if (value == null) {
            value = "true";
        }
        d dVar = new d(bVar, bVarE, bVarE2, hVar, aVar, this.f69000c, this.f69001d, this.f69002e, this.f69003f, this.f69004g, this.f69005h, this.f69006i, com.facebook.appevents.j.O(value, true));
        return new h0(dVar.A, new BackgroundLayoutComposeWidgetFactory$toItemSlots$1(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new BackgroundLayoutComposeWidgetFactory$toItemSlots$2(0, dVar, d.class, "onImpression", "onImpression()V", 0), null, null, hVar.f69883h, false, setBuilderA, null, null, null, listBuilderA, new BackgroundLayoutComposeWidgetFactory$toItemSlots$3(0, dVar, d.class, "dispose", "dispose()V", 0), null, null, null, 59224);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    public final kotlinx.collections.immutable.b e(List list, in.swiggy.android.widget.compose.kit.h hVar, in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar, HashMap map, String str, LinkedHashMap linkedHashMap) {
        h0 h0VarC;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            String str2 = hVar.f69883h;
            String strT = bVar.a().t();
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(":");
            sb.append(strT);
            sb.append(":");
            sb.append(str);
            in.swiggy.android.widget.compose.kit.h hVarA = in.swiggy.android.widget.compose.kit.h.a(hVar, i2, i3, null, false, null, map, l.u(sb, ":", i2), null, null, null, null, null, 33554268);
            List list2 = (List) linkedHashMap.get(q.a(listingCardEntity.getClass()));
            if (list2 != null) {
                Iterator it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        h0VarC = null;
                        break;
                    }
                    h0VarC = ((in.swiggy.android.widget.compose.kit.f) it.next()).c(listingCardEntity, hVarA);
                } while (h0VarC == null);
                if (h0VarC == null) {
                    this.f69005h.a("compose_background_layout_unsupported_child", p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, bVar.a().t()), new Pair("child_type", listingCardEntity.getClass().getName()), new Pair("child_position", Integer.valueOf(i2))));
                    h0VarC = null;
                }
            } else {
                this.f69005h.a("compose_background_layout_unsupported_child", p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, bVar.a().t()), new Pair("child_type", listingCardEntity.getClass().getName()), new Pair("child_position", Integer.valueOf(i2))));
                h0VarC = null;
            }
            if (h0VarC != null) {
                arrayList.add(h0VarC);
            }
            i2 = i3;
        }
        return org.slf4j.helpers.g.j0(arrayList);
    }
}
