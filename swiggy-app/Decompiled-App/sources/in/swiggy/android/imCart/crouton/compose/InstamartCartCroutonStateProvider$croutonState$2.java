package in.swiggy.android.imCart.crouton.compose;

import android.graphics.Color;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.s0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.OfferToastCta;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastType;
import in.swiggy.android.widget.cart.crouton.compose.kit.i;
import in.swiggy.android.widget.cart.crouton.compose.kit.k;
import in.swiggy.dls.im.componentkit.croutons.cart.d0;
import in.swiggy.dls.im.componentkit.croutons.cart.e0;
import in.swiggy.dls.im.componentkit.croutons.cart.f0;
import in.swiggy.dls.im.componentkit.croutons.cart.h0;
import in.swiggy.dls.im.componentkit.croutons.cart.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;
import kotlin.ranges.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$2", f = "InstamartCartCroutonStateProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/imCart/crouton/compose/e;", "acc", "Lin/swiggy/android/imCart/crouton/compose/f;", "trigger", "<anonymous>", "(Lin/swiggy/android/imCart/crouton/compose/e;Lin/swiggy/android/imCart/crouton/compose/f;)Lin/swiggy/android/imCart/crouton/compose/e;"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonStateProvider$croutonState$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ e f52070a;
    public /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f52071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f52072d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonStateProvider$croutonState$2(h hVar, String str, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f52071c = hVar;
        this.f52072d = str;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InstamartCartCroutonStateProvider$croutonState$2 instamartCartCroutonStateProvider$croutonState$2 = new InstamartCartCroutonStateProvider$croutonState$2(this.f52071c, this.f52072d, (kotlin.coroutines.d) obj3);
        instamartCartCroutonStateProvider$croutonState$2.f52070a = (e) obj;
        instamartCartCroutonStateProvider$croutonState$2.b = (f) obj2;
        return instamartCartCroutonStateProvider$croutonState$2.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:242:0x044e A[PHI: r6
  0x044e: PHI (r6v10 float) = (r6v9 float), (r6v13 float) binds: [B:238:0x0438, B:240:0x0444] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:288:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:343:0x05f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v23, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Variation variation;
        List<String> images;
        String str;
        in.swiggy.android.widget.cart.crouton.compose.kit.c bVar;
        in.swiggy.android.widget.cart.crouton.compose.kit.c cVar;
        Object obj2;
        Pair pair;
        i iVar;
        in.swiggy.android.widget.cart.crouton.compose.kit.h hVar;
        androidx.compose.ui.text.h hVar2;
        k kVar;
        i0 i0Var;
        i0 i0Var2;
        i0 i0Var3;
        List list;
        f0 f0Var;
        String str2;
        h0 h0Var;
        float f2;
        float f3;
        long jB;
        Integer num;
        androidx.compose.ui.text.h hVarD;
        String str3;
        d0 d0Var;
        e0 e0Var;
        e0 e0Var2;
        String str4;
        double d2;
        f0 f0Var2;
        String strC;
        f0 f0Var3;
        int i2;
        h hVar3 = this.f52071c;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = hVar3.f52100d;
        e eVar = this.f52070a;
        f fVar = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.imCart.operations.i iVar2 = fVar.f52090a;
        if (iVar2 == null) {
            iVar2 = eVar.f52084a;
        }
        in.swiggy.android.imCart.operations.i iVar3 = iVar2;
        in.swiggy.dls.im.componentkit.croutons.cart.a aVar2 = fVar.b;
        if (aVar2 == null) {
            aVar2 = eVar.b;
        }
        in.swiggy.dls.im.componentkit.croutons.cart.a aVar3 = aVar2;
        in.swiggy.android.imCart.e0 cart = hVar3.f52098a.getCart();
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        in.swiggy.android.imCart.data.i iVar4 = c0Var != null ? c0Var.f52017a : null;
        int i3 = androidx.transition.h.A(iVar4).f52130c;
        in.swiggy.android.dls.imageloading.a aVar4 = (in.swiggy.android.dls.imageloading.a) ((Lazy) aVar.f73384d).getF87262a();
        boolean z = iVar3 instanceof in.swiggy.android.imCart.operations.f;
        in.swiggy.android.imCart.operations.f fVar2 = z ? (in.swiggy.android.imCart.operations.f) iVar3 : null;
        if (fVar2 == null || !fVar2.f52427h || i3 <= 1) {
            if ((iVar3 instanceof in.swiggy.android.imCart.operations.e) && i3 > 0) {
                bVar = in.swiggy.android.widget.cart.crouton.compose.kit.a.f69172a;
            } else if (!(iVar3 instanceof in.swiggy.android.imCart.operations.c) || i3 <= 1 || (variation = ((in.swiggy.android.imCart.operations.c) iVar3).f52415e.f52274c) == null || (images = variation.getImages()) == null || (str = (String) CollectionsKt.firstOrNull(images)) == null) {
                cVar = null;
            } else {
                bVar = new in.swiggy.android.widget.cart.crouton.compose.kit.b(new in.swiggy.android.widget.cart.crouton.compose.kit.f(str, aVar4));
            }
            cVar = bVar;
        } else {
            String str5 = (String) CollectionsKt.firstOrNull(((in.swiggy.android.imCart.operations.f) iVar3).b.f52274c.getImages());
            if (str5 == null) {
                cVar = null;
            } else {
                bVar = new in.swiggy.android.widget.cart.crouton.compose.kit.b(new in.swiggy.android.widget.cart.crouton.compose.kit.f(str5, aVar4));
                cVar = bVar;
            }
        }
        in.swiggy.android.imCart.operations.f fVar3 = z ? (in.swiggy.android.imCart.operations.f) iVar3 : null;
        boolean z2 = i3 == 1 && ((fVar3 != null && fVar3.f52427h) || (iVar3 instanceof in.swiggy.android.imCart.operations.c));
        if (aVar3 == null || (e0Var2 = aVar3.b) == null) {
            iVar3 = iVar3;
        } else {
            double d3 = androidx.transition.h.A(iVar4).f52129a;
            androidx.navigation.i iVar5 = hVar3.f52099c;
            in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) iVar5.f10994d;
            List list2 = e0Var2.f83513c;
            String str6 = this.f52072d;
            if (list2 == null || list2.isEmpty() || !iVar5.f10992a) {
                str4 = str6;
                d2 = d3;
            } else {
                iVar5.f10992a = false;
                str4 = str6;
                d2 = d3;
                aVar5.a(iVar5.c(e0Var2, "impression-progressive-nudge-success", d2, str4));
                List list3 = e0Var2.f83513c;
                if (list3 != null && (f0Var2 = (f0) CollectionsKt.d0(list3)) != null) {
                    if (str4 == null) {
                        in.swiggy.android.imCart.e0 cart2 = ((y) iVar5.f10993c).getCart();
                        strC = cart2 instanceof c0 ? in.swiggy.android.discovery.viewmodels.l.L(((c0) cart2).f52017a.f52260a).c(StoreType.PRIMARY) : null;
                    } else {
                        strC = str4;
                    }
                    h0 h0Var2 = e0Var2.b;
                    double d4 = (h0Var2 == null || (i2 = h0Var2.f83546a) <= 0) ? 0.0d : (((double) h0Var2.b) / ((double) i2)) * 100.0d;
                    List list4 = e0Var2.f83513c;
                    String str7 = (list4 == null || (f0Var3 = (f0) CollectionsKt.d0(list4)) == null) ? "-" : f0Var3.b;
                    JSONObject jSONObject = new JSONObject();
                    double d5 = d4;
                    jSONObject.put("nudgeText", f0Var2.f83528a + "_" + f0Var2.b);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) iVar5.f10994d;
                    Pair pair2 = new Pair("storeId", strC == 0 ? "-" : strC);
                    Pair pair3 = new Pair("cartValue", String.valueOf(d2));
                    Pair pair4 = new Pair("percentage", String.valueOf(d5));
                    String str8 = f0Var2.f83530d;
                    if (str8 == null) {
                        str8 = "-";
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVar6.s("Instamart", "impression-progressive-nudge-lottie", "-", 9999, string, p0.i(pair2, pair3, pair4, new Pair("type", str8), new Pair("value", str7), new Pair("bl", "IM"), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, "-")));
                    cVarS.getClass();
                    aVar5 = aVar5;
                    aVar5.a(cVarS);
                }
            }
            if (!iVar5.b && e0Var2.f83512a != null && d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                iVar5.b = true;
                aVar5.a(iVar5.c(e0Var2, "impression-progressive-nudge", d2, str4));
            }
        }
        if (fVar.f52092d) {
            OfferToastInfo offerToastInfo = fVar.f52091c;
            if (offerToastInfo == null || offerToastInfo.getType() == OfferToastType.INVALID) {
                obj2 = null;
                pair = new Pair(null, null);
            } else if (offerToastInfo.getType() == OfferToastType.SHOPPING_LIST_TOAST) {
                String text = offerToastInfo.getText();
                if (text == null) {
                    text = "";
                }
                obj2 = null;
                pair = new Pair(null, new in.swiggy.android.widget.cart.crouton.compose.kit.e(text));
            } else {
                String text2 = offerToastInfo.getText();
                if (text2 == null) {
                    text2 = "";
                }
                String icon = offerToastInfo.getIcon();
                in.swiggy.android.widget.cart.crouton.compose.kit.f fVar4 = icon != null ? new in.swiggy.android.widget.cart.crouton.compose.kit.f(icon, (in.swiggy.android.dls.imageloading.a) ((Lazy) aVar.f73384d).getF87262a()) : null;
                OfferToastCta cta = offerToastInfo.getCta();
                String text3 = cta != null ? cta.getText() : null;
                OfferToastCta cta2 = offerToastInfo.getCta();
                in.swiggy.android.widget.cart.crouton.compose.kit.g gVar = new in.swiggy.android.widget.cart.crouton.compose.kit.g(text2, fVar4, text3, cta2 != null ? cta2.getLink() : null);
                obj2 = null;
                pair = new Pair(gVar, null);
            }
        } else {
            obj2 = null;
            pair = new Pair(eVar.f52085c, eVar.f52086d);
        }
        in.swiggy.android.widget.cart.crouton.compose.kit.g gVar2 = (in.swiggy.android.widget.cart.crouton.compose.kit.g) pair.f87263a;
        in.swiggy.android.widget.cart.crouton.compose.kit.e eVar2 = (in.swiggy.android.widget.cart.crouton.compose.kit.e) pair.b;
        in.swiggy.android.widget.cart.crouton.compose.kit.e eVar3 = fVar.f52094f ? fVar.f52093e : eVar.f52087e;
        in.swiggy.android.widget.cart.crouton.compose.kit.d dVar = fVar.f52096h ? fVar.f52095g : eVar.f52088f;
        in.swiggy.android.dochatbot.databinding.b bVar2 = hVar3.b;
        ?? arrayList = iVar4 != null ? iVar4.b : obj2;
        if (arrayList == 0) {
            arrayList = EmptyList.f87280a;
        }
        Iterable iterable = (Iterable) arrayList;
        boolean z3 = iterable instanceof Collection;
        if (!z3 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    kVar = null;
                    break;
                }
                in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) it.next();
                lVar.getClass();
                if ((!lVar.f52275d || Intrinsics.e(lVar.o, "BxGy")) && lVar.f52277f == null) {
                    in.swiggy.android.imCart.crouton.i iVarA = androidx.transition.h.A(iVar4);
                    int iIntValue = iVarA.f52130c;
                    if (!z3 || !((Collection) iterable).isEmpty()) {
                        Iterator it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            if (((in.swiggy.android.imCart.data.l) it2.next()).f52274c.getInStock()) {
                                arrayList = new ArrayList();
                                for (Object obj3 : iterable) {
                                    if (((in.swiggy.android.imCart.data.l) obj3).f52274c.getInStock()) {
                                        arrayList.add(obj3);
                                    }
                                }
                                break;
                            }
                        }
                    }
                    int iIntValue2 = (iVar4 == null || (num = iVar4.f52271m) == null) ? iVarA.f52131d : num.intValue();
                    Integer numValueOf = Integer.valueOf(iIntValue2);
                    if (iIntValue2 <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                    String str9 = iIntValue == 1 ? "1 ITEM" : iIntValue + " ITEMS";
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = ((Iterable) arrayList).iterator();
                    while (it3.hasNext()) {
                        in.swiggy.android.imCart.data.l lVar2 = (in.swiggy.android.imCart.data.l) it3.next();
                        IntRange intRangeK = r.k(0, lVar2.b);
                        ArrayList arrayList3 = new ArrayList(b0.q(intRangeK, 10));
                        Iterator it4 = intRangeK.iterator();
                        while (((j) it4).f87490c) {
                            String strI = androidx.compose.ui.unit.a.i(((k0) it4).nextInt(), lVar2.f52273a, "_");
                            Iterator it5 = it3;
                            String str10 = (String) CollectionsKt.firstOrNull(lVar2.f52274c.getImages());
                            if (str10 == null) {
                                str10 = "";
                            }
                            arrayList3.add(new in.swiggy.android.widget.cart.crouton.compose.kit.j(strI, new in.swiggy.android.widget.cart.crouton.compose.kit.f(str10, (in.swiggy.android.dls.imageloading.a) ((Lazy) ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) bVar2.b).f73384d).getF87262a())));
                            it3 = it5;
                            lVar2 = lVar2;
                        }
                        kotlin.collections.f0.u(arrayList3, arrayList2);
                    }
                    e0 e0Var3 = aVar3 != null ? aVar3.b : null;
                    if (e0Var3 == null || (h0Var = e0Var3.b) == null) {
                        iVar = null;
                    } else {
                        int i4 = h0Var.f83546a;
                        float f4 = h0Var.f83547c;
                        int i5 = i4 < 1 ? 1 : i4;
                        Float fValueOf = Float.valueOf(f4);
                        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO > f4 || f4 > 1.0f) {
                            fValueOf = null;
                        }
                        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                        if (i5 > 1) {
                            float f6 = i5 - 1;
                            f5 = (1.0f - fFloatValue) / f6;
                            if (f5 < 0.01f) {
                                f2 = 1.0f - (f6 * 0.01f);
                                f3 = 0.01f;
                            } else {
                                f2 = fFloatValue;
                                f3 = f5;
                            }
                        } else {
                            f2 = fFloatValue;
                            f3 = f5;
                        }
                        int i6 = i4 < 1 ? 1 : i4;
                        int i7 = h0Var.b;
                        i0 i0Var4 = e0Var3.f83512a;
                        float f7 = i0Var4 != null ? i0Var4.f83554a : 100.0f;
                        String str11 = h0Var.f83548d;
                        long jB2 = a0.f7009e;
                        if (str11 != null) {
                            try {
                                jB = androidx.compose.ui.graphics.i0.b(Color.parseColor(str11));
                            } catch (IllegalArgumentException unused) {
                                jB = jB2;
                            }
                        } else {
                            jB = jB2;
                        }
                        String str12 = h0Var.f83549e;
                        if (str12 != null) {
                            try {
                                jB2 = androidx.compose.ui.graphics.i0.b(Color.parseColor(str12));
                            } catch (IllegalArgumentException unused2) {
                            }
                        }
                        iVar = new i(i6, i7, f7, f2, f3, jB, jB2);
                    }
                    if (e0Var3 == null || (list = e0Var3.f83513c) == null || (f0Var = (f0) CollectionsKt.d0(list)) == null) {
                        hVar = null;
                    } else {
                        String str13 = f0Var.f83528a;
                        String str14 = f0Var.b;
                        int i8 = a.b;
                        String str15 = f0Var.f83530d;
                        if (str15 == null) {
                            str2 = null;
                        } else {
                            int iHashCode = str15.hashCode();
                            if (iHashCode != -1065478024) {
                                if (iHashCode != -754438248) {
                                    if (iHashCode == -334625738 && str15.equals("MAX_SAVER_NUDGE")) {
                                        str2 = "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/max_saver_unlocked.lottie";
                                    } else {
                                        str2 = null;
                                    }
                                } else if (str15.equals("FREE_DEL")) {
                                    str2 = "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/free_del_unlocked.lottie";
                                } else {
                                    str2 = null;
                                }
                            } else if (str15.equals("FREE_DEL_BLACK")) {
                                str2 = "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/free_del_black.lottie";
                            } else {
                                str2 = null;
                            }
                        }
                        hVar = new in.swiggy.android.widget.cart.crouton.compose.kit.h(str13, str14, str2);
                    }
                    boolean z4 = (e0Var3 == null || (i0Var3 = e0Var3.f83512a) == null) ? false : i0Var3.b;
                    if (e0Var3 == null || (i0Var2 = e0Var3.f83512a) == null) {
                        hVar2 = new androidx.compose.ui.text.h("Offers Unlocked");
                    } else {
                        String str16 = i0Var2.f83556d;
                        String str17 = i0Var2.f83557e;
                        long jB3 = a.f52081a;
                        if (str17 != null) {
                            try {
                                jB3 = androidx.compose.ui.graphics.i0.b(Color.parseColor(str17));
                            } catch (IllegalArgumentException unused3) {
                            }
                        }
                        long j2 = jB3;
                        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str16, "<b>", "</b>");
                        androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
                        int i9 = dVar2.i(new s0(0L, 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
                        try {
                            for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar4 : arrayListC) {
                                if (hVar4 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                    int i10 = dVar2.i(new s0(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                                    try {
                                        dVar2.c(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar4).a());
                                        dVar2.f(i10);
                                    } catch (Throwable th) {
                                        dVar2.f(i10);
                                        throw th;
                                    }
                                } else {
                                    dVar2.c(hVar4.a());
                                }
                            }
                            dVar2.f(i9);
                            hVar2 = dVar2.j();
                        } catch (Throwable th2) {
                            dVar2.f(i9);
                            throw th2;
                        }
                    }
                    kVar = new k(arrayList2, str9, z4, hVar2, iVar, cVar, z2, Long.valueOf((e0Var3 == null || (i0Var = e0Var3.f83512a) == null) ? 3000L : i0Var.f83555c), hVar);
                    break;
                }
            }
        } else {
            kVar = null;
            break;
        }
        if (kVar != null) {
            hVarD = null;
        } else {
            if (aVar3 == null || (e0Var = aVar3.b) == null || (str3 = e0Var.f83514d) == null) {
                str3 = (aVar3 == null || (d0Var = aVar3.f83480a) == null) ? null : d0Var.f83489c;
            }
            if (str3 != null) {
                hVarD = in.swiggy.android.widget.grid.rxcards.view.di.b.D(str3);
            } else {
                hVarD = null;
            }
        }
        return new e(iVar3, aVar3, gVar2, eVar2, eVar3, dVar, new in.swiggy.android.widget.cart.crouton.compose.kit.l(kVar, hVarD, gVar2, eVar2, eVar3, dVar));
    }
}
