package androidx.camera.view;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.camera.core.impl.CameraInternal$State;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.y0;
import androidx.compose.foundation.lazy.layout.w0;
import androidx.compose.foundation.pager.f0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.feature.collection.p0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1976a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1980f;

    public c(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, dagger.a aVar, dagger.a aVar2, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.imCart.shipment.a aVar3, dagger.a aVar4) {
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.b = aVar;
        this.f1977c = aVar2;
        this.f1978d = kVar;
        this.f1979e = aVar3;
        this.f1980f = aVar4;
        this.f1976a = ((in.swiggy.android.discovery.datamanager.c) bVar).w();
    }

    public static h0 c(c cVar, h0 h0Var, String str, boolean z, v0 v0Var, int i2) {
        return new h0(h0Var.f69889a, h0Var.t, h0Var.u, h0Var.b, h0Var.f69890c, (i2 & 1) != 0 ? h0Var.f69891d : str, (i2 & 2) != 0 ? h0Var.f69892e : z, h0Var.f69893f, (i2 & 4) != 0 ? h0Var.f69894g : v0Var, h0Var.f69895h, h0Var.f69896i, h0Var.f69897j, h0Var.v, null, null, null, 57344);
    }

    @Override // androidx.camera.core.impl.y0
    public void a(Object obj) {
        CameraInternal$State cameraInternal$State = (CameraInternal$State) obj;
        int i2 = 0;
        if (cameraInternal$State == CameraInternal$State.CLOSING || cameraInternal$State == CameraInternal$State.CLOSED || cameraInternal$State == CameraInternal$State.RELEASING || cameraInternal$State == CameraInternal$State.RELEASED) {
            i(PreviewView$StreamState.IDLE);
            if (this.f1976a) {
                this.f1976a = false;
                androidx.camera.core.impl.utils.futures.d dVar = (androidx.camera.core.impl.utils.futures.d) this.f1980f;
                if (dVar != null) {
                    dVar.cancel(false);
                    this.f1980f = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((cameraInternal$State == CameraInternal$State.OPENING || cameraInternal$State == CameraInternal$State.OPEN || cameraInternal$State == CameraInternal$State.PENDING_OPEN) && !this.f1976a) {
            u uVar = (u) this.b;
            i(PreviewView$StreamState.IDLE);
            ArrayList arrayList = new ArrayList();
            androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
            jVar.f8881c = new androidx.concurrent.futures.o();
            androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
            jVar.b = mVar;
            jVar.f8880a = androidx.camera.camera2.internal.l.class;
            try {
                androidx.camera.camera2.internal.n nVar = new androidx.camera.camera2.internal.n(jVar, uVar);
                arrayList.add(nVar);
                uVar.j(in.swiggy.android.dodineoutwidgets.di.a.m(), nVar);
                jVar.f8880a = "waitForCaptureResult";
            } catch (Exception e2) {
                mVar.a(e2);
            }
            androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(mVar), new b(this), in.swiggy.android.dodineoutwidgets.di.a.m());
            b bVar = new b(this);
            androidx.camera.core.impl.utils.futures.b bVarF2 = androidx.camera.core.impl.utils.futures.k.f(bVarF, new i.c(bVar, 8), in.swiggy.android.dodineoutwidgets.di.a.m());
            this.f1980f = bVarF2;
            io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(this, arrayList, uVar, 3);
            bVarF2.addListener(new androidx.camera.core.impl.utils.futures.j(i2, bVarF2, cVar), in.swiggy.android.dodineoutwidgets.di.a.m());
            this.f1976a = true;
        }
    }

    public synchronized void b(in.swiggy.android.mvvm.base.a aVar) {
        in.swiggy.android.listingkit.handlers.c cVar;
        aVar.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) ((Lazy) this.f1980f).getF87262a()).getCart();
        if ((this.f1976a || (cart != null && cart.c0(((ListingMenuItem) this.b).getMenuItem()) == 1)) && (cVar = (in.swiggy.android.listingkit.handlers.c) this.f1978d) != null) {
            cVar.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.c((DishCollectionType) this.f1979e), aVar);
        }
    }

    public int d() {
        return ((s2) ((g1) this.f1977c)).i();
    }

    public List e(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        List list = (List) ((Map) ((Lazy) this.f1980f).getF87262a()).get(kotlin.jvm.internal.q.a(listingCardEntity.getClass()));
        List list2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List listD = ((in.swiggy.android.widget.compose.kit.f) it.next()).d(listingCardEntity, hVar);
                if (listD.isEmpty()) {
                    listD = null;
                }
                if (listD != null) {
                    list2 = listD;
                    break;
                }
            }
        }
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        return j(list2, listingCardEntity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(boolean z) {
        ViewPager2 viewPager2 = (ViewPager2) this.b;
        androidx.recyclerview.widget.v0 adapter = viewPager2.getAdapter();
        in.swiggy.android.commonsui.viewpager.b bVar = adapter instanceof in.swiggy.android.commonsui.viewpager.b ? (in.swiggy.android.commonsui.viewpager.b) adapter : null;
        Fragment fragmentE = bVar != null ? bVar.E(viewPager2.getCurrentItem()) : 0;
        if (fragmentE != 0 && fragmentE.isVisible() && (fragmentE instanceof in.swiggy.android.bottombar.interfaces.d)) {
            ((in.swiggy.android.bottombar.interfaces.d) fragmentE).J0(z);
        }
    }

    public void g(boolean z) {
        this.f1976a = z;
    }

    public void h(String str, Bundle bundle, boolean z) {
        com.google.common.base.k kVar = (com.google.common.base.k) this.f1978d;
        in.swiggy.android.discovery.tabs.a aVar = (in.swiggy.android.discovery.tabs.a) this.f1977c;
        Set<in.swiggy.android.discovery.tabs.mapper.interfaces.a> set = aVar.f42614d;
        in.swiggy.android.discovery.tabs.mapper.b bVar = aVar.b;
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) this.f1979e;
        ViewPager2 viewPager2 = (ViewPager2) this.b;
        if (this.f1976a) {
            ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c();
                viewPager2.setLayoutParams(layoutParams);
            }
        } else if (z && bVar.f42618a.d(str)) {
            ViewGroup.LayoutParams layoutParams2 = viewPager2.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams2.height = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() - viewPager2.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_96dp);
                viewPager2.setLayoutParams(layoutParams2);
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = viewPager2.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams3.height = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c();
                viewPager2.setLayoutParams(layoutParams3);
            }
        }
        Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
        String strZ = StringsKt.Z(str, RemoteSettings.FORWARD_SLASH_STRING);
        String strG = bVar.f42618a.g(str);
        for (in.swiggy.android.discovery.tabs.mapper.interfaces.a aVar2 : set) {
            if (aVar2.a(strZ)) {
                Function0 function0C = aVar2.c(strG);
                Lazy lazy2 = in.swiggy.android.bottombar.l.f30816a;
                String strZ2 = StringsKt.Z(str, RemoteSettings.FORWARD_SLASH_STRING);
                for (in.swiggy.android.discovery.tabs.mapper.interfaces.a aVar3 : set) {
                    if (aVar3.a(strZ2)) {
                        Bundle bundleB = aVar3.b(str);
                        if (bundleB != null) {
                            bundleB.putBoolean("excludePageTabs", bundle != null ? bundle.getBoolean("excludePageTabs") : false);
                            bundleB.putBoolean("IS_LAUNCHED_FROM_HOME", bundle != null ? bundle.getBoolean("IS_LAUNCHED_FROM_HOME") : false);
                        } else {
                            bundleB = null;
                        }
                        String strF = str.length() == 0 ? null : aVar.f42612a.F(str);
                        int iB = aVar.b(str);
                        String str2 = kVar.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        int iB2 = aVar.b(str2);
                        if (strF != null) {
                            if (iB2 != iB) {
                                f(false);
                            }
                            kVar.b = strF;
                            androidx.recyclerview.widget.v0 adapter = viewPager2.getAdapter();
                            in.swiggy.android.commonsui.viewpager.b bVar2 = adapter instanceof in.swiggy.android.commonsui.viewpager.b ? (in.swiggy.android.commonsui.viewpager.b) adapter : null;
                            if (bVar2 != null) {
                                String str3 = strF;
                                in.swiggy.android.commonsui.viewpager.b bVar3 = bVar2;
                                bVar3.D(str3, function0C, new androidx.compose.animation.core.a(bVar3, str3, this, bundleB, 19));
                            }
                        }
                        if (iB != -1) {
                            ((p0) this.f1980f).invoke(Integer.valueOf(iB));
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException("Cannot find bundle for deeplink ".concat(strZ2).toString());
            }
        }
        com.google.gson.internal.c.j(strG, "Cannot find initializer for deeplink ");
    }

    public void i(PreviewView$StreamState previewView$StreamState) {
        synchronized (this) {
            try {
                if (((PreviewView$StreamState) this.f1978d).equals(previewView$StreamState)) {
                    return;
                }
                this.f1978d = previewView$StreamState;
                in.swiggy.android.instamart_widgets.di.b.s("StreamStateObserver", "Update Preview stream state to " + previewView$StreamState);
                ((MutableLiveData) this.f1977c).postValue(previewView$StreamState);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List j(List list, ListingCardEntity listingCardEntity) {
        String anchorName;
        c cVar;
        IScrollAnchor iScrollAnchor = listingCardEntity instanceof IScrollAnchor ? (IScrollAnchor) listingCardEntity : null;
        if (iScrollAnchor != null && (anchorName = iScrollAnchor.getAnchorName()) != null) {
            if (StringsKt.T(anchorName)) {
                anchorName = null;
            }
            if (anchorName != null) {
                v0 v0Var = new v0(iScrollAnchor.getScrollAnchorId(), anchorName, iScrollAnchor.getAnchorItemCount(), iScrollAnchor.getBehaviourType());
                List list2 = list;
                ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                int i2 = 0;
                for (Object obj : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    h0 h0VarC = (h0) obj;
                    if (i2 == 0 && h0VarC.f69894g == null) {
                        cVar = this;
                        h0VarC = c(cVar, h0VarC, null, false, v0Var, 3);
                    } else {
                        cVar = this;
                    }
                    arrayList.add(h0VarC);
                    this = cVar;
                    i2 = i3;
                }
                return arrayList;
            }
        }
        return list;
    }

    @Override // androidx.camera.core.impl.y0
    public void onError(Throwable th) {
        androidx.camera.core.impl.utils.futures.d dVar = (androidx.camera.core.impl.utils.futures.d) this.f1980f;
        if (dVar != null) {
            dVar.cancel(false);
            this.f1980f = null;
        }
        i(PreviewView$StreamState.IDLE);
    }

    public c(ListingMenuItem listingMenuItem, ICartServiceProvider iCartServiceProvider, in.swiggy.android.listingkit.handlers.c cVar, DishCollectionType dishCollectionType) {
        listingMenuItem.getClass();
        dishCollectionType.getClass();
        this.b = listingMenuItem;
        this.f1977c = iCartServiceProvider;
        this.f1978d = cVar;
        this.f1979e = dishCollectionType;
        this.f1980f = LazyKt.lazy(new in.swiggy.android.widget_item_textbanner.c(this, 2));
    }

    public c(float f2, Function1 function1) {
        this.b = function1;
        this.f1977c = kotlinx.coroutines.flow.i.a(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f1978d = kotlinx.coroutines.flow.k.b(0, 1, BufferOverflow.DROP_OLDEST, 1);
        androidx.compose.material.pullrefresh.a aVar = new androidx.compose.material.pullrefresh.a();
        aVar.f5831a = f2;
        this.f1980f = aVar;
    }

    public c(Set set, boolean z, Map map, Function1 function1, BusinessLine businessLine, ThemeCategories themeCategories) {
        set.getClass();
        businessLine.getClass();
        themeCategories.getClass();
        this.f1976a = z;
        this.b = map;
        this.f1977c = function1;
        this.f1978d = businessLine;
        this.f1979e = themeCategories;
        this.f1980f = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(set, 3));
    }

    public c(y yVar) {
        yVar.getClass();
        this.b = yVar;
        this.f1977c = new LinkedHashSet();
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f1978d = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
    }

    public c(ViewPager2 viewPager2, in.swiggy.android.discovery.tabs.a aVar, com.google.common.base.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, p0 p0Var) {
        viewPager2.getClass();
        kVar.getClass();
        cVar.getClass();
        this.b = viewPager2;
        this.f1977c = aVar;
        this.f1978d = kVar;
        this.f1979e = cVar;
        this.f1980f = p0Var;
    }

    public c(int i2, float f2, f0 f0Var) {
        this.b = f0Var;
        this.f1977c = androidx.compose.runtime.j.p(i2);
        this.f1978d = androidx.compose.runtime.j.o(f2);
        this.f1980f = new w0(i2, 30, 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(u uVar, MutableLiveData mutableLiveData, i iVar) {
        this.f1976a = false;
        this.b = uVar;
        this.f1977c = mutableLiveData;
        this.f1979e = iVar;
        synchronized (this) {
            this.f1978d = (PreviewView$StreamState) mutableLiveData.getValue();
        }
    }
}
