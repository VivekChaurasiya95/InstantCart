package in.swiggy.android.orderdetails.viewmodel.account;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Parcelable;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.HalfCardInfo;
import com.swiggy.gandalf.widgets.v2.RatingHalfCardInfo;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.print.FileUploadBottomSheetFragment;
import in.swiggy.android.print.o;
import in.swiggy.android.print.q;
import in.swiggy.android.print.v;
import in.swiggy.android.repositories.cart.services.CartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroRetainedState;
import in.swiggy.android.repositories.cart.services.MroScopeMetadata;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchsuggestion.c0;
import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.DownloadFilePayload;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayEligibilityResponse;
import in.swiggy.android.track.relay.RelayInfo;
import in.swiggy.android.track.v4.deeplink.model.QuickActionLoaderData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61206a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f61207c;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f61206a = i2;
        this.b = obj;
        this.f61207c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer position;
        in.swiggy.android.swiggylynx.plugin.contactsplugin.b bVar;
        PackageManager packageManager;
        List instructions;
        int i2 = this.f61206a;
        in.swiggy.android.permission.g gVar = in.swiggy.android.permission.g.f62162a;
        Object obj2 = this.f61207c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                g gVar2 = (g) obj3;
                in.swiggy.android.orderdetails.decx.b bVar2 = (in.swiggy.android.orderdetails.decx.b) obj;
                bVar2.getClass();
                gVar2.a2 = (String) obj2;
                gVar2.b2 = bVar2;
                return Unit.f87273a;
            case 1:
                in.swiggy.android.payment.services.eligibility.e eVar = (in.swiggy.android.payment.services.eligibility.e) obj3;
                JuspayEligibilityResponse juspayEligibilityResponse = (JuspayEligibilityResponse) obj;
                juspayEligibilityResponse.getClass();
                String strC = in.swiggy.android.tejas.commons.utils.a.a().c(juspayEligibilityResponse);
                strC.getClass();
                w.e("BaseEligibilityService", eVar.f61761c + " eligibility fetched " + strC);
                ((in.swiggy.android.payment.services.eligibility.c) obj2).invoke(juspayEligibilityResponse);
                eVar.b();
                eVar.b();
                return Unit.f87273a;
            case 2:
                Function0 function0 = (Function0) obj3;
                in.swiggy.android.payment.services.eligibility.d dVar = (in.swiggy.android.payment.services.eligibility.d) obj2;
                if (Intrinsics.e((Boolean) obj, Boolean.FALSE)) {
                    function0.invoke();
                    dVar.b().a(dVar.f61761c);
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.feature.print.b bVar3 = (in.swiggy.android.feature.print.b) obj3;
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = (FileUploadBottomSheetFragment) obj2;
                DialogFragment dialogFragment = (DialogFragment) obj;
                int i3 = FileUploadBottomSheetFragment.d2;
                dialogFragment.getClass();
                EventType eventType = EventType.CLICK;
                String str = fileUploadBottomSheetFragment.c2;
                Pair pair = new Pair(EntityTileTextContainer.TITLE, "Sorry! File upload failed");
                Pair pair2 = new Pair("errorType", "system error");
                in.swiggy.android.mvvm.services.k kVar = fileUploadBottomSheetFragment.b2;
                if (kVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                Pair pair3 = new Pair("action", kVar.getString(v.ok_got_it_txt));
                Collection collectionValues = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                ArrayList arrayList = new ArrayList(b0.q(collectionValues, 10));
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    String str2 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayList.add(str2);
                }
                in.swiggy.android.feature.print.b.d(bVar3, eventType, str, "click-error-cta", p0.g(pair, pair2, pair3, new Pair("doc_type", q.d(arrayList))), 8);
                FragmentActivity activity = dialogFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.f87273a;
            case 4:
                return CartServiceProvider.subscribeActiveCartEntriesForScope$lambda$0((CartServiceProvider) obj3, (String) obj2, (Unit) obj);
            case 5:
                return MroCartService.retainAdditionalContextMetadata$lambda$0$0((MroCartService) obj3, (Map) obj2, (MroScopeMetadata) obj);
            case 6:
                return MroCartService.clearLastInteractedContext$lambda$0((MroCartService) obj3, (MroCartContext) obj2, (MroRetainedState) obj);
            case 7:
                u1 u1Var = (u1) obj2;
                AtomicReference atomicReference = ((in.swiggy.android.screenshotcapture.internal.b) obj3).f63009m;
                while (!atomicReference.compareAndSet(u1Var, null) && atomicReference.get() == u1Var) {
                }
                return Unit.f87273a;
            case 8:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                return Long.valueOf(((in.swiggy.android.screenshotcapture.internal.store.db.c) obj3).b.h(aVar, (in.swiggy.android.screenshotcapture.internal.store.db.d) obj2));
            case 9:
                t1 t1Var = (t1) obj3;
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                s1.k(s1Var, t1Var, 0, 0);
                s1.k(s1Var, (t1) obj2, 0, t1Var.b);
                return Unit.f87273a;
            case 10:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                ((in.swiggy.android.searchlandingkit.db.a) obj3).b.e(aVar2, (in.swiggy.android.searchlandingkit.db.d) obj2);
                return Unit.f87273a;
            case 11:
                o0 o0Var = (o0) obj3;
                BusinessLine businessLine = (BusinessLine) obj2;
                CTA cta = (CTA) obj;
                if (cta == null) {
                    return Unit.f87273a;
                }
                String text = cta.getText();
                String link = cta.getLink();
                if (text != null && link != null) {
                    o0Var.u.j(businessLine, text, link);
                }
                return Unit.f87273a;
            case 12:
                o0 o0Var2 = (o0) obj3;
                List list = (List) obj2;
                if (((Boolean) obj).booleanValue()) {
                    LinkedHashMap linkedHashMap = o0Var2.O2;
                    ArrayList arrayList2 = o0Var2.X4().f62807h;
                    arrayList2.getClass();
                    String strF = in.swiggy.android.mxn.feature.filters.a.f(arrayList2);
                    Map mapB = in.swiggy.android.mxn.feature.filters.a.b(o0Var2.X4().f62805f);
                    Pair pairE = in.swiggy.android.mxn.feature.filters.a.e(o0Var2.X4().f62805f);
                    String strC4 = o0Var2.C4();
                    String strM4 = o0Var2.M4();
                    if (o0Var2.y5(strC4)) {
                        in.swiggy.android.feature.search.facets.f fVar = o0Var2.M2;
                        Map mapC = fVar != null ? fVar.c0 : null;
                        if (mapC == null) {
                            mapC = p0.c();
                        }
                        mapB = o0.k5(mapB, mapC);
                    }
                    Map mapC2 = o0Var2.y5(strC4) ? p0.c() : null;
                    o0Var2.q5(true);
                    ArrayList arrayList3 = o0Var2.X4().f62805f;
                    arrayList3.getClass();
                    HashMap mapG = in.swiggy.android.mxn.feature.filters.a.g(list, arrayList3);
                    if (linkedHashMap.get(strC4) == null) {
                        linkedHashMap.put(strC4, new in.swiggy.android.searchresults.b(mapG));
                    } else {
                        in.swiggy.android.searchresults.b bVar4 = (in.swiggy.android.searchresults.b) linkedHashMap.get(strC4);
                        if (bVar4 != null) {
                            bVar4.f63951a.putAll(mapG);
                        }
                    }
                    o0.j5(o0Var2, o0Var2.F2, strC4, o0Var2.N2, strM4, mapB, null, false, strF, null, null, null, false, o0Var2.w3, o0Var2.x3, o0Var2.T3() == FilterUiType.New, pairE, mapC2, null, o0Var2.x5() ? o0Var2.v3 : null, false, null, 61251272);
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj3;
                in.swiggy.android.searchresults.categories.a aVar4 = (in.swiggy.android.searchresults.categories.a) obj2;
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar5 = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj;
                aVar5.getClass();
                if (aVar3 == null) {
                    aVar3 = aVar5;
                }
                aVar4.f63962d.invoke(aVar3, aVar5);
                return Unit.f87273a;
            case 14:
                g0 g0Var = (g0) obj3;
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar2 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) obj2;
                in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                if (fVar3 instanceof in.swiggy.android.tejas.h) {
                    g0Var.getClass();
                    boolean z = false;
                    int i4 = 0;
                    for (Object obj4 : ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar3).c()).i()) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        ListingCardEntity listingCardEntity = (ListingCardEntity) obj4;
                        ArrayList arrayList4 = new ArrayList();
                        dagger.a aVar6 = g0Var.I;
                        if (aVar6 == null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        Object obj5 = aVar6.get();
                        obj5.getClass();
                        BusinessLine businessLine2 = BusinessLine.Dineout;
                        in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj5, i4, listingCardEntity, arrayList4, null, businessLine2, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        int i6 = 8;
                        if (aVarB == null) {
                            dagger.a aVar7 = g0Var.J;
                            if (aVar7 == null) {
                                Intrinsics.l("widgetRegistry");
                                throw null;
                            }
                            in.swiggy.android.listingkit.widgets.d dVarA = ((in.swiggy.android.listingkit.widgets.c) aVar7.get()).a(i4, businessLine2, listingCardEntity, null, null, new c0(g0Var, i6));
                            i6 = 8;
                            aVarB = dVarA;
                        }
                        if (aVarB instanceof in.swiggy.android.mxn.feature.container.f) {
                            in.swiggy.android.mxn.feature.container.f fVar4 = (in.swiggy.android.mxn.feature.container.f) aVarB;
                            fVar4.f58454k = true;
                            fVar4.f58455l = false;
                            AnalyticsData analyticsDataC = fVar2.f58703a.a().c();
                            in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.B3 = (analyticsDataC == null || (position = analyticsDataC.getPosition()) == null) ? -1 : position.intValue();
                            if (fVar2.h1()) {
                                fVar4.f58456m = false;
                                fVar4.n = false;
                                fVar4.o = false;
                                fVar4.init();
                                fVar2.i3.f(fVar4.F0().f58467k.intValue());
                                fVar2.b3.f(fVar4);
                                fVar2.b2(true, false);
                            } else {
                                fVar4.f58456m = true;
                                fVar4.n = true;
                                fVar4.o = true;
                                fVar4.init();
                                fVar2.c3.f(fVar4);
                                fVar2.m3.f(true);
                                fVar2.e3.f(i6);
                                fVar2.f3.f(i6);
                                fVar2.g3.f(i6);
                                fVar2.h3.f(i6);
                                fVar2.l3.f(i6);
                                fVar2.k3.f(i6);
                                fVar2.j3.f(0);
                            }
                            z = true;
                        }
                        i4 = i5;
                    }
                    if (!z && fVar2.h1()) {
                        fVar2.b2(false, false);
                    }
                } else {
                    if (!(fVar3 instanceof in.swiggy.android.tejas.g)) {
                        p.j();
                        return null;
                    }
                    if (fVar2.h1()) {
                        fVar2.b2(false, false);
                    }
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.android.splashcommon.usecase.d) obj).b.f85047a;
                return Boolean.valueOf(in.swiggy.android.discovery.services.b0.D((LatLng) obj2, new LatLng(eVar2.f85061a, eVar2.b)) <= ((float) ((Number) ((in.swiggy.android.splashcommon.usecase.b) obj3).f64568g.getF87262a()).intValue()));
            case 16:
                in.swiggy.android.swiggylynx.plugin.contactsplugin.d dVar2 = (in.swiggy.android.swiggylynx.plugin.contactsplugin.d) obj3;
                String str3 = (String) obj2;
                if ((((Throwable) obj) instanceof CancellationException) && (bVar = (in.swiggy.android.swiggylynx.plugin.contactsplugin.b) dVar2.f65143f.get(str3)) != null && !bVar.f65137c) {
                    dVar2.F(str3, EmptyList.f87280a);
                }
                return Unit.f87273a;
            case 17:
                String str4 = (String) obj2;
                in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i iVar = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i) obj3;
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                if (Intrinsics.e(jVar, gVar)) {
                    iVar.f65759f.startActivity(new Intent("android.intent.action.CALL", Uri.parse(str4)));
                } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                    iVar.getClass();
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(str4));
                    AppCompatActivity appCompatActivity = iVar.f65759f;
                    if (intent.resolveActivity(appCompatActivity.getPackageManager()) != null) {
                        appCompatActivity.startActivity(intent);
                    }
                } else if (!(jVar instanceof in.swiggy.android.permission.f)) {
                    p.j();
                    return null;
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i iVar2 = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i) obj3;
                DownloadFilePayload downloadFilePayload = (DownloadFilePayload) obj2;
                in.swiggy.android.permission.j jVar2 = (in.swiggy.android.permission.j) obj;
                if (Intrinsics.e(jVar2, gVar)) {
                    iVar2.l0(downloadFilePayload);
                } else if (!(jVar2 instanceof in.swiggy.android.permission.h) && !(jVar2 instanceof in.swiggy.android.permission.i) && !(jVar2 instanceof in.swiggy.android.permission.f)) {
                    p.j();
                    return null;
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj3;
                String str5 = (String) obj2;
                in.swiggy.android.permission.j jVar3 = (in.swiggy.android.permission.j) obj;
                if (Intrinsics.e(jVar3, gVar)) {
                    if (callback != null) {
                        callback.invoke(str5, true, false);
                    }
                } else if (jVar3 instanceof in.swiggy.android.permission.h) {
                    if (callback != null) {
                        callback.invoke(str5, false, false);
                    }
                } else if (jVar3 instanceof in.swiggy.android.permission.i) {
                    if (callback != null) {
                        callback.invoke(str5, false, false);
                    }
                } else if (!(jVar3 instanceof in.swiggy.android.permission.f)) {
                    p.j();
                    return null;
                }
                return Unit.f87273a;
            case 20:
                in.swiggy.android.swiggylynx.webchromeclient.c cVar = (in.swiggy.android.swiggylynx.webchromeclient.c) obj3;
                ValueCallback valueCallback = (ValueCallback) obj2;
                in.swiggy.android.permission.j jVar4 = (in.swiggy.android.permission.j) obj;
                if (Intrinsics.e(jVar4, gVar)) {
                    cVar.r = valueCallback;
                    in.swiggy.android.swiggylynx.ui.c cVar2 = cVar.f66099k;
                    Context contextP0 = cVar2.P0();
                    if (contextP0 != null && (packageManager = contextP0.getPackageManager()) != null) {
                        Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                        if (intent2.resolveActivity(packageManager) != null) {
                            cVar2.startActivityForResult(intent2, 100);
                        } else {
                            cVar.r = null;
                        }
                    }
                } else if (jVar4 instanceof in.swiggy.android.permission.h) {
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                } else if (jVar4 instanceof in.swiggy.android.permission.i) {
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                } else if (!(jVar4 instanceof in.swiggy.android.permission.f)) {
                    p.j();
                    return null;
                }
                return Unit.f87273a;
            case 21:
                return in.swiggy.android.tejas.feature.listing.o.a((in.swiggy.android.tejas.feature.listing.o) obj3, (Response) obj2, (CardInfo) obj);
            case 22:
                in.swiggy.android.track.deliveryInstructions.c cVar3 = (in.swiggy.android.track.deliveryInstructions.c) obj3;
                cVar3.F = (DeliveryInstructions) obj2;
                cVar3.n.setValue(Boolean.TRUE);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.track.deliveryInstructions.c cVar4 = (in.swiggy.android.track.deliveryInstructions.c) obj3;
                String str6 = (String) obj2;
                Address address = (Address) obj;
                cVar4.f66289h = address;
                MutableLiveData mutableLiveData = cVar4.x;
                in.swiggy.android.composer.feature.deliveryInstructions.data.d dVar3 = (in.swiggy.android.composer.feature.deliveryInstructions.data.d) mutableLiveData.getValue();
                mutableLiveData.setValue(dVar3 != null ? in.swiggy.android.composer.feature.deliveryInstructions.data.d.a(dVar3, str6, String.valueOf(address != null ? address.getVoiceDirectionsUri() : null).length() > 0, 3) : null);
                DeliveryInstructions deliveryInstructionsA = in.swiggy.android.track.deliveryInstructions.h.a(cVar4.F);
                List<Instruction> instructions2 = deliveryInstructionsA.getInstructions();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(instructions2);
                DeliveryInstructions deliveryInstructions = cVar4.F;
                arrayList5.addAll((deliveryInstructions == null || (instructions = deliveryInstructions.getInstructions()) == null) ? EmptyList.f87280a : instructions);
                cVar4.F = DeliveryInstructions.a(deliveryInstructionsA, str6, arrayList5, null, 57);
                return Unit.f87273a;
            case 24:
                androidx.navigation.q qVar = (androidx.navigation.q) obj;
                qVar.getClass();
                qVar.c(new in.swiggy.android.track.b((RatingHalfCardInfo) obj3, (String) obj2));
                return Unit.f87273a;
            case 25:
                HalfCardInfo halfCardInfo = (HalfCardInfo) obj3;
                Parcelable parcelable = (Parcelable) obj2;
                androidx.navigation.q qVar2 = (androidx.navigation.q) obj;
                qVar2.getClass();
                qVar2.c(new in.swiggy.android.track.e(halfCardInfo, parcelable instanceof QuickActionLoaderData ? (QuickActionLoaderData) parcelable : null));
                return Unit.f87273a;
            case 26:
                androidx.navigation.q qVar3 = (androidx.navigation.q) obj;
                qVar3.getClass();
                String str7 = ((in.swiggy.android.track.v4.deeplink.impl.o) obj3).f66819a.f66964a;
                str7.getClass();
                qVar3.c(new in.swiggy.android.track.f(str7, (RelayInfo) obj2));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String str8 = (String) obj2;
                Activity activity2 = (Activity) obj3;
                if (Intrinsics.e((in.swiggy.android.permission.j) obj, gVar)) {
                    Intent intent3 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + str8));
                    if (intent3.resolveActivity(((AppCompatActivity) activity2).getPackageManager()) != null) {
                        activity2.startActivity(intent3);
                    }
                }
                return Unit.f87273a;
            case 28:
                in.swiggy.android.track.v4.viewmodels.i iVar3 = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                in.swiggy.android.analytics.interfaces.a aVar8 = iVar3.f67508i;
                String str9 = iVar3.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar9 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                LinkedHashMap linkedHashMapI = p0.i(new Pair("bill_amount", ((in.swiggy.android.track.v4.data.trackactions.model.e) obj2).f66778g), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, zBooleanValue ? in.swiggy.android.tejas.oldapi.models.help.b.OPEN : "close"));
                aVar9.getClass();
                aVar8.d(aVar8.f(9999, "order_info_and_instructions", "click-toggle-bill-details", str9, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI)));
                return Unit.f87273a;
            default:
                in.swiggy.android.web.k kVar2 = (in.swiggy.android.web.k) obj3;
                Uri uri = (Uri) obj2;
                in.swiggy.android.permission.j jVar5 = (in.swiggy.android.permission.j) obj;
                if (Intrinsics.e(jVar5, gVar)) {
                    try {
                        Intent intent4 = new Intent("android.intent.action.CALL", uri);
                        Context contextQ = kVar2.Q();
                        if (contextQ != null) {
                            contextQ.startActivity(intent4);
                        }
                    } catch (SecurityException unused) {
                        Intent intent5 = new Intent("android.intent.action.DIAL", uri);
                        Context contextQ2 = kVar2.Q();
                        if (contextQ2 != null) {
                            contextQ2.startActivity(intent5);
                        }
                    }
                    break;
                } else if ((jVar5 instanceof in.swiggy.android.permission.h) || (jVar5 instanceof in.swiggy.android.permission.i)) {
                    kVar2.L(uri);
                } else if (!(jVar5 instanceof in.swiggy.android.permission.f)) {
                    p.j();
                    return null;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(String str, Object obj, int i2) {
        this.f61206a = i2;
        this.f61207c = str;
        this.b = obj;
    }
}
