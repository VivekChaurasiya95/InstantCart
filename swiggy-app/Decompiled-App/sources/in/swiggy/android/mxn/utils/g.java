package in.swiggy.android.mxn.utils;

import in.swiggy.android.clusterwidget.k;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.viewmodels.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.reactivex.subjects.b f60107a = new io.reactivex.subjects.b();
    public static final String b = g.class.getName();

    public static boolean a(in.swiggy.android.mvvm.base.a aVar) {
        if (aVar == null || !(aVar instanceof u)) {
            return false;
        }
        ArrayList arrayList = ((u) aVar).I;
        if (arrayList.isEmpty()) {
            return false;
        }
        return (CollectionsKt.firstOrNull(arrayList) instanceof w) || (CollectionsKt.firstOrNull(arrayList) instanceof in.swiggy.android.mxn.feature.home.b) || (CollectionsKt.firstOrNull(arrayList) instanceof in.swiggy.android.mxn.feature.home.a);
    }

    public static String b(String str, String str2, String str3, String str4, String str5, String str6) {
        androidx.compose.ui.unit.a.D(str2, str3, str4, str6);
        return in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "story_identifier", str), CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2), "dish_id", str3), "collection_id", str4), "preview_length", str5), "inside_position", str6);
    }

    public static void c(in.swiggy.android.mvvm.base.a aVar) {
        u uVarX0;
        Object next;
        aVar.getClass();
        if (!(aVar instanceof u)) {
            if (!(aVar instanceof in.swiggy.android.mxn.grid.helpers.g) || (uVarX0 = ((k) ((in.swiggy.android.mxn.grid.helpers.g) aVar)).X0()) == null) {
                return;
            }
            ArrayList arrayList = uVarX0.I;
            if (CollectionsKt.firstOrNull(arrayList) instanceof w) {
                Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
                w wVar = objFirstOrNull instanceof w ? (w) objFirstOrNull : null;
                if (wVar != null) {
                    wVar.v.invoke(Integer.valueOf(wVar.f59723f), null, Boolean.FALSE);
                    return;
                }
                return;
            }
            if (CollectionsKt.firstOrNull(arrayList) instanceof in.swiggy.android.mxn.feature.home.b) {
                Object objFirstOrNull2 = CollectionsKt.firstOrNull(arrayList);
                in.swiggy.android.mxn.feature.home.b bVar = objFirstOrNull2 instanceof in.swiggy.android.mxn.feature.home.b ? (in.swiggy.android.mxn.feature.home.b) objFirstOrNull2 : null;
                if (bVar != null) {
                    bVar.q.invoke();
                    return;
                }
                return;
            }
            if (CollectionsKt.firstOrNull(arrayList) instanceof in.swiggy.android.mxn.feature.home.a) {
                Object objFirstOrNull3 = CollectionsKt.firstOrNull(arrayList);
                in.swiggy.android.mxn.feature.home.a aVar2 = objFirstOrNull3 instanceof in.swiggy.android.mxn.feature.home.a ? (in.swiggy.android.mxn.feature.home.a) objFirstOrNull3 : null;
                if (aVar2 != null) {
                    aVar2.u.invoke();
                    aVar2.T = 0;
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = ((u) aVar).I;
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof w));
        in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) next;
        if (aVar3 != null) {
            w wVar2 = aVar3 instanceof w ? (w) aVar3 : null;
            if (wVar2 != null) {
                wVar2.v.invoke(Integer.valueOf(wVar2.f59723f), null, Boolean.FALSE);
                return;
            }
            return;
        }
        if (CollectionsKt.firstOrNull(arrayList2) instanceof in.swiggy.android.mxn.feature.home.b) {
            Object objFirstOrNull4 = CollectionsKt.firstOrNull(arrayList2);
            in.swiggy.android.mxn.feature.home.b bVar2 = objFirstOrNull4 instanceof in.swiggy.android.mxn.feature.home.b ? (in.swiggy.android.mxn.feature.home.b) objFirstOrNull4 : null;
            if (bVar2 != null) {
                bVar2.q.invoke();
                return;
            }
            return;
        }
        if (CollectionsKt.firstOrNull(arrayList2) instanceof in.swiggy.android.mxn.feature.home.a) {
            Object objFirstOrNull5 = CollectionsKt.firstOrNull(arrayList2);
            in.swiggy.android.mxn.feature.home.a aVar4 = objFirstOrNull5 instanceof in.swiggy.android.mxn.feature.home.a ? (in.swiggy.android.mxn.feature.home.a) objFirstOrNull5 : null;
            if (aVar4 != null) {
                aVar4.u.invoke();
                aVar4.T = 0;
            }
        }
    }

    public static void d(List list) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            if (aVar != null && a(aVar)) {
                c(aVar);
            }
            in.swiggy.android.mxn.grid.helpers.g gVar = aVar instanceof in.swiggy.android.mxn.grid.helpers.g ? (in.swiggy.android.mxn.grid.helpers.g) aVar : null;
            if ((gVar != null ? ((k) gVar).X0() : null) != null) {
                c(aVar);
            }
        }
    }
}
