package in.swiggy.android.feature.rating.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.aarch.a {
    public io.reactivex.disposables.a A;
    public in.swiggy.android.tejas.rating.b B;
    public String C;
    public String D;
    public boolean E;
    public List F;
    public final LinkedHashMap G;
    public final LinkedHashMap H;
    public final LinkedHashMap I;
    public u1 J;
    public final LinkedHashMap K;
    public final LinkedHashMap L;
    public final LinkedHashMap M;
    public final LinkedHashMap N;
    public boolean O;
    public final Lazy P;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f50015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f50016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f50017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.rating.usecase.a f50018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f50019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Optional f50020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f50022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f50023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SharedPreferences f50024m;
    public final in.swiggy.android.commons.utils.a n;
    public final Lazy o;
    public dagger.b p;
    public dagger.a q;
    public IFeatureFlags r;
    public final ObservableArrayList s;
    public final ObservableBoolean t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableBoolean y;
    public final ObservableBoolean z;

    public f(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.tejas.rating.usecase.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, Optional optional, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar2, dagger.a aVar3, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar4) {
        kVar.getClass();
        jVar.getClass();
        iVar.getClass();
        cVar.getClass();
        optional.getClass();
        aVar2.getClass();
        kVar2.getClass();
        aVar3.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        this.f50015d = kVar;
        this.f50016e = jVar;
        this.f50017f = iVar;
        this.f50018g = aVar;
        this.f50019h = cVar;
        this.f50020i = optional;
        this.f50021j = aVar2;
        this.f50022k = kVar2;
        this.f50023l = aVar3;
        this.f50024m = sharedPreferences;
        this.n = aVar4;
        this.o = LazyKt.lazy(new d(this, 0));
        this.s = new ObservableArrayList();
        this.t = new ObservableBoolean(false);
        this.u = new ObservableField();
        this.v = new ObservableField();
        this.w = new ObservableField();
        this.x = new ObservableField();
        ObservableBoolean observableBoolean = new ObservableBoolean(true);
        this.y = observableBoolean;
        this.z = new ObservableBoolean(false);
        this.C = "";
        this.D = "";
        this.F = EmptyList.f87280a;
        this.G = new LinkedHashMap();
        this.H = new LinkedHashMap();
        this.I = new LinkedHashMap();
        this.K = new LinkedHashMap();
        this.L = new LinkedHashMap();
        this.M = new LinkedHashMap();
        this.N = new LinkedHashMap();
        this.P = LazyKt.lazy(new d(this, 1));
        observableBoolean.f(true);
        aVar2.p(in.swiggy.android.overlays.imRatingCrouton.util.a.b("screen-view", aVar2, "store-rating-instamart", null, null, null, 56));
    }

    public static final void R3(f fVar, q qVar, Integer num) {
        fVar.y.f(false);
        fVar.z.f(true);
        ((in.swiggy.android.viewmodelfactoryutils.error.j) fVar.P.getF87262a()).d(qVar, new in.swiggy.android.logging.error.a("store-rating-instamart", "mReferrer", null), num);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r2
  0x000f: PHI (r2v13 java.lang.Float) = (r2v2 java.lang.Float), (r2v5 java.lang.Float), (r2v8 java.lang.Float) binds: [B:3:0x000d, B:6:0x001c, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    public final in.swiggy.android.tejas.feature.edm.model.d S3(in.swiggy.android.tejas.rating.a aVar, String str) {
        float fFloatValue;
        List<String> list;
        in.swiggy.android.tejas.feature.edm.model.g gVarF;
        List dispositions;
        Object next;
        Float fValueOf = (Float) this.G.get(str);
        in.swiggy.android.tejas.feature.edm.model.g gVar = null;
        if (fValueOf == null && (fValueOf = (Float) this.H.get(str)) == null) {
            in.swiggy.android.tejas.feature.edm.model.i iVarB = aVar.getReviewInfo();
            fValueOf = iVarB != null ? Float.valueOf(iVarB.getRating()) : null;
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } else {
            fFloatValue = fValueOf.floatValue();
        }
        String str2 = (String) this.I.get(str);
        if (str2 == null) {
            str2 = "";
        }
        String strB = aVar.getEntity().getEntityId();
        String strD = aVar.getEntity().getEntityType();
        String strC = aVar.getEntity().getEntityName();
        String strA = aVar.getEntity().getEntityIcon();
        LinkedHashMap linkedHashMap = this.N;
        if (linkedHashMap.containsKey(str) && (list = (List) linkedHashMap.get(str)) != null && (gVarF = aVar.getEntity().getRatingDisposition()) != null && (dispositions = gVarF.getDispositions()) != null) {
            ArrayList<in.swiggy.android.tejas.feature.edm.model.a> arrayList = new ArrayList();
            for (String str3 : list) {
                Iterator it = dispositions.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.edm.model.a) next).getId(), str3));
                in.swiggy.android.tejas.feature.edm.model.a aVar2 = (in.swiggy.android.tejas.feature.edm.model.a) next;
                if (aVar2 != null) {
                    arrayList.add(aVar2);
                }
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                for (in.swiggy.android.tejas.feature.edm.model.a aVar3 : arrayList) {
                    arrayList2.add(new in.swiggy.android.tejas.feature.edm.model.a(aVar3.getId(), aVar3.getText(), aVar3.getPossibleRatings()));
                }
                in.swiggy.android.tejas.feature.edm.model.g gVarF2 = aVar.getEntity().getRatingDisposition();
                gVar = new in.swiggy.android.tejas.feature.edm.model.g(gVarF2 != null ? gVarF2.getType() : 0, arrayList2);
            }
        }
        return new in.swiggy.android.tejas.feature.edm.model.d(new in.swiggy.android.tejas.feature.edm.model.h(strB, strD, strC, strA, gVar, aVar.getEntity().getInstamartInfo()), new in.swiggy.android.tejas.feature.edm.model.i(fFloatValue, str2), false);
    }

    public final void T3() {
        int i2 = 1;
        this.y.f(true);
        this.z.f(false);
        in.swiggy.android.tejas.rating.g gVar = new in.swiggy.android.tejas.rating.g(this.C, this.F, this.D);
        u1 u1Var = this.J;
        if (u1Var != null) {
            p.c(u1Var);
        }
        kotlinx.coroutines.flow.g gVarB = this.f50018g.b(gVar);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.J = kotlinx.coroutines.flow.i.o(new n(new kotlinx.coroutines.flow.q(kotlinx.coroutines.flow.i.n(gVarB, kotlinx.coroutines.scheduling.d.f88225a), new RatingActivityViewModel$fetchRatingMetaData$1(this, null), 3), new RatingActivityViewModel$fetchRatingMetaData$2(this, null), i2), ViewModelKt.getViewModelScope(this));
    }

    public final boolean U3() {
        float fFloatValue;
        Float f2;
        float fFloatValue2;
        Float f3;
        Iterator it = this.G.entrySet().iterator();
        do {
            boolean zHasNext = it.hasNext();
            fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (!zHasNext) {
                for (Map.Entry entry : this.H.entrySet()) {
                    String str = (String) entry.getKey();
                    float fFloatValue3 = ((Number) entry.getValue()).floatValue();
                    g gVar = (g) this.L.get(str);
                    if (fFloatValue3 != ((gVar == null || (f2 = gVar.f50028e) == null) ? 0.0f : f2.floatValue())) {
                        return true;
                    }
                }
                return false;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            String str2 = (String) entry2.getKey();
            fFloatValue2 = ((Number) entry2.getValue()).floatValue();
            in.swiggy.android.feature.rating.data.a aVar = (in.swiggy.android.feature.rating.data.a) this.K.get(str2);
            if (aVar != null && (f3 = aVar.f49905e) != null) {
                fFloatValue = f3.floatValue();
            }
        } while (fFloatValue2 == fFloatValue);
        return true;
    }

    public final boolean V3() {
        for (Map.Entry entry : this.I.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) this.M.get(str);
            if (str3 == null) {
                str3 = "";
            }
            if (!Intrinsics.e(str2, str3)) {
                return true;
            }
        }
        return false;
    }

    public final void W3(String str, String[] strArr, String str2, boolean z) {
        List listC;
        this.C = str;
        if (strArr == null || (listC = x.S(strArr)) == null) {
            listC = z.c("RATING_TYPE_INSTAMART");
        }
        this.F = listC;
        this.D = str2;
        T3();
        this.E = z;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:114:0x0204  */
    /* JADX WARN: Code duplicated, block: B:118:0x0214  */
    /* JADX WARN: Code duplicated, block: B:120:0x0226  */
    /* JADX WARN: Code duplicated, block: B:132:0x0265 A[LOOP:2: B:130:0x025f->B:132:0x0265, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x0289  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:158:0x0305  */
    /* JADX WARN: Code duplicated, block: B:172:0x0333  */
    /* JADX WARN: Code duplicated, block: B:175:0x033d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0358  */
    /* JADX WARN: Code duplicated, block: B:182:0x036d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[LOOP:4: B:173:0x0337->B:212:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x00fe A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x019a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0135  */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Code duplicated, block: B:84:0x0162  */
    /* JADX WARN: Code duplicated, block: B:86:0x0172  */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0185  */
    /* JADX WARN: Code duplicated, block: B:97:0x0195  */
    /* JADX WARN: Code duplicated, block: B:99:0x0198 A[ADDED_TO_REGION] */
    public final boolean Y3(boolean z) throws JSONException {
        boolean z2;
        in.swiggy.android.services.c cVar;
        IFeatureFlags iFeatureFlags;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        int size;
        Collection collectionValues;
        Iterator it;
        IMRatingManager$IMRatingAction iMRatingManager$IMRatingActionY;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        LinkedHashMap linkedHashMap5;
        ArrayList arrayList2;
        in.swiggy.android.tejas.rating.b bVar;
        in.swiggy.android.tejas.rating.b bVar2;
        in.swiggy.android.tejas.feature.edm.model.e eVar;
        List listB;
        Iterator it2;
        Object next;
        in.swiggy.android.tejas.rating.c cVar2;
        List<in.swiggy.android.tejas.rating.a> listA;
        String strB;
        boolean z3;
        boolean z4;
        Float f2;
        g gVar;
        Float f3;
        List listB2;
        Iterator it3;
        Object next2;
        in.swiggy.android.tejas.rating.c cVar3;
        List<in.swiggy.android.tejas.rating.a> listA2;
        String strB2;
        boolean z5;
        boolean z6;
        Float f4;
        in.swiggy.android.feature.rating.data.a aVar;
        Float f5;
        ArrayList arrayList3;
        in.swiggy.android.tejas.feature.edm.model.e eVarA;
        in.swiggy.android.services.c cVar4;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String strD;
        in.swiggy.android.overlays.imRatingCrouton.util.b bVar3;
        in.swiggy.android.tejas.feature.edm.model.f fVarC;
        String strB3;
        String strD2;
        if (this.z.b) {
            return false;
        }
        Iterator<T> it4 = this.s.iterator();
        it4.getClass();
        while (true) {
            if (it4.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it4.next();
                if (aVar2 instanceof b) {
                    if (((b) aVar2).f50006l.b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        linkedHashMap2 = this.H;
                        LinkedHashMap linkedHashMap6 = this.M;
                        linkedHashMap3 = this.G;
                        linkedHashMap4 = this.N;
                        linkedHashMap5 = this.I;
                        if (U3() && !V3() && linkedHashMap4.isEmpty()) {
                            eVar = null;
                        } else {
                            arrayList2 = new ArrayList();
                            bVar = this.B;
                            if (bVar != null && (listB2 = bVar.getModules()) != null) {
                                it3 = listB2.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it3.next();
                                } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next2).getModuleType(), "MODULE_TYPE_DELIVERY_RATING"));
                                cVar3 = (in.swiggy.android.tejas.rating.c) next2;
                                if (cVar3 != null && (listA2 = cVar3.getEntities()) != null) {
                                    for (in.swiggy.android.tejas.rating.a aVar3 : listA2) {
                                        strB2 = aVar3.getEntity().getEntityId();
                                        aVar3.getEntity().getClass();
                                        if (linkedHashMap3.containsKey(strB2)) {
                                            f4 = (Float) linkedHashMap3.get(strB2);
                                            aVar = (in.swiggy.android.feature.rating.data.a) this.K.get(strB2);
                                            if (aVar != null) {
                                                f5 = aVar.f49905e;
                                            } else {
                                                f5 = null;
                                            }
                                            if (Intrinsics.d(f4, f5)) {
                                                z5 = false;
                                            } else {
                                                z5 = true;
                                            }
                                        } else {
                                            z5 = false;
                                        }
                                        if (linkedHashMap5.containsKey(strB2) || Intrinsics.e(linkedHashMap5.get(strB2), linkedHashMap6.get(strB2))) {
                                            z6 = false;
                                        } else {
                                            z6 = true;
                                        }
                                        boolean zContainsKey = linkedHashMap4.containsKey(strB2);
                                        if (!z5 || z6 || zContainsKey) {
                                            arrayList2.add(S3(aVar3, strB2));
                                        }
                                    }
                                }
                            }
                            bVar2 = this.B;
                            if (bVar2 != null && (listB = bVar2.getModules()) != null) {
                                it2 = listB.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next).getModuleType(), "MODULE_TYPE_SPIN_RATING"));
                                cVar2 = (in.swiggy.android.tejas.rating.c) next;
                                if (cVar2 != null && (listA = cVar2.getEntities()) != null) {
                                    for (in.swiggy.android.tejas.rating.a aVar4 : listA) {
                                        strB = aVar4.getEntity().getEntityId();
                                        aVar4.getEntity().getClass();
                                        if (linkedHashMap2.containsKey(strB)) {
                                            f2 = (Float) linkedHashMap2.get(strB);
                                            gVar = (g) this.L.get(strB);
                                            if (gVar != null) {
                                                f3 = gVar.f50028e;
                                            } else {
                                                f3 = null;
                                            }
                                            if (Intrinsics.d(f2, f3)) {
                                                z3 = false;
                                            } else {
                                                z3 = true;
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                        if (linkedHashMap5.containsKey(strB) || Intrinsics.e(linkedHashMap5.get(strB), linkedHashMap6.get(strB))) {
                                            z4 = false;
                                        } else {
                                            z4 = true;
                                        }
                                        if (!z3 || z4) {
                                            arrayList2.add(S3(aVar4, strB));
                                        }
                                    }
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                eVar = null;
                            } else {
                                eVar = new in.swiggy.android.tejas.feature.edm.model.e(this.C, arrayList2, this.D);
                            }
                        }
                        if (eVar != null) {
                            if (z) {
                                arrayList4 = new ArrayList();
                                arrayList5 = new ArrayList();
                                for (in.swiggy.android.tejas.feature.edm.model.d dVar : eVar.getFeedback()) {
                                    strD = dVar.getEntity().getType();
                                    if (Intrinsics.e(strD, "ENTITY_TYPE_DE")) {
                                        bVar3 = new in.swiggy.android.overlays.imRatingCrouton.util.b(dVar.getEntity().getId(), (int) dVar.getReviewInfo().getRating());
                                    } else if (Intrinsics.e(strD, "ENTITY_TYPE_SPIN")) {
                                        fVarC = dVar.getEntity().getInstamartInfo();
                                        if (fVarC != null || (strB3 = fVarC.getProductId()) == null) {
                                            strB3 = "";
                                        }
                                        bVar3 = new in.swiggy.android.overlays.imRatingCrouton.util.b(strB3, (int) dVar.getReviewInfo().getRating());
                                    } else {
                                        bVar3 = null;
                                    }
                                    if (bVar3 != null) {
                                        strD2 = dVar.getEntity().getType();
                                        if (Intrinsics.e(strD2, "ENTITY_TYPE_DE")) {
                                            arrayList4.add(bVar3);
                                        } else if (Intrinsics.e(strD2, "ENTITY_TYPE_SPIN")) {
                                            arrayList5.add(bVar3);
                                        }
                                    }
                                }
                                in.swiggy.android.overlays.imRatingCrouton.util.a.f(this.f50021j, arrayList4, arrayList5);
                            }
                            List<in.swiggy.android.tejas.feature.edm.model.d> listB3 = eVar.getFeedback();
                            arrayList3 = new ArrayList(b0.q(listB3, 10));
                            for (in.swiggy.android.tejas.feature.edm.model.d dVar2 : listB3) {
                                arrayList3.add(in.swiggy.android.tejas.feature.edm.model.d.a(dVar2, in.swiggy.android.tejas.feature.edm.model.h.a(dVar2.getEntity())));
                            }
                            eVarA = in.swiggy.android.tejas.feature.edm.model.e.a(eVar, arrayList3);
                            cVar4 = (in.swiggy.android.services.c) this.o.getF87262a();
                            if (cVar4 != null) {
                                cVar4.c(eVarA);
                            }
                            z2 = true;
                        }
                    }
                } else if ((aVar2 instanceof i) && ((i) aVar2).o.b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    linkedHashMap2 = this.H;
                    LinkedHashMap linkedHashMap7 = this.M;
                    linkedHashMap3 = this.G;
                    linkedHashMap4 = this.N;
                    linkedHashMap5 = this.I;
                    if (U3()) {
                        arrayList2 = new ArrayList();
                        bVar = this.B;
                        if (bVar != null) {
                            it3 = listB2.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                            } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next2).getModuleType(), "MODULE_TYPE_DELIVERY_RATING"));
                            cVar3 = (in.swiggy.android.tejas.rating.c) next2;
                            if (cVar3 != null) {
                                while (r10.hasNext()) {
                                    strB2 = aVar3.getEntity().getEntityId();
                                    aVar3.getEntity().getClass();
                                    if (linkedHashMap3.containsKey(strB2)) {
                                        f4 = (Float) linkedHashMap3.get(strB2);
                                        aVar = (in.swiggy.android.feature.rating.data.a) this.K.get(strB2);
                                        if (aVar != null) {
                                            f5 = aVar.f49905e;
                                        } else {
                                            f5 = null;
                                        }
                                        if (Intrinsics.d(f4, f5)) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                    } else {
                                        z5 = false;
                                    }
                                    if (linkedHashMap5.containsKey(strB2)) {
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                    }
                                    boolean zContainsKey2 = linkedHashMap4.containsKey(strB2);
                                    if (!z5) {
                                    }
                                    arrayList2.add(S3(aVar3, strB2));
                                }
                            }
                        }
                        bVar2 = this.B;
                        if (bVar2 != null) {
                            it2 = listB.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next).getModuleType(), "MODULE_TYPE_SPIN_RATING"));
                            cVar2 = (in.swiggy.android.tejas.rating.c) next;
                            if (cVar2 != null) {
                                while (r6.hasNext()) {
                                    strB = aVar4.getEntity().getEntityId();
                                    aVar4.getEntity().getClass();
                                    if (linkedHashMap2.containsKey(strB)) {
                                        f2 = (Float) linkedHashMap2.get(strB);
                                        gVar = (g) this.L.get(strB);
                                        if (gVar != null) {
                                            f3 = gVar.f50028e;
                                        } else {
                                            f3 = null;
                                        }
                                        if (Intrinsics.d(f2, f3)) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                    } else {
                                        z3 = false;
                                    }
                                    if (linkedHashMap5.containsKey(strB)) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z3) {
                                    }
                                    arrayList2.add(S3(aVar4, strB));
                                }
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            eVar = new in.swiggy.android.tejas.feature.edm.model.e(this.C, arrayList2, this.D);
                        } else {
                            eVar = null;
                        }
                    } else {
                        arrayList2 = new ArrayList();
                        bVar = this.B;
                        if (bVar != null) {
                            it3 = listB2.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                            } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next2).getModuleType(), "MODULE_TYPE_DELIVERY_RATING"));
                            cVar3 = (in.swiggy.android.tejas.rating.c) next2;
                            if (cVar3 != null) {
                                while (r10.hasNext()) {
                                    strB2 = aVar3.getEntity().getEntityId();
                                    aVar3.getEntity().getClass();
                                    if (linkedHashMap3.containsKey(strB2)) {
                                        f4 = (Float) linkedHashMap3.get(strB2);
                                        aVar = (in.swiggy.android.feature.rating.data.a) this.K.get(strB2);
                                        if (aVar != null) {
                                            f5 = aVar.f49905e;
                                        } else {
                                            f5 = null;
                                        }
                                        if (Intrinsics.d(f4, f5)) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                    } else {
                                        z5 = false;
                                    }
                                    if (linkedHashMap5.containsKey(strB2)) {
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                    }
                                    boolean zContainsKey3 = linkedHashMap4.containsKey(strB2);
                                    if (!z5) {
                                    }
                                    arrayList2.add(S3(aVar3, strB2));
                                }
                            }
                        }
                        bVar2 = this.B;
                        if (bVar2 != null) {
                            it2 = listB.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next).getModuleType(), "MODULE_TYPE_SPIN_RATING"));
                            cVar2 = (in.swiggy.android.tejas.rating.c) next;
                            if (cVar2 != null) {
                                while (r6.hasNext()) {
                                    strB = aVar4.getEntity().getEntityId();
                                    aVar4.getEntity().getClass();
                                    if (linkedHashMap2.containsKey(strB)) {
                                        f2 = (Float) linkedHashMap2.get(strB);
                                        gVar = (g) this.L.get(strB);
                                        if (gVar != null) {
                                            f3 = gVar.f50028e;
                                        } else {
                                            f3 = null;
                                        }
                                        if (Intrinsics.d(f2, f3)) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                    } else {
                                        z3 = false;
                                    }
                                    if (linkedHashMap5.containsKey(strB)) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z3) {
                                    }
                                    arrayList2.add(S3(aVar4, strB));
                                }
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            eVar = new in.swiggy.android.tejas.feature.edm.model.e(this.C, arrayList2, this.D);
                        } else {
                            eVar = null;
                        }
                    }
                    if (eVar != null) {
                        if (z) {
                            arrayList4 = new ArrayList();
                            arrayList5 = new ArrayList();
                            while (r7.hasNext()) {
                                strD = dVar.getEntity().getType();
                                if (Intrinsics.e(strD, "ENTITY_TYPE_DE")) {
                                    bVar3 = new in.swiggy.android.overlays.imRatingCrouton.util.b(dVar.getEntity().getId(), (int) dVar.getReviewInfo().getRating());
                                } else if (Intrinsics.e(strD, "ENTITY_TYPE_SPIN")) {
                                    fVarC = dVar.getEntity().getInstamartInfo();
                                    if (fVarC != null) {
                                        strB3 = "";
                                    } else {
                                        strB3 = "";
                                    }
                                    bVar3 = new in.swiggy.android.overlays.imRatingCrouton.util.b(strB3, (int) dVar.getReviewInfo().getRating());
                                } else {
                                    bVar3 = null;
                                }
                                if (bVar3 != null) {
                                    strD2 = dVar.getEntity().getType();
                                    if (Intrinsics.e(strD2, "ENTITY_TYPE_DE")) {
                                        arrayList4.add(bVar3);
                                    } else if (Intrinsics.e(strD2, "ENTITY_TYPE_SPIN")) {
                                        arrayList5.add(bVar3);
                                    }
                                }
                            }
                            in.swiggy.android.overlays.imRatingCrouton.util.a.f(this.f50021j, arrayList4, arrayList5);
                        }
                        List<in.swiggy.android.tejas.feature.edm.model.d> listB4 = eVar.getFeedback();
                        arrayList3 = new ArrayList(b0.q(listB4, 10));
                        while (r3.hasNext()) {
                            arrayList3.add(in.swiggy.android.tejas.feature.edm.model.d.a(dVar2, in.swiggy.android.tejas.feature.edm.model.h.a(dVar2.getEntity())));
                        }
                        eVarA = in.swiggy.android.tejas.feature.edm.model.e.a(eVar, arrayList3);
                        cVar4 = (in.swiggy.android.services.c) this.o.getF87262a();
                        if (cVar4 != null) {
                            cVar4.c(eVarA);
                        }
                        z2 = true;
                    }
                }
                cVar = (in.swiggy.android.services.c) this.o.getF87262a();
                if (cVar != null) {
                    cVar.a(this.C);
                }
                if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) this.n).a())) {
                    iFeatureFlags = this.r;
                    if (iFeatureFlags != null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_rating_config_kill_switch"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && !l.f22821a) {
                        linkedHashMap = this.H;
                        ObservableArrayList observableArrayList = this.s;
                        arrayList = new ArrayList();
                        for (Object obj : observableArrayList) {
                            if (obj instanceof i) {
                                arrayList.add(obj);
                            }
                        }
                        size = arrayList.size();
                        if (size != 0 && linkedHashMap.size() >= size) {
                            collectionValues = linkedHashMap.values();
                            if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                it = collectionValues.iterator();
                                while (it.hasNext()) {
                                    if (((Number) it.next()).floatValue() >= 4.0f) {
                                    }
                                }
                                iMRatingManager$IMRatingActionY = l.Y(this.f50024m);
                                if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                                    l.f22821a = true;
                                    SharedPreferences.Editor editorEdit = this.f50024m.edit();
                                    editorEdit.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                                    editorEdit.commit();
                                }
                            } else {
                                iMRatingManager$IMRatingActionY = l.Y(this.f50024m);
                                if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                                    l.f22821a = true;
                                    SharedPreferences.Editor editorEdit2 = this.f50024m.edit();
                                    editorEdit2.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                                    editorEdit2.commit();
                                }
                            }
                        }
                    }
                }
                return z2;
            }
            EdmPostableRating.a aVar5 = new EdmPostableRating.a();
            aVar5.d(EdmRatingType.spin);
            aVar5.c(this.C);
            aVar5.e();
            aVar5.b();
            EdmPostableRating edmPostableRatingA = aVar5.a();
            in.swiggy.android.services.c cVar5 = (in.swiggy.android.services.c) this.o.getF87262a();
            if (cVar5 != null) {
                cVar5.b(edmPostableRatingA);
            }
            z2 = false;
            cVar = (in.swiggy.android.services.c) this.o.getF87262a();
            if (cVar != null) {
                cVar.a(this.C);
            }
            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) this.n).a())) {
                iFeatureFlags = this.r;
                if (iFeatureFlags != null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_rating_config_kill_switch"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                    linkedHashMap = this.H;
                    ObservableArrayList observableArrayList2 = this.s;
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        if (obj instanceof i) {
                            arrayList.add(obj);
                        }
                    }
                    size = arrayList.size();
                    if (size != 0) {
                        collectionValues = linkedHashMap.values();
                        if (collectionValues instanceof Collection) {
                            it = collectionValues.iterator();
                            while (it.hasNext()) {
                                if (((Number) it.next()).floatValue() >= 4.0f) {
                                }
                            }
                            iMRatingManager$IMRatingActionY = l.Y(this.f50024m);
                            if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                                l.f22821a = true;
                                SharedPreferences.Editor editorEdit3 = this.f50024m.edit();
                                editorEdit3.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                                editorEdit3.commit();
                            }
                        } else {
                            it = collectionValues.iterator();
                            while (it.hasNext()) {
                                if (((Number) it.next()).floatValue() >= 4.0f) {
                                }
                            }
                            iMRatingManager$IMRatingActionY = l.Y(this.f50024m);
                            if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                                l.f22821a = true;
                                SharedPreferences.Editor editorEdit4 = this.f50024m.edit();
                                editorEdit4.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                                editorEdit4.commit();
                            }
                        }
                    }
                }
            }
            return z2;
        }
    }

    public final void Z3() {
        in.swiggy.android.overlays.imRatingCrouton.util.a.c(this.f50021j, "store-rating-instamart");
    }

    public final void a4() {
        this.t.f(U3() || !this.N.isEmpty() || V3());
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        io.reactivex.disposables.a aVar = this.A;
        if (aVar != null) {
            aVar.dispose();
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.P.getF87262a()).a();
    }
}
