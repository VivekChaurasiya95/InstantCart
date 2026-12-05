package in.swiggy.android.searchresults;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f64117a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f64120e;

    public /* synthetic */ t(o0 o0Var, String str, String str2, String str3, boolean z) {
        this.f64117a = o0Var;
        this.b = str;
        this.f64118c = str2;
        this.f64119d = str3;
        this.f64120e = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        ArrayList arrayList;
        Object obj2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar;
        in.swiggy.android.tejas.feature.home.model.m mVar;
        u1 u1Var;
        HomeConfig homeConfig;
        in.swiggy.android.mvvm.aarch.a aVarG4;
        Object next;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        fVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        o0 o0Var = this.f64117a;
        Object obj3 = null;
        if (z) {
            if (o0Var.X4().f62804e) {
                in.swiggy.android.repositories.listing.d dVarX4 = o0Var.X4();
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                lVar.getClass();
                dVarX4.f62803d = lVar;
                o0Var.X4().f62801a.onNext(in.swiggy.android.repositories.listing.b.f62800a);
            }
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            arrayList = arrayList2;
            Triple tripleD5 = o0Var.d5((in.swiggy.android.tejas.feature.listing.l) hVar.c(), this.b, arrayList, this.f64118c, this.f64119d, this.f64120e);
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.b) tripleD5.f87271a;
            in.swiggy.android.tejas.feature.listing.navigation.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) tripleD5.b;
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) tripleD5.f87272c;
            in.swiggy.android.tejas.feature.home.model.m mVarG = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
            List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
            if (listF != null) {
                Iterator it = listF.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.b));
                homeConfig = (HomeConfig) next;
            } else {
                homeConfig = null;
            }
            in.swiggy.android.tejas.feature.home.model.b bVar4 = homeConfig instanceof in.swiggy.android.tejas.feature.home.model.b ? (in.swiggy.android.tejas.feature.home.model.b) homeConfig : null;
            if (bVar4 != null) {
                o0Var.H.e(bVar4);
                obj3 = bVar4;
            }
            if (o0Var.E3 && ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty() && (aVarG4 = o0Var.G4(new in.swiggy.android.tejas.commons.error.m(), -2)) != null) {
                arrayList.add(aVarG4);
            }
            Object obj4 = obj3;
            obj3 = bVar3;
            obj2 = obj4;
            mVar = mVarG;
            dVar = dVar2;
            bVar = bVar2;
        } else {
            arrayList = arrayList2;
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.commons.utils.contextservice.c cVarA4 = o0Var.A4();
            in.swiggy.android.searchpagecommons.o oVar = o0Var.q;
            if (!((in.swiggy.android.commons.utils.contextservice.b) cVarA4).J()) {
                if (!o0Var.E2) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var), null, null, new SearchResultVMProvider$attachConnectionObserver$1(o0Var, null), 3);
                }
                o0Var.P2 = true;
            }
            if (o0Var.W2) {
                oVar.A();
                oVar.y();
                if (!o0Var.G2 && (u1Var = o0Var.H2) != null) {
                    u1Var.e(null);
                }
                if (o0Var.E3) {
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    in.swiggy.android.mvvm.aarch.a aVarG5 = o0Var.G4(gVar.a(), gVar.c());
                    if (aVarG5 != null) {
                        arrayList.add(aVarG5);
                    }
                } else {
                    arrayList.clear();
                }
            } else if (o0Var.X2) {
                in.swiggy.android.viewmodelfactoryutils.f fVarB = ((in.swiggy.android.viewmodelfactoryutils.error.g) o0Var.R3.getF87262a()).b(((in.swiggy.android.tejas.g) fVar).a(), o0Var.B3);
                fVarB.getClass();
                arrayList.add((in.swiggy.android.searchcommons.error.c) fVarB);
            } else if (o0Var.i5()) {
                in.swiggy.android.viewmodelfactoryutils.f fVarF = in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) o0Var.S3.getF87262a(), ((in.swiggy.android.tejas.g) fVar).a(), o0Var.B3, kotlin.collections.p0.e(new Pair("queryUniqueId", o0Var.y3), new Pair("query", o0Var.F2)), false, 8);
                fVarF.getClass();
                arrayList.add((in.swiggy.android.searchcommons.error.d) fVarF);
            } else {
                arrayList.add(o0Var.Q4(((in.swiggy.android.tejas.g) fVar).a()));
            }
            obj2 = null;
            bVar = null;
            dVar = null;
            mVar = null;
        }
        return new in.swiggy.android.searchkit.h(arrayList, bVar, obj3, dVar, mVar, o0Var.E3, obj2);
    }
}
