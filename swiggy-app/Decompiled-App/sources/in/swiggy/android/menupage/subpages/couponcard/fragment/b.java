package in.swiggy.android.menupage.subpages.couponcard.fragment;

import android.os.Bundle;
import android.text.SpannableString;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.viewmodelfactoryutils.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] F;
    public final MutableLiveData A;
    public final MutableLiveData B;
    public final e C;
    public final a D;
    public final a E;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.offers.a f56560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.b f56561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f56562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f56563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f56564h;
    public d t;
    public final f v;
    public PostableOfferRequest w;
    public final ObservableInt x;
    public final ObservableField y;
    public final ObservableField z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f56565i = new ObservableField("");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f56566j = new ObservableField("");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f56567k = new ObservableField("");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f56568l = new ObservableField("");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f56569m = new ObservableField("");
    public final ObservableField n = new ObservableField("");
    public final ObservableInt o = new ObservableInt(in.swiggy.android.foodcommons.b.dark_peach);
    public final ObservableArrayList p = new ObservableArrayList();
    public final ObservableBoolean q = new ObservableBoolean(true);
    public final ObservableBoolean r = new ObservableBoolean(false);
    public final ObservableBoolean s = new ObservableBoolean(false);
    public final ObservableField u = new ObservableField(new SpannableString(""));

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(b.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        F = new k[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [in.swiggy.android.menupage.subpages.couponcard.fragment.a] */
    /* JADX WARN: Type inference failed for: r0v20, types: [in.swiggy.android.menupage.subpages.couponcard.fragment.a] */
    public b() {
        final int i2 = 1;
        final int i3 = 0;
        int i4 = h.connection_error;
        f fVar = new f();
        fVar.f68431f = h.image_placeholder;
        fVar.f68436k = null;
        fVar.f68437l = null;
        Boolean bool = Boolean.FALSE;
        fVar.f68438m = new ObservableField(bool);
        fVar.n = new MutableLiveData(bool);
        fVar.o = new ObservableInt(8);
        fVar.p = new ObservableInt(-1);
        fVar.q = new ObservableInt(-1);
        fVar.X3(i4, null, null, null, null);
        this.v = fVar;
        this.w = new PostableOfferRequest(null, 15, null);
        this.x = new ObservableInt(0);
        this.y = new ObservableField(bool);
        this.z = new ObservableField(0);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.A = mutableLiveData;
        this.B = mutableLiveData;
        this.C = new e(28);
        this.D = new Function0(this) { // from class: in.swiggy.android.menupage.subpages.couponcard.fragment.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        bVar.s.f(false);
                        bVar.r.f(true);
                        n.w(ViewModelKt.getViewModelScope(bVar), null, null, new MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1(bVar, null), 3);
                        break;
                    default:
                        bVar.A.setValue(new l(in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.a.f56609a));
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.E = new Function0(this) { // from class: in.swiggy.android.menupage.subpages.couponcard.fragment.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        bVar.s.f(false);
                        bVar.r.f(true);
                        n.w(ViewModelKt.getViewModelScope(bVar), null, null, new MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1(bVar, null), 3);
                        break;
                    default:
                        bVar.A.setValue(new l(in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.a.f56609a));
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public final ObservableField R3() {
        return this.z;
    }

    public final MutableLiveData S3() {
        return this.B;
    }

    public final in.swiggy.android.mvvm.services.k T3() {
        in.swiggy.android.mvvm.services.k kVar = this.f56564h;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        PostableOfferRequest postableOfferRequest;
        Bundle bundle = (Bundle) this.C.getValue(this, F[0]);
        if (bundle == null || (postableOfferRequest = (PostableOfferRequest) bundle.getParcelable("offer_details")) == null) {
            postableOfferRequest = new PostableOfferRequest(null, 15, null);
        }
        this.w = postableOfferRequest;
        dagger.b bVar = this.f56561e;
        if (bVar == null) {
            Intrinsics.l("illustrationDetailsViewmodelInjector");
            throw null;
        }
        bVar.injectMembers(this.v);
        this.r.f(true);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuCouponCardBottomSheetViewModel$fetchCouponOffer$1(this, null), 3);
        c cVar = this.f56562f;
        if (cVar != null) {
            this.x.f((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()) * 0.8d));
        } else {
            Intrinsics.l("contextService");
            throw null;
        }
    }
}
