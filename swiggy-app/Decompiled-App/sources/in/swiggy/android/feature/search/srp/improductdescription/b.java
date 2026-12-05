package in.swiggy.android.feature.search.srp.improductdescription;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.dynamic.d;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.base.g;
import in.swiggy.android.feature.search.instamart.h;
import in.swiggy.android.imCart.listeners.j;
import in.swiggy.android.imCart.y;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItemEntity;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuMeta;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends g implements in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a {
    public final d A0;
    public final h C0;
    public final a D;
    public final y E;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b F;
    public MartMenuItemEntity G;
    public int H;
    public String I;
    public String J;
    public String K;
    public in.swiggy.android.analytics.interfaces.a L;
    public dagger.b M;
    public dagger.b N;
    public io.reactivex.processors.b O;
    public final ObservableField P;
    public final ObservableInt Q;
    public final ObservableField R;
    public final ObservableInt S;
    public final ObservableInt T;
    public final ObservableField U;
    public final ObservableField V;
    public final ObservableInt W;
    public final ObservableInt X;
    public final ObservableInt Y;
    public final ObservableInt Z;
    public final ObservableBoolean c0;
    public final in.swiggy.android.commonsui.viewpager.indicatordots.b c1;
    public final in.swiggy.android.feature.landing.service.a e1;
    public final ObservableField p0;

    public b(a aVar, y yVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, k kVar, SharedPreferences sharedPreferences) {
        aVar.getClass();
        yVar.getClass();
        bVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        this.D = aVar;
        this.E = yVar;
        this.F = bVar;
        this.P = new ObservableField("");
        this.Q = new ObservableInt();
        this.R = new ObservableField();
        this.S = new ObservableInt(0);
        this.T = new ObservableInt(4);
        this.U = new ObservableField("");
        this.V = new ObservableField("");
        this.W = new ObservableInt(4);
        this.X = new ObservableInt(4);
        this.Y = new ObservableInt();
        this.Z = new ObservableInt();
        this.c0 = new ObservableBoolean(false);
        this.p0 = new ObservableField();
        this.A0 = new d((byte) 0, 17);
        this.C0 = new h(new InstamartProductDescriptionViewModel$instamartViewCartViewModel$1(1, this, b.class, "onCartVisibilityChange", "onCartVisibilityChange(Z)V", 0), new j(yVar, kVar, sharedPreferences), ((in.swiggy.android.discovery.datamanager.c) bVar).w(), false);
        this.c1 = new in.swiggy.android.commonsui.viewpager.indicatordots.b(this, 2);
        this.e1 = new in.swiggy.android.feature.landing.service.a(this, 12);
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableField H3() {
        return this.p0;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        io.reactivex.processors.b bVar = this.O;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        this.z = false;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        io.reactivex.processors.b bVar = this.O;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        super.P3();
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableBoolean U2() {
        return this.c0;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws JSONException {
        RequestContextMetadata contextMetadata;
        Bundle bundle = this.f57508a;
        if (bundle != null) {
            String string = bundle.getString("arg_instamart_product");
            if (string != null) {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                aVar.getClass();
                this.G = new MartMenuItemEntity((MartMenuItem) aVar.b(string, MartMenuItem.INSTANCE.serializer()), null, 2, null);
            }
            this.H = bundle.getInt("arg_item_position", 0);
            this.I = bundle.getString("arg_query");
            this.J = bundle.getString("arg_query_unique_id");
            this.K = bundle.getString("arg_grid_id");
        }
        MartMenuItemEntity martMenuItemEntity = this.G;
        a aVar2 = this.D;
        if (martMenuItemEntity == null) {
            FragmentActivity activity = aVar2.f50503c.getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        dagger.b bVar = this.M;
        if (bVar == null) {
            Intrinsics.l("instamartViewCartViewModelInjector");
            throw null;
        }
        h hVar = this.C0;
        bVar.injectMembers(hVar);
        hVar.e();
        MartMenuItemEntity martMenuItemEntity2 = this.G;
        if (martMenuItemEntity2 != null) {
            List<MartMenuVariation> variations = martMenuItemEntity2.getData().getVariations();
            if (!variations.isEmpty()) {
                MartMenuVariation martMenuVariation = variations.get(0);
                String listingDescription = martMenuVariation.getPrice().getOfferApplied().getListingDescription();
                this.Q.f(f4().a(in.swiggy.android.dls.g.green5));
                boolean zT = StringsKt.T(listingDescription);
                ObservableInt observableInt = this.T;
                if (zT || StringsKt__StringsKt.split$default(listingDescription, new String[]{" "}, false, 0, 6, null).size() != 2) {
                    observableInt.f(4);
                } else {
                    observableInt.f(0);
                    this.P.f(listingDescription);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = martMenuVariation.getImages().iterator();
                while (it.hasNext()) {
                    c cVar = new c((String) it.next());
                    dagger.b bVar2 = this.N;
                    if (bVar2 == null) {
                        Intrinsics.l("instamartProductImageViewModelInjector");
                        throw null;
                    }
                    bVar2.injectMembers(cVar);
                    arrayList.add(cVar);
                }
                this.R.f(arrayList);
                MartMenuMeta meta = martMenuVariation.getMeta();
                boolean zT2 = StringsKt.T(meta.getLongDescription());
                ObservableInt observableInt2 = this.W;
                if (zT2) {
                    observableInt2.f(8);
                } else {
                    this.U.f(meta.getLongDescription());
                    observableInt2.f(0);
                }
                boolean zT3 = StringsKt.T(meta.getDisclaimer());
                ObservableInt observableInt3 = this.X;
                if (zT3) {
                    observableInt3.f(8);
                } else {
                    this.V.f(meta.getDisclaimer());
                    observableInt3.f(0);
                }
            }
        }
        if (((in.swiggy.android.discovery.datamanager.c) this.F).w()) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartProductDescriptionViewModel$listenForCartChanges$1(this, null), 3);
            n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartProductDescriptionViewModel$listenForCartChanges$2(this, null), 3);
        }
        this.Y.f(Y3().n(aVar2.f50503c.getActivity() instanceof HomeActivity ? in.swiggy.android.commonsui.ui.g.dimen_56dp : in.swiggy.android.commonsui.ui.g.dimen_0dp));
        hVar.f50418k = true;
        hVar.d(true);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        MartMenuItemEntity martMenuItemEntity3 = this.G;
        String requestId = (martMenuItemEntity3 == null || (contextMetadata = martMenuItemEntity3.getContextMetadata()) == null) ? null : contextMetadata.getRequestId();
        MartMenuItemEntity martMenuItemEntity4 = this.G;
        String widgetId = martMenuItemEntity4 != null ? martMenuItemEntity4.getWidgetId() : null;
        aVar3.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        in.swiggy.android.analytics.interfaces.a aVar4 = this.L;
        if (aVar4 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        MartMenuItemEntity martMenuItemEntity5 = this.G;
        String strM = martMenuItemEntity5 != null ? w.m(martMenuItemEntity5.getData().getStoreInfo().getStoreId(), "~", martMenuItemEntity5.getData().getProductId()) : null;
        int i2 = this.H;
        JSONObject jSONObject = new JSONObject();
        String str = this.K;
        if (str != null) {
            jSONObject.put("grid", str);
        }
        String str2 = this.J;
        if (str2 != null) {
            jSONObject.put("queryUniqueId", str2);
        }
        String str3 = this.I;
        if (str3 != null) {
            jSONObject.put("query", str3);
        }
        String string2 = JSONObjectInstrumentation.toString(jSONObject);
        string2.getClass();
        aVar4.a(aVar4.s("search-pl", "impression-item-image-view", strM, i2, string2, mapC));
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final d o3() {
        return this.A0;
    }
}
