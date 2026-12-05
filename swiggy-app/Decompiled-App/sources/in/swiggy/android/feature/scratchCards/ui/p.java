package in.swiggy.android.feature.scratchCards.ui;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableBoolean A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final ObservableBoolean D;
    public final ObservableBoolean E;
    public final ObservableBoolean F;
    public final ObservableBoolean G;
    public final ObservableField H;
    public final ObservableBoolean I;
    public final ObservableBoolean J;
    public final ObservableField K;
    public final ObservableField L;
    public boolean M;
    public boolean N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableField R;
    public u1 S;
    public u1 T;
    public final ObservableField U;
    public final MutableLiveData V;
    public final MutableLiveData W;
    public final ObservableBoolean X;
    public String Y;
    public final androidx.databinding.b Z;
    public final m c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f50123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f50124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f50125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f50126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.scratchcards.repository.b f50127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.feature.scratchCards.b f50129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SharedPreferences f50130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f50131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f50132m;
    public boolean n;
    public String o;
    public String p;
    public final m p0;
    public String q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableBoolean y;
    public final ObservableBoolean z;

    public p(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.tejas.feature.scratchcards.repository.b bVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.feature.scratchCards.b bVar2, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar2) {
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        this.f50123d = jVar;
        this.f50124e = iVar;
        this.f50125f = kVar;
        this.f50126g = cVar;
        this.f50127h = bVar;
        this.f50128i = aVar;
        this.f50129j = bVar2;
        this.f50130k = sharedPreferences;
        this.f50131l = aVar2;
        this.o = "";
        this.p = "";
        this.q = "track_v4";
        this.r = new ObservableField();
        this.s = new ObservableBoolean(false);
        this.t = new ObservableBoolean(false);
        this.u = new ObservableBoolean(false);
        this.v = new ObservableField(Float.valueOf(105.0f));
        this.w = new ObservableField(Float.valueOf(0.15f));
        this.x = new ObservableField(Float.valueOf(0.4f));
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.y = observableBoolean;
        this.z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean(false);
        this.D = new ObservableBoolean(false);
        this.E = new ObservableBoolean(false);
        this.F = new ObservableBoolean(false);
        this.G = new ObservableBoolean(false);
        this.H = new ObservableField();
        this.I = new ObservableBoolean(false);
        this.J = new ObservableBoolean(false);
        this.K = new ObservableField();
        this.L = new ObservableField();
        this.O = new ObservableField();
        this.P = new ObservableField();
        this.Q = new ObservableField();
        this.R = new ObservableField();
        this.U = new ObservableField();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.V = mutableLiveData;
        this.W = mutableLiveData;
        this.X = new ObservableBoolean(false);
        androidx.databinding.b bVar3 = new androidx.databinding.b(this, 20);
        this.Z = bVar3;
        observableBoolean.z(bVar3);
        this.c0 = new m(this, 1);
        this.p0 = new m(this, 0);
    }

    public final void R3(String str) {
        str.getClass();
        u1 u1Var = this.T;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.T = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ScratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1(null, this, str), 2);
    }

    public final String S3() {
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar = (in.swiggy.dls.componentkit.coupons.datamodels.a) this.U.b;
        String str = aVar != null ? aVar.f80297f : null;
        return (str == null || StringsKt.T(str)) ? "-" : str;
    }

    public final Map T3() {
        String str;
        String str2;
        Object obj = this.X.b ? "1" : "0";
        String str3 = this.J.b ? "multi_scratch_card" : "scratch_card";
        MapBuilder mapBuilder = new MapBuilder();
        ObservableField observableField = this.U;
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar = (in.swiggy.dls.componentkit.coupons.datamodels.a) observableField.b;
        if (aVar == null || (str = aVar.f80304m) == null) {
            str = "-";
        }
        mapBuilder.put("order_id", str);
        mapBuilder.put("status", obj);
        mapBuilder.put("banner_type", str3);
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar2 = (in.swiggy.dls.componentkit.coupons.datamodels.a) observableField.b;
        if (aVar2 == null || (str2 = aVar2.n) == null) {
            str2 = "";
        }
        mapBuilder.put("cid", str2);
        mapBuilder.put("rewardOfferId", this.o);
        mapBuilder.put("source", this.p);
        mapBuilder.put("auto_pop_up", this.n ? "1" : "0");
        if (Intrinsics.e(this.q, "im_track_v4")) {
            mapBuilder.put("bl", "IM");
        }
        return mapBuilder.b();
    }

    public final MutableLiveData U3() {
        return this.W;
    }

    public final void V3() {
        if (this.J.b && this.M && this.N) {
            this.y.f(true);
            this.z.f(true);
        }
    }

    public final void W3(String str, String str2, MapBuilder mapBuilder) {
        str2.getClass();
        String str3 = this.q;
        in.swiggy.android.analytics.interfaces.a aVar = this.f50128i;
        aVar.d(aVar.l(str3, str, str2, "-", mapBuilder));
    }

    public final void X3() {
        if (this.X.b) {
            W3("click-scratch-card-item-post-close", S3(), (MapBuilder) T3());
        } else {
            W3("click-scratch-card-item-pre-close", "-", (MapBuilder) T3());
        }
    }

    public final void Y3(boolean z) {
        this.G.f(z);
    }

    public final void Z3(String str, boolean z) {
        str.getClass();
        if (z) {
            this.r.f(str);
            l4();
        }
        this.B.f(!z);
    }

    public final void a4(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.o = str;
        if (z) {
            str2 = CLConstants.LABEL_ACCOUNT;
        } else if (StringsKt.T(str2)) {
            str2 = "track_v4";
        }
        this.q = str2;
    }

    public final void b4(boolean z) {
        this.n = z;
    }

    public final void c4(boolean z) {
        this.f50132m = z;
    }

    public final void d4(boolean z) {
        this.J.f(z);
        if (z) {
            this.M = false;
            this.N = false;
            this.K.f(null);
            this.L.f(null);
        }
    }

    public final void e4(String str) {
        str.getClass();
        this.p = str;
    }

    public final void f4(String str) {
        str.getClass();
        if (StringsKt.T(str)) {
            return;
        }
        boolean z = this.J.b;
        int i2 = z ? in.swiggy.dls.componentkit.e.dls_ck_scratch_card_width_v2 : in.swiggy.dls.componentkit.e.dls_ck_scratch_view_width;
        int i3 = z ? in.swiggy.dls.componentkit.e.dls_ck_scratch_card_height_v2 : in.swiggy.dls.componentkit.e.dls_ck_scratch_view_height;
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.f50123d, false, null, null, false, false, 511);
        in.swiggy.android.mvvm.services.k kVar = this.f50125f;
        in.swiggy.android.commonsui.utils.dls.i.b(this.f50124e, BucketKey$BucketKeyValue.PASSIVE, null, 2).R(aVarB.b(kVar.n(i3), kVar.n(i2), str), new in.swiggy.android.dochatbot.databinding.b(this, 3));
    }

    public final void g4(in.swiggy.android.feature.scratchCards.model.f fVar) {
        fVar.getClass();
        this.P.f(new in.swiggy.android.dls.imageloading.e((!this.G.b || this.J.b) ? fVar.b : fVar.f50089g, in.swiggy.android.commonsui.utils.dls.j.b(this.f50123d, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f50124e, 0, false, null, false, 31)));
    }

    public final void h4(Drawable drawable) {
        drawable.getClass();
        this.O.f(drawable);
        if (this.J.b) {
            this.M = true;
            V3();
            return;
        }
        CharSequence charSequence = (CharSequence) this.r.b;
        if (charSequence == null || StringsKt.T(charSequence)) {
            this.y.f(true);
            this.z.f(true);
        }
    }

    public final void i4(in.swiggy.android.feature.scratchCards.model.f fVar) {
        fVar.getClass();
        if (this.G.b) {
            this.H.f(new in.swiggy.android.dls.imageloading.e(this.J.b ? fVar.f50087e : fVar.f50088f, in.swiggy.android.commonsui.utils.dls.j.b(this.f50123d, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f50124e, 0, false, null, false, 31)));
            this.I.f(true);
        }
    }

    public final void j4(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.K.f(str);
        boolean z = this.N;
        in.swiggy.android.mvvm.services.k kVar = this.f50125f;
        ObservableField observableField = this.L;
        if (!z) {
            observableField.f(kVar.f(in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light));
        }
        if (StringsKt.T(str2)) {
            observableField.f(null);
            this.N = true;
        } else {
            int iN = kVar.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_44dp);
            in.swiggy.android.commonsui.utils.dls.i.b(this.f50124e, BucketKey$BucketKeyValue.PASSIVE, null, 2).R(in.swiggy.android.commonsui.utils.dls.j.b(this.f50123d, false, null, null, false, false, 511).b(iN, iN, str2), new com.google.android.material.snackbar.e(this, 20));
        }
    }

    public final boolean k4() {
        return this.X.b && !this.f50132m;
    }

    public final void l4() {
        this.D.f(true);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.S = null;
        this.T = null;
        androidx.databinding.b bVar = this.Z;
        if (bVar != null) {
            this.y.y3(bVar);
        }
    }
}
