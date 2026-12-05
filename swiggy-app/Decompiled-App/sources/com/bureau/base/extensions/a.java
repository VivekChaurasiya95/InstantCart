package com.bureau.base.extensions;

import android.content.SharedPreferences;
import android.view.View;
import androidx.compose.foundation.interaction.k;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.n;
import androidx.compose.runtime.h1;
import androidx.datastore.preferences.core.g;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.AnyMessage;
import com.swiggy.android.dw.renderer.view.utils.analytics.p;
import com.swiggy.android.dw.renderer.view.utils.analytics.q;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.t7;
import com.swiggy.android.dw.schema.properties.u7;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.GroupCart;
import com.swiggy.sf.foundation.gateway.v1.OverlayResponse;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.address.formV2.statemanagers.common.a0;
import in.swiggy.address.formV2.statemanagers.common.b0;
import in.swiggy.address.formV2.statemanagers.common.c0;
import in.swiggy.address.formV2.statemanagers.common.d0;
import in.swiggy.address.formV2.statemanagers.common.z;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$special$$inlined$transform$1$1$1;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.w1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.navigation.i0;
import in.swiggy.android.compose.search.result.k0;
import in.swiggy.android.compose.search.result.n0;
import in.swiggy.android.constants.f;
import in.swiggy.android.dodigitalmenu.usecase.FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.fragments.GenericLoadingFragment;
import in.swiggy.android.imCart.operations.e;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.instamart.discovery.landing.compose.screen.t1;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.utils.cart.MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1;
import in.swiggy.android.mxn.grid.viewmodels.AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.mxn.instamart.shoppingList.search.ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1;
import in.swiggy.android.overlays.groupOrderCrouton.store.GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1;
import in.swiggy.android.partialcart.o;
import in.swiggy.android.swiggylocation.location.InvalidLocation;
import in.swiggy.android.swiggylocation.location.LocationData;
import in.swiggy.android.swiggylocation.location.LocationEvent;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.track.v4.navigation.r;
import in.swiggy.android.track.v4.viewmodels.immersiveads.TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1;
import in.swiggy.android.widget.compose.kit.g0;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.s;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15679a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15680c;

    public a(Ref$ObjectRef ref$ObjectRef, o oVar, Function1 function1) {
        this.f15679a = 21;
        this.b = ref$ObjectRef;
        this.f15680c = function1;
    }

    private final Object b(Object obj, d dVar) {
        boolean z;
        in.swiggy.android.apputils.appUpdate.d dVar2 = (in.swiggy.android.apputils.appUpdate.d) obj;
        in.swiggy.android.track.appUpdate.a aVar = (in.swiggy.android.track.appUpdate.a) this.b;
        if (dVar2 instanceof in.swiggy.android.apputils.appUpdate.c) {
            com.google.android.play.core.appupdate.a aVar2 = ((in.swiggy.android.apputils.appUpdate.c) dVar2).f30280a;
            if (aVar2.b == 2) {
                int i2 = 0;
                if (aVar2.a(0)) {
                    dagger.a aVar3 = aVar.f66258d;
                    ((in.swiggy.android.differentialapps.b) aVar3.get()).getClass();
                    ((in.swiggy.android.differentialapps.b) aVar3.get()).getClass();
                    dagger.a aVar4 = aVar.f66259e;
                    int iS = j.S(Integer.parseInt("30"), ((SharedPreferences) aVar4.get()).getString("app_update_after_days_count", "30"));
                    ((in.swiggy.android.differentialapps.b) aVar3.get()).getClass();
                    ((in.swiggy.android.differentialapps.b) aVar3.get()).getClass();
                    int iS2 = j.S(Integer.parseInt("5"), ((SharedPreferences) aVar4.get()).getString("app_update_view_threshold_count", "5"));
                    int i3 = ((SharedPreferences) aVar4.get()).getInt("track_app_update_view_count", 0);
                    long j2 = ((SharedPreferences) aVar4.get()).getLong("track_app_update_cancelled_time", 0L);
                    if (j2 > 0 && (System.currentTimeMillis() - j2) / 86400000 > iS) {
                        Object obj2 = aVar4.get();
                        obj2.getClass();
                        SharedPreferences.Editor editorEdit = ((SharedPreferences) obj2).edit();
                        editorEdit.putInt("track_app_update_view_count", 0);
                        editorEdit.putLong("track_app_update_cancelled_time", 0L);
                        editorEdit.apply();
                        z = true;
                    } else {
                        z = false;
                        i2 = i3;
                    }
                    if (i2 < iS2) {
                        int i4 = i2 + 1;
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        SharedPreferences.Editor editorEdit2 = ((SharedPreferences) obj3).edit();
                        editorEdit2.putInt("track_app_update_view_count", i4);
                        if (i4 >= iS2) {
                            editorEdit2.putLong("track_app_update_cancelled_time", System.currentTimeMillis());
                        }
                        editorEdit2.apply();
                        z = true;
                    }
                    if (z) {
                        f.f39054a = true;
                        ((in.swiggy.android.track.v4.fragment.j) this.f15680c).invoke();
                    }
                }
            }
            aVar.b(aVar2.f22615c);
        } else if (dVar2 instanceof in.swiggy.android.apputils.appUpdate.b) {
            w.e("TrackAppUpdateManager", ((in.swiggy.android.apputils.appUpdate.b) dVar2).f30279a.getMessage());
        }
        return Unit.f87273a;
    }

    private final Object c(Object obj, d dVar) throws JSONException {
        i iVar = (i) obj;
        in.swiggy.android.track.v4.viewmodels.crosssell.a aVar = (in.swiggy.android.track.v4.viewmodels.crosssell.a) this.b;
        List list = (List) this.f15680c;
        MutableLiveData mutableLiveData = aVar.f67483d;
        if (iVar instanceof in.swiggy.android.imCart.operations.d) {
            mutableLiveData.setValue(new l(new r(false)));
        } else if (iVar instanceof e) {
            if (list.contains(((e) iVar).b)) {
                aVar.f67485f = true;
                mutableLiveData.setValue(new l(new r(true)));
                aVar.c();
            }
        } else if ((iVar instanceof in.swiggy.android.imCart.operations.f) && list.contains(((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getItemId())) {
            aVar.f67485f = true;
            mutableLiveData.setValue(new l(new r(true)));
            aVar.c();
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : aVar.f67482c) {
            if (aVar2 instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar2).n1(iVar);
            }
        }
        aVar.f67488i.n1(iVar);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object d(Object obj, d dVar) {
        TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1 trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1;
        in.swiggy.android.track.v4.viewmodels.immersiveads.a aVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.a) this.f15680c;
        if (dVar instanceof TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1) {
            trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1 = (TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1) dVar;
            int i2 = trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1.b = i2 - Integer.MIN_VALUE;
            } else {
                trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1 = new TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
            }
        } else {
            trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1 = new TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
        }
        Object obj2 = trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1.f67518a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1.b;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            h hVar = (h) this.b;
            if (Intrinsics.e((String) obj, aVar.p) && aVar.t.b) {
                trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                if (hVar.emit(obj, trackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj2);
        }
        return Unit.f87273a;
    }

    private final Object f(Object obj, d dVar) {
        k kVar = (k) obj;
        p0 p0Var = (p0) this.f15680c;
        ArrayList arrayList = (ArrayList) this.b;
        if (kVar instanceof n) {
            arrayList.add(kVar);
        } else if (kVar instanceof androidx.compose.foundation.interaction.o) {
            arrayList.remove(((androidx.compose.foundation.interaction.o) kVar).f3511a);
        } else {
            if (!(kVar instanceof m)) {
                return Unit.f87273a;
            }
            arrayList.remove(((m) kVar).f3509a);
        }
        Object objC = androidx.compose.animation.core.b.c(p0Var.q, new Float(arrayList.isEmpty() ? 1.0f : 0.95f), androidx.compose.animation.core.c.i(p0Var.p, 0, null, 6), null, null, dVar, 12);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x033f  */
    /* JADX WARN: Code duplicated, block: B:193:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:248:0x050d  */
    /* JADX WARN: Code duplicated, block: B:450:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:510:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182  */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02cf, code lost:
    
        if (r12.emit(r0, r3) == r2) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02d8, code lost:
    
        if (r12.emit(null, r3) == r2) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x05cf, code lost:
    
        if (r4.emit(r1, r3) == r2) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:?, code lost:
    
        return r2;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, d dVar) throws Exception {
        DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1 dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1;
        Object failure;
        k1 k1VarB;
        Map map;
        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar;
        VoiceDirectionsHandler$special$$inlined$transform$1$1$1 voiceDirectionsHandler$special$$inlined$transform$1$1$1;
        Object c0Var;
        String str;
        in.swiggy.dls.componentkit.vegmode.a aVar2;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar;
        FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1 fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1;
        h hVar;
        Object failure2;
        h hVar2;
        g0 g0Var;
        MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1 mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1;
        AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1 adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1;
        ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1;
        GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1 groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1;
        ArrayList arrayList;
        GroupCart groupCart;
        Object next;
        int i2 = this.f15679a;
        int i3 = 0;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = null;
        dVar = null;
        in.swiggy.android.dish.crosssell.d dVar2 = null;
        eVar2 = null;
        Object obj2 = this.f15680c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1) {
                    dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1 = (DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1) dVar;
                    int i4 = dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1.b = i4 - Integer.MIN_VALUE;
                    } else {
                        dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1 = new DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1 = new DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1(this, dVar);
                }
                Object obj4 = dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1.f15673a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1.b;
                if (i5 == 0) {
                    kotlin.l.b(obj4);
                    h hVar3 = (h) obj3;
                    g gVar = (g) obj;
                    try {
                        kotlin.k kVar = Result.b;
                        failure = gVar.b((androidx.datastore.preferences.core.e) obj2);
                        if (failure == null) {
                            failure = "";
                        }
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Object obj5 = failure instanceof Result.Failure ? "" : failure;
                    dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1.b = 1;
                    if (hVar3.emit(obj5, dataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i5 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj4);
                }
                return Unit.f87273a;
            case 1:
                com.swiggy.android.dw.renderer.view.utils.analytics.r rVar = (com.swiggy.android.dw.renderer.view.utils.analytics.r) obj;
                View view = (View) obj2;
                com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = (com.swiggy.android.dw.renderer.view.ui.behaviour.c) obj3;
                com.swiggy.android.dw.renderer.view.ui.behaviour.a aVar3 = cVar.t;
                if (Intrinsics.e(rVar, com.swiggy.android.dw.renderer.view.utils.analytics.o.f25808a)) {
                    aVar3.f25715f = true;
                    if (cVar.r && !cVar.s && view.getWidth() > 0 && view.getHeight() > 0) {
                        aVar3.b(view);
                    }
                    m1 m1Var = cVar.b;
                    if (m1Var != null && (k1VarB = m1Var.b()) != null && (map = k1VarB.s) != null) {
                        com.swiggy.android.dw.renderer.view.h hVar4 = cVar.f25717a;
                        hVar4.getClass();
                        for (u7 u7Var : map.values()) {
                            if ((u7Var instanceof t7) && (aVar = hVar4.f25699j) != null) {
                                aVar.b(u7Var);
                            }
                        }
                    }
                } else if (Intrinsics.e(rVar, p.f25809a) || Intrinsics.e(rVar, com.swiggy.android.dw.renderer.view.utils.analytics.n.f25807a) || (rVar instanceof q)) {
                    cVar.s = false;
                    aVar3.f25715f = false;
                    aVar3.a();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.address.formV2.statemanagers.voiceDirections.f fVar = (in.swiggy.address.formV2.statemanagers.voiceDirections.f) obj2;
                if (dVar instanceof VoiceDirectionsHandler$special$$inlined$transform$1$1$1) {
                    voiceDirectionsHandler$special$$inlined$transform$1$1$1 = (VoiceDirectionsHandler$special$$inlined$transform$1$1$1) dVar;
                    int i6 = voiceDirectionsHandler$special$$inlined$transform$1$1$1.b;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        voiceDirectionsHandler$special$$inlined$transform$1$1$1.b = i6 - Integer.MIN_VALUE;
                    } else {
                        voiceDirectionsHandler$special$$inlined$transform$1$1$1 = new VoiceDirectionsHandler$special$$inlined$transform$1$1$1(this, dVar);
                    }
                } else {
                    voiceDirectionsHandler$special$$inlined$transform$1$1$1 = new VoiceDirectionsHandler$special$$inlined$transform$1$1$1(this, dVar);
                }
                Object obj6 = voiceDirectionsHandler$special$$inlined$transform$1$1$1.f28104a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i7 = voiceDirectionsHandler$special$$inlined$transform$1$1$1.b;
                if (i7 == 0) {
                    kotlin.l.b(obj6);
                    h hVar5 = (h) obj3;
                    switch (in.swiggy.address.formV2.statemanagers.voiceDirections.e.f28116a[((VoiceRecordingState) obj).ordinal()]) {
                        case 1:
                            c0Var = new c0(fVar.r);
                            break;
                        case 2:
                            c0Var = d0.f27975g;
                            break;
                        case 3:
                            c0Var = new b0(fVar.r);
                            break;
                        case 4:
                            c0Var = new a0(fVar.r);
                            break;
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                            c0Var = z.f27999g;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return null;
                    }
                    voiceDirectionsHandler$special$$inlined$transform$1$1$1.b = 1;
                    if (hVar5.emit(c0Var, voiceDirectionsHandler$special$$inlined$transform$1$1$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i7 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj6);
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.vegmode.g gVar2 = (in.swiggy.android.vegmode.g) obj;
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar = (in.swiggy.android.commonapp.search.compose.result.veg.b) obj3;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar3 = (in.swiggy.android.accounts.fragmentservices.impl.e) obj2;
                if (bVar.e(eVar3) && Intrinsics.e(gVar2, in.swiggy.android.vegmode.f.f68137a)) {
                    i3 = bVar.f31707g == in.swiggy.android.vegmode.e.b.f87960a.getValue() ? 1 : 0;
                    bVar.f31707g = null;
                    if (i3 == 0) {
                        ((k0) eVar3.f29599d).invoke();
                    }
                    if (bVar.b || bVar.f31703c != eVar3) {
                        return Unit.f87273a;
                    }
                    in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.d.f68132a);
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.compose.instamart.print.viewmodel.h hVar6 = (in.swiggy.android.compose.instamart.print.viewmodel.h) obj;
                if (hVar6 == null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.android.compose.instamart.print.b bVar2 = (in.swiggy.android.compose.instamart.print.b) obj3;
                in.swiggy.android.compose.navigation.e eVar4 = (in.swiggy.android.compose.navigation.e) obj2;
                if (bVar2.f33491a.f33963e) {
                    bVar2.f33493d.f33590a.a(new in.swiggy.android.compose.instamart.print.result.a(in.swiggy.android.compose.instamart.print.c.a(hVar6), in.swiggy.android.compose.instamart.print.c.b(hVar6)));
                    eVar4.b();
                } else {
                    in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                    com.swiggy.gandalf.widgets.v2.h.A("", "compose-print");
                    bVar2.f33492c.f34619a.a(new w1(new InstamartPrintPreviewRoute(hVar6.f33688c, hVar6.f33689d, in.swiggy.android.compose.instamart.print.c.a(hVar6), in.swiggy.android.compose.instamart.print.c.b(hVar6), 48)));
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.compose.instamart.print.viewmodel.h hVar7 = (in.swiggy.android.compose.instamart.print.viewmodel.h) obj;
                if (hVar7 == null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                ((in.swiggy.android.compose.instamart.print.d) obj3).f33588c.f33590a.a(new in.swiggy.android.compose.instamart.print.result.a(in.swiggy.android.compose.instamart.print.c.a(hVar7), in.swiggy.android.compose.instamart.print.c.b(hVar7)));
                y yVar = (y) obj2;
                yVar.U3();
                q0 q0Var = yVar.r;
                q0Var.getClass();
                q0Var.l(null, in.swiggy.android.compose.instamart.print.viewmodel.o.f33706a);
                return Unit.f87273a;
            case 6:
                ((androidx.activity.compose.r) obj3).a(in.swiggy.android.compose.instamart.print.composable.common.l.e((y) obj2));
                return Unit.f87273a;
            case 7:
                Pair pair = (Pair) obj;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj3;
                int iIntValue = ((Number) pair.f87263a).intValue();
                h1 h1Var = (h1) obj2;
                if (((Boolean) pair.b).booleanValue()) {
                    int i8 = ref$IntRef.f87427a;
                    str = iIntValue > i8 ? "down" : iIntValue < i8 ? "up" : (String) h1Var.getValue();
                } else {
                    str = "idle";
                }
                h1Var.setValue(str);
                ref$IntRef.f87427a = iIntValue;
                return Unit.f87273a;
            case 8:
                Boolean bool = (Boolean) ((Pair) obj).f87263a;
                h1 h1Var2 = (h1) obj2;
                if (bool.booleanValue() != ((Boolean) h1Var2.getValue()).booleanValue()) {
                    n0 n0Var = (n0) obj3;
                    if (!n0Var.n) {
                        e1 e1Var = ((f1) n0Var.o.getValue()).b;
                        c1 c1Var = c1.f36085a;
                        if (Intrinsics.e(e1Var, c1Var)) {
                            in.swiggy.android.compose.search.result.m mVar = n0Var.w;
                            f1 f1Var = (f1) mVar.b.getValue();
                            if ((f1Var.f36101g == null || !Intrinsics.e(f1Var.b, c1Var)) ? false : mVar.I()) {
                                i3 = 1;
                            }
                        }
                    }
                    if (i3 != 0) {
                        h1Var2.setValue(bool);
                    }
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.compose.search.state.g gVar3 = (in.swiggy.android.compose.search.state.g) obj;
                n0 n0Var2 = (n0) obj2;
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar4 = n0Var2.f36931e;
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar2 = n0Var2.f36930d;
                if (!((i0) obj3).a()) {
                    return Unit.f87273a;
                }
                if (Intrinsics.e(gVar3, in.swiggy.android.compose.search.state.b.f37503a)) {
                    n0Var2.f36934h.f36021a.k(null);
                } else if (Intrinsics.e(gVar3, in.swiggy.android.compose.search.state.d.f37505a)) {
                    if (n0Var2.T3() && !fVar2.f31621f && (eVar = fVar2.f31622g) != null && ((Boolean) ((in.swiggy.android.commonapp.search.compose.result.r) eVar.b).invoke()).booleanValue()) {
                        fVar2.n.g();
                    }
                } else if (gVar3 instanceof in.swiggy.android.compose.search.state.c) {
                    in.swiggy.android.compose.search.result.overlays.m mVar2 = ((in.swiggy.android.compose.search.state.c) gVar3).f37504a;
                    mVar2.getClass();
                    fVar2.getClass();
                    q0 q0Var2 = fVar2.f31623h;
                    if (((in.swiggy.android.compose.search.result.overlays.n) q0Var2.getValue()).b == mVar2 && !((in.swiggy.android.compose.search.result.overlays.n) q0Var2.getValue()).f37092c) {
                        q0Var2.l(null, in.swiggy.android.compose.search.result.overlays.n.a((in.swiggy.android.compose.search.result.overlays.n) q0Var2.getValue(), null, null, false, 5));
                    }
                } else if (!Intrinsics.e(gVar3, in.swiggy.android.compose.search.state.e.f37506a)) {
                    if (!(gVar3 instanceof in.swiggy.android.compose.search.state.f)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    boolean z = ((in.swiggy.android.compose.search.state.f) gVar3).f37507a;
                    if (!n0Var2.n && !bVar4.b) {
                        bVar4.f31708h.u.invoke(Boolean.valueOf(z));
                    }
                } else if (n0Var2.T3()) {
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar5 = bVar4.f31703c;
                    if (eVar5 != null && bVar4.e(eVar5)) {
                        eVar2 = eVar5;
                    }
                    if (eVar2 != null && ((in.swiggy.android.compose.search.result.veg.f) bVar4.f31710j.f87960a.getValue()).f37194a && (aVar2 = (in.swiggy.dls.componentkit.vegmode.a) bVar4.f31708h.v.b) != null) {
                        aVar2.f82254c.invoke(aVar2.f82253a);
                    }
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.overlays.trackCrouton.logs.d dVar3 = (in.swiggy.android.overlays.trackCrouton.logs.d) obj;
                in.swiggy.android.discovery.gifting.f fVar3 = (in.swiggy.android.discovery.gifting.f) obj3;
                if (dVar3 != null) {
                    in.swiggy.android.overlays.trackCrouton.logs.e eVar6 = fVar3.c().f61480l;
                    in.swiggy.android.analytics.newrelic.b bVar5 = fVar3.f41983l;
                    if (bVar5 == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    eVar6.a(dVar3, bVar5, (kotlinx.coroutines.d0) obj2);
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                in.swiggy.android.dodigitalmenu.viewmodel.b0 b0Var = (in.swiggy.android.dodigitalmenu.viewmodel.b0) obj2;
                in.swiggy.android.dodigitalmenu.usecase.f fVar5 = (in.swiggy.android.dodigitalmenu.usecase.f) obj3;
                if (fVar4 instanceof in.swiggy.android.tejas.h) {
                    List listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c()).i();
                    if (!listI.isEmpty()) {
                        ListingCardEntity listingCardEntity = (ListingCardEntity) listI.get(0);
                        fVar5.f46248e.b(listingCardEntity);
                        Object obj7 = fVar5.f46247d.get();
                        obj7.getClass();
                        in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj7, 0, listingCardEntity, new ArrayList(), null, fVar5.f46249f, null, null, 96);
                        if (aVarB instanceof in.swiggy.android.dish.crosssell.d) {
                            dVar2 = (in.swiggy.android.dish.crosssell.d) aVarB;
                        }
                    }
                    e0 e0Var = b0Var.f46378a;
                    List list = e0Var.c0;
                    List list2 = e0Var.p0;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) it.next()).c().h().iterator();
                        while (it2.hasNext()) {
                            in.swiggy.android.dodigitalmenu.usecase.f.a((ListingCardEntity) it2.next(), linkedHashMap, linkedHashMap2);
                        }
                    }
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        for (ListingCardEntity listingCardEntity2 : ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) it3.next()).b().h()) {
                            if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                                Iterator it4 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity2).b().f().iterator();
                                while (it4.hasNext()) {
                                    in.swiggy.android.dodigitalmenu.usecase.f.a((ListingCardEntity) it4.next(), linkedHashMap, linkedHashMap2);
                                }
                            } else {
                                in.swiggy.android.dodigitalmenu.usecase.f.a(listingCardEntity2, linkedHashMap, linkedHashMap2);
                            }
                        }
                    }
                    if (dVar2 != null) {
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar4 = dVar2.f43356d;
                        if (aVar4.b().b().c().isEmpty() && !linkedHashMap.isEmpty()) {
                            in.swiggy.android.dish.crosssell.d dVar4 = new in.swiggy.android.dish.crosssell.d(in.swiggy.android.tejas.feature.menu.crossSell.model.a.a(aVar4, in.swiggy.android.tejas.feature.menu.crossSell.model.c.a(aVar4.b(), in.swiggy.android.tejas.feature.menu.crossSell.model.b.a(aVar4.b().b(), linkedHashMap))), new AnalyticsData("DO-QR-Menu-Page", "click-qr-menu-item", "", "add-item", "add-item", new Integer(fVar5.f46253j), null, null, 192, null), dVar2.f43358f, dVar2.f43359g, dVar2.f43360h, dVar2.f43361i, dVar2.f43362j, dVar2.f43363k, dVar2.f43364l, dVar2.f43365m, dVar2.n, dVar2.o, dVar2.t, new in.swiggy.android.dls.span.d(4, fVar5, b0Var), 8192);
                            fVar5.b.injectMembers(dVar4);
                            dVar2 = dVar4;
                        }
                    }
                    fVar5.f46252i = dVar2;
                } else {
                    if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    w.l("DoDigitalMenuViewModel", new Exception(((in.swiggy.android.tejas.g) fVar4).a().toString()));
                }
                return Unit.f87273a;
            case 12:
                if (dVar instanceof FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1) {
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1 = (FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1) dVar;
                    int i9 = fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.b;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.b = i9 - Integer.MIN_VALUE;
                    } else {
                        fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1 = new FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1 = new FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1(this, dVar);
                }
                Object obj8 = fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46218a;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i3 = fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46221e;
                        hVar2 = fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46220d;
                        kotlin.l.b(obj8);
                    } else {
                        if (i10 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj8);
                    }
                    return Unit.f87273a;
                }
                kotlin.l.b(obj8);
                hVar = (h) obj3;
                in.swiggy.android.tejas.f fVar6 = (in.swiggy.android.tejas.f) obj;
                if (fVar6 instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.i) ((in.swiggy.android.mndutils.m) obj2).f57184c;
                    RestaurantMenuConfig restaurantMenuConfig = (RestaurantMenuConfig) ((in.swiggy.android.tejas.h) fVar6).c();
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46220d = hVar;
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46221e = 0;
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.b = 1;
                    iVar.getClass();
                    try {
                        kotlinx.serialization.json.r rVar2 = iVar.f65305c;
                        rVar2.getClass();
                        String strD = rVar2.d(RestaurantMenuConfig.INSTANCE.serializer(), restaurantMenuConfig);
                        SharedPreferences.Editor editorEdit = iVar.b.edit();
                        editorEdit.putString("restaurant_menu_config", strD);
                        editorEdit.apply();
                    } catch (Exception e2) {
                        in.swiggy.android.analytics.newrelic.b bVar6 = iVar.f65304a;
                        Pair pair2 = new Pair("type", "restaurant_menu_config");
                        String message = e2.getMessage();
                        if (message == null) {
                            message = "unknown";
                        }
                        bVar6.a("dodigitalmenu_save_config_exc", kotlin.collections.p0.i(pair2, new Pair(LogLevel.EXCEPTION, message)));
                    }
                    if (Unit.f87273a != coroutineSingletons3) {
                        hVar2 = hVar;
                    }
                    break;
                } else {
                    if (!(fVar6 instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    kotlin.k kVar3 = Result.b;
                    failure2 = new Result.Failure(new Exception(((in.swiggy.android.tejas.g) fVar6).a().toString()));
                    Result result = new Result(failure2);
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46220d = null;
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46221e = i3;
                    fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.b = 2;
                    break;
                }
                return coroutineSingletons3;
                kotlin.k kVar4 = Result.b;
                failure2 = Unit.f87273a;
                hVar = hVar2;
                Result result2 = new Result(failure2);
                fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46220d = null;
                fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.f46221e = i3;
                fetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1.b = 2;
                break;
            case 13:
                Pair pair3 = (Pair) obj;
                int iIntValue2 = ((Number) pair3.f87263a).intValue();
                int iIntValue3 = ((Number) pair3.b).intValue();
                Lazy lazy = t1.f53896a;
                if (((in.swiggy.android.instamart.discovery.landing.compose.screen.d) ((h1) obj3).getValue()) != null) {
                    ((Function2) ((h1) obj2).getValue()).invoke(new Integer(iIntValue2), new Integer(iIntValue3));
                }
                return Unit.f87273a;
            case 14:
                Triple triple = (Triple) obj;
                Set set = (Set) triple.f87271a;
                boolean zBooleanValue = ((Boolean) triple.b).booleanValue();
                h0 h0Var = (h0) triple.f87272c;
                in.swiggy.android.instamart.discovery.landing.compose.screen.a0 a0Var = (in.swiggy.android.instamart.discovery.landing.compose.screen.a0) obj3;
                Set set2 = set;
                long jCurrentTimeMillis = System.currentTimeMillis();
                h1 h1Var3 = (h1) obj2;
                LinkedHashSet linkedHashSet = a0Var.f53624c;
                LinkedHashMap linkedHashMap3 = a0Var.f53625d;
                set2.getClass();
                if (!a0Var.f53623a || a0Var.b != h0Var) {
                    a0Var.b = h0Var;
                    a0Var.f53623a = true;
                    linkedHashSet.clear();
                    linkedHashMap3.clear();
                }
                if (zBooleanValue) {
                    Iterator it5 = set2.iterator();
                    while (it5.hasNext()) {
                        linkedHashMap3.putIfAbsent(it5.next(), Long.valueOf(jCurrentTimeMillis));
                    }
                } else {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    linkedHashSet2.addAll(set2);
                    for (Map.Entry entry : linkedHashMap3.entrySet()) {
                        Object key = entry.getKey();
                        if (jCurrentTimeMillis - ((Number) entry.getValue()).longValue() >= 500) {
                            linkedHashSet2.add(key);
                        }
                    }
                    for (Object obj9 : linkedHashSet2) {
                        if (linkedHashSet.add(obj9)) {
                            obj9.getClass();
                            Lazy lazy2 = t1.f53896a;
                            h0 h0Var2 = (h0) ((Map) h1Var3.getValue()).get(obj9);
                            if (h0Var2 != null && (g0Var = h0Var2.u) != null) {
                                g0Var.invoke();
                            }
                        }
                    }
                    linkedHashMap3.clear();
                }
                return Unit.f87273a;
            case 15:
                ((Boolean) obj).getClass();
                int i11 = MenuFragmentV4.p2;
                ((MenuFragmentV4) obj3).W1((in.swiggy.android.menupage.databinding.y) obj2);
                return Unit.f87273a;
            case 16:
                if (dVar instanceof MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1) {
                    mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1 = (MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1) dVar;
                    int i12 = mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1.b;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1.b = i12 - Integer.MIN_VALUE;
                    } else {
                        mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1 = new MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1 = new MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1(this, dVar);
                }
                Object obj10 = mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1.f56726a;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i13 = mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1.b;
                if (i13 == 0) {
                    kotlin.l.b(obj10);
                    h hVar8 = (h) obj3;
                    Object obj11 = (in.swiggy.android.repositories.cart.data.f) ((Map) obj).get((String) obj2);
                    if (obj11 == null) {
                        obj11 = in.swiggy.android.repositories.cart.data.c.f62751a;
                    }
                    mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1.b = 1;
                    if (hVar8.emit(obj11, mroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1) == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                } else {
                    if (i13 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj10);
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.android.apputils.appUpdate.d dVar5 = (in.swiggy.android.apputils.appUpdate.d) obj;
                GenericLoadingFragment genericLoadingFragment = (GenericLoadingFragment) obj2;
                in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) obj3;
                if (dVar5 instanceof in.swiggy.android.apputils.appUpdate.c) {
                    com.google.android.play.core.appupdate.a aVar5 = ((in.swiggy.android.apputils.appUpdate.c) dVar5).f30280a;
                    if (aVar5.b == 2 && aVar5.a(0)) {
                        f.f39054a = true;
                        ((in.swiggy.android.apputils.appUpdate.e) oVar.u().get()).d(oVar.f57674a, 1002);
                    }
                    in.swiggy.android.mvvm.home.services.o.b(oVar, genericLoadingFragment);
                } else if (dVar5 instanceof in.swiggy.android.apputils.appUpdate.b) {
                    in.swiggy.android.mvvm.home.services.o.b(oVar, genericLoadingFragment);
                }
                return Unit.f87273a;
            case 18:
                if (dVar instanceof AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1) {
                    adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1 = (AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i14 = adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1.b = i14 - Integer.MIN_VALUE;
                    } else {
                        adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1 = new AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1 = new AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj12 = adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1.f59489a;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i15 = adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i15 == 0) {
                    kotlin.l.b(obj12);
                    h hVar9 = (h) obj3;
                    if (Intrinsics.e((String) obj, ((in.swiggy.android.mxn.grid.viewmodels.a) obj2).f59494c)) {
                        adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar9.emit(obj, adPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj12);
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (dVar instanceof ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) {
                    shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = (ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) dVar;
                    int i16 = shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b = i16 - Integer.MIN_VALUE;
                    } else {
                        shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = new ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = new ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj13 = shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.f59976a;
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i17 = shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b;
                if (i17 == 0) {
                    kotlin.l.b(obj13);
                    h hVar10 = (h) obj3;
                    if (Intrinsics.e((String) obj, ((in.swiggy.android.mxn.instamart.shoppingList.search.c) obj2).f59979a.getItem().getProductId())) {
                        shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b = 1;
                        if (hVar10.emit(obj, shoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                    }
                } else {
                    if (i17 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj13);
                }
                return Unit.f87273a;
            case 20:
                in.swiggy.android.overlays.groupOrderCrouton.store.b bVar7 = (in.swiggy.android.overlays.groupOrderCrouton.store.b) obj2;
                if (dVar instanceof GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1) {
                    groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1 = (GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1) dVar;
                    int i18 = groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1.b;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1.b = i18 - Integer.MIN_VALUE;
                    } else {
                        groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1 = new GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1(this, dVar);
                    }
                } else {
                    groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1 = new GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1(this, dVar);
                }
                Object obj14 = groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1.f61352a;
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i19 = groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1.b;
                if (i19 == 0) {
                    kotlin.l.b(obj14);
                    h hVar11 = (h) obj3;
                    in.swiggy.android.overlays.network.h hVar12 = (in.swiggy.android.overlays.network.h) obj;
                    if (hVar12 != null) {
                        if (hVar12 instanceof in.swiggy.android.overlays.network.g) {
                            List list3 = ((in.swiggy.android.overlays.network.g) hVar12).f61432a;
                            if (CollectionsKt.firstOrNull(list3) != null) {
                                List<OverlayResponse.Overlay> overlays = ((OverlayResponse.PageOverlay) CollectionsKt.U(list3)).getOverlays();
                                bVar7.getClass();
                                ArrayList<GroupCart> arrayList2 = new ArrayList();
                                for (OverlayResponse.Overlay overlay : overlays) {
                                    if (Intrinsics.e(overlay.getName(), OverlayResponse.OverlayName.OVERLAY_NAME_GROUP_CART.INSTANCE)) {
                                        Iterator<T> it6 = overlay.getCards().iterator();
                                        while (it6.hasNext()) {
                                            AnyMessage card = ((Card) it6.next()).getCard();
                                            if (card != null && (groupCart = (GroupCart) card.unpackOrNull(GroupCart.ADAPTER)) != null) {
                                                arrayList2.add(groupCart);
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(kotlin.collections.b0.q(arrayList2, 10));
                                for (GroupCart groupCart2 : arrayList2) {
                                    groupCart2.getClass();
                                    String title = groupCart2.getTitle();
                                    String subtitle = groupCart2.getSubtitle();
                                    String restaurant_image = groupCart2.getRestaurant_image();
                                    String restaurant_id = groupCart2.getRestaurant_id();
                                    String group_cart_id = groupCart2.getGroup_cart_id();
                                    Integer numValueOf = Integer.valueOf(groupCart2.getStatus_code());
                                    String status_message = groupCart2.getStatus_message();
                                    Cta cta = groupCart2.getCta();
                                    String text = cta != null ? cta.getText() : null;
                                    String str2 = text == null ? "" : text;
                                    Cta cta2 = groupCart2.getCta();
                                    String link = cta2 != null ? cta2.getLink() : null;
                                    String str3 = link == null ? "" : link;
                                    Cta cta3 = groupCart2.getCta();
                                    String subtext = cta3 != null ? cta3.getSubtext() : null;
                                    String str4 = subtext == null ? "" : subtext;
                                    Cta cta4 = groupCart2.getCta();
                                    String type = cta4 != null ? cta4.getType() : null;
                                    arrayList.add(new in.swiggy.android.overlays.groupOrderCrouton.store.c(title, subtitle, restaurant_image, restaurant_id, group_cart_id, numValueOf, status_message, new CTA(str3, str2, type == null ? "" : type, str4, null, null, null, null, null, null, null, null, 4080, null)));
                                }
                            } else {
                                arrayList = null;
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            bVar7.getClass();
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar2 = (in.swiggy.android.overlays.groupOrderCrouton.store.c) CollectionsKt.firstOrNull(arrayList);
                            groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1.b = 1;
                        } else {
                            groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1.b = 2;
                        }
                    }
                    break;
                } else {
                    if (i19 != 1 && i19 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj14);
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.repositories.cart.data.f fVar7 = (in.swiggy.android.repositories.cart.data.f) obj;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                if (!(fVar7 instanceof in.swiggy.android.repositories.cart.data.e)) {
                    return Unit.f87273a;
                }
                List croutonList = ((in.swiggy.android.repositories.cart.data.e) fVar7).f62753a.getCroutonList();
                if (croutonList == null) {
                    croutonList = EmptyList.f87280a;
                }
                kotlin.sequences.f fVar8 = new kotlin.sequences.f(s.m(s.f(CollectionsKt.L(croutonList), new in.swiggy.android.mxn.feature.reels.analytics.a(26)), new in.swiggy.android.mxn.feature.reels.analytics.a(27)));
                if (fVar8.hasNext()) {
                    next = fVar8.next();
                    if (fVar8.hasNext()) {
                        long j2 = ((in.swiggy.android.partialcart.n) next).b;
                        do {
                            Object next2 = fVar8.next();
                            long j3 = ((in.swiggy.android.partialcart.n) next2).b;
                            if (j2 > j3) {
                                next = next2;
                                j2 = j3;
                            }
                        } while (fVar8.hasNext());
                    }
                } else {
                    next = null;
                }
                in.swiggy.android.partialcart.n nVar = (in.swiggy.android.partialcart.n) next;
                ref$ObjectRef.f87429a = nVar;
                if (nVar == null) {
                    ((Function1) obj2).invoke(null);
                }
                return Unit.f87273a;
            case 22:
                in.swiggy.android.search.navigation.tabs.compose.b bVar8 = (in.swiggy.android.search.navigation.tabs.compose.b) obj;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) obj3;
                Set set3 = (Set) ref$ObjectRef2.f87429a;
                kotlinx.collections.immutable.b bVar9 = bVar8.b;
                set3.getClass();
                bVar9.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj15 : bVar9) {
                    if (!set3.contains((String) obj15)) {
                        arrayList3.add(obj15);
                    }
                }
                kotlinx.collections.immutable.b bVarJ0 = org.slf4j.helpers.g.j0(arrayList3);
                ref$ObjectRef2.f87429a = CollectionsKt.I0(bVar8.b);
                if (!bVarJ0.isEmpty()) {
                    ((Function1) ((h1) obj2).getValue()).invoke(new in.swiggy.android.search.navigation.tabs.compose.e(bVarJ0));
                }
                return Unit.f87273a;
            case 23:
                LocationEvent locationEvent = (LocationEvent) obj;
                q0 q0Var3 = (q0) obj2;
                h hVar13 = (h) obj3;
                if (locationEvent instanceof LocationData) {
                    ((LocationData) locationEvent).f64737c.f64775a.b(((Number) q0Var3.getValue()).intValue());
                    Object objEmit = hVar13.emit(locationEvent, dVar);
                    return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
                }
                if (!(locationEvent instanceof InvalidLocation)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                ((InvalidLocation) locationEvent).b.f64737c.f64775a.b(((Number) q0Var3.getValue()).intValue());
                Object objEmit2 = hVar13.emit(locationEvent, dVar);
                return objEmit2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit2 : Unit.f87273a;
            case 24:
                return b(obj, dVar);
            case 25:
                return c(obj, dVar);
            case 26:
                return d(obj, dVar);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return f(obj, dVar);
            default:
                in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar3 = (in.swiggy.android.widget.deal.and.offer.compose.kit.c) CollectionsKt.W(((Number) obj).intValue(), (ArrayList) obj3);
                if (cVar3 != null) {
                    ((in.swiggy.android.widget.compose.kit.y) obj2).f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.d(cVar3.f70088a));
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f15679a = i2;
        this.b = obj;
        this.f15680c = obj2;
    }
}
