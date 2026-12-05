package com.moengage.pushbase.internal.action;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.d0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.l;
import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.c0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.push.PushMessageListener;
import com.moengage.richnotification.internal.MoERichPushIntentService;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import com.squareup.wire.internal.ReflectionKt;
import com.swiggy.assure.v1.x0;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.address.formV2.ui.voice.VoiceRecordingAction;
import in.swiggy.address.searchLocation.ui.addressComponent.e;
import in.swiggy.address.v5.ui.errorDialog.data.i;
import in.swiggy.address.v5.ui.errorDialog.data.k;
import in.swiggy.address.v5.ui.g;
import in.swiggy.address.v5.ui.m;
import in.swiggy.android.accounts.components.data.header.h;
import in.swiggy.android.accounts.components.data.header.o;
import in.swiggy.android.accounts.fragment.AccountFragment;
import in.swiggy.android.accounts.fragmentservices.impl.f;
import in.swiggy.android.blpathways.j;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.fragments.quickoverlay.v;
import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.oldapi.network.responses.k0;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import in.swiggy.dls.im.componentkit.items.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24670a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24671c;

    public /* synthetic */ b(in.swiggy.address.v5.ui.map.b bVar, in.swiggy.address.v5.a aVar, e eVar) {
        this.f24670a = 17;
        this.b = bVar;
        this.f24671c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String itemId;
        View viewU;
        int i2 = this.f24670a;
        String str = "";
        int iB1 = 0;
        Object objC = null;
        Object obj = this.f24671c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return "PushBase_9.5.0_ClickHandler dismissNotificationAfterClick() : dismiss notification: " + ((com.moengage.pushbase.model.d) obj2).f24762j.f24727f + ", Notification Tag: " + ((String) obj);
            case 1:
                return "PushBase_9.5.0_ClickHandler dismissNotificationAfterClick() : is persistent notification? " + d0.A((com.moengage.pushbase.model.d) obj2, (t) ((com.google.android.exoplayer2.text.pgs.c) obj).b);
            case 2:
                StringBuilder sb = new StringBuilder("PushBase_9.5.0_PushMessageListener customizeNotificationBuilder() : NotificationPayload: ");
                ((PushMessageListener) obj).getClass();
                sb.append((com.moengage.pushbase.model.d) obj2);
                return sb.toString();
            case 3:
                StringBuilder sb2 = new StringBuilder("PushBase_9.5.0_PushMessageListener customizeNotification() : Payload: ");
                ((PushMessageListener) obj2).getClass();
                sb2.append((Bundle) obj);
                return sb2.toString();
            case 4:
                StringBuilder sb3 = new StringBuilder("PushBase_9.5.0_PushMessageListener handleCustomAction() : Custom action callback. Payload: ");
                ((PushMessageListener) obj2).getClass();
                sb3.append((String) obj);
                return sb3.toString();
            case 5:
                int i3 = MoERichPushIntentService.b;
                return ((MoERichPushIntentService) obj2).f24771a + " onHandleIntent() : Next index: " + ((Ref$IntRef) obj).f87427a;
            case 6:
                return RichNotificationHandlerImpl.cancelAlarm$lambda$5((RichNotificationHandlerImpl) obj2, (Bundle) obj);
            case 7:
                return ReflectionKt.createRuntimeMessageAdapter$lambda$0((Class) obj2, (Class) obj);
            case 8:
                Function1 function1 = (Function1) obj;
                c0 c0Var = ((com.swiggy.android.dw.renderer.compose.behaviour.d) obj2).f25482a;
                if (c0Var != null) {
                    objC = c0Var.f() ? c0Var : null;
                    if (objC != null) {
                        function1.invoke(objC);
                    }
                }
                return Unit.f87273a;
            case 9:
                Map map = (Map) obj2;
                Function2 function2 = (Function2) obj;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (function2 != null) {
                            function2.invoke(str2, str3);
                        }
                    }
                }
                return Unit.f87273a;
            case 10:
                ((Function1) obj2).invoke((in.swiggy.address.formV2.statemanagers.buildingPhoto.c) obj);
                return Unit.f87273a;
            case 11:
                ((Function1) obj2).invoke(((in.swiggy.address.formV2.statemanagers.common.a) obj).f27968i);
                return Unit.f87273a;
            case 12:
                VoiceRecordingState voiceRecordingState = (VoiceRecordingState) obj2;
                Function1 function3 = (Function1) obj;
                if (voiceRecordingState == VoiceRecordingState.DOWNLOAD_FAILED) {
                    function3.invoke(VoiceRecordingAction.RETRY);
                } else if (voiceRecordingState == VoiceRecordingState.RETRY_FAILED) {
                    function3.invoke(VoiceRecordingAction.RECORD);
                }
                return Unit.f87273a;
            case 13:
                return Boolean.valueOf(!((Boolean) ((h1) obj2).getValue()).booleanValue() && ((String) obj).length() == 0);
            case 14:
                ((in.swiggy.address.searchLocation.actionHandler.a) obj2).b(((in.swiggy.address.searchLocation.ui.dialog.c) obj).f28747d);
                return Unit.f87273a;
            case 15:
                ((Function1) obj2).invoke(((in.swiggy.android.composer.feature.poac.ui.event.d) obj).f38126a);
                return Unit.f87273a;
            case 16:
                Function1 function4 = (Function1) obj;
                if (((i) ((k) obj2)).f29043d) {
                    function4.invoke(in.swiggy.address.v5.ui.errorDialog.data.a.f29034a);
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.address.v5.ui.map.b bVar = (in.swiggy.address.v5.ui.map.b) obj2;
                m mVar = bVar.w;
                m mVarA = m.a(mVar, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(mVar.f29074g, null, null, false, false, null, new g(true), null, null, false, false, false, 2007), false, null, 4031);
                bVar.w = mVarA;
                ((Function1) obj).invoke(mVarA);
                return Unit.f87273a;
            case 18:
                in.swiggy.address.v5.actionHandler.b bVar2 = (in.swiggy.address.v5.actionHandler.b) obj2;
                in.swiggy.address.ui.addAddress.b bVarB = in.swiggy.android.widget.griddishfirst.view.di.a.B((Context) obj);
                bVar2.getClass();
                in.swiggy.address.v5.e eVar = bVar2.f28942a;
                eVar.d4(bVarB);
                eVar.Z3(bVar2.b);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((h) obj2).f29332i.invoke();
                ((h1) obj).setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 20:
                ((o) obj2).f29367a.invoke();
                ((h1) obj).setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 21:
                ((in.swiggy.android.accounts.components.data.footer.e) obj2).f29286a.invoke();
                ((h1) obj).setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 22:
                h1 h1Var = (h1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (((Number) h1Var.getValue()).intValue() == 0) {
                    for (Object obj3 : arrayList) {
                        int i4 = iB1 + 1;
                        if (iB1 < 0) {
                            a0.p();
                            throw null;
                        }
                        if (((in.swiggy.android.accounts.dataModel.d) obj3) instanceof in.swiggy.android.accounts.components.data.pastOrder.b) {
                            h1Var.setValue(Integer.valueOf(iB1));
                        }
                        iB1 = i4;
                    }
                }
                return Unit.f87273a;
            case 23:
                int i5 = AccountFragment.U1;
                ((in.swiggy.android.accounts.inappupdate.a) obj2).C.invoke(LifecycleOwnerKt.getLifecycleScope((AccountFragment) obj));
                return Unit.f87273a;
            case 24:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) ((f) obj2).T()).J, ((DashOrderDetails) obj).getOrderId()), false, 0, null, null, null, false, null, 254, null);
            case 25:
                in.swiggy.android.analytics.newrelic.b bVar3 = (in.swiggy.android.analytics.newrelic.b) obj;
                SharedPreferences sharedPreferences = ((f) obj2).B;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                bVar3.a("im_custom_rating_skip_tapped", p0.e(new Pair("im_custom_rating_skip_tapped", Boolean.TRUE)));
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong("im_custom_rating_skip_ts", System.currentTimeMillis());
                editorEdit.putInt("im_inapp_review_trigger_count", 0);
                editorEdit.apply();
                return Unit.f87273a;
            case 26:
                in.swiggy.android.accounts.viewmodel.m mVar2 = (in.swiggy.android.accounts.viewmodel.m) obj2;
                k0 k0Var = (k0) obj;
                String cta = k0Var.getCta();
                String title = k0Var.getTitle();
                if (title == null) {
                    title = "";
                }
                String subTitle = k0Var.getSubTitle();
                str = subTitle != null ? subTitle : "";
                if (cta != null) {
                    in.swiggy.android.listingkit.interfaces.k.v(mVar2.I, "deeplink", mVar2.c5(cta), null, 4);
                    ((in.swiggy.android.analytics_sdk.d) mVar2.M.a().b).a(new com.moengage.core.internal.i(title, str, 4));
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                final in.swiggy.android.activityservices.impl.quickOverlayAnimation.g gVar = (in.swiggy.android.activityservices.impl.quickOverlayAnimation.g) obj;
                d1 layoutManager = ((AutoScrollRecyclerView) obj2).getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : 0;
                v vVar = gVar.b;
                Variation variationM5 = vVar.m5();
                in.swiggy.android.instamart_overlay_kit.data.a aVar = vVar.x3;
                if (aVar == null) {
                    Intrinsics.l("fullScreenInfo");
                    throw null;
                }
                aVar.f54263e = variationM5 != null ? new in.swiggy.android.dls.imageloading.e(in.swiggy.android.instamart.utils.b.f(variationM5), (in.swiggy.android.dls.imageloading.h) vVar.J3.getF87262a(), (in.swiggy.android.dls.imageloading.g) vVar.L3.getF87262a()) : null;
                List listO4 = variationM5 != null ? vVar.O4(variationM5) : EmptyList.f87280a;
                listO4.getClass();
                aVar.f54262d = CollectionsKt.E0(listO4);
                aVar.f54260a = vVar.C3.b;
                aVar.b = vVar.m5();
                aVar.f54261c = ((Boolean) vVar.M3.getF87262a()).booleanValue();
                aVar.f54265g = vVar.w4();
                aVar.f54264f = vVar.v4();
                aVar.f54266h = new Function2() { // from class: in.swiggy.android.activityservices.impl.quickOverlayAnimation.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        z zVar = (z) obj4;
                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                        v vVar2 = gVar.b;
                        if (zBooleanValue) {
                            vVar2.a4 = zVar;
                            if (zVar != null) {
                                zVar.d();
                            }
                        } else {
                            z zVar2 = vVar2.a4;
                            if (zVar2 != null) {
                                zVar2.f();
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                try {
                    ImFullScreenPreviewFragment imFullScreenPreviewFragment = new ImFullScreenPreviewFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("position", iB1);
                    imFullScreenPreviewFragment.setArguments(bundle);
                    q1 q1VarBeginTransaction = gVar.f29903a.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.g(R.id.content, imFullScreenPreviewFragment, "ImFullScreenPreviewFragment", 1);
                    q1VarBeginTransaction.d("ImFullScreenPreviewFragment");
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                    break;
                } catch (Exception e2) {
                    w.h("ImFullScreenPreviewFragment", e2.getMessage());
                }
                Variation variationM6 = vVar.m5();
                if (variationM6 != null && (itemId = variationM6.getItemId()) != null) {
                    str = itemId;
                }
                try {
                    Pair pair = new Pair("itemId", str);
                    in.swiggy.android.instamart.repository.k kVarS5 = vVar.s5();
                    StoreType storeType = StoreType.PRIMARY;
                    String strF = kVarS5.f(storeType);
                    if (strF == null) {
                        strF = vVar.r5(storeType);
                    }
                    Pair pair2 = new Pair("storeId", strF);
                    in.swiggy.android.instamart.repository.k kVarS6 = vVar.s5();
                    StoreType storeType2 = StoreType.SECONDARY;
                    String strF2 = kVarS6.f(storeType2);
                    if (strF2 == null) {
                        strF2 = vVar.r5(storeType2);
                    }
                    objC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
                    break;
                } catch (Exception e3) {
                    w.g(e3.getMessage());
                }
                String str4 = objC;
                HashMap map2 = new HashMap();
                ArrayList arrayList2 = vVar.c1;
                if (arrayList2 != null) {
                    x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList2, map2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                }
                vVar.E5(map2);
                in.swiggy.android.analytics.gtm.c cVarS = vVar.k().s(vVar.j(), "click-item-image-full-screen", "-", 9999, str4, map2);
                if (cVarS != null) {
                    vVar.k().d(cVarS);
                }
                return Unit.f87273a;
            case 28:
                in.swiggy.android.blpathways.tutorial.g gVar2 = (in.swiggy.android.blpathways.tutorial.g) obj;
                View viewInflate = LayoutInflater.from((Context) obj2).inflate(in.swiggy.android.blpathways.k.layout_bl_pathways_tutorial, (ViewGroup) gVar2, false);
                gVar2.addView(viewInflate);
                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                int i6 = j.tutorial_cta_label;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i6);
                if (dlsTextView != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i6 = j.tutorial_dim_bg))) != null) {
                    i6 = j.tutorial_label;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i6);
                    if (dlsTextView2 != null) {
                        i6 = j.tutorial_marker;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewInflate, i6);
                        if (appCompatImageView != null) {
                            i6 = j.tutorial_pathways_container;
                            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i6);
                            if (frameLayout != null) {
                                i6 = j.tutorial_pointer;
                                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewInflate, i6);
                                if (dLSLottieAnimationView != null) {
                                    return new in.swiggy.android.blpathways.databinding.f(constraintLayout, constraintLayout, dlsTextView, viewU, dlsTextView2, appCompatImageView, frameLayout, dLSLottieAnimationView);
                                }
                            }
                        }
                    }
                }
                com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i6)));
                return null;
            default:
                ICartService iCartService = (ICartService) obj2;
                Function1 function5 = (Function1) obj;
                if (iCartService.getCart() != null) {
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
                    cart.getClass();
                    function5.invoke(cart);
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(com.google.android.exoplayer2.text.pgs.c cVar, com.moengage.pushbase.model.d dVar, String str) {
        this.f24670a = 0;
        this.b = dVar;
        this.f24671c = str;
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f24670a = i2;
        this.f24671c = obj;
        this.b = obj2;
    }

    public /* synthetic */ b(Object obj, Object obj2, boolean z, int i2) {
        this.f24670a = i2;
        this.b = obj;
        this.f24671c = obj2;
    }
}
