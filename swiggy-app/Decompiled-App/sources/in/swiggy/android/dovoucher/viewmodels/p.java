package in.swiggy.android.dovoucher.viewmodels;

import androidx.camera.camera2.internal.f2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ kotlin.reflect.k[] U = {new MutablePropertyReference1Impl(p.class, "voucherId", "getVoucherId()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, p.class, "brandId", "getBrandId()Ljava/lang/String;", 0)};
    public in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b A;
    public boolean B;
    public final ArrayList C;
    public in.swiggy.android.commons.utils.contextservice.c D;
    public in.swiggy.android.mvvm.services.k E;
    public in.swiggy.android.doutils.viewmodels.a F;
    public in.swiggy.android.commonsui.utils.dls.j G;
    public in.swiggy.android.commonsui.utils.dls.i H;
    public in.swiggy.android.analytics.interfaces.a I;
    public in.swiggy.android.analytics.impl.a J;
    public in.swiggy.android.dovoucher.usecase.d K;
    public in.swiggy.android.dovoucher.repositories.a L;
    public final ObservableInt M;
    public final ObservableField N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableBoolean Q;
    public final ObservableBoolean R;
    public final ObservableField S;
    public in.swiggy.android.discovery.services.a T;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f2 f47549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f2 f47550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.dovoucher.usecase.f f47552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f47553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f47554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f47555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f47556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f47557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f47558m;
    public SkuData n;
    public final ObservableBoolean o;
    public final ObservableArrayList p;
    public final ObservableBoolean q;
    public final MutableLiveData r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public final androidx.concurrent.futures.q v;
    public u1 w;
    public boolean x;
    public CTA y;
    public CTA z;

    public p(f2 f2Var, f2 f2Var2, String str) {
        str.getClass();
        this.f47549d = f2Var;
        this.f47550e = f2Var2;
        this.f47551f = str;
        int i2 = 28;
        this.f47554i = new in.swiggy.android.commonapp.navigator.e(i2);
        this.f47555j = new in.swiggy.android.commonapp.navigator.e(i2);
        this.f47556k = new MutableLiveData();
        this.f47557l = new MutableLiveData();
        this.f47558m = new MutableLiveData(null);
        this.o = new ObservableBoolean(false);
        this.p = new ObservableArrayList();
        this.q = new ObservableBoolean(false);
        this.r = new MutableLiveData(Boolean.FALSE);
        this.s = new ObservableBoolean(false);
        this.t = new ObservableBoolean(false);
        this.u = new ObservableBoolean(false);
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.v = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        this.C = new ArrayList();
        this.M = new ObservableInt(0);
        this.N = new ObservableField();
        this.O = new ObservableField();
        this.P = new ObservableField();
        this.Q = new ObservableBoolean(false);
        this.R = new ObservableBoolean(false);
        this.S = new ObservableField();
    }

    public static final void R3(p pVar) {
        pVar.S.f(pVar.Z3().getString(in.swiggy.android.dovoucher.d.dinecash_redeem_error));
        pVar.Q.f(false);
        pVar.R.f(true);
    }

    public final void S3(AnalyticsData analyticsData) {
        String screenName;
        String impressionObjectName;
        String value;
        Integer position;
        in.swiggy.android.analytics.interfaces.a aVarA4 = a4();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "voucher_half_card";
        }
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "cta_list_impression";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "cta_list_value";
        }
        a4().a(aVarA4.s(screenName, impressionObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final void T3(String str, String str2) {
        u1 u1Var = this.w;
        if (u1Var == null || !u1Var.a()) {
            this.s.f(true);
            this.t.f(false);
            this.u.f(false);
            this.w = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new VoucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1(null, str2, this, str), 2);
        }
    }

    public final in.swiggy.android.doutils.viewmodels.a U3() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.F;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    public final MutableLiveData V3() {
        return this.r;
    }

    public final in.swiggy.android.dls.imageloading.e W3(int i2, String str) {
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                try {
                    if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                    }
                } catch (Exception unused) {
                }
                if (str != null) {
                    in.swiggy.android.commonsui.utils.dls.j jVar = this.G;
                    if (jVar == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                    in.swiggy.android.commonsui.utils.dls.i iVar = this.H;
                    if (iVar != null) {
                        return new in.swiggy.android.dls.imageloading.e(str, aVarA, in.swiggy.android.commonsui.utils.dls.i.c(iVar, i2, false, null, false, 30));
                    }
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
            }
        }
        return null;
    }

    public final LiveData X3() {
        return this.f47556k;
    }

    public final MutableLiveData Y3() {
        return this.f47557l;
    }

    public final in.swiggy.android.mvvm.services.k Z3() {
        in.swiggy.android.mvvm.services.k kVar = this.E;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a a4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.I;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a b4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.f47553h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final in.swiggy.android.dovoucher.usecase.d c4() {
        in.swiggy.android.dovoucher.usecase.d dVar = this.K;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("voucherCartSyncManager");
        throw null;
    }

    public final MutableLiveData d4() {
        return this.f47558m;
    }

    public final void e4(DealInformation dealInformation, boolean z) {
        SkuData skuData = this.n;
        if (skuData == null) {
            return;
        }
        kotlinx.coroutines.n.w(this.v, null, null, new VoucherDetailCardViewModel$handleIncrementClick$1(this, skuData, dealInformation, null), 3);
        if (z) {
            in.swiggy.android.analytics.impl.a aVar = this.J;
            if (aVar == null) {
                Intrinsics.l("swiggyEventLogger");
                throw null;
            }
            SkuInfoData info = skuData.getInfo();
            String voucherId = info != null ? info.getVoucherId() : null;
            if (voucherId == null) {
                voucherId = "";
            }
            aVar.f(voucherId);
        }
    }

    public final void f4(AnalyticsData analyticsData) {
        String screenName;
        String clickObjectName;
        String value;
        Integer position;
        in.swiggy.android.analytics.interfaces.a aVarA4 = a4();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "voucher_half_card";
        }
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "cta_list_click";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "cta_list_value";
        }
        a4().d(aVarA4.s(screenName, clickObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final void g4(SkuData skuData) {
        skuData.getClass();
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) b4()).T();
        ObservableBoolean observableBoolean = this.Q;
        if (zT) {
            if (observableBoolean.b) {
                return;
            }
            kotlinx.coroutines.n.w(this.v, null, null, new VoucherDetailCardViewModel$onRedeemCtaClickEvent$1(this, skuData, null), 3);
            return;
        }
        observableBoolean.f(false);
        this.R.f(true);
        in.swiggy.android.discovery.services.a aVar = this.T;
        if (aVar != null) {
            aVar.e(this.f47551f, false);
        }
    }

    public final void h4(SkuData skuData, in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar) {
        skuData.getClass();
        c4().h(this.M, skuData, bVar);
    }

    public final void i4(in.swiggy.android.discovery.services.a aVar) {
        this.T = aVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        U3().f47371f = new k(this, 1);
        kotlin.reflect.k[] kVarArr = U;
        String str = (String) this.f47554i.getValue(this, kVarArr[0]);
        String str2 = (String) this.f47555j.getValue(this, kVarArr[1]);
        if (str == null || StringsKt.T(str) || str2 == null || StringsKt.T(str2)) {
            return;
        }
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("-", "voucher_half_card"));
        T3(str, str2);
    }

    public final void j4(boolean z) {
        this.B = z;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        u1 u1Var = this.w;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        kotlinx.coroutines.n.h(this.v, null);
    }
}
