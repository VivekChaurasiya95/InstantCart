package in.swiggy.android.compose.search.result;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements in.swiggy.android.widget.compose.kit.j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f36900a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f36901c;

    public l(Function0 function0, m mVar, String str) {
        this.f36900a = function0;
        this.b = mVar;
        this.f36901c = str;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean a() throws Throwable {
        h hVarE = e();
        if (hVarE != null) {
            LinkedHashMap linkedHashMap = hVarE.f36879l;
            String str = this.f36901c;
            j jVar = (j) linkedHashMap.remove(str);
            if (jVar != null) {
                in.swiggy.android.widget.compose.kit.h0 h0Var = jVar.f36891a;
                Iterator it = hVarE.f36870c.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, str)) {
                        break;
                    }
                    i2++;
                }
                in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) CollectionsKt.W(i2, hVarE.f36870c);
                ArrayList arrayListG0 = CollectionsKt.G0(hVarE.f36870c);
                if (i2 >= 0) {
                    arrayListG0.set(i2, h0Var);
                } else {
                    arrayListG0.add(kotlin.ranges.r.d(jVar.b, 0, arrayListG0.size()), h0Var);
                }
                hVarE.f36870c = arrayListG0;
                this.b.F(hVarE);
                if (h0Var2 != null && h0Var2 != h0Var) {
                    m.L(kotlin.collections.z.c(h0Var2));
                }
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean b() throws Throwable {
        j jVar;
        h hVarE = e();
        if (hVarE == null || (jVar = (j) hVarE.f36879l.remove(this.f36901c)) == null) {
            return false;
        }
        List listC = kotlin.collections.z.c(jVar.f36891a);
        this.b.getClass();
        m.L(listC);
        return true;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean c(boolean z) throws Throwable {
        String str;
        List listE0;
        h hVarE = e();
        if (hVarE != null) {
            Iterator it = hVarE.f36870c.iterator();
            int i2 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                str = this.f36901c;
                if (!zHasNext) {
                    i2 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, str)) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) hVarE.f36870c.get(i2);
                LinkedHashMap linkedHashMap = hVarE.f36879l;
                if (z) {
                    Object jVar = linkedHashMap.get(str);
                    if (jVar == null) {
                        jVar = new j(h0Var, i2);
                        linkedHashMap.put(str, jVar);
                    }
                    listE0 = h0Var != ((j) jVar).f36891a ? kotlin.collections.z.c(h0Var) : EmptyList.f87280a;
                } else {
                    j jVar2 = (j) linkedHashMap.remove(str);
                    listE0 = CollectionsKt.E0(CollectionsKt.H0(kotlin.collections.x.v(new in.swiggy.android.widget.compose.kit.h0[]{h0Var, jVar2 != null ? jVar2.f36891a : null})));
                }
                ArrayList arrayListG0 = CollectionsKt.G0(hVarE.f36870c);
                arrayListG0.remove(i2);
                hVarE.f36870c = arrayListG0;
                this.b.F(hVarE);
                m.L(listE0);
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean d(in.swiggy.android.widget.compose.kit.h0 h0Var) throws Throwable {
        List list;
        h hVarE = e();
        int i2 = -1;
        String str = this.f36901c;
        if (hVarE != null && (list = hVarE.f36870c) != null) {
            Iterator it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, str)) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        m mVar = this.b;
        if (hVarE == null || i2 < 0) {
            List listC = kotlin.collections.z.c(h0Var);
            mVar.getClass();
            m.L(listC);
            return false;
        }
        in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) hVarE.f36870c.get(i2);
        if (h0Var != h0Var2) {
            LinkedHashMap linkedHashMap = hVarE.f36879l;
            Object jVar = linkedHashMap.get(str);
            if (jVar == null) {
                jVar = new j(h0Var2, i2);
                linkedHashMap.put(str, jVar);
            }
            in.swiggy.android.widget.compose.kit.h0 h0Var3 = new in.swiggy.android.widget.compose.kit.h0(h0Var.f69889a, h0Var.t, h0Var.u, null, h0Var.f69890c, this.f36901c, h0Var.f69892e, null, null, h0Var.f69895h, null, null, h0Var.v, null, null, null, 60808);
            ArrayList arrayListG0 = CollectionsKt.G0(hVarE.f36870c);
            arrayListG0.set(i2, h0Var3);
            hVarE.f36870c = arrayListG0;
            mVar.F(hVarE);
            if (h0Var2 != ((j) jVar).f36891a) {
                m.L(kotlin.collections.z.c(h0Var2));
            }
        }
        return true;
    }

    public final h e() {
        h hVar = (h) this.f36900a.invoke();
        if (hVar == null) {
            return null;
        }
        Collection collectionValues = this.b.D.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return null;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((h) it.next()) == hVar) {
                return hVar;
            }
        }
        return null;
    }
}
