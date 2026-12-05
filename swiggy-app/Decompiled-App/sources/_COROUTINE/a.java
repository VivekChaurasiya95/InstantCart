package _COROUTINE;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.w;
import androidx.camera.camera2.internal.u1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.pager.h0;
import androidx.compose.foundation.shape.g;
import androidx.compose.foundation.text.d1;
import androidx.compose.foundation.text.selection.CrossStatus;
import androidx.compose.material.f0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.x0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.work.NetworkType;
import androidx.work.e0;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.k;
import androidx.work.t;
import androidx.work.u;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.x;
import com.bumptech.glide.d;
import com.facebook.appevents.codeless.internal.EventBinding$ActionType;
import com.facebook.appevents.codeless.internal.EventBinding$MappingMethod;
import com.facebook.appevents.f;
import com.google.android.exoplayer2.upstream.cache.p;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.material.shape.e;
import com.google.android.material.shape.i;
import com.google.android.material.shape.l;
import com.google.android.material.shape.o;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.wibmo.threeds2.sdk.cfg.AuthenticationRequestParameters;
import com.wibmo.threeds2.sdk.pojo.DeviceRenderOptions;
import com.wibmo.threeds2.sdk.pojo.PArq;
import com.wibmo.threeds2.sdk.pojo.SdkEphemPubKey;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commonsui.utils.v;
import in.swiggy.android.compose.screen.host.composable.c;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupOrderCartItem;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.utils.media.MediaCodecLoggerWorker;
import j$.util.DesugarTimeZone;
import java.security.Key;
import java.security.interfaces.RSAKey;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jose4j.jwe.h;
import org.jose4j.lang.InvalidKeyException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final defpackage.a f34a = new defpackage.a(0);
    public static SimpleDateFormat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f35c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p f36d;

    public static ArrayList A(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            try {
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    jSONObject.getClass();
                    arrayList.add(r(jSONObject));
                }
            } catch (IllegalArgumentException | JSONException unused) {
            }
        }
        return arrayList;
    }

    public static final void B(String str, String str2, Bundle bundle) {
        if (str2 != null) {
            bundle.putString(str, str2);
        }
    }

    public static final void D(View view, float f2, int i2) {
        view.getClass();
        l lVar = new l();
        l lVar2 = new l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(b.DEFAULT_ASPECT_RATIO);
        int i3 = 0;
        e eVar = new e(i3);
        e eVar2 = new e(i3);
        e eVar3 = new e(i3);
        e eVar4 = new e(i3);
        f fVarL = com.facebook.appevents.internal.e.l(0);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(f2);
        f fVarL2 = com.facebook.appevents.internal.e.l(0);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(f2);
        o oVar = new o();
        oVar.f22339a = lVar;
        oVar.b = lVar2;
        oVar.f22340c = fVarL2;
        oVar.f22341d = fVarL;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar4;
        oVar.f22345h = aVar3;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        i iVar = new i(oVar);
        try {
            iVar.l(ColorStateList.valueOf(i2));
        } catch (Exception unused) {
        }
        view.setBackground(iVar);
    }

    public static final void E(RecyclerView recyclerView, b1 b1Var) {
        recyclerView.getClass();
        if (recyclerView.getItemDecorationCount() != 0 || b1Var == null) {
            return;
        }
        recyclerView.h(b1Var);
    }

    public static final void F(LottieAnimationView lottieAnimationView, String str, Drawable drawable, String str2) {
        lottieAnimationView.getClass();
        drawable.getClass();
        str2.getClass();
        if (lottieAnimationView.getDrawable() != null) {
            Drawable drawable2 = lottieAnimationView.getDrawable();
            x xVar = drawable2 instanceof x ? (x) drawable2 : null;
            if (xVar != null) {
                xVar.d();
            }
        }
        ConcurrentHashMap concurrentHashMap = v.f32681a;
        v.e(lottieAnimationView, str, 0, 1, drawable, false, str2, false, null, null);
    }

    public static final void G(LottieAnimationView lottieAnimationView, Pair pair) {
        lottieAnimationView.getClass();
        if (pair == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) pair.f87263a).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pair.b).booleanValue();
        lottieAnimationView.f();
        if (zBooleanValue2) {
            if (!zBooleanValue) {
                lottieAnimationView.setProgress(b.DEFAULT_ASPECT_RATIO);
                return;
            }
            lottieAnimationView.setProgress(1.0f);
            lottieAnimationView.setSpeed(-1.0f);
            lottieAnimationView.j();
            return;
        }
        if (!zBooleanValue) {
            lottieAnimationView.setProgress(1.0f);
            return;
        }
        lottieAnimationView.setProgress(b.DEFAULT_ASPECT_RATIO);
        lottieAnimationView.setSpeed(1.0f);
        lottieAnimationView.j();
    }

    public static final void H(View view, float f2, int i2) {
        view.getClass();
        l lVar = new l();
        l lVar2 = new l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(b.DEFAULT_ASPECT_RATIO);
        int i3 = 0;
        e eVar = new e(i3);
        e eVar2 = new e(i3);
        e eVar3 = new e(i3);
        e eVar4 = new e(i3);
        f fVarL = com.facebook.appevents.internal.e.l(0);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(f2);
        f fVarL2 = com.facebook.appevents.internal.e.l(0);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(f2);
        o oVar = new o();
        oVar.f22339a = fVarL;
        oVar.b = fVarL2;
        oVar.f22340c = lVar;
        oVar.f22341d = lVar2;
        oVar.f22342e = aVar3;
        oVar.f22343f = aVar4;
        oVar.f22344g = aVar;
        oVar.f22345h = aVar2;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        i iVar = new i(oVar);
        iVar.l(ColorStateList.valueOf(i2));
        view.setBackground(iVar);
    }

    public static boolean I(LynxActivity lynxActivity) {
        Intent intent = lynxActivity.getIntent();
        if (intent != null) {
            return intent.getBooleanExtra("darkTheme", false);
        }
        return false;
    }

    public static void J(Object obj) {
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        t tVar = new t(MediaCodecLoggerWorker.class);
        tVar.f12388c.f12662j = eVar;
        u uVar = (u) ((t) ((t) tVar.f(10L, TimeUnit.SECONDS)).a("MediaCodecLoggerWorker")).b();
        if (obj instanceof androidx.work.multiprocess.p) {
            RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) ((androidx.work.multiprocess.p) obj);
            k.a(remoteWorkManagerClient.f(new w(Collections.singletonList(uVar))), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient.f12853d);
        } else if (obj instanceof e0) {
            ((e0) obj).a(uVar);
        }
    }

    public static final void K(String str, char[] cArr, int i2, int i3, int i4) {
        str.getClass();
        str.getChars(i3, i4, cArr, i2);
    }

    public static void L(Key key, String str, int i2) throws InvalidKeyException {
        int length;
        z(key);
        String algorithm = key.getAlgorithm();
        if (!CLConstants.AES_KEY_VAULT_KEY.equals(algorithm)) {
            throw new InvalidKeyException(androidx.camera.camera2.internal.l.q("Invalid key for JWE ", str, ", expected an AES key but an ", algorithm, " key was provided."));
        }
        if (key.getEncoded() == null || (length = key.getEncoded().length) == i2) {
            return;
        }
        StringBuilder sbV = defpackage.w.v("Invalid key for JWE ", str, ", expected a ");
        sbV.append(org.jose4j.lang.a.a(i2));
        sbV.append(" bit key but a ");
        sbV.append(org.jose4j.lang.a.a(length));
        sbV.append(" bit key was provided.");
        throw new InvalidKeyException(sbV.toString());
    }

    public static final Map M(LinkedHashMap linkedHashMap) {
        String str = com.google.android.gms.dynamite.f.f20941g;
        if (str == null || !com.google.android.gms.dynamite.f.f20942h || !com.google.android.gms.dynamite.f.f20943i) {
            str = null;
        }
        if (str == null) {
            return linkedHashMap;
        }
        MapBuilder mapBuilder = new MapBuilder();
        if (linkedHashMap != null) {
            mapBuilder.putAll(linkedHashMap);
        }
        mapBuilder.put("pathway_tab_name", str);
        return mapBuilder.b();
    }

    public static final void a(in.swiggy.android.compose.screen.host.composable.model.a aVar, q qVar, m mVar, int i2) {
        q qVarA;
        aVar.getClass();
        boolean z = aVar.f34777j;
        i0 i0Var = (i0) mVar;
        i0Var.l0(996747936);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = aVar.f34778k;
            q qVarC = n.b;
            if (z && str.equals("TRIAL")) {
                qVarA = j.a(qVarC, t1.a(), new androidx.compose.foundation.contextmenu.b(19));
            } else {
                qVarA = z ? j.a(qVarC, t1.a(), new c(androidx.compose.ui.graphics.i0.c(4293160263L), i4)) : j.a(qVarC, t1.a(), new c(androidx.compose.ui.graphics.i0.c(4293059303L), i4));
            }
            if (str.equals("TRIAL") || str.equals("MOST_POPULAR")) {
                qVarC = androidx.compose.foundation.p.c(qVarC, com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294482507L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294007874L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294007659L))), b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 14), g.d(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 3), 4);
            } else if (str.equals("BEST_VALUE")) {
                qVarC = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarC, g.d(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 3)), androidx.compose.ui.graphics.i0.c(4280002162L), g.d(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 3));
            }
            q qVarG = n2.g(n2.e(qVar, 1.0f), 100.0f);
            androidx.compose.foundation.shape.f fVarB = g.b(16.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            f0.d(aVar.f34779l, qVarG, fVarB, wVar.Q1(), null, androidx.compose.runtime.internal.g.d(-900885242, new androidx.compose.foundation.j(aVar, qVarA, qVarC), i0Var), i0Var, 356);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(aVar, qVar, i2, 27);
        }
    }

    public static final androidx.compose.foundation.text.selection.t b(u1 u1Var, androidx.compose.foundation.text.selection.u uVar) {
        CrossStatus crossStatusK = u1Var.k();
        androidx.collection.i iVar = (androidx.collection.i) u1Var.f1239d;
        boolean z = crossStatusK == CrossStatus.CROSSED;
        return new androidx.compose.foundation.text.selection.t(d(iVar, z, true, uVar), d(iVar, z, false, uVar), z);
    }

    public static final androidx.compose.foundation.text.selection.s c(u1 u1Var, androidx.collection.i iVar, androidx.compose.foundation.text.selection.s sVar) {
        CrossStatus crossStatus;
        boolean z = u1Var.b;
        int i2 = z ? iVar.b : iVar.f2146c;
        iVar.getClass();
        int i3 = iVar.b;
        int i4 = iVar.f2146c;
        x0 x0Var = (x0) iVar.f2148e;
        int i5 = iVar.f2147d;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new h0(iVar, i2, 1));
        Lazy lazy2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new androidx.compose.foundation.text.selection.w(iVar, i2, z ? i4 : i3, u1Var, lazy));
        if (1 != sVar.f5212c) {
            return (androidx.compose.foundation.text.selection.s) lazy2.getF87262a();
        }
        if (i2 == i5) {
            return sVar;
        }
        if (((Number) lazy.getF87262a()).intValue() != x0Var.b.d(i5)) {
            return (androidx.compose.foundation.text.selection.s) lazy2.getF87262a();
        }
        int i6 = sVar.b;
        long j2 = x0Var.j(i6);
        if (i5 != -1) {
            if (i2 != i5) {
                if (i3 < i4) {
                    crossStatus = CrossStatus.NOT_CROSSED;
                } else {
                    crossStatus = i3 > i4 ? CrossStatus.CROSSED : CrossStatus.COLLAPSED;
                }
                if (((z ? 1 : 0) ^ (crossStatus != CrossStatus.CROSSED ? 0 : 1)) == 0) {
                }
            }
            return iVar.b(i2);
        }
        int i7 = a1.f8308c;
        return (i6 == ((int) (j2 >> 32)) || i6 == ((int) (j2 & 4294967295L))) ? (androidx.compose.foundation.text.selection.s) lazy2.getF87262a() : iVar.b(i2);
    }

    public static final androidx.compose.foundation.text.selection.s d(androidx.collection.i iVar, boolean z, boolean z2, androidx.compose.foundation.text.selection.u uVar) {
        long jE;
        long j2;
        int i2 = z2 ? iVar.b : iVar.f2146c;
        switch (uVar.f5218a) {
            case 0:
                String str = ((x0) iVar.f2148e).f8700a.f8684a.b;
                jE = com.facebook.appevents.j.e(in.swiggy.android.widget.griddishfirst.view.di.a.r(i2, str), in.swiggy.android.widget.griddishfirst.view.di.a.q(i2, str));
                break;
            default:
                jE = ((x0) iVar.f2148e).j(i2);
                break;
        }
        if (z ^ z2) {
            int i3 = a1.f8308c;
            j2 = jE >> 32;
        } else {
            int i4 = a1.f8308c;
            j2 = 4294967295L & jE;
        }
        return iVar.b((int) j2);
    }

    public static void e(LynxActivity lynxActivity) {
        int color;
        if (I(lynxActivity)) {
            Context contextO = o(lynxActivity, lynxActivity);
            if (contextO == null) {
                contextO = lynxActivity;
            }
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = contextO.getTheme();
            if (theme.resolveAttribute(in.swiggy.android.dls.f.colorBackgroundPrimary, typedValue, true)) {
                color = typedValue.data;
            } else {
                color = theme.resolveAttribute(R.attr.windowBackground, typedValue, true) ? contextO.getColor(typedValue.resourceId) : contextO.getColor(in.swiggy.android.commonsui.ui.f.blackGrape100);
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) lynxActivity.findViewById(in.swiggy.android.swiggylynx.e.rootLynx);
            if (constraintLayout != null) {
                constraintLayout.setBackgroundColor(color);
            }
            FrameLayout frameLayout = (FrameLayout) lynxActivity.findViewById(in.swiggy.android.swiggylynx.e.loaderContainer);
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(color);
            }
            WebView webView = (WebView) lynxActivity.findViewById(in.swiggy.android.swiggylynx.e.defaultLynxView);
            if (webView != null) {
                webView.setBackgroundColor(color);
                webView.setAlpha(b.DEFAULT_ASPECT_RATIO);
            }
        }
    }

    public static final kotlinx.atomicfu.c f(Object obj) {
        kotlinx.atomicfu.c cVar = new kotlinx.atomicfu.c();
        cVar.f87604a = obj;
        return cVar;
    }

    public static final void g(View view, boolean z, boolean z2) {
        view.getClass();
        float f2 = z ? b.DEFAULT_ASPECT_RATIO : 1.0f;
        view.animate().cancel();
        if (z2) {
            view.animate().alpha(f2).setDuration(200L).start();
        } else {
            view.setAlpha(f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01f9 A[PHI: r3 r4
  0x01f9: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v7 java.lang.String) binds: [B:60:0x0102, B:118:0x01f5] A[DONT_GENERATE, DONT_INLINE]
  0x01f9: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:60:0x0102, B:118:0x01f5] A[DONT_GENERATE, DONT_INLINE]] */
    public static Pair h(String str, in.swiggy.grouporder.data.models.b bVar, in.swiggy.grouporder.data.models.b bVar2) {
        boolean z;
        boolean z2;
        int iIntValue;
        boolean z3;
        int iIntValue2;
        str.getClass();
        bVar.getClass();
        bVar2.getClass();
        String strConcat = "";
        int iIntValue3 = 0;
        for (Map.Entry entry : bVar2.getUserCartMap().entrySet()) {
            String str2 = (String) entry.getKey();
            in.swiggy.grouporder.data.models.g gVar = (in.swiggy.grouporder.data.models.g) entry.getValue();
            if (!Intrinsics.e(str2, str)) {
                List<GroupOrderCartItem> listA = gVar.getUserCart();
                in.swiggy.grouporder.data.models.g gVar2 = (in.swiggy.grouporder.data.models.g) bVar.getUserCartMap().get(str2);
                if (gVar2 != null) {
                    for (GroupOrderCartItem groupOrderCartItem : listA) {
                        Iterator it = gVar2.getUserCart().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z3 = false;
                                break;
                            }
                            GroupOrderCartItem groupOrderCartItem2 = (GroupOrderCartItem) it.next();
                            if (Intrinsics.e(groupOrderCartItem.getMenuItemId(), groupOrderCartItem2.getMenuItemId())) {
                                if (!Intrinsics.e(groupOrderCartItem.getQuantity(), groupOrderCartItem2.getQuantity())) {
                                    if (strConcat.length() == 0 && (strConcat = groupOrderCartItem2.getName()) == null) {
                                        strConcat = "";
                                    }
                                    Integer numM = groupOrderCartItem.getQuantity();
                                    if (numM != null) {
                                        iIntValue2 = numM.intValue();
                                    } else {
                                        Integer numM2 = groupOrderCartItem2.getQuantity();
                                        iIntValue2 = 0 - (numM2 != null ? numM2.intValue() : 0);
                                    }
                                    iIntValue3 += iIntValue2;
                                }
                                z3 = true;
                                break;
                            }
                        }
                        if (!z3) {
                            if (strConcat.length() == 0 && (strConcat = groupOrderCartItem.getName()) == null) {
                                strConcat = "";
                            }
                            Integer numM3 = groupOrderCartItem.getQuantity();
                            iIntValue3 += numM3 != null ? numM3.intValue() : 0;
                        }
                    }
                } else {
                    for (GroupOrderCartItem groupOrderCartItem3 : listA) {
                        if (strConcat.length() == 0 && (strConcat = groupOrderCartItem3.getName()) == null) {
                            strConcat = "";
                        }
                        Integer numM4 = groupOrderCartItem3.getQuantity();
                        iIntValue3 += numM4 != null ? numM4.intValue() : 0;
                    }
                }
            }
        }
        if (strConcat.length() == 0) {
            strConcat = "";
            iIntValue3 = 0;
            for (Map.Entry entry2 : bVar.getUserCartMap().entrySet()) {
                String str3 = (String) entry2.getKey();
                in.swiggy.grouporder.data.models.g gVar3 = (in.swiggy.grouporder.data.models.g) entry2.getValue();
                if (!Intrinsics.e(str3, str)) {
                    List<GroupOrderCartItem> listA2 = gVar3.getUserCart();
                    in.swiggy.grouporder.data.models.g gVar4 = (in.swiggy.grouporder.data.models.g) bVar2.getUserCartMap().get(str3);
                    if (gVar4 != null) {
                        for (GroupOrderCartItem groupOrderCartItem4 : listA2) {
                            Iterator it2 = gVar4.getUserCart().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                GroupOrderCartItem groupOrderCartItem5 = (GroupOrderCartItem) it2.next();
                                if (Intrinsics.e(groupOrderCartItem4.getMenuItemId(), groupOrderCartItem5.getMenuItemId())) {
                                    if (!Intrinsics.e(groupOrderCartItem4.getQuantity(), groupOrderCartItem5.getQuantity())) {
                                        if (strConcat.length() == 0 && (strConcat = groupOrderCartItem4.getName()) == null) {
                                            strConcat = "";
                                        }
                                        Integer numM5 = groupOrderCartItem4.getQuantity();
                                        if (numM5 != null) {
                                            iIntValue = numM5.intValue();
                                        } else {
                                            Integer numM6 = groupOrderCartItem5.getQuantity();
                                            iIntValue = 0 - (numM6 != null ? numM6.intValue() : 0);
                                        }
                                        iIntValue3 += iIntValue;
                                    }
                                    z2 = true;
                                    break;
                                }
                            }
                            if (!z2) {
                                if (strConcat.length() == 0 && (strConcat = groupOrderCartItem4.getName()) == null) {
                                    strConcat = "";
                                }
                                Integer numM7 = groupOrderCartItem4.getQuantity();
                                iIntValue3 += numM7 != null ? numM7.intValue() : 0;
                            }
                        }
                    } else {
                        for (GroupOrderCartItem groupOrderCartItem6 : listA2) {
                            if (strConcat.length() == 0 && (strConcat = groupOrderCartItem6.getName()) == null) {
                                strConcat = "";
                            }
                            Integer numM8 = groupOrderCartItem6.getQuantity();
                            iIntValue3 += numM8 != null ? numM8.intValue() : 0;
                        }
                    }
                }
            }
            if (iIntValue3 > 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        if (strConcat.length() == 0 || iIntValue3 <= 1) {
            return new Pair(Boolean.valueOf(z), strConcat);
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (strConcat.length() > 35) {
            strConcat = strConcat.substring(0, 32).concat("...");
        }
        return new Pair(boolValueOf, strConcat + " & " + (iIntValue3 - 1) + " others");
    }

    public static Key i(Key key, Class cls) throws InvalidKeyException {
        z(key);
        try {
            return (Key) cls.cast(key);
        } catch (ClassCastException e2) {
            h.g(e2, "Invalid key ");
            return null;
        }
    }

    public static int j() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        displayMetrics.getClass();
        int i2 = 1;
        float fApplyDimension = TypedValue.applyDimension(1, 34.0f, displayMetrics);
        int i3 = (int) (fApplyDimension + 0.5f);
        if (i3 == 0) {
            if (fApplyDimension == b.DEFAULT_ASPECT_RATIO) {
                i3 = 0;
            } else {
                i3 = fApplyDimension > b.DEFAULT_ASPECT_RATIO ? 1 : -1;
            }
        }
        float fApplyDimension2 = TypedValue.applyDimension(1, 8.0f, displayMetrics);
        int i4 = (int) (0.5f + fApplyDimension2);
        if (i4 != 0) {
            i2 = i4;
        } else if (fApplyDimension2 == b.DEFAULT_ASPECT_RATIO) {
            i2 = 0;
        } else if (fApplyDimension2 <= b.DEFAULT_ASPECT_RATIO) {
            i2 = -1;
        }
        return (i3 * 2) + i2;
    }

    public static final androidx.compose.foundation.text.selection.s k(androidx.compose.foundation.text.selection.s sVar, androidx.collection.i iVar, int i2) {
        return new androidx.compose.foundation.text.selection.s(((x0) iVar.f2148e).a(i2), i2, sVar.f5212c);
    }

    public static void l(Key key) throws InvalidKeyException {
        int iBitLength;
        if (key == null) {
            throw new InvalidKeyException("The RSA key must not be null.");
        }
        if ((key instanceof RSAKey) && (iBitLength = ((RSAKey) key).getModulus().bitLength()) < 2048) {
            throw new InvalidKeyException(androidx.camera.camera2.internal.l.j(iBitLength, "An RSA key of size 2048 bits or larger MUST be used with the all JOSE RSA algorithms (given key was only ", " bits)."));
        }
    }

    public static double m(LatLng latLng, LatLng latLng2) {
        double radians = Math.toRadians(latLng.f21233a);
        double radians2 = Math.toRadians(latLng.b);
        double radians3 = Math.toRadians(latLng2.f21233a);
        double radians4 = radians2 - Math.toRadians(latLng2.b);
        double dSin = Math.sin((radians - radians3) * 0.5d);
        double dSin2 = Math.sin(radians4 * 0.5d);
        return Math.asin(Math.sqrt((Math.cos(radians3) * Math.cos(radians) * dSin2 * dSin2) + (dSin * dSin))) * 2.0d * 6371009.0d;
    }

    public static double n(LatLng latLng, LatLng latLng2) {
        double radians = Math.toRadians(latLng.f21233a);
        double radians2 = Math.toRadians(latLng.b);
        double radians3 = Math.toRadians(latLng2.f21233a);
        double radians4 = Math.toRadians(latLng2.b) - radians2;
        return in.swiggy.android.notificationkit.processors.b.Q(Math.toDegrees(Math.atan2(Math.cos(radians3) * Math.sin(radians4), (Math.sin(radians3) * Math.cos(radians)) - (Math.cos(radians4) * (Math.cos(radians3) * Math.sin(radians))))), -180.0d, 180.0d);
    }

    public static Context o(Context context, LynxActivity lynxActivity) {
        if (context != null) {
            return I(lynxActivity) ? new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark) : context;
        }
        return null;
    }

    public static final androidx.compose.foundation.text.selection.t p(androidx.compose.foundation.text.selection.t tVar, u1 u1Var) {
        androidx.collection.i iVar = (androidx.collection.i) u1Var.f1239d;
        if (tVar != null) {
            androidx.compose.foundation.text.selection.s sVar = tVar.f5214a;
            long j2 = sVar.f5212c;
            androidx.compose.foundation.text.selection.s sVar2 = tVar.b;
            if (j2 != sVar2.f5212c) {
                boolean z = tVar.f5215c;
                if ((z ? sVar : sVar2).b != 0) {
                    return tVar;
                }
                if (z) {
                    sVar = sVar2;
                }
                if (((x0) iVar.f2148e).f8700a.f8684a.b.length() != sVar.b) {
                    return tVar;
                }
            } else if (sVar.b != sVar2.b) {
                return tVar;
            }
        }
        androidx.compose.foundation.text.selection.t tVar2 = (androidx.compose.foundation.text.selection.t) u1Var.f1238c;
        String str = ((x0) iVar.f2148e).f8700a.f8684a.b;
        if (tVar2 == null || str.length() == 0) {
            return tVar;
        }
        boolean z2 = u1Var.b;
        String str2 = ((x0) iVar.f2148e).f8700a.f8684a.b;
        int i2 = iVar.b;
        int length = str2.length();
        if (i2 == 0) {
            int iD = d1.d(0, str2);
            return z2 ? androidx.compose.foundation.text.selection.t.a(tVar, k(tVar.f5214a, iVar, iD), null, true, 2) : androidx.compose.foundation.text.selection.t.a(tVar, null, k(tVar.b, iVar, iD), false, 1);
        }
        if (i2 == length) {
            int iE = d1.e(length, str2);
            return z2 ? androidx.compose.foundation.text.selection.t.a(tVar, k(tVar.f5214a, iVar, iE), null, false, 2) : androidx.compose.foundation.text.selection.t.a(tVar, null, k(tVar.b, iVar, iE), true, 1);
        }
        boolean z3 = tVar2.f5215c;
        int iE2 = z2 ^ z3 ? d1.e(i2, str2) : d1.d(i2, str2);
        return z2 ? androidx.compose.foundation.text.selection.t.a(tVar, k(tVar.f5214a, iVar, iE2), null, z3, 2) : androidx.compose.foundation.text.selection.t.a(tVar, null, k(tVar.b, iVar, iE2), z3, 1);
    }

    public static PayBillDineoutFragment q() {
        return new PayBillDineoutFragment();
    }

    public static com.facebook.appevents.codeless.internal.a r(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("event_name");
        String string2 = jSONObject.getString(FirebaseAnalytics.Param.METHOD);
        string2.getClass();
        Locale locale = Locale.ENGLISH;
        locale.getClass();
        String upperCase = string2.toUpperCase(locale);
        upperCase.getClass();
        EventBinding$MappingMethod eventBinding$MappingMethodValueOf = EventBinding$MappingMethod.valueOf(upperCase);
        String string3 = jSONObject.getString("event_type");
        string3.getClass();
        String upperCase2 = string3.toUpperCase(locale);
        upperCase2.getClass();
        EventBinding$ActionType eventBinding$ActionTypeValueOf = EventBinding$ActionType.valueOf(upperCase2);
        String string4 = jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray("path");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            jSONObject2.getClass();
            arrayList.add(new com.facebook.appevents.codeless.internal.c(jSONObject2));
        }
        String strOptString = jSONObject.optString("path_type", "absolute");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length2 = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i3);
                jSONObject3.getClass();
                arrayList2.add(new com.facebook.appevents.codeless.internal.b(jSONObject3));
            }
        }
        String strOptString2 = jSONObject.optString("component_id");
        String strOptString3 = jSONObject.optString("activity_name");
        string.getClass();
        string4.getClass();
        strOptString2.getClass();
        strOptString.getClass();
        strOptString3.getClass();
        return new com.facebook.appevents.codeless.internal.a(string, eventBinding$MappingMethodValueOf, eventBinding$ActionTypeValueOf, string4, arrayList, arrayList2, strOptString2, strOptString, strOptString3);
    }

    public static void t(Activity activity, CallerContext callerContext, String str) {
        String context;
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) WebviewActivity.class);
        if (callerContext == null || (context = callerContext.getContext()) == null) {
            context = CallerContext.OTHER.getContext();
        }
        intent.putExtra("WebviewActivity.callerName", context);
        if (d.e0(str)) {
            intent.putExtra("WebviewActivity.loadUrl", str);
        }
        if (d.e0("")) {
            intent.putExtra("WebviewActivity.endUrl", "");
        }
        if (d.e0(in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG)) {
            intent.putExtra("WebviewActivity.launchedFrom", in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG);
        }
        if (d.e0("")) {
            intent.putExtra("WebviewActivity.orderId", "");
        }
        activity.startActivity(intent);
    }

    public static void u(Context context, CallerContext callerContext, String str, String str2) {
        String context2;
        String context3;
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) WebviewActivity.class);
        if (callerContext == null || (context2 = callerContext.getContext()) == null) {
            context2 = CallerContext.OTHER.getContext();
        }
        intent.putExtra("WebviewActivity.callerName", context2);
        if (d.e0(str)) {
            intent.putExtra("WebviewActivity.loadUrl", str);
        }
        if (str2 != null) {
            intent.putExtra("source_screen", str2);
        }
        context.startActivity(intent);
        int i2 = WebviewActivity.L;
        Intent intent2 = new Intent(context, (Class<?>) WebviewActivity.class);
        if (callerContext == null || (context3 = callerContext.getContext()) == null) {
            context3 = CallerContext.OTHER.getContext();
        }
        intent2.putExtra("WebviewActivity.callerName", context3);
        if (d.e0("")) {
            intent2.putExtra("WebviewActivity.loadUrl", "");
        }
        if (d.e0("")) {
            intent2.putExtra("WebviewActivity.endUrl", "");
        }
        if (d.e0("")) {
            intent2.putExtra("WebviewActivity.launchedFrom", "");
        }
        if (d.e0("")) {
            intent2.putExtra("WebviewActivity.orderId", "");
        }
        context.startActivity(intent2);
    }

    public static void v(Context context, CallerContext callerContext, String str, String str2, String str3) {
        String context2;
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) WebviewActivity.class);
        if (callerContext == null || (context2 = callerContext.getContext()) == null) {
            context2 = CallerContext.OTHER.getContext();
        }
        intent.putExtra("WebviewActivity.callerName", context2);
        intent.putExtra("WebviewActivity.messageId", str2);
        intent.putExtra("WebviewActivity.orderId", str3);
        if (d.e0(str)) {
            intent.putExtra("WebviewActivity.loadUrl", str);
        }
        context.startActivity(intent);
    }

    public static void w(Activity activity, String str, boolean z) {
        Intent intent = new Intent(activity, (Class<?>) ForceUpdateActivity.class);
        intent.addFlags(268468224);
        intent.putExtra(ForceUpdateActivity.A, ForceUpdateActivity.B);
        intent.putExtra(ForceUpdateActivity.x, true);
        intent.putExtra(ForceUpdateActivity.y, z);
        intent.putExtra(ForceUpdateActivity.z, str);
        activity.startActivity(intent);
    }

    public static void x(AppCompatActivity appCompatActivity, boolean z) {
        appCompatActivity.getClass();
        Intent intent = new Intent(appCompatActivity, (Class<?>) ForceUpdateActivity.class);
        intent.addFlags(268468224);
        if (z) {
            intent.putExtra(ForceUpdateActivity.A, ForceUpdateActivity.B);
        } else {
            intent.putExtra(ForceUpdateActivity.A, ForceUpdateActivity.C);
        }
        appCompatActivity.startActivity(intent);
    }

    public static PArq y(AuthenticationRequestParameters authenticationRequestParameters, Date date) {
        PArq pArq = new PArq();
        pArq.setMessageType("pArq");
        pArq.setMessageVersion(in.swiggy.android.widgetlist.menufooter.di.a.f79550a);
        pArq.setMessageCategory("01");
        if (b == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            b = simpleDateFormat;
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
        }
        pArq.setPurchaseDate(b.format(date));
        pArq.setMessageCategory("01");
        pArq.setSdkAppID(authenticationRequestParameters.f27172d);
        pArq.setSdkEncData(authenticationRequestParameters.b);
        pArq.setSdkEphemPubKey((SdkEphemPubKey) GsonInstrumentation.fromJson(new Gson(), authenticationRequestParameters.f27171c, SdkEphemPubKey.class));
        pArq.setSdkReferenceNumber(authenticationRequestParameters.f27173e);
        pArq.setSdkTransID(authenticationRequestParameters.f27170a);
        pArq.setDeviceChannel("01");
        DeviceRenderOptions deviceRenderOptions = new DeviceRenderOptions();
        deviceRenderOptions.setSdkInterface("03");
        deviceRenderOptions.setSdkUiType(Arrays.asList(APIConstants.WIBMO_SDK_MAX_TIMEOUT, "01", "02", "03", "04"));
        pArq.setDeviceRenderOptions(deviceRenderOptions);
        pArq.setTransType("01");
        return pArq;
    }

    public static void z(Key key) throws InvalidKeyException {
        if (key == null) {
            throw new InvalidKeyException("The key must not be null.");
        }
    }

    public abstract com.google.common.util.concurrent.j C(Uri uri);

    public abstract com.google.common.util.concurrent.j s();
}
