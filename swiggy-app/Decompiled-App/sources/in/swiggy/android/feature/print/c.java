package in.swiggy.android.feature.print;

import in.swiggy.android.feature.print.model.i;
import in.swiggy.android.feature.print.viewmodels.l;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.tejas.print.data.h;
import in.swiggy.android.tejas.print.data.w;
import in.swiggy.android.tejas.print.data.x;
import in.swiggy.android.tejas.print.data.y;
import in.swiggy.android.tejas.print.data.z;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f49715a;
    public final in.swiggy.koordinates.compass.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f49716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.feature.print.model.k f49717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f49718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f49719f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f49720g = new HashMap();

    public c(e eVar, in.swiggy.koordinates.compass.core.b bVar, k kVar, d dVar) {
        this.f49715a = eVar;
        this.b = bVar;
        this.f49716c = kVar;
    }

    public final j0 a(d0 d0Var, in.swiggy.android.tejas.feature.print.d dVar) {
        d0Var.getClass();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.e(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new PreviewAndControllerDataManager$fetchPreviewData$1(this, dVar, null), 2);
    }

    public final in.swiggy.android.tejas.feature.print.d b(boolean z, Collection collection) {
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            arrayList = new ArrayList(collection);
        } else {
            Collection collectionValues = this.f49719f.values();
            collectionValues.getClass();
            arrayList.addAll(collectionValues);
        }
        in.swiggy.android.tejas.feature.print.b bVar = new in.swiggy.android.tejas.feature.print.b(arrayList, z);
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) this.b).f85010f;
        return new in.swiggy.android.tejas.feature.print.d(bVar, ((j) q0Var.getValue()).f84864a.f85061a, ((j) q0Var.getValue()).f84864a.b, this.f49716c.d());
    }

    public final void c(Collection collection) {
        LinkedHashMap linkedHashMap = this.f49719f;
        linkedHashMap.clear();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) it.next();
            linkedHashMap.put(aVar.b(), aVar);
        }
    }

    public final void d(String str, i iVar) {
        str.getClass();
        iVar.getClass();
        in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) this.f49719f.get(str);
        if (aVar != null) {
            in.swiggy.android.tejas.feature.print.c cVarA = null;
            if (iVar instanceof in.swiggy.android.feature.print.model.f) {
                in.swiggy.android.tejas.feature.print.c cVarA2 = aVar.a();
                if (cVarA2 != null) {
                    cVarA = in.swiggy.android.tejas.feature.print.c.a(cVarA2, 0, null, null, ((in.swiggy.android.feature.print.model.f) iVar).f49738a, 15);
                }
            } else if (iVar instanceof in.swiggy.android.feature.print.model.c) {
                in.swiggy.android.tejas.feature.print.c cVarA3 = aVar.a();
                if (cVarA3 != null) {
                    cVarA = in.swiggy.android.tejas.feature.print.c.a(cVarA3, ((in.swiggy.android.feature.print.model.c) iVar).f49735a, null, null, false, 30);
                }
            } else if (iVar instanceof in.swiggy.android.feature.print.model.d) {
                in.swiggy.android.tejas.feature.print.c cVarA4 = aVar.a();
                if (cVarA4 != null) {
                    cVarA = in.swiggy.android.tejas.feature.print.c.a(cVarA4, 0, ((in.swiggy.android.feature.print.model.d) iVar).f49736a, null, false, 27);
                }
            } else if (iVar instanceof in.swiggy.android.feature.print.model.e) {
                in.swiggy.android.tejas.feature.print.c cVarA5 = aVar.a();
                if (cVarA5 != null) {
                    cVarA = in.swiggy.android.tejas.feature.print.c.a(cVarA5, 0, null, ((in.swiggy.android.feature.print.model.e) iVar).f49737a, false, 23);
                }
            } else {
                cVarA = aVar.a();
            }
            aVar.e(cVarA);
        }
    }

    public final void e(List list) {
        list.getClass();
        this.f49718e = list;
        HashMap map = this.f49720g;
        map.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            String strF = (String) map.get(xVar.a().b());
            if (strF == null) {
                strF = xVar.a().f();
            }
            for (w wVar : xVar.c()) {
                if (wVar instanceof in.swiggy.android.tejas.print.data.n) {
                    in.swiggy.android.tejas.print.data.n nVar = (in.swiggy.android.tejas.print.data.n) wVar;
                    String strD = nVar.d();
                    String strA = nVar.a();
                    in.swiggy.android.tejas.print.data.f fVarC = nVar.c();
                    arrayList4.add(new in.swiggy.android.feature.print.model.a(strD, strA, fVarC instanceof in.swiggy.android.tejas.print.data.g ? new in.swiggy.android.feature.print.viewmodels.i((in.swiggy.android.tejas.print.data.g) fVarC) : fVarC instanceof h ? new l((h) fVarC) : in.swiggy.android.feature.print.viewmodels.k.f49813a, true, xVar.b(), d.c(nVar.b(), null)));
                } else if (wVar instanceof y) {
                    y yVar = (y) wVar;
                    arrayList4.add(new in.swiggy.android.feature.print.model.a("", yVar.c(), new in.swiggy.android.feature.print.viewmodels.j(yVar.b()), false, xVar.b(), d.c(yVar.a(), null)));
                    for (z zVar : yVar.b()) {
                        if (zVar.h()) {
                            arrayList3.add(d.c(yVar.a(), zVar.g()));
                        }
                    }
                }
            }
            arrayList.add(new in.swiggy.android.feature.print.model.j(in.swiggy.android.tejas.print.data.i.a(xVar.a(), strF), arrayList3));
            arrayList2.add(new in.swiggy.android.feature.print.model.b(arrayList4, xVar.b()));
        }
        this.f49717d = new in.swiggy.android.feature.print.model.k(arrayList2, arrayList);
        LinkedHashMap linkedHashMap = this.f49719f;
        linkedHashMap.clear();
        List<x> list2 = this.f49718e;
        if (list2 != null) {
            for (x xVar2 : list2) {
                String strA2 = xVar2.b().a();
                String str = (String) map.get(xVar2.b().a());
                String strF2 = xVar2.a().f();
                if (strF2 == null) {
                    strF2 = "";
                }
                if (str == null || str.length() == 0) {
                    str = strF2;
                }
                map.put(strA2, str);
                String strA3 = xVar2.b().a();
                String strB = xVar2.a().b();
                String strC = xVar2.a().c();
                int iE = xVar2.a().e();
                List<w> listC = xVar2.c();
                in.swiggy.android.tejas.feature.print.c cVar = new in.swiggy.android.tejas.feature.print.c(0, 31, (String) null, (String) null, false);
                for (w wVar2 : listC) {
                    if (wVar2 instanceof in.swiggy.android.tejas.print.data.n) {
                        in.swiggy.android.tejas.print.data.f fVarC2 = ((in.swiggy.android.tejas.print.data.n) wVar2).c();
                        if (fVarC2 instanceof in.swiggy.android.tejas.print.data.g) {
                            cVar.f(((in.swiggy.android.tejas.print.data.g) fVarC2).a());
                        } else if (fVarC2 instanceof h) {
                            cVar.h(((h) fVarC2).a());
                        }
                    } else if (wVar2 instanceof y) {
                        y yVar2 = (y) wVar2;
                        for (z zVar2 : yVar2.b()) {
                            if (zVar2.h()) {
                                String strA4 = yVar2.a();
                                if (Intrinsics.e(strA4, "orientation")) {
                                    cVar.g(zVar2.g());
                                } else if (Intrinsics.e(strA4, "printColor")) {
                                    cVar.i(zVar2.g());
                                }
                            }
                        }
                    }
                }
                linkedHashMap.put(strA3, new in.swiggy.android.tejas.feature.print.a(strB, strC, iE, cVar));
            }
        }
    }
}
