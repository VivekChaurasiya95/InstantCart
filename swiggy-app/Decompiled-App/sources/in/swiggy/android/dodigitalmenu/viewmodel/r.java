package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends in.swiggy.android.mvvm.aarch.a {

    @NotNull
    public static final q Companion = new q();
    public final androidx.databinding.b A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f46478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.mapper.c f46479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f46480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f46481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public io.reactivex.internal.disposables.a f46482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFeatureFlags f46483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.listingkit.c f46484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f46485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f46486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f46487m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public final ObservableBoolean p;
    public final ObservableInt q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public final ObservableInt t;
    public final Lazy u;
    public u1 v;
    public final HashMap w;
    public final p x;
    public final p y;
    public in.swiggy.localsearch.text.d z;

    /* JADX WARN: Type inference failed for: r2v20, types: [in.swiggy.android.dodigitalmenu.viewmodel.p] */
    /* JADX WARN: Type inference failed for: r2v21, types: [in.swiggy.android.dodigitalmenu.viewmodel.p] */
    public r(in.swiggy.android.dodigitalmenu.ui.fragment.g gVar, in.swiggy.android.dodigitalmenu.mapper.c cVar) {
        gVar.getClass();
        cVar.getClass();
        this.f46478d = gVar;
        this.f46479e = cVar;
        this.f46480f = "THEME_DEFAULT";
        this.f46484j = new in.swiggy.android.listingkit.c();
        this.f46485k = kotlin.collections.p0.e(new Pair(in.swiggy.android.dish.dishviewmodels.c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_dish_v4_info)));
        this.f46486l = new ObservableField();
        this.f46487m = new ObservableArrayList();
        final int i2 = 0;
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField();
        this.p = new ObservableBoolean(false);
        this.q = new ObservableInt();
        this.r = new ObservableField();
        this.s = new ObservableBoolean(false);
        this.t = new ObservableInt(0);
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodigitalmenu.viewmodel.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                r rVar = this.b;
                switch (i3) {
                    case 0:
                        IFeatureFlags iFeatureFlags = rVar.f46483i;
                        if (iFeatureFlags != null) {
                            return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(-1, APIConstants.AUTH_OUTSIDE_PAYU), iFeatureFlags.getValue("search_menu_min_query_length")));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 1:
                        rVar.f46486l.f("");
                        rVar.w.clear();
                        rVar.p.f(false);
                        return Unit.f87273a;
                    default:
                        rVar.p.f(false);
                        rVar.s.f(false);
                        rVar.f46478d.invoke();
                        return Unit.f87273a;
                }
            }
        });
        UUID.randomUUID().toString().getClass();
        this.w = new HashMap();
        final int i3 = 1;
        this.x = new Function0(this) { // from class: in.swiggy.android.dodigitalmenu.viewmodel.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                r rVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags = rVar.f46483i;
                        if (iFeatureFlags != null) {
                            return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(-1, APIConstants.AUTH_OUTSIDE_PAYU), iFeatureFlags.getValue("search_menu_min_query_length")));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 1:
                        rVar.f46486l.f("");
                        rVar.w.clear();
                        rVar.p.f(false);
                        return Unit.f87273a;
                    default:
                        rVar.p.f(false);
                        rVar.s.f(false);
                        rVar.f46478d.invoke();
                        return Unit.f87273a;
                }
            }
        };
        final int i4 = 2;
        this.y = new Function0(this) { // from class: in.swiggy.android.dodigitalmenu.viewmodel.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                r rVar = this.b;
                switch (i5) {
                    case 0:
                        IFeatureFlags iFeatureFlags = rVar.f46483i;
                        if (iFeatureFlags != null) {
                            return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(-1, APIConstants.AUTH_OUTSIDE_PAYU), iFeatureFlags.getValue("search_menu_min_query_length")));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 1:
                        rVar.f46486l.f("");
                        rVar.w.clear();
                        rVar.p.f(false);
                        return Unit.f87273a;
                    default:
                        rVar.p.f(false);
                        rVar.s.f(false);
                        rVar.f46478d.invoke();
                        return Unit.f87273a;
                }
            }
        };
        this.A = new androidx.databinding.b(this, 14);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object R3(r rVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        DoDigitalMenuSearchViewModel$handleLocalSearchResponse$1 doDigitalMenuSearchViewModel$handleLocalSearchResponse$1;
        ObservableBoolean observableBoolean = rVar.p;
        ObservableArrayList observableArrayList = rVar.f46487m;
        ObservableInt observableInt = rVar.t;
        if (continuationImpl instanceof DoDigitalMenuSearchViewModel$handleLocalSearchResponse$1) {
            doDigitalMenuSearchViewModel$handleLocalSearchResponse$1 = (DoDigitalMenuSearchViewModel$handleLocalSearchResponse$1) continuationImpl;
            int i2 = doDigitalMenuSearchViewModel$handleLocalSearchResponse$1.f46315c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                doDigitalMenuSearchViewModel$handleLocalSearchResponse$1.f46315c = i2 - Integer.MIN_VALUE;
            } else {
                doDigitalMenuSearchViewModel$handleLocalSearchResponse$1 = new DoDigitalMenuSearchViewModel$handleLocalSearchResponse$1(rVar, continuationImpl);
            }
        } else {
            doDigitalMenuSearchViewModel$handleLocalSearchResponse$1 = new DoDigitalMenuSearchViewModel$handleLocalSearchResponse$1(rVar, continuationImpl);
        }
        Object objD = doDigitalMenuSearchViewModel$handleLocalSearchResponse$1.f46314a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = doDigitalMenuSearchViewModel$handleLocalSearchResponse$1.f46315c;
        if (i3 == 0) {
            kotlin.l.b(objD);
            doDigitalMenuSearchViewModel$handleLocalSearchResponse$1.f46315c = 1;
            objD = kotlinx.coroutines.n.D(kotlinx.coroutines.o0.f88175a, new DoDigitalMenuSearchViewModel$localSearch$2(rVar, str, null), doDigitalMenuSearchViewModel$handleLocalSearchResponse$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objD);
        }
        List list = (List) objD;
        HashMap map = rVar.w;
        map.clear();
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) aVar;
                c0Var.e2.f(false);
                c0Var.Z3("digital_menu_search");
                map.put(Integer.valueOf(c0Var.L.hashCode()), Integer.valueOf(i4));
            }
            i4 = i5;
        }
        observableArrayList.addAll(list);
        observableInt.f(-1);
        observableInt.f(0);
        observableInt.b();
        if (observableArrayList.isEmpty()) {
            ObservableField observableField = rVar.o;
            in.swiggy.android.mvvm.services.k kVar = rVar.f46481g;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            observableField.f(kVar.d(in.swiggy.dls.dodigitalmenu.f.search_no_match_found, rVar.f46486l.b));
            observableBoolean.f(true);
        } else {
            observableBoolean.f(false);
        }
        return Unit.f87273a;
    }

    public final String S3() {
        return this.f46480f;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        in.swiggy.localsearch.text.d dVar = this.z;
        if (dVar != null) {
            dVar.b();
        }
    }
}
