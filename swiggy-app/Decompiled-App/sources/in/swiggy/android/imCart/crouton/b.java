package in.swiggy.android.imCart.crouton;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.im.componentkit.croutons.cart.d0;
import in.swiggy.dls.im.componentkit.croutons.cart.e0;
import in.swiggy.dls.im.componentkit.croutons.cart.f0;
import in.swiggy.dls.im.componentkit.croutons.cart.h0;
import in.swiggy.dls.im.componentkit.croutons.cart.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.imCart.listeners.b {
    public boolean A;
    public boolean B;
    public final q C;
    public u1 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52036a;
    public final in.swiggy.android.commonsui.utils.dls.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f52037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.i f52038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f52039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f52041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f52043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f52044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f52045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f52046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f52047m;
    public boolean n;
    public boolean o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final ObservableField s;
    public final ObservableField t;
    public double u;
    public int v;
    public double w;
    public d0 x;
    public e0 y;
    public in.swiggy.dls.im.componentkit.croutons.cart.h z;

    public b(y yVar, in.swiggy.android.commonsui.utils.dls.g gVar, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.instamart.repository.i iVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.analytics.interfaces.a aVar2, IFeatureFlags iFeatureFlags, boolean z, Function0 function0, String str, Function0 function1, Function0 function2) {
        yVar.getClass();
        dVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f52036a = yVar;
        this.b = gVar;
        this.f52037c = aVar;
        this.f52038d = iVar;
        this.f52039e = dVar;
        this.f52040f = aVar2;
        this.f52041g = iFeatureFlags;
        this.f52042h = z;
        this.f52043i = function0;
        this.f52044j = str;
        this.f52045k = function1;
        this.f52046l = function2;
        final int i2 = 1;
        this.f52047m = true;
        this.n = true;
        this.o = true;
        in.swiggy.android.imCart.e0 cart = yVar.getCart();
        final int i3 = 0;
        this.f52047m = (cart instanceof c0 ? ((c0) cart).f52017a : null) != null;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.crouton.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(in.swiggy.android.feature.home.bookinghud.f.q(bVar.f52041g).f69593c);
                    case 1:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, bVar.f52041g.getValue("android_enable_im_confetti_optimization"), false);
                    default:
                        return com.airbnb.lottie.compose.a.i("true", bVar.f52041g.getValue("android_enable_im_crouton_oos_aware_count"), false);
                }
            }
        });
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.crouton.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(in.swiggy.android.feature.home.bookinghud.f.q(bVar.f52041g).f69593c);
                    case 1:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, bVar.f52041g.getValue("android_enable_im_confetti_optimization"), false);
                    default:
                        return com.airbnb.lottie.compose.a.i("true", bVar.f52041g.getValue("android_enable_im_crouton_oos_aware_count"), false);
                }
            }
        });
        final int i4 = 2;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.crouton.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(in.swiggy.android.feature.home.bookinghud.f.q(bVar.f52041g).f69593c);
                    case 1:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, bVar.f52041g.getValue("android_enable_im_confetti_optimization"), false);
                    default:
                        return com.airbnb.lottie.compose.a.i("true", bVar.f52041g.getValue("android_enable_im_crouton_oos_aware_count"), false);
                }
            }
        });
        this.s = new ObservableField();
        this.t = new ObservableField();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.C = n.a(kotlinx.coroutines.internal.m.f88127a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    public final in.swiggy.android.analytics.gtm.c a(e0 e0Var, String str, double d2) throws JSONException {
        String str2;
        String str3;
        ArrayList arrayList;
        f0 f0Var;
        f0 f0Var2;
        i0 i0Var;
        Object objValueOf = null;
        String strC = this.f52044j;
        if (strC == null) {
            in.swiggy.android.imCart.e0 cart = this.f52036a.getCart();
            strC = cart instanceof c0 ? in.swiggy.android.discovery.viewmodels.l.L(((c0) cart).f52017a.f52260a).c(StoreType.PRIMARY) : null;
        }
        h0 h0Var = e0Var.b;
        if (h0Var == null) {
            objValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            i0 i0Var2 = e0Var.f83512a;
            if (i0Var2 == null && h0Var.b == h0Var.f83546a - 1) {
                objValueOf = 100;
            } else if (i0Var2 != null) {
                objValueOf = Float.valueOf(i0Var2.f83554a);
            }
            if (objValueOf == null) {
                objValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
        e0 e0Var2 = this.y;
        boolean z = (e0Var2 == null || (i0Var = e0Var2.f83512a) == null) ? false : i0Var.b;
        List list = e0Var.f83513c;
        String strN = "-";
        if (list == null || (f0Var2 = (f0) CollectionsKt.d0(list)) == null || (str2 = f0Var2.f83530d) == null) {
            str2 = "-";
        }
        List list2 = e0Var.f83513c;
        if (list2 == null || (f0Var = (f0) CollectionsKt.d0(list2)) == null) {
            str3 = "-";
        } else {
            String str4 = f0Var.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("nudgeText", f0Var.f83528a + "_" + str4);
            jSONObject.put("value", str4);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            if (string == null) {
                str3 = "-";
            } else {
                str3 = string;
            }
        }
        if (strC == null) {
            strC = "-";
        }
        Pair pair = new Pair("storeId", strC);
        Pair pair2 = new Pair("cartValue", String.valueOf(d2));
        Pair pair3 = new Pair("percentage", objValueOf.toString());
        Pair pair4 = new Pair("isCollapsed", String.valueOf(z));
        Pair pair5 = new Pair("type", str2);
        Pair pair6 = new Pair("bl", "IM");
        Function0 function0 = this.f52046l;
        if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList);
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f52040f.s("Instamart", str, "-", 9999, str3, p0.i(pair, pair2, pair3, pair4, pair5, pair6, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN)));
        cVarS.getClass();
        return cVarS;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:149:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:150:0x02df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:155:0x0320  */
    /* JADX WARN: Code duplicated, block: B:163:0x0337  */
    /* JADX WARN: Code duplicated, block: B:164:0x033a  */
    /* JADX WARN: Code duplicated, block: B:166:0x033d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0344  */
    /* JADX WARN: Code duplicated, block: B:169:0x0347  */
    /* JADX WARN: Code duplicated, block: B:170:0x034a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0372  */
    /* JADX WARN: Code duplicated, block: B:174:0x0376  */
    /* JADX WARN: Code duplicated, block: B:176:0x0379  */
    /* JADX WARN: Code duplicated, block: B:179:0x037f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0384 A[PHI: r4
  0x0384: PHI (r4v9 boolean) = (r4v11 boolean), (r4v12 boolean) binds: [B:181:0x0382, B:177:0x037c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:183:0x0386  */
    /* JADX WARN: Code duplicated, block: B:185:0x0389  */
    /* JADX WARN: Code duplicated, block: B:186:0x0390  */
    /* JADX WARN: Code duplicated, block: B:189:0x0396  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0165  */
    /* JADX WARN: Code duplicated, block: B:94:0x0197  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ba  */
    /* JADX WARN: Instruction removed from duplicated block: B:183:0x0386, please report this as an issue */
    public final void b(in.swiggy.android.imCart.operations.i iVar) throws JSONException {
        int iIntValue;
        String str;
        Variation variation;
        List<String> images;
        String str2;
        in.swiggy.android.swiggylynx.utils.f cVar;
        in.swiggy.android.swiggylynx.utils.f fVar;
        in.swiggy.android.imCart.data.i iVar2;
        double d2;
        String strConcat;
        in.swiggy.dls.im.componentkit.croutons.cart.i iVar3;
        boolean z;
        boolean z2;
        boolean z3;
        d0 d0Var;
        String str3;
        Double dValueOf;
        String str4;
        in.swiggy.android.imCart.operations.f fVar2;
        boolean z4;
        Double dValueOf2;
        u1 u1Var;
        f0 f0Var;
        double d3;
        List list;
        String str5;
        String str6;
        Function0 function0;
        String strN;
        ArrayList arrayList;
        f0 f0Var2;
        Integer num;
        y yVar = this.f52036a;
        in.swiggy.android.imCart.e0 cart = yVar.getCart();
        in.swiggy.android.imCart.data.i iVar4 = cart instanceof c0 ? ((c0) cart).f52017a : null;
        i iVarA = androidx.transition.h.A(iVar4);
        double d4 = iVarA.f52129a;
        double d5 = iVarA.b;
        int i2 = iVarA.f52130c;
        int iIntValue2 = iVarA.f52131d;
        if (((Boolean) this.r.getF87262a()).booleanValue()) {
            if (iVar4 != null && (num = iVar4.f52271m) != null) {
                iIntValue2 = num.intValue();
            }
            Integer numValueOf = Integer.valueOf(iIntValue2);
            if (iIntValue2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = i2;
            }
        } else {
            iIntValue = i2;
        }
        if (iIntValue == 1) {
            str = "1 Item";
        } else {
            str = iIntValue + " Items";
        }
        String str7 = str;
        if (((Boolean) this.p.getF87262a()).booleanValue()) {
            fVar = null;
        } else {
            in.swiggy.android.imCart.operations.f fVar3 = iVar instanceof in.swiggy.android.imCart.operations.f ? (in.swiggy.android.imCart.operations.f) iVar : null;
            if (fVar3 == null || !fVar3.f52427h || i2 <= 1) {
                if ((iVar instanceof in.swiggy.android.imCart.operations.e) && i2 > 0) {
                    cVar = new in.swiggy.dls.im.componentkit.croutons.cart.b(((in.swiggy.android.imCart.operations.e) iVar).f52417a);
                } else if (!(iVar instanceof in.swiggy.android.imCart.operations.c) || i2 <= 1 || (variation = ((in.swiggy.android.imCart.operations.c) iVar).f52415e.f52274c) == null || (images = variation.getImages()) == null || (str2 = (String) CollectionsKt.firstOrNull(images)) == null) {
                    fVar = null;
                } else {
                    cVar = new in.swiggy.dls.im.componentkit.croutons.cart.c(str2);
                }
                fVar = cVar;
            } else {
                String str8 = (String) CollectionsKt.firstOrNull(((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getImages());
                if (str8 == null) {
                    fVar = null;
                } else {
                    cVar = new in.swiggy.dls.im.componentkit.croutons.cart.c(str8);
                    fVar = cVar;
                }
            }
        }
        this.u = d4;
        this.v = i2;
        this.w = d5;
        if (d4 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            e0 e0Var = this.y;
            List list2 = e0Var != null ? e0Var.f83513c : null;
            in.swiggy.android.analytics.interfaces.a aVar = this.f52040f;
            if (list2 == null || list2.isEmpty() || !this.o) {
                iVar2 = iVar4;
                str7 = str7;
                d2 = d4;
            } else {
                this.o = false;
                d2 = d4;
                aVar.a(a(e0Var, "impression-progressive-nudge-success", this.u));
                double d6 = this.u;
                List list3 = e0Var.f83513c;
                if (list3 == null || (f0Var = (f0) CollectionsKt.d0(list3)) == null) {
                    iVar2 = iVar4;
                    str7 = str7;
                } else {
                    String strC = this.f52044j;
                    if (strC == null) {
                        in.swiggy.android.imCart.e0 cart2 = yVar.getCart();
                        strC = cart2 instanceof c0 ? in.swiggy.android.discovery.viewmodels.l.L(((c0) cart2).f52017a.f52260a).c(StoreType.PRIMARY) : null;
                    }
                    h0 h0Var = e0Var.b;
                    if (h0Var != null) {
                        iVar2 = iVar4;
                        int i3 = h0Var.f83546a;
                        if (i3 > 0) {
                            d3 = (((double) h0Var.b) / ((double) i3)) * 100.0d;
                        }
                        list = e0Var.f83513c;
                        if (list != null || (f0Var2 = (f0) CollectionsKt.d0(list)) == null) {
                            str5 = "-";
                        } else {
                            str5 = f0Var2.b;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("nudgeText", f0Var.f83528a + "_" + f0Var.b);
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        if (strC == null) {
                            strC = "-";
                        }
                        Pair pair = new Pair("storeId", strC);
                        Pair pair2 = new Pair("cartValue", String.valueOf(d6));
                        Pair pair3 = new Pair("percentage", String.valueOf(d3));
                        str6 = f0Var.f83530d;
                        if (str6 == null) {
                            str6 = "-";
                        }
                        Pair pair4 = new Pair("type", str6);
                        Pair pair5 = new Pair("value", str5);
                        Pair pair6 = new Pair("bl", "IM");
                        function0 = this.f52046l;
                        if (function0 != null || (arrayList = (ArrayList) function0.invoke()) == null) {
                            strN = "-";
                        } else {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList);
                        }
                        in.swiggy.android.analytics.gtm.c cVarS = this.f52040f.s("Instamart", "impression-progressive-nudge-lottie", "-", 9999, string, p0.i(pair, pair2, pair3, pair4, pair5, pair6, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN)));
                        cVarS.getClass();
                        aVar.a(cVarS);
                    } else {
                        iVar2 = iVar4;
                    }
                    d3 = 0.0d;
                    list = e0Var.f83513c;
                    if (list != null) {
                        str5 = "-";
                    } else {
                        str5 = "-";
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("nudgeText", f0Var.f83528a + "_" + f0Var.b);
                    String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                    string2.getClass();
                    if (strC == null) {
                        strC = "-";
                    }
                    Pair pair7 = new Pair("storeId", strC);
                    Pair pair8 = new Pair("cartValue", String.valueOf(d6));
                    Pair pair9 = new Pair("percentage", String.valueOf(d3));
                    str6 = f0Var.f83530d;
                    if (str6 == null) {
                        str6 = "-";
                    }
                    Pair pair10 = new Pair("type", str6);
                    Pair pair11 = new Pair("value", str5);
                    Pair pair12 = new Pair("bl", "IM");
                    function0 = this.f52046l;
                    if (function0 != null) {
                        strN = "-";
                    } else {
                        strN = "-";
                    }
                    in.swiggy.android.analytics.gtm.c cVarS2 = this.f52040f.s("Instamart", "impression-progressive-nudge-lottie", "-", 9999, string2, p0.i(pair7, pair8, pair9, pair10, pair11, pair12, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN)));
                    cVarS2.getClass();
                    aVar.a(cVarS2);
                }
            }
            if (!this.A) {
                if ((e0Var != null ? e0Var.f83512a : null) != null) {
                    double d7 = this.u;
                    if (d7 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        this.A = true;
                        aVar.a(a(e0Var, "impression-progressive-nudge", d7));
                    }
                }
            }
        } else {
            iVar2 = iVar4;
            iIntValue = iIntValue;
            i2 = i2;
            str7 = str7;
            d2 = d4;
        }
        if (d5 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || this.f52042h) {
            strConcat = null;
        } else {
            strConcat = "You save ".concat("₹" + ((int) d5));
        }
        if (i2 == 0) {
            z = false;
            iVar3 = null;
        } else {
            z = false;
            iVar3 = new in.swiggy.dls.im.componentkit.croutons.cart.i(str7, strConcat, d2, this.f52042h, this.f52043i);
        }
        d0 d0Var2 = this.x;
        in.swiggy.android.instamart.repository.i iVar5 = this.f52038d;
        if (d0Var2 != null) {
            z2 = true;
            if (d0Var2.f83492f && (iVar5 == null || !iVar5.f54084d)) {
                if (this.B) {
                    z3 = z;
                    z2 = true;
                } else if (((Boolean) this.q.getF87262a()).booleanValue()) {
                    if (iVar5 != null) {
                        z2 = true;
                        if (((SharedPreferences) iVar5.f54082a.get()).getBoolean("CONFETTI_SHOWN_PREVIOUS_SESSION", z)) {
                        }
                    } else {
                        z2 = true;
                    }
                    z3 = z2;
                } else {
                    z2 = true;
                    z3 = true;
                }
            }
            if (d0Var2 != null) {
                if (z3) {
                    if (iVar5 != null) {
                        iVar5.f54084d = z2;
                    }
                    if (iVar5 != null) {
                        iVar5.e("CONFETTI_SHOWN_PREVIOUS_SESSION", z2);
                    }
                }
                d0Var = new d0(d0Var2.f83488a, d0Var2.b, d0Var2.f83489c, d0Var2.f83490d, d0Var2.f83491e, z3, d0Var2.f83493g, d0Var2.f83494h, d0Var2.f83495i, d0Var2.f83496j, d0Var2.f83497k, d0Var2.f83498l, d0Var2.f83499m);
            } else {
                d0Var = null;
            }
            this.x = d0Var;
            if (iVar3 != null && d0Var == null) {
                this.s.f(null);
                this.t.f(null);
                return;
            }
            if (iVar3 != null) {
                str3 = iVar3.f83550a;
            } else {
                str3 = null;
            }
            if (iVar3 != null) {
                dValueOf = Double.valueOf(iVar3.f83551c);
            } else {
                dValueOf = null;
            }
            if (iVar3 != null) {
                str4 = iVar3.b;
            } else {
                str4 = null;
            }
            in.swiggy.android.dls.a aVar2 = new in.swiggy.android.dls.a("you have " + str3 + " that costs " + dValueOf + " and " + str4, "go to cart");
            if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                fVar2 = (in.swiggy.android.imCart.operations.f) iVar;
            } else {
                fVar2 = null;
            }
            if (fVar2 != null) {
                z4 = true;
                boolean z5 = fVar2.f52427h ? z4 : false;
                if (iVar3 != null) {
                    dValueOf2 = Double.valueOf(iVar3.f83551c);
                } else {
                    dValueOf2 = null;
                }
                u1Var = this.D;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.D = n.w(this.C, null, null, new BaseCartCroutonHandler$debouncedSyncCroutonV2$1(this, dValueOf2, iVar2, i2, iIntValue, z5, aVar2, fVar, null), 3);
            }
            z4 = true;
            if (iVar instanceof in.swiggy.android.imCart.operations.c) {
            }
            if (iVar3 != null) {
                dValueOf2 = Double.valueOf(iVar3.f83551c);
            } else {
                dValueOf2 = null;
            }
            u1Var = this.D;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.D = n.w(this.C, null, null, new BaseCartCroutonHandler$debouncedSyncCroutonV2$1(this, dValueOf2, iVar2, i2, iIntValue, z5, aVar2, fVar, null), 3);
        }
        z2 = true;
        z3 = z;
        if (d0Var2 != null) {
            if (z3) {
                if (iVar5 != null) {
                    iVar5.f54084d = z2;
                }
                if (iVar5 != null) {
                    iVar5.e("CONFETTI_SHOWN_PREVIOUS_SESSION", z2);
                }
            }
            d0Var = new d0(d0Var2.f83488a, d0Var2.b, d0Var2.f83489c, d0Var2.f83490d, d0Var2.f83491e, z3, d0Var2.f83493g, d0Var2.f83494h, d0Var2.f83495i, d0Var2.f83496j, d0Var2.f83497k, d0Var2.f83498l, d0Var2.f83499m);
        } else {
            d0Var = null;
        }
        this.x = d0Var;
        if (iVar3 != null) {
        }
        if (iVar3 != null) {
            str3 = iVar3.f83550a;
        } else {
            str3 = null;
        }
        if (iVar3 != null) {
            dValueOf = Double.valueOf(iVar3.f83551c);
        } else {
            dValueOf = null;
        }
        if (iVar3 != null) {
            str4 = iVar3.b;
        } else {
            str4 = null;
        }
        in.swiggy.android.dls.a aVar3 = new in.swiggy.android.dls.a("you have " + str3 + " that costs " + dValueOf + " and " + str4, "go to cart");
        if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            fVar2 = (in.swiggy.android.imCart.operations.f) iVar;
        } else {
            fVar2 = null;
        }
        if (fVar2 != null) {
            z4 = true;
            if (fVar2.f52427h) {
            }
            if (iVar3 != null) {
                dValueOf2 = Double.valueOf(iVar3.f83551c);
            } else {
                dValueOf2 = null;
            }
            u1Var = this.D;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.D = n.w(this.C, null, null, new BaseCartCroutonHandler$debouncedSyncCroutonV2$1(this, dValueOf2, iVar2, i2, iIntValue, z5, aVar3, fVar, null), 3);
        }
        z4 = true;
        if (iVar instanceof in.swiggy.android.imCart.operations.c) {
        }
        if (iVar3 != null) {
            dValueOf2 = Double.valueOf(iVar3.f83551c);
        } else {
            dValueOf2 = null;
        }
        u1Var = this.D;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.D = n.w(this.C, null, null, new BaseCartCroutonHandler$debouncedSyncCroutonV2$1(this, dValueOf2, iVar2, i2, iIntValue, z5, aVar3, fVar, null), 3);
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) throws JSONException {
        iVar.getClass();
        b(null);
    }
}
