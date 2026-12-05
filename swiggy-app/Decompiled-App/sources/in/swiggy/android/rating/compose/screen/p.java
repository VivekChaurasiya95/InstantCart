package in.swiggy.android.rating.compose.screen;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.dagger.q9;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.b2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends ViewModel {
    public io.reactivex.disposables.a A;
    public boolean B;
    public boolean C;
    public final LinkedHashMap D;
    public final LinkedHashMap E;
    public final LinkedHashMap F;
    public final LinkedHashMap G;
    public final LinkedHashMap H;
    public final LinkedHashMap I;
    public final LinkedHashMap J;
    public final LinkedHashMap K;
    public final Lazy L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RatingRoute f62413a;
    public final in.swiggy.android.tejas.rating.usecase.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.titleBar.delegate.f f62414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q9 f62415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f62416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f62417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f62418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f62419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f62420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f62421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f62422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f62423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.b f62424m;
    public final q0 n;
    public final e0 o;
    public final q0 p;
    public final e0 q;
    public final q0 r;
    public final e0 s;
    public final q0 t;
    public final e0 u;
    public final in.swiggy.android.dls.imageloading.a v;
    public final String w;
    public final MapBuilder x;
    public in.swiggy.android.tejas.rating.b y;
    public u1 z;

    public p(RatingRoute ratingRoute, in.swiggy.android.tejas.rating.usecase.a aVar, in.swiggy.android.dls.titleBar.delegate.f fVar, in.swiggy.android.mvvm.services.f fVar2, q9 q9Var, in.swiggy.android.analytics.interfaces.a aVar2, b2 b2Var, in.swiggy.android.commons.utils.contextservice.c cVar, dagger.a aVar3, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar4, IFeatureFlags iFeatureFlags, dagger.a aVar5, dagger.b bVar) {
        ratingRoute.getClass();
        q9Var.getClass();
        aVar2.getClass();
        b2Var.getClass();
        cVar.getClass();
        aVar3.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        iFeatureFlags.getClass();
        aVar5.getClass();
        bVar.getClass();
        this.f62413a = ratingRoute;
        this.b = aVar;
        this.f62414c = fVar;
        this.f62415d = q9Var;
        this.f62416e = aVar2;
        this.f62417f = b2Var;
        this.f62418g = cVar;
        this.f62419h = aVar3;
        this.f62420i = sharedPreferences;
        this.f62421j = aVar4;
        this.f62422k = iFeatureFlags;
        this.f62423l = aVar5;
        this.f62424m = bVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(l.f62410a);
        this.n = q0VarA;
        this.o = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new c("", ""));
        this.p = q0VarA2;
        this.q = kotlinx.coroutines.flow.i.d(q0VarA2);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(kotlinx.collections.immutable.implementations.immutableList.g.b);
        this.r = q0VarA3;
        this.s = kotlinx.coroutines.flow.i.d(q0VarA3);
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.t = q0VarA4;
        this.u = kotlinx.coroutines.flow.i.d(q0VarA4);
        this.v = (in.swiggy.android.dls.imageloading.a) ((Lazy) fVar2.f57925e).getF87262a();
        this.w = "compose-rating";
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("ordId", ratingRoute.f34555a);
        String str = ratingRoute.f34556c;
        str = StringsKt.T(str) ? null : str;
        if (str != null) {
            mapBuilder.put("source", str);
        }
        List list = ratingRoute.b;
        List list2 = list.isEmpty() ? null : list;
        if (list2 != null) {
            mapBuilder.put("rating_types", CollectionsKt.b0(list2, ",", null, null, null, 62));
        }
        this.x = mapBuilder.b();
        this.D = new LinkedHashMap();
        this.E = new LinkedHashMap();
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
        this.H = new LinkedHashMap();
        this.I = new LinkedHashMap();
        this.J = new LinkedHashMap();
        this.K = new LinkedHashMap();
        this.L = LazyKt.lazy(new n(this, 0));
        aVar2.p(in.swiggy.android.overlays.imRatingCrouton.util.a.b("screen-view", aVar2, "store-rating-instamart", null, null, null, 56));
        L3();
    }

    public static final void J3(p pVar, Integer num) {
        ((in.swiggy.android.viewmodelfactoryutils.error.j) pVar.L.getF87262a()).d(new q("", null, null, null, null, 30), new in.swiggy.android.logging.error.a("store-rating-instamart", "mReferrer", null), num);
        q0 q0Var = pVar.n;
        q0Var.getClass();
        q0Var.l(null, k.f62409a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:4:0x000e A[PHI: r2
  0x000e: PHI (r2v13 java.lang.Float) = (r2v2 java.lang.Float), (r2v5 java.lang.Float), (r2v8 java.lang.Float) binds: [B:3:0x000c, B:6:0x001b, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    public final in.swiggy.android.tejas.feature.edm.model.d K3(in.swiggy.android.tejas.rating.a aVar, String str) {
        float fFloatValue;
        in.swiggy.android.tejas.feature.edm.model.g gVar;
        in.swiggy.android.tejas.feature.edm.model.g ratingDisposition;
        List dispositions;
        in.swiggy.android.tejas.feature.edm.model.g gVar2;
        Object next;
        Float fValueOf = (Float) this.G.get(str);
        if (fValueOf == null && (fValueOf = (Float) this.H.get(str)) == null) {
            in.swiggy.android.tejas.feature.edm.model.i reviewInfo = aVar.getReviewInfo();
            fValueOf = reviewInfo != null ? Float.valueOf(reviewInfo.getRating()) : null;
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } else {
            fFloatValue = fValueOf.floatValue();
        }
        String entityId = aVar.getEntity().getEntityId();
        String entityType = aVar.getEntity().getEntityType();
        String entityName = aVar.getEntity().getEntityName();
        String entityIcon = aVar.getEntity().getEntityIcon();
        LinkedHashMap linkedHashMap = this.K;
        if (linkedHashMap.containsKey(str)) {
            List<String> list = (List) linkedHashMap.get(str);
            if (list == null || (ratingDisposition = aVar.getEntity().getRatingDisposition()) == null || (dispositions = ratingDisposition.getDispositions()) == null) {
                gVar2 = null;
            } else {
                ArrayList<in.swiggy.android.tejas.feature.edm.model.a> arrayList = new ArrayList();
                for (String str2 : list) {
                    Iterator it = dispositions.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.edm.model.a) next).getId(), str2));
                    in.swiggy.android.tejas.feature.edm.model.a aVar2 = (in.swiggy.android.tejas.feature.edm.model.a) next;
                    if (aVar2 != null) {
                        arrayList.add(aVar2);
                    }
                }
                if (arrayList.isEmpty()) {
                    gVar2 = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                    for (in.swiggy.android.tejas.feature.edm.model.a aVar3 : arrayList) {
                        arrayList2.add(new in.swiggy.android.tejas.feature.edm.model.a(aVar3.getId(), aVar3.getText(), aVar3.getPossibleRatings()));
                    }
                    in.swiggy.android.tejas.feature.edm.model.g ratingDisposition2 = aVar.getEntity().getRatingDisposition();
                    gVar2 = new in.swiggy.android.tejas.feature.edm.model.g(ratingDisposition2 != null ? ratingDisposition2.getType() : 0, arrayList2);
                }
            }
            gVar = gVar2;
        } else {
            gVar = null;
        }
        in.swiggy.android.tejas.feature.edm.model.h hVar = new in.swiggy.android.tejas.feature.edm.model.h(entityId, entityType, entityName, entityIcon, gVar, aVar.getEntity().getInstamartInfo());
        String str3 = (String) this.I.get(str);
        if (str3 == null) {
            str3 = "";
        }
        return new in.swiggy.android.tejas.feature.edm.model.d(hVar, new in.swiggy.android.tejas.feature.edm.model.i(fFloatValue, str3), false);
    }

    public final void L3() {
        q0 q0Var = this.n;
        q0Var.getClass();
        q0Var.l(null, l.f62410a);
        RatingRoute ratingRoute = this.f62413a;
        in.swiggy.android.tejas.rating.g gVar = new in.swiggy.android.tejas.rating.g(ratingRoute.f34555a, ratingRoute.b, ratingRoute.f34556c);
        u1 u1Var = this.z;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        kotlinx.coroutines.flow.g gVarB = this.b.b(gVar);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.z = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(kotlinx.coroutines.flow.i.n(gVarB, kotlinx.coroutines.scheduling.d.f88225a), new RatingScreenViewModel$fetchRatingMetaData$1(this, null), 3), new RatingScreenViewModel$fetchRatingMetaData$2(this, null), 1), ViewModelKt.getViewModelScope(this));
    }

    public final boolean M3() {
        if (!this.G.isEmpty() || !this.H.isEmpty()) {
            return true;
        }
        LinkedHashMap linkedHashMap = this.I;
        if (!linkedHashMap.isEmpty()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String str3 = (String) this.J.get(str);
                if (str3 == null) {
                    str3 = "";
                }
                if (!Intrinsics.e(str2, str3)) {
                    return true;
                }
            }
        }
        return !this.K.isEmpty();
    }

    public final boolean N3(String str) {
        LinkedHashMap linkedHashMap = this.I;
        return linkedHashMap.containsKey(str) && !Intrinsics.e(linkedHashMap.get(str), this.J.get(str));
    }

    /* JADX WARN: Code duplicated, block: B:134:0x028f  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:163:0x0307  */
    /* JADX WARN: Code duplicated, block: B:166:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[LOOP:0: B:156:0x02e6->B:167:?, LOOP_END, SYNTHETIC] */
    public final boolean O3(boolean z) throws JSONException {
        boolean z2;
        boolean z3;
        boolean z4;
        String productId;
        List modules;
        Object next;
        List<in.swiggy.android.tejas.rating.a> entities;
        List modules2;
        Object next2;
        List<in.swiggy.android.tejas.rating.a> entities2;
        String str;
        in.swiggy.android.services.c cVar;
        LinkedHashMap linkedHashMap;
        int size;
        Collection collectionValues;
        Iterator it;
        IMRatingManager$IMRatingAction iMRatingManager$IMRatingActionY;
        if ((this.n.getValue() instanceof k) || this.B) {
            return false;
        }
        this.B = true;
        Collection collectionValues2 = this.D.values();
        collectionValues2.getClass();
        Collection collection = collectionValues2;
        in.swiggy.android.tejas.feature.edm.model.e eVar = null;
        if (collection.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it2 = collection.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            Object value = ((q0) ((c0) it2.next())).getValue();
            in.swiggy.android.widget.delivery.rating.compose.kit.d dVar = value instanceof in.swiggy.android.widget.delivery.rating.compose.kit.d ? (in.swiggy.android.widget.delivery.rating.compose.kit.d) value : null;
            Integer numValueOf = dVar != null ? Integer.valueOf(dVar.f70241g) : null;
            if ((numValueOf != null ? numValueOf.intValue() : 0) > 0) {
                z2 = true;
                break;
            }
        }
        Collection collectionValues3 = this.E.values();
        collectionValues3.getClass();
        Collection collection2 = collectionValues3;
        if (collection2.isEmpty()) {
            z3 = false;
            break;
        }
        Iterator it3 = collection2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z3 = false;
                break;
            }
            Object value2 = ((q0) ((c0) it3.next())).getValue();
            in.swiggy.android.widget.rating.item.compose.kit.d dVar2 = value2 instanceof in.swiggy.android.widget.rating.item.compose.kit.d ? (in.swiggy.android.widget.rating.item.compose.kit.d) value2 : null;
            Integer numValueOf2 = dVar2 != null ? Integer.valueOf(dVar2.f76582h) : null;
            if ((numValueOf2 != null ? numValueOf2.intValue() : 0) > 0) {
                z3 = true;
                break;
            }
        }
        if (z2 || z3) {
            if (M3()) {
                ArrayList arrayList = new ArrayList();
                in.swiggy.android.tejas.rating.b bVar = this.y;
                if (bVar != null && (modules2 = bVar.getModules()) != null) {
                    Iterator it4 = modules2.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it4.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next2).getModuleType(), "MODULE_TYPE_DELIVERY_RATING"));
                    in.swiggy.android.tejas.rating.c cVar2 = (in.swiggy.android.tejas.rating.c) next2;
                    if (cVar2 != null && (entities2 = cVar2.getEntities()) != null) {
                        for (in.swiggy.android.tejas.rating.a aVar : entities2) {
                            String entityId = aVar.getEntity().getEntityId();
                            if (this.G.containsKey(entityId) || N3(entityId) || this.K.containsKey(entityId)) {
                                arrayList.add(K3(aVar, entityId));
                            }
                        }
                    }
                }
                in.swiggy.android.tejas.rating.b bVar2 = this.y;
                if (bVar2 != null && (modules = bVar2.getModules()) != null) {
                    Iterator it5 = modules.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next).getModuleType(), "MODULE_TYPE_SPIN_RATING"));
                    in.swiggy.android.tejas.rating.c cVar3 = (in.swiggy.android.tejas.rating.c) next;
                    if (cVar3 != null && (entities = cVar3.getEntities()) != null) {
                        for (in.swiggy.android.tejas.rating.a aVar2 : entities) {
                            String entityId2 = aVar2.getEntity().getEntityId();
                            if (this.H.containsKey(entityId2) || N3(entityId2)) {
                                arrayList.add(K3(aVar2, entityId2));
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    RatingRoute ratingRoute = this.f62413a;
                    eVar = new in.swiggy.android.tejas.feature.edm.model.e(ratingRoute.f34555a, arrayList, ratingRoute.f34556c);
                }
            }
            if (eVar != null) {
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (in.swiggy.android.tejas.feature.edm.model.d dVar3 : eVar.getFeedback()) {
                        int rating = (int) dVar3.getReviewInfo().getRating();
                        String type = dVar3.getEntity().getType();
                        if (Intrinsics.e(type, "ENTITY_TYPE_DE")) {
                            arrayList2.add(new in.swiggy.android.overlays.imRatingCrouton.util.b(dVar3.getEntity().getId(), rating));
                        } else if (Intrinsics.e(type, "ENTITY_TYPE_SPIN")) {
                            in.swiggy.android.tejas.feature.edm.model.f instamartInfo = dVar3.getEntity().getInstamartInfo();
                            if (instamartInfo == null || (productId = instamartInfo.getProductId()) == null) {
                                productId = "";
                            }
                            arrayList3.add(new in.swiggy.android.overlays.imRatingCrouton.util.b(productId, rating));
                        }
                    }
                    in.swiggy.android.overlays.imRatingCrouton.util.a.f(this.f62416e, arrayList2, arrayList3);
                }
                List<in.swiggy.android.tejas.feature.edm.model.d> feedback = eVar.getFeedback();
                ArrayList arrayList4 = new ArrayList(b0.q(feedback, 10));
                for (in.swiggy.android.tejas.feature.edm.model.d dVar4 : feedback) {
                    arrayList4.add(in.swiggy.android.tejas.feature.edm.model.d.a(dVar4, in.swiggy.android.tejas.feature.edm.model.h.a(dVar4.getEntity())));
                }
                in.swiggy.android.tejas.feature.edm.model.e eVarA = in.swiggy.android.tejas.feature.edm.model.e.a(eVar, arrayList4);
                q9 q9Var = this.f62415d;
                q9Var.getClass();
                in.swiggy.android.services.c cVar4 = q9Var.f40207a;
                if (cVar4 != null) {
                    cVar4.c(eVarA);
                }
                z4 = true;
            }
            q9 q9Var2 = this.f62415d;
            str = this.f62413a.f34555a;
            q9Var2.getClass();
            str.getClass();
            cVar = q9Var2.f40207a;
            if (cVar != null) {
                cVar.a(str);
            }
            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) this.f62421j).a()) && !com.facebook.appevents.j.O(this.f62422k.getValue("android_im_rating_config_kill_switch"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && !com.google.android.play.core.splitinstall.l.f22821a) {
                linkedHashMap = this.H;
                size = this.E.size();
                if (size != 0 && linkedHashMap.size() >= size) {
                    collectionValues = linkedHashMap.values();
                    if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                        it = collectionValues.iterator();
                        while (it.hasNext()) {
                            if (((Number) it.next()).floatValue() >= 4.0f) {
                            }
                        }
                        iMRatingManager$IMRatingActionY = com.google.android.play.core.splitinstall.l.Y(this.f62420i);
                        if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                            com.google.android.play.core.splitinstall.l.f22821a = true;
                            SharedPreferences.Editor editorEdit = this.f62420i.edit();
                            editorEdit.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                            editorEdit.apply();
                        }
                    } else {
                        iMRatingManager$IMRatingActionY = com.google.android.play.core.splitinstall.l.Y(this.f62420i);
                        if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                            com.google.android.play.core.splitinstall.l.f22821a = true;
                            SharedPreferences.Editor editorEdit2 = this.f62420i.edit();
                            editorEdit2.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                            editorEdit2.apply();
                        }
                    }
                }
            }
            return z4;
        }
        q9 q9Var3 = this.f62415d;
        EdmPostableRating.a aVar3 = new EdmPostableRating.a();
        aVar3.d(EdmRatingType.spin);
        aVar3.c(this.f62413a.f34555a);
        aVar3.e();
        EdmPostableRating edmPostableRatingA = aVar3.a();
        q9Var3.getClass();
        in.swiggy.android.services.c cVar5 = q9Var3.f40207a;
        if (cVar5 != null) {
            cVar5.b(edmPostableRatingA);
        }
        z4 = false;
        q9 q9Var4 = this.f62415d;
        str = this.f62413a.f34555a;
        q9Var4.getClass();
        str.getClass();
        cVar = q9Var4.f40207a;
        if (cVar != null) {
            cVar.a(str);
        }
        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) this.f62421j).a())) {
            linkedHashMap = this.H;
            size = this.E.size();
            if (size != 0) {
                collectionValues = linkedHashMap.values();
                if (collectionValues instanceof Collection) {
                    it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).floatValue() >= 4.0f) {
                        }
                    }
                    iMRatingManager$IMRatingActionY = com.google.android.play.core.splitinstall.l.Y(this.f62420i);
                    if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                        com.google.android.play.core.splitinstall.l.f22821a = true;
                        SharedPreferences.Editor editorEdit3 = this.f62420i.edit();
                        editorEdit3.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                        editorEdit3.apply();
                    }
                } else {
                    it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).floatValue() >= 4.0f) {
                        }
                    }
                    iMRatingManager$IMRatingActionY = com.google.android.play.core.splitinstall.l.Y(this.f62420i);
                    if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                        com.google.android.play.core.splitinstall.l.f22821a = true;
                        SharedPreferences.Editor editorEdit4 = this.f62420i.edit();
                        editorEdit4.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                        editorEdit4.apply();
                    }
                }
            }
        }
        return z4;
    }

    public final void P3() {
        Boolean boolValueOf = Boolean.valueOf(M3());
        q0 q0Var = this.t;
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() throws JSONException {
        super.onCleared();
        O3(false);
        io.reactivex.disposables.a aVar = this.A;
        if (aVar != null) {
            aVar.dispose();
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.L.getF87262a()).a();
    }
}
