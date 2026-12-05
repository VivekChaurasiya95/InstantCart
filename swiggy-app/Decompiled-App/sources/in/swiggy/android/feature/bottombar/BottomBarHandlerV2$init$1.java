package in.swiggy.android.feature.bottombar;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.bottombar.i;
import in.swiggy.android.bottombar.j;
import in.swiggy.android.categoryTab.CategoryTabTheme;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.home.g0;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.bottombar.BottomBarHandlerV2$init$1", f = "BottomBarHandlerV2.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/discovery/pageskeleton/datamanager/e;", "state", "", "<anonymous>", "(Lin/swiggy/android/discovery/pageskeleton/datamanager/e;)V"}, k = 3, mv = {2, 2, 0})
final class BottomBarHandlerV2$init$1 extends SuspendLambda implements Function2<in.swiggy.android.discovery.pageskeleton.datamanager.e, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47751a;
    public final /* synthetic */ f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarHandlerV2$init$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BottomBarHandlerV2$init$1 bottomBarHandlerV2$init$1 = new BottomBarHandlerV2$init$1(this.b, dVar);
        bottomBarHandlerV2$init$1.f47751a = obj;
        return bottomBarHandlerV2$init$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BottomBarHandlerV2$init$1) create((in.swiggy.android.discovery.pageskeleton.datamanager.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object next;
        String link;
        f fVar = this.b;
        w wVar = fVar.b;
        in.swiggy.android.discovery.pageskeleton.datamanager.e eVar = (in.swiggy.android.discovery.pageskeleton.datamanager.e) this.f47751a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        int i2 = 0;
        if (eVar instanceof in.swiggy.android.discovery.pageskeleton.datamanager.d) {
            fVar.p = eVar;
            wVar.v5().b0(false, false);
            wVar.Y3.f(fVar.d() + fVar.i().n(g.dimen_56dp));
            if (wVar.J5() || wVar.u5().g()) {
                wVar.O3.f(8);
            } else {
                wVar.O3.f(0);
            }
            wVar.T3.f(true);
            wVar.S3.f(8);
            wVar.R3.f(8);
            wVar.Q3.f(((Number) fVar.q.getF87262a()).intValue());
            fVar.k();
        } else {
            if (!(eVar instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c)) {
                p.j();
                return null;
            }
            wVar.Y3.f(fVar.d() + fVar.i().n(g.dimen_56dp));
            if (wVar.J5() || wVar.u5().g()) {
                wVar.O3.f(8);
            } else {
                wVar.O3.f(0);
            }
            wVar.T3.f(true);
            ((in.swiggy.android.discovery.datamanager.c) fVar.h()).c();
            wVar.Q3.f(8);
            List listB = ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).b();
            boolean z = listB.size() >= 2;
            wVar.W3.f(fVar.f(listB));
            ObservableField observableField = wVar.X3;
            List<j> list = fVar.f(listB).f30799a;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (j jVar : list) {
                arrayList.add(new in.swiggy.android.utils.b(jVar.f(), new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(jVar, 10)));
            }
            observableField.f(CollectionsKt.E0(arrayList));
            wVar.R4().a(new g0(z));
            ObservableInt observableInt = wVar.S3;
            if (z) {
                observableInt.f(0);
                boolean zG = ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).g();
                in.swiggy.android.accounts.utils.b.B(zG);
                if (zG) {
                    n.w(ViewModelKt.getViewModelScope(wVar), kotlinx.coroutines.scheduling.d.f88225a, null, new BottomBarHandlerV2$verifyAndShowDynamicBottomBar$2(fVar, null), 2);
                } else {
                    n.w(ViewModelKt.getViewModelScope(wVar), kotlinx.coroutines.scheduling.d.f88225a, null, new BottomBarHandlerV2$verifyAndShowDynamicBottomBar$3(fVar, null), 2);
                }
            } else {
                observableInt.f(8);
                wVar.T3.f(false);
                wVar.O3.f(8);
                in.swiggy.android.accounts.utils.b.B(false);
                n.w(ViewModelKt.getViewModelScope(wVar), kotlinx.coroutines.scheduling.d.f88225a, null, new BottomBarHandlerV2$verifyAndShowDynamicBottomBar$4(fVar, null), 2);
            }
            n.w(ViewModelKt.getViewModelScope(wVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new BottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1(fVar, null), 2);
            wVar.D5();
            wVar.Y3.f(fVar.d() + fVar.i().n(z ? g.dimen_56dp : g.dimen_0dp));
            wVar.D5();
            d0 viewModelScope = ViewModelKt.getViewModelScope(wVar);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new BottomBarHandlerV2$updateAppWidget$1(fVar, null), 2);
            if (((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) fVar.c().get())).b == null) {
                Iterator it = listB.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((BottomBarInfo) next).getPreSelectedTab());
                BottomBarInfo bottomBarInfo = (BottomBarInfo) next;
                if (bottomBarInfo != null && (link = bottomBarInfo.getCta().getLink()) != null) {
                    ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) fVar.c().get())).b = link;
                }
            }
            if (((in.swiggy.android.discovery.datamanager.c) fVar.h()).u() && !(fVar.p instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c)) {
                fVar.k();
                List<BottomBarInfo> listB2 = ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).b();
                ArrayList arrayList2 = new ArrayList();
                for (BottomBarInfo bottomBarInfo2 : listB2) {
                    String link2 = bottomBarInfo2.getCta().getLink();
                    if (link2 != null) {
                        link2 = ((in.swiggy.android.deeplinks.a) ((in.swiggy.android.deeplink.interfaces.b) fVar.f47773e.get())).e(link2);
                    }
                    BottomBarInfo bottomBarInfoCopy$default = BottomBarInfo.copy$default(bottomBarInfo2, null, null, null, null, null, null, null, CTA.copy$default(bottomBarInfo2.getCta(), link2, null, null, null, null, null, null, null, null, null, null, null, 4094, null), null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -129, 3, null);
                    Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
                    BusinessLine businessLine = BusinessLine.Food;
                    BottomBarHandlerV2$renderCategoryTabs$1$1 bottomBarHandlerV2$renderCategoryTabs$1$1 = new BottomBarHandlerV2$renderCategoryTabs$1$1(fVar);
                    dagger.a aVar = fVar.f47777i;
                    if (aVar == null) {
                        Intrinsics.l("bottomBarImageUtils");
                        throw null;
                    }
                    Object obj2 = aVar.get();
                    obj2.getClass();
                    arrayList2.add(in.swiggy.android.bottombar.l.b(bottomBarInfoCopy$default, businessLine, bottomBarHandlerV2$renderCategoryTabs$1$1, fVar.i(), (i) obj2, false, false, false, new b(fVar, i2)));
                }
                wVar.T4().S3().Y3(arrayList2, CategoryTabTheme.LIGHT);
                wVar.T4().X3().Y3(arrayList2, CategoryTabTheme.LIGHT);
                wVar.T4().V1.f(true);
            }
            fVar.p = eVar;
        }
        return Unit.f87273a;
    }
}
