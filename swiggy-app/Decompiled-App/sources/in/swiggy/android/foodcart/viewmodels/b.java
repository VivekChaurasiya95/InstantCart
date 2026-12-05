package in.swiggy.android.foodcart.viewmodels;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.d;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.base.g;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends g {
    public static final /* synthetic */ int Y1 = 0;
    public in.swiggy.android.tejas.commons.transformers.c A0;
    public in.swiggy.android.dish.impl.a A1;
    public in.swiggy.android.tejas.commons.transformers.c C0;
    public dagger.a C1;
    public final IFeatureFlags D;
    public final ICartServiceProvider E;
    public final in.swiggy.android.foodcart.activityservices.impl.b F;
    public Drawable O;
    public k0 P;
    public int V1;
    public in.swiggy.android.commons.utils.a c0;
    public dagger.b c1;
    public dagger.b e1;
    public in.swiggy.android.tejas.im.utils.a p0;
    public dagger.b x1;
    public dagger.b y1;
    public final ObservableBoolean G = new ObservableBoolean(false);
    public final ObservableBoolean H = new ObservableBoolean(false);
    public final ObservableBoolean I = new ObservableBoolean(true);
    public final ObservableArrayList J = new ObservableArrayList();
    public final ObservableField K = new ObservableField("");
    public final ObservableField L = new ObservableField("");
    public final ObservableField M = new ObservableField("");
    public final ObservableField N = new ObservableField("");
    public final ObservableField Q = new ObservableField();
    public final ObservableField R = new ObservableField();
    public final ObservableBoolean S = new ObservableBoolean(false);
    public final ObservableBoolean T = new ObservableBoolean(false);
    public final ObservableField U = new ObservableField();
    public final Lazy V = LazyKt.lazy(new a(this, 0));
    public final Lazy W = LazyKt.lazy(new a(this, 1));
    public final Lazy X = LazyKt.lazy(new a(this, 2));
    public final Lazy Y = LazyKt.lazy(new a(this, 3));
    public final Lazy Z = LazyKt.lazy(new a(this, 4));
    public final Lazy g1 = LazyKt.lazy(new a(this, 5));
    public final Lazy p1 = LazyKt.lazy(new a(this, 6));
    public final HashMap T1 = new HashMap();
    public final HashMap U1 = new HashMap();
    public String W1 = "0";
    public final HashMap X1 = new HashMap();

    public b(in.swiggy.android.foodcart.activityservices.impl.b bVar, IFeatureFlags iFeatureFlags, ICartServiceProvider iCartServiceProvider) {
        this.F = bVar;
        this.D = iFeatureFlags;
        this.E = iCartServiceProvider;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        in.swiggy.android.foodcart.activityservices.impl.b bVar;
        if (i2 != 151 || (bVar = this.F) == null) {
            return;
        }
        ((m) bVar.f12629a).getActivity().finish();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.O = Y3().f(d.Q());
        k0 k0Var = new k0(false, "content-story", true, new in.swiggy.android.dls.compose.filterchip.c(this, 20), new a(this, 7), null, 352);
        dagger.b bVar = this.x1;
        if (bVar == null) {
            Intrinsics.l("landingViewCartMembersInjector");
            throw null;
        }
        bVar.injectMembers(k0Var);
        k0Var.n = p4();
        this.P = k0Var;
        k0Var.L();
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        ObservableBoolean observableBoolean;
        super.onDestroy();
        k0 k0Var = this.P;
        if (k0Var != null) {
            k0Var.e0();
        }
        k0 k0Var2 = this.P;
        if (k0Var2 == null || (observableBoolean = k0Var2.t2) == null) {
            return;
        }
        observableBoolean.f(false);
    }

    public final dagger.a p4() {
        dagger.a aVar = this.C1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final k0 q4() {
        return this.P;
    }

    public final BottomSheetBehavior r4() {
        in.swiggy.android.foodcart.activityservices.impl.b bVar = this.F;
        if (bVar != null) {
            return bVar.f51128i;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void s4(String str, String str2, String str3, String str4, boolean z, String str5) {
        str3.getClass();
        str4.getClass();
        boolean zEquals = str2.equals("click-swipe-up");
        ObservableField observableField = this.N;
        if (zEquals) {
            str4 = String.valueOf(this.U1.get(observableField.b));
        }
        String str6 = str4;
        switch (str2.hashCode()) {
            case -1388314522:
                if (str2.equals("impression-full-menu-button")) {
                    str5 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "collection_id", str5), CollectionLinkProcessor.QUERY_PARAM_REST_ID, String.valueOf(observableField.b));
                }
                break;
            case -641340237:
                if (str2.equals("click-swipe-up")) {
                    str5 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "collection_id", str5), CollectionLinkProcessor.QUERY_PARAM_REST_ID, String.valueOf(observableField.b));
                }
                break;
            case -166375526:
                if (str2.equals("click-view-full-menu")) {
                    str5 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "collection_id", str5), CollectionLinkProcessor.QUERY_PARAM_REST_ID, String.valueOf(observableField.b));
                }
                break;
            case 744613975:
                if (str2.equals("impression-item")) {
                    str5 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "collection_id", str5), CollectionLinkProcessor.QUERY_PARAM_REST_ID, String.valueOf(observableField.b));
                }
                break;
            case 1540774599:
                if (str2.equals("click-full-menu-button")) {
                    str5 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "collection_id", str5), CollectionLinkProcessor.QUERY_PARAM_REST_ID, String.valueOf(observableField.b));
                }
                break;
        }
        in.swiggy.android.analytics.gtm.c cVarQ = b4().q(str, str2, str3, str6, str5);
        if (z) {
            b4().d(cVarQ);
        } else {
            b4().a(cVarQ);
        }
    }
}
