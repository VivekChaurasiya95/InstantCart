package in.swiggy.android.reels.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.usecases.a1;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dodineoutwidgets.viewmodels.h;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.restaurant.commons.services.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/reels/fragment/ReelsFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/reels/fragment/e;", "Lin/swiggy/android/reels/databinding/b;", "Lin/swiggy/android/bottombar/interfaces/c;", "Lin/swiggy/android/bottombar/interfaces/d;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/reels/interfaces/d;", "<init>", "()V", "reels"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelsFragment extends BaseFragment implements in.swiggy.android.bottombar.interfaces.c, in.swiggy.android.bottombar.interfaces.d, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.reels.interfaces.d {
    public static final /* synthetic */ int V1 = 0;
    public final Lazy A0;
    public int A1;
    public in.swiggy.android.reels.player.impl.d C0;
    public a1 C1;
    public in.swiggy.android.dynamicwidget.a T1;
    public final in.swiggy.android.imOverlay.ui.b U1;
    public k c0;
    public in.swiggy.android.mxn.feature.dineout.viewModels.services.c c1;
    public i e1;
    public SharedPreferences g1;
    public final Lazy p0;
    public final Lazy p1;
    public ObservableBoolean x1;
    public boolean y1;

    public ReelsFragment() {
        super(in.swiggy.android.reels.d.fragment_reels, q.a(e.class));
        final int i2 = 0;
        this.p0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.reels.fragment.a
            public final /* synthetic */ ReelsFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i3 = i2;
                ReelsFragment reelsFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = ReelsFragment.V1;
                        Bundle arguments = reelsFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("is_shown_with_bottom_bar") : false);
                    case 1:
                        int i5 = ReelsFragment.V1;
                        Bundle arguments2 = reelsFragment.getArguments();
                        if (arguments2 == null || (string = arguments2.getString("business_line")) == null) {
                            string = "BUSINESS_LINE_DINEOUT";
                        }
                        return new in.swiggy.android.reels.view.c(string, reelsFragment.C1());
                    default:
                        in.swiggy.android.reels.player.impl.d dVar = reelsFragment.C0;
                        if (dVar != null) {
                            return dVar;
                        }
                        Intrinsics.l("multiPlayerImpl");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.reels.fragment.a
            public final /* synthetic */ ReelsFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i4 = i3;
                ReelsFragment reelsFragment = this.b;
                switch (i4) {
                    case 0:
                        int i5 = ReelsFragment.V1;
                        Bundle arguments = reelsFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("is_shown_with_bottom_bar") : false);
                    case 1:
                        int i6 = ReelsFragment.V1;
                        Bundle arguments2 = reelsFragment.getArguments();
                        if (arguments2 == null || (string = arguments2.getString("business_line")) == null) {
                            string = "BUSINESS_LINE_DINEOUT";
                        }
                        return new in.swiggy.android.reels.view.c(string, reelsFragment.C1());
                    default:
                        in.swiggy.android.reels.player.impl.d dVar = reelsFragment.C0;
                        if (dVar != null) {
                            return dVar;
                        }
                        Intrinsics.l("multiPlayerImpl");
                        throw null;
                }
            }
        });
        final int i4 = 2;
        this.p1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.reels.fragment.a
            public final /* synthetic */ ReelsFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i5 = i4;
                ReelsFragment reelsFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = ReelsFragment.V1;
                        Bundle arguments = reelsFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("is_shown_with_bottom_bar") : false);
                    case 1:
                        int i7 = ReelsFragment.V1;
                        Bundle arguments2 = reelsFragment.getArguments();
                        if (arguments2 == null || (string = arguments2.getString("business_line")) == null) {
                            string = "BUSINESS_LINE_DINEOUT";
                        }
                        return new in.swiggy.android.reels.view.c(string, reelsFragment.C1());
                    default:
                        in.swiggy.android.reels.player.impl.d dVar = reelsFragment.C0;
                        if (dVar != null) {
                            return dVar;
                        }
                        Intrinsics.l("multiPlayerImpl");
                        throw null;
                }
            }
        });
        new LinkedHashMap();
        this.U1 = new in.swiggy.android.imOverlay.ui.b(this, 21);
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void A() {
        try {
            kotlin.k kVar = Result.b;
            LifecycleOwner parentFragment = getParentFragment();
            in.swiggy.android.reels.interfaces.b bVar = parentFragment instanceof in.swiggy.android.reels.interfaces.b ? (in.swiggy.android.reels.interfaces.b) parentFragment : null;
            if (bVar != null) {
                ((DiscoveryWrapperFragment) bVar).H1().f();
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
        LayoutInflater.Factory activity = getActivity();
        in.swiggy.android.reels.interfaces.a aVar = activity instanceof in.swiggy.android.reels.interfaces.a ? (in.swiggy.android.reels.interfaces.a) activity : null;
        if (aVar != null) {
            ((o) ((t) ((HomeActivity) aVar).u1().get())).E();
        }
        B1().k();
        Object objW = CollectionsKt.W(((in.swiggy.android.reels.databinding.b) t1()).D.getCurrentItem(), ((e) u1()).S3());
        in.swiggy.android.mxn.feature.reels.a aVar2 = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
        if (aVar2 != null) {
            aVar2.f();
        }
        A1().y();
        in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar = this.c1;
        if (cVar == null) {
            Intrinsics.l("favouriteService");
            throw null;
        }
        cVar.a();
        i iVar = this.e1;
        if (iVar == null) {
            Intrinsics.l("saveRestaurantService");
            throw null;
        }
        iVar.c();
        ((e) u1()).P3();
        h hVarT3 = ((e) u1()).T3();
        hVarT3.f46799j.f(false);
        hVarT3.a();
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(getActivity(), ((e) u1()).W3());
    }

    public final in.swiggy.android.reels.view.c A1() {
        return (in.swiggy.android.reels.view.c) this.A0.getF87262a();
    }

    public final in.swiggy.android.reels.player.impl.d B1() {
        return (in.swiggy.android.reels.player.impl.d) this.p1.getF87262a();
    }

    public final boolean C1() {
        return ((Boolean) this.p0.getF87262a()).booleanValue();
    }

    public final void D1() {
        int size = B1().d().size();
        if (size < ((e) u1()).S3().size()) {
            Iterable iterableSubList = ((e) u1()).S3().subList(size, ((e) u1()).S3().size());
            iterableSubList.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterableSubList) {
                if (obj instanceof in.swiggy.android.mxn.feature.reels.a) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.reels.player.impl.d dVarB1 = B1();
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((in.swiggy.android.mxn.feature.reels.a) it.next()).a().getData().q());
            }
            ObservableArrayList observableArrayListS3 = ((e) u1()).S3();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : observableArrayListS3) {
                if (obj2 instanceof in.swiggy.android.mxn.feature.reels.a) {
                    arrayList3.add(obj2);
                }
            }
            dVarB1.a(arrayList2, arrayList3);
            if (this.y1) {
                return;
            }
            this.y1 = true;
            B1().m();
            B1().l(((in.swiggy.android.reels.databinding.b) t1()).D.getCurrentItem(), ((e) u1()).X3());
        }
    }

    public final void E1() {
        String str;
        String str2;
        String str3;
        String requestId;
        String strA;
        String str4;
        String str5;
        Bundle arguments = getArguments();
        if (Intrinsics.e(arguments != null ? arguments.getString("business_line") : null, "BUSINESS_LINE_REGULAR")) {
            Object objW = CollectionsKt.W(this.A1, ((e) u1()).S3());
            in.swiggy.android.mxn.feature.reels.a aVar = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
            if (aVar instanceof in.swiggy.android.mxn.feature.reels.d) {
                in.swiggy.android.mxn.feature.reels.analytics.b bVarU3 = ((e) u1()).U3();
                in.swiggy.android.mxn.feature.reels.d dVar = (in.swiggy.android.mxn.feature.reels.d) aVar;
                Restaurant restaurantJ = dVar.a().getData().j();
                String str6 = (restaurantJ == null || (str5 = restaurantJ.mId) == null) ? "" : str5;
                MenuItem menuItemG = dVar.a().getData().g();
                String str7 = (menuItemG == null || (str4 = menuItemG.mId) == null) ? "" : str4;
                int iK = dVar.k();
                String strB = dVar.a().getData().b();
                in.swiggy.android.mxn.feature.reels.usecase.a aVarO = dVar.o();
                String str8 = (aVarO == null || (strA = aVarO.a()) == null) ? "" : strA;
                RequestContextMetadata contextMetadata = dVar.a().getContextMetadata();
                String str9 = (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? "" : requestId;
                RequestContextMetadata contextMetadata2 = dVar.a().getContextMetadata();
                String str10 = (contextMetadata2 == null || (str3 = contextMetadata2.getMetaData().get("veg_mode_state")) == null) ? "" : str3;
                RequestContextMetadata contextMetadata3 = dVar.a().getContextMetadata();
                String str11 = (contextMetadata3 == null || (str2 = contextMetadata3.getMetaData().get("filter_applied")) == null) ? "" : str2;
                RequestContextMetadata contextMetadata4 = dVar.a().getContextMetadata();
                bVarU3.a(iK, str6, str7, strB, str8, str9, str10, str11, (contextMetadata4 == null || (str = contextMetadata4.getMetaData().get("filter_state")) == null) ? "" : str);
            }
        }
    }

    public final void F1() {
        String str;
        String str2;
        String strA;
        String requestId;
        String str3;
        String str4;
        String str5;
        int currentItem = ((in.swiggy.android.reels.databinding.b) t1()).D.getCurrentItem();
        Object objW = CollectionsKt.W(currentItem, ((e) u1()).S3());
        in.swiggy.android.mxn.feature.reels.a aVar = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
        if (aVar == null) {
            return;
        }
        long jB = aVar.b();
        long jE = B1().e(currentItem);
        if (aVar instanceof in.swiggy.android.mxn.feature.reels.d) {
            in.swiggy.android.mxn.feature.reels.d dVar = (in.swiggy.android.mxn.feature.reels.d) aVar;
            in.swiggy.android.mxn.feature.reels.analytics.b bVarU3 = ((e) u1()).U3();
            Restaurant restaurantJ = dVar.a().getData().j();
            if (restaurantJ == null || (str = restaurantJ.mId) == null) {
                str = "";
            }
            MenuItem menuItemG = dVar.a().getData().g();
            if (menuItemG == null || (str2 = menuItemG.mId) == null) {
                str2 = "";
            }
            int iK = dVar.k();
            String strB = dVar.a().getData().b();
            in.swiggy.android.mxn.feature.reels.usecase.a aVarO = dVar.o();
            if (aVarO == null || (strA = aVarO.a()) == null) {
                strA = "";
            }
            RequestContextMetadata contextMetadata = dVar.a().getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "";
            }
            RequestContextMetadata contextMetadata2 = dVar.a().getContextMetadata();
            if (contextMetadata2 == null || (str3 = contextMetadata2.getMetaData().get("veg_mode_state")) == null) {
                str3 = "";
            }
            RequestContextMetadata contextMetadata3 = dVar.a().getContextMetadata();
            if (contextMetadata3 == null || (str4 = contextMetadata3.getMetaData().get("filter_applied")) == null) {
                str4 = "";
            }
            RequestContextMetadata contextMetadata4 = dVar.a().getContextMetadata();
            bVarU3.c(str, str2, iK, strB, jB, jE, strA, requestId, str3, str4, (contextMetadata4 == null || (str5 = contextMetadata4.getMetaData().get("filter_state")) == null) ? "" : str5);
        }
    }

    public final void H1(int i2) {
        ConstraintLayout constraintLayout = ((in.swiggy.android.reels.databinding.b) t1()).B;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), i2);
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        ((e) u1()).c4(z);
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((e) u1()).j();
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return BusinessLine.Invalid;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        B1().c();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        String strA;
        a1 a1Var = this.C1;
        if (a1Var != null) {
            ((e) u1()).S3().c(a1Var);
        }
        this.C1 = null;
        Object objW = CollectionsKt.W(this.A1, ((e) u1()).S3());
        in.swiggy.android.mxn.feature.reels.a aVar = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
        long jB = aVar != null ? aVar.b() : 0L;
        ((in.swiggy.android.reels.databinding.b) t1()).C.removeCallbacks(this.U1);
        long jE = B1().e(this.A1);
        if (aVar instanceof in.swiggy.android.reels.viewmodel.b) {
            in.swiggy.android.reels.viewmodel.b bVar = (in.swiggy.android.reels.viewmodel.b) aVar;
            in.swiggy.android.mxn.feature.reels.analytics.b bVarU3 = ((e) u1()).U3();
            String strE = bVar.a().getData().e();
            int iN = bVar.n();
            String strQ = bVar.a().getData().q();
            boolean zE = Intrinsics.e(bVar.c(), Boolean.TRUE);
            in.swiggy.android.mxn.feature.reels.usecase.a aVarO = bVar.o();
            if (aVarO == null || (strA = aVarO.a()) == null) {
                strA = "";
            }
            String str = strA;
            LinkedHashSet linkedHashSetM = bVar.m();
            ArrayList arrayList = new ArrayList(b0.q(linkedHashSetM, 10));
            Iterator it = linkedHashSetM.iterator();
            while (it.hasNext()) {
                arrayList.add(((in.swiggy.android.tejas.commons.feature.reels.a) it.next()).b());
            }
            LinkedHashSet linkedHashSetM2 = bVar.m();
            ArrayList arrayList2 = new ArrayList(b0.q(linkedHashSetM2, 10));
            Iterator it2 = linkedHashSetM2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((in.swiggy.android.tejas.commons.feature.reels.a) it2.next()).d());
            }
            LinkedHashSet linkedHashSetM3 = bVar.m();
            ArrayList arrayList3 = new ArrayList(b0.q(linkedHashSetM3, 10));
            Iterator it3 = linkedHashSetM3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((in.swiggy.android.tejas.commons.feature.reels.a) it3.next()).c());
            }
            bVarU3.b(strE, iN, strQ, jB, jE, zE, str, arrayList, arrayList2, arrayList3);
        } else {
            F1();
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((e) u1()).d4(false);
        s();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((e) u1()).d4(true);
        if (((e) u1()).Y3()) {
            return;
        }
        A();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        if (!C1()) {
            H1(0);
        }
        DlsIcon dlsIcon = ((in.swiggy.android.reels.databinding.b) t1()).w;
        dlsIcon.getClass();
        dlsIcon.setVisibility(0);
        B1().n(A1());
        B1().s(((in.swiggy.android.reels.databinding.b) t1()).D);
        B1().q(new in.swiggy.android.mvvm.viewmodels.address.e(this, 10));
        B1().p(new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 7));
        in.swiggy.android.reels.player.impl.d dVarB1 = B1();
        Context context = view.getContext();
        context.getClass();
        dVarB1.h(context);
        ((in.swiggy.android.reels.databinding.b) t1()).D.setOffscreenPageLimit(1);
        ((in.swiggy.android.reels.databinding.b) t1()).D.setOrientation(1);
        ((in.swiggy.android.reels.databinding.b) t1()).D.setAdapter(A1());
        ((in.swiggy.android.reels.databinding.b) t1()).D.f(new androidx.viewpager2.adapter.e(this, 4));
        this.C1 = new a1(this, 6);
        ((e) u1()).S3().a(this.C1);
        if (!((e) u1()).S3().isEmpty()) {
            D1();
        }
        ((e) u1()).V3().observe(getViewLifecycleOwner(), new m(new in.swiggy.android.nux.login.b(this, 12)));
        ObservableBoolean observableBoolean = this.x1;
        if (observableBoolean != null) {
            observableBoolean.z(new j(this, 9));
        } else {
            Intrinsics.l("isMuted");
            throw null;
        }
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void s() {
        F1();
        in.swiggy.android.reels.player.impl.d dVarB1 = B1();
        if (dVarB1 == null) {
            dVarB1 = null;
        }
        if (dVarB1 != null) {
            in.swiggy.android.reels.player.impl.d.r(dVarB1);
        }
        B1().j();
        Object objW = CollectionsKt.W(((in.swiggy.android.reels.databinding.b) t1()).D.getCurrentItem(), ((e) u1()).S3());
        in.swiggy.android.mxn.feature.reels.a aVar = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
        if (aVar != null) {
            aVar.d();
        }
        A1().x();
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void v(boolean z) {
        ((e) u1()).e4(z);
    }
}
