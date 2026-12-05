package com.airbnb.lottie.network;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.IntentSender;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.n0;
import androidx.appcompat.app.x;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.y0;
import androidx.camera.core.impl.z0;
import androidx.compose.foundation.gestures.n1;
import androidx.core.view.f1;
import androidx.core.view.m0;
import androidx.core.view.x0;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.q;
import com.airbnb.lottie.c0;
import com.google.android.gms.cloudmessaging.n;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.util.Constants;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.g3;
import com.swiggy.android.dw.schema.properties.h3;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.w3;
import com.swiggy.android.dw.schema.properties.x3;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import com.wibmo.threeds2.sdk.ui.r;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.CommonTextView;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.state.Spacing;
import in.swiggy.android.dls.titleBar.state.i;
import in.swiggy.android.dls.titleBar.state.o;
import in.swiggy.android.dls.titleBar.state.p;
import in.swiggy.android.dls.titleBar.state.s;
import in.swiggy.android.feature.collection.v;
import in.swiggy.android.menupage.databinding.h0;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.grid.dish.first.compose.factory.j;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.m;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.z;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.r0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.ranges.IntRange;
import kotlin.reflect.l;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.h1;
import kotlinx.serialization.internal.i1;
import kotlinx.serialization.internal.p0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements androidx.appcompat.view.a, z0, coil3.target.a, com.google.android.gms.tasks.c, OnCompleteListener, com.swiggy.android.dw.schema.mutator.a, rx.e, in.swiggy.android.dls.imageloading.f, com.google.android.gms.tasks.e, in.swiggy.android.view.overscroll.base.c, i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14456a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14457c;

    public f(LinkedHashMap linkedHashMap) {
        int i2 = 26;
        this.f14456a = 26;
        this.b = new LinkedHashMap();
        new HashMap();
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iA = o0.a(b0.q(setEntrySet, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            IntRange intRange = (IntRange) entry.getValue();
            linkedHashMap2.put(new in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e(intRange.f87487a, intRange.b), str);
        }
        for (Pair pair : CollectionsKt.s0(new in.swiggy.android.feature.address.a(i2), r0.u(linkedHashMap2))) {
            in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e eVar = (in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e) pair.f87263a;
            ((LinkedHashMap) this.b).put(new in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e(eVar.f84769a, eVar.b), (String) pair.b);
        }
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.b;
        ArrayList arrayList = new ArrayList(linkedHashMap3.size());
        for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
            in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e eVar2 = (in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e) entry2.getKey();
            arrayList.add(new in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.d((String) entry2.getValue(), new IntRange(eVar2.f84769a, eVar2.b, 1)));
        }
        this.f14457c = arrayList;
    }

    public static void E(f fVar, UUID uuid, Function1 function1, Function1 function2) {
        ((q) fVar.f14457c).f(uuid).observe((FragmentActivity) fVar.b, new in.swiggy.android.imOverlay.ui.c(17, new j(function1, function2, fVar, uuid, 9)));
    }

    public static in.swiggy.android.dls.titleBar.state.d l(in.swiggy.android.feature.collection.titleBar.a aVar, Function0 function0, String str) {
        return new in.swiggy.android.dls.titleBar.state.d(new in.swiggy.android.dls.titleBar.state.j(new i(Icon.GENERIC_SEARCH_20_DP, aVar.f48199a), aVar.b, function0, str, 414));
    }

    public static p m(in.swiggy.android.feature.collection.titleBar.a aVar, v vVar, String str) {
        return new p(new in.swiggy.android.dls.titleBar.state.j(new i(Icon.GENERIC_NAV_ARROW_BACK_20_DP, aVar.f48199a), aVar.b, vVar, str, 414));
    }

    public static ContentValues r(long j2, long j3, String str, String str2) {
        str.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put(FirebaseAnalytics.Param.CAMPAIGN_ID, str);
        contentValues.put("ttl", Long.valueOf(j2));
        contentValues.put("notification_id", str2);
        contentValues.put("sent_time", Long.valueOf(j3));
        return contentValues;
    }

    public Bundle A(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    bundle.putString(next, (String) obj);
                } else if (obj instanceof Integer) {
                    bundle.putInt(next, ((Number) obj).intValue());
                } else if (obj instanceof Boolean) {
                    bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Double) {
                    bundle.putDouble(next, ((Number) obj).doubleValue());
                } else if (obj instanceof Float) {
                    bundle.putFloat(next, ((Number) obj).floatValue());
                } else if (obj instanceof Long) {
                    bundle.putLong(next, ((Number) obj).longValue());
                } else if (obj instanceof JSONObject) {
                    A((JSONObject) obj);
                }
            }
            return bundle;
        } catch (JSONException e2) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, e2, null, new com.moengage.pushbase.internal.repository.local.a(this, 18), 4);
            return bundle;
        }
    }

    public Bundle B(Cursor cursor) {
        try {
            int columnIndex = cursor.getColumnIndex("campaign_payload");
            if (columnIndex != -1) {
                Context context = (Context) this.b;
                t tVar = (t) this.f14457c;
                String string = cursor.getString(columnIndex);
                string.getClass();
                com.facebook.appevents.cloudbridge.c.k(context, tVar, string);
                return A(new JSONObject(string));
            }
        } catch (Exception e2) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, e2, null, new com.moengage.pushbase.internal.repository.local.b(this, 0), 4);
        }
        return null;
    }

    public com.moengage.pushbase.model.d C(Cursor cursor) {
        t tVar = (t) this.f14457c;
        try {
            int columnIndex = cursor.getColumnIndex("campaign_payload");
            if (columnIndex != -1) {
                Context context = (Context) this.b;
                String string = cursor.getString(columnIndex);
                string.getClass();
                com.facebook.appevents.cloudbridge.c.k(context, tVar, string);
                return new com.moengage.pushbase.internal.d(tVar, 1).i(A(new JSONObject(string)));
            }
        } catch (Exception e2) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, e2, null, new com.moengage.pushbase.internal.repository.local.b(this, 1), 4);
        }
        return null;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f14456a) {
            case 18:
                ((ShapeableImageView) this.b).setImageDrawable((Drawable) this.f14457c);
                break;
            default:
                RestaurantListItem restaurantListItem = (RestaurantListItem) this.b;
                restaurantListItem.getStoreLogo().setVisibility(8);
                restaurantListItem.L((in.swiggy.dls.componentkit.restaurantlist.datamodels.b0) this.f14457c);
                break;
        }
    }

    @Override // kotlinx.serialization.internal.i1
    public Object a(kotlin.reflect.c cVar, ArrayList arrayList) {
        Object failure;
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f14457c;
        Class clsU = com.facebook.appevents.internal.e.u(cVar);
        Object h1Var = concurrentHashMap.get(clsU);
        if (h1Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsU, (h1Var = new h1()))) != null) {
            h1Var = objPutIfAbsent;
        }
        h1 h1Var2 = (h1) h1Var;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new p0((l) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = h1Var2.f88529a;
        Object obj = concurrentHashMap2.get(arrayList2);
        if (obj == null) {
            try {
                k kVar = Result.b;
                failure = (KSerializer) ((Function2) this.b).invoke(cVar, arrayList);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Result result = new Result(failure);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, result);
            obj = objPutIfAbsent2 == null ? result : objPutIfAbsent2;
        }
        return ((Result) obj).f87264a;
    }

    @Override // androidx.camera.core.impl.z0
    public void b(Executor executor, y0 y0Var) {
        synchronized (((HashMap) this.f14457c)) {
            t0 t0Var = (t0) ((HashMap) this.f14457c).get(y0Var);
            if (t0Var != null) {
                t0Var.f1536a.set(false);
            }
            t0 t0Var2 = new t0(executor, (androidx.camera.view.c) y0Var);
            ((HashMap) this.f14457c).put(y0Var, t0Var2);
            in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.camera.camera2.internal.compat.g(2, this, t0Var, t0Var2));
        }
    }

    @Override // in.swiggy.android.view.overscroll.base.c
    public boolean c() {
        return false;
    }

    @Override // rx.e
    public void d() throws JSONException {
        com.wibmo.threeds2.sdk.ui.q qVar;
        n1 n1Var = (n1) this.f14457c;
        ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) n1Var.b;
        if (!challengeNativeActivity.Y1.booleanValue() || (qVar = challengeNativeActivity.q) == null || !qVar.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
            r rVar = challengeNativeActivity.p;
            if (rVar != null && rVar.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
            }
        } else {
            com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
        }
        com.google.net.cronet.okhttptransport.b.f(challengeNativeActivity, challengeNativeActivity.X1.f27187c, "onSubmitButton", "sdk_challenge_timeout_error_errorMessage: " + ((String) this.b), "error", "medium", com.google.net.cronet.okhttptransport.b.d(n1Var.f3402a));
        com.wibmo.threeds2.sdk.ui.a.w.f27232g.X();
        challengeNativeActivity.finish();
    }

    @Override // androidx.camera.core.impl.z0
    public void e(y0 y0Var) {
        synchronized (((HashMap) this.f14457c)) {
            try {
                t0 t0Var = (t0) ((HashMap) this.f14457c).remove(y0Var);
                if (t0Var != null) {
                    t0Var.f1536a.set(false);
                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(14, this, t0Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // coil3.target.a
    public void f(coil3.j jVar) {
        androidx.compose.ui.graphics.painter.c cVarM;
        coil3.request.f fVar = (coil3.request.f) this.b;
        coil3.compose.i iVar = (coil3.compose.i) this.f14457c;
        androidx.compose.ui.graphics.painter.c cVarM2 = jVar != null ? in.swiggy.android.instamart_widgets.di.b.m(jVar, fVar.f13807a, iVar.p) : null;
        if (cVarM2 == null && ((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.compose.k.b)).booleanValue() && (cVarM = iVar.m()) != null) {
            cVarM2 = cVarM;
        }
        coil3.compose.i.l(iVar, new coil3.compose.f(cVarM2));
    }

    @Override // androidx.appcompat.view.a
    public void g(androidx.appcompat.view.b bVar) {
        ((androidx.appcompat.view.a) this.b).g(bVar);
        n0 n0Var = (n0) this.f14457c;
        if (n0Var.w != null) {
            n0Var.f287l.getDecorView().removeCallbacks(n0Var.x);
        }
        if (n0Var.v != null) {
            f1 f1Var = n0Var.y;
            if (f1Var != null) {
                f1Var.b();
            }
            f1 f1VarC = x0.c(n0Var.v);
            f1VarC.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            n0Var.y = f1VarC;
            f1VarC.e(new x(this, 2));
        }
        n0Var.n.onSupportActionModeFinished(n0Var.u);
        n0Var.u = null;
        ViewGroup viewGroup = n0Var.A;
        WeakHashMap weakHashMap = x0.f10008a;
        m0.c(viewGroup);
        n0Var.I();
    }

    @Override // in.swiggy.android.view.overscroll.base.c
    public boolean h(MotionEvent motionEvent) {
        in.swiggy.android.view.overscroll.horizontal.a aVar = (in.swiggy.android.view.overscroll.horizontal.a) this.b;
        com.robinhood.ticker.c cVar = aVar.f68286d;
        in.swiggy.android.view.overscroll.base.b bVar = aVar.f68284a;
        com.google.net.cronet.okhttptransport.b bVar2 = aVar.b;
        RecyclerView recyclerView = (RecyclerView) bVar2.f23455a;
        in.swiggy.android.view.overscroll.horizontal.b bVar3 = (in.swiggy.android.view.overscroll.horizontal.b) this.f14457c;
        if (!bVar3.a(recyclerView, motionEvent) || ((!((in.swiggy.android.view.overscroll.recycler.a) bVar2.b).i() || !bVar3.f68297c) && (!((in.swiggy.android.view.overscroll.recycler.a) bVar2.b).m() || bVar3.f68297c))) {
            return false;
        }
        bVar.f68282a = motionEvent.getPointerId(0);
        bVar.b = bVar3.f68296a;
        bVar.f68283c = bVar3.f68297c;
        in.swiggy.android.view.overscroll.base.c cVar2 = aVar.f68288f;
        aVar.f68288f = cVar;
        cVar.getClass();
        cVar2.getClass();
        cVar.h(motionEvent);
        return true;
    }

    @Override // androidx.appcompat.view.a
    public boolean i(androidx.appcompat.view.b bVar, Menu menu) {
        return ((androidx.appcompat.view.a) this.b).i(bVar, menu);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        m mVar;
        switch (this.f14456a) {
            case 18:
                break;
            default:
                RestaurantListItem restaurantListItem = (RestaurantListItem) this.b;
                AppCompatImageView storeLogo = restaurantListItem.getStoreLogo();
                in.swiggy.dls.componentkit.restaurantlist.datamodels.b0 b0Var = (in.swiggy.dls.componentkit.restaurantlist.datamodels.b0) this.f14457c;
                storeLogo.setVisibility(((b0Var instanceof z) || (mVar = restaurantListItem.b) == null || mVar.D) ? 8 : 0);
                restaurantListItem.L(b0Var);
                break;
        }
    }

    @Override // androidx.appcompat.view.a
    public boolean k(androidx.appcompat.view.b bVar, MenuItem menuItem) {
        return ((androidx.appcompat.view.a) this.b).k(bVar, menuItem);
    }

    public in.swiggy.android.dls.titleBar.state.t n(in.swiggy.android.feature.collection.titleBar.models.e eVar, v vVar, Function0 function0, String str, String str2, in.swiggy.android.discovery.services.b0 b0Var) {
        in.swiggy.android.dls.titleBar.state.r rVar;
        in.swiggy.android.dls.titleBar.state.r rVar2;
        in.swiggy.android.feature.collection.titleBar.a aVar = (in.swiggy.android.feature.collection.titleBar.a) this.b;
        in.swiggy.android.feature.collection.titleBar.a aVar2 = (in.swiggy.android.feature.collection.titleBar.a) this.f14457c;
        eVar.getClass();
        str.getClass();
        str2.getClass();
        boolean z = eVar instanceof in.swiggy.android.feature.collection.titleBar.models.c;
        in.swiggy.android.dls.titleBar.state.b bVar = in.swiggy.android.dls.titleBar.state.b.b;
        in.swiggy.android.discovery.b bVarL = in.swiggy.android.dls.titleBar.state.c.b;
        if (z) {
            in.swiggy.android.dls.titleBar.state.g gVar = new in.swiggy.android.dls.titleBar.state.g(m(aVar2, vVar, str), bVarL);
            ThemeType themeType = ((in.swiggy.android.feature.collection.titleBar.models.c) eVar).f48232a.f48228e;
            Spacing spacing = Spacing.SMALL;
            return new in.swiggy.android.dls.titleBar.state.t((in.swiggy.android.dls.titleBar.state.r) null, (in.swiggy.android.dls.titleBar.state.r) null, gVar, bVar, themeType, new in.swiggy.android.dls.titleBar.state.k(spacing, spacing), b0Var, 35);
        }
        if (!(eVar instanceof in.swiggy.android.feature.collection.titleBar.models.d)) {
            if (eVar instanceof in.swiggy.android.feature.collection.titleBar.models.b) {
                in.swiggy.android.feature.collection.titleBar.models.a aVar3 = ((in.swiggy.android.feature.collection.titleBar.models.b) eVar).f48231a;
                return new in.swiggy.android.dls.titleBar.state.t((in.swiggy.android.dls.titleBar.state.r) null, (in.swiggy.android.dls.titleBar.state.r) null, new in.swiggy.android.dls.titleBar.state.g(aVar3.f48229f ? in.swiggy.android.dls.titleBar.state.q.f45310a : m(aVar2, vVar, str), bVarL), bVar, aVar3.f48227d, (in.swiggy.android.dls.titleBar.state.k) null, b0Var, 99);
            }
            androidx.work.impl.model.p.j();
            return null;
        }
        in.swiggy.android.feature.collection.titleBar.models.d dVar = (in.swiggy.android.feature.collection.titleBar.models.d) eVar;
        in.swiggy.android.feature.collection.titleBar.models.a aVar4 = dVar.f48233a;
        int i2 = in.swiggy.android.feature.collection.titleBar.b.f48200a[dVar.b.ordinal()];
        if (i2 == 1) {
            p pVarM = m(aVar2, vVar, str);
            if (aVar4.f48226c) {
                bVarL = l(aVar2, function0, str2);
            }
            in.swiggy.android.dls.titleBar.state.g gVar2 = new in.swiggy.android.dls.titleBar.state.g(pVarM, bVarL);
            ThemeType themeType2 = aVar4.f48227d;
            Spacing spacing2 = Spacing.SMALL;
            return new in.swiggy.android.dls.titleBar.state.t((in.swiggy.android.dls.titleBar.state.r) null, (in.swiggy.android.dls.titleBar.state.r) null, gVar2, bVar, themeType2, new in.swiggy.android.dls.titleBar.state.k(spacing2, spacing2), b0Var, 35);
        }
        if (i2 != 2) {
            androidx.work.impl.model.p.j();
            return null;
        }
        TextColor textColor = TextColor.COLOR_BACKGROUND_PRIMARY;
        in.swiggy.android.dls.titleBar.state.a aVar5 = new in.swiggy.android.dls.titleBar.state.a(textColor, new o(false));
        String str3 = aVar4.f48225a;
        int i3 = 440;
        if (str3 == null || StringsKt.T(str3)) {
            rVar = null;
            rVar2 = null;
        } else {
            rVar = null;
            rVar2 = new in.swiggy.android.dls.titleBar.state.r(str3, new s(TextStyleV2.BODY1_NEUTRAL_BOLD), TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, i3);
        }
        String str4 = aVar4.b;
        in.swiggy.android.dls.titleBar.state.r rVar3 = (str4 == null || StringsKt.T(str4)) ? rVar : new in.swiggy.android.dls.titleBar.state.r(str4, new s(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM), TextColor.TEXT_COLOR_LOW_EMPHASIS, i3);
        p pVarM2 = m(aVar, vVar, str);
        if (aVar4.f48226c) {
            bVarL = l(aVar, function0, str2);
        }
        in.swiggy.android.dls.titleBar.state.g gVar3 = new in.swiggy.android.dls.titleBar.state.g(pVarM2, bVarL);
        in.swiggy.android.dls.titleBar.state.a aVar6 = dVar.f48234c ? new in.swiggy.android.dls.titleBar.state.a(textColor, new o(true)) : aVar5;
        in.swiggy.android.dls.titleBar.state.r rVar4 = rVar2;
        ThemeType themeType3 = aVar4.f48228e;
        Spacing spacing3 = Spacing.X_SMALL;
        return new in.swiggy.android.dls.titleBar.state.t(rVar4, rVar3, gVar3, aVar6, themeType3, new in.swiggy.android.dls.titleBar.state.k(spacing3, spacing3), b0Var, 32);
    }

    @Override // androidx.appcompat.view.a
    public boolean o(androidx.appcompat.view.b bVar, Menu menu) {
        ViewGroup viewGroup = ((n0) this.f14457c).A;
        WeakHashMap weakHashMap = x0.f10008a;
        m0.c(viewGroup);
        return ((androidx.appcompat.view.a) this.b).o(bVar, menu);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        com.google.android.play.core.appupdate.internal.q qVar = (com.google.android.play.core.appupdate.internal.q) this.b;
        com.google.android.gms.tasks.i iVar = (com.google.android.gms.tasks.i) this.f14457c;
        synchronized (qVar.f22653f) {
            qVar.f22652e.remove(iVar);
        }
    }

    @Override // rx.e
    public void onError(Throwable th) throws JSONException {
        com.wibmo.threeds2.sdk.ui.q qVar;
        n1 n1Var = (n1) this.f14457c;
        ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) n1Var.b;
        if (!challengeNativeActivity.Y1.booleanValue() || (qVar = challengeNativeActivity.q) == null || !qVar.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
            r rVar = challengeNativeActivity.p;
            if (rVar != null && rVar.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
            }
        } else {
            com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
        }
        com.google.net.cronet.okhttptransport.b.f(challengeNativeActivity, challengeNativeActivity.X1.f27187c, "onSubmitButton", "sdk_challenge_timeout_error_errorMessage: " + ((String) this.b), "error", "medium", com.google.net.cronet.okhttptransport.b.d(n1Var.f3402a));
        com.wibmo.threeds2.sdk.ui.a.w.f27232g.X();
        challengeNativeActivity.finish();
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        in.swiggy.android.swiggylynx.plugin.addressplugin.d dVar = (in.swiggy.android.swiggylynx.plugin.addressplugin.d) this.b;
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.f14457c;
        if (!(exc instanceof ResolvableApiException)) {
            if (mVar.x()) {
                k kVar = Result.b;
                mVar.resumeWith(Boolean.FALSE);
            }
            dVar.f64982l = null;
            return;
        }
        try {
            ((ResolvableApiException) exc).f20577a.x1(dVar.b);
        } catch (IntentSender.SendIntentException unused) {
            if (mVar.x()) {
                k kVar2 = Result.b;
                mVar.resumeWith(Boolean.FALSE);
            }
            dVar.f64982l = null;
        }
    }

    public ICartService p(Restaurant restaurant) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.b;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str);
    }

    public boolean q() {
        return androidx.core.app.d.y((Activity) this.b, "android.permission.RECORD_AUDIO");
    }

    public ContentValues s(com.moengage.pushbase.internal.model.d dVar) {
        ContentValues contentValues = new ContentValues();
        long j2 = dVar.f24699a;
        if (j2 != -1) {
            contentValues.put("_id", Long.valueOf(j2));
        }
        Context context = (Context) this.b;
        t tVar = (t) this.f14457c;
        String str = dVar.f24701d;
        com.facebook.appevents.cloudbridge.c.l(context, tVar, str);
        contentValues.put("campaign_payload", str);
        contentValues.put("expiry_time", Long.valueOf(dVar.f24700c));
        contentValues.put(FirebaseAnalytics.Param.CAMPAIGN_ID, dVar.b);
        return contentValues;
    }

    public com.moengage.pushbase.internal.model.d t(Cursor cursor) {
        t tVar = (t) this.f14457c;
        try {
            long j2 = cursor.getLong(0);
            String string = cursor.getString(1);
            string.getClass();
            long j3 = cursor.getLong(3);
            Context context = (Context) this.b;
            String string2 = cursor.getString(2);
            string2.getClass();
            com.facebook.appevents.cloudbridge.c.k(context, tVar, string2);
            return new com.moengage.pushbase.internal.model.d(j2, j3, string, string2);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(this, 17), 4);
            return null;
        }
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        Bundle bundle;
        com.google.android.gms.cloudmessaging.a aVar = (com.google.android.gms.cloudmessaging.a) this.b;
        Bundle bundle2 = (Bundle) this.f14457c;
        aVar.getClass();
        return (task.r() && (bundle = (Bundle) task.n()) != null && bundle.containsKey("google.messenger")) ? aVar.a(bundle2).t(com.google.android.gms.cloudmessaging.f.f20539c, n.f20563a) : task;
    }

    public String toString() {
        switch (this.f14456a) {
            case 8:
                String str = (String) this.b;
                String str2 = (String) this.f14457c;
                StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(2, str), str2));
                sb.append(str);
                sb.append(", ");
                sb.append(str2);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public c0 u(Context context, String str, InputStream inputStream, String str2, String str3) {
        c0 c0VarL;
        FileExtension fileExtension;
        d dVar = (d) this.b;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            com.airbnb.lottie.utils.d.a();
            FileExtension fileExtension2 = FileExtension.ZIP;
            c0VarL = (str3 == null || dVar == null) ? com.airbnb.lottie.n.l(context, new ZipInputStream(inputStream), null) : com.airbnb.lottie.n.l(context, new ZipInputStream(new FileInputStream(dVar.E(str, inputStream, fileExtension2))), str);
            fileExtension = fileExtension2;
        } else if (str2.contains(Constants.Network.ContentType.GZIP) || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            com.airbnb.lottie.utils.d.a();
            fileExtension = FileExtension.GZIP;
            if (str3 == null || dVar == null) {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
                HashMap map = com.airbnb.lottie.n.f14451a;
                c0VarL = com.airbnb.lottie.n.g(com.facebook.internal.x.G0(gZIPInputStream), null);
            } else {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new FileInputStream(dVar.E(str, inputStream, fileExtension)));
                HashMap map2 = com.airbnb.lottie.n.f14451a;
                c0VarL = com.airbnb.lottie.n.g(com.facebook.internal.x.G0(gZIPInputStream2), str);
            }
        } else {
            com.airbnb.lottie.utils.d.a();
            fileExtension = FileExtension.JSON;
            if (str3 == null || dVar == null) {
                HashMap map3 = com.airbnb.lottie.n.f14451a;
                c0VarL = com.airbnb.lottie.n.g(com.facebook.internal.x.G0(inputStream), null);
            } else {
                FileInputStream fileInputStream = new FileInputStream(dVar.E(str, inputStream, fileExtension).getAbsolutePath());
                HashMap map4 = com.airbnb.lottie.n.f14451a;
                c0VarL = com.airbnb.lottie.n.g(com.facebook.internal.x.G0(fileInputStream), str);
            }
        }
        if (str3 != null && c0VarL.f14140a != null && dVar != null) {
            File file = new File(dVar.x(), d.p(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            com.airbnb.lottie.utils.d.a();
            if (!zRenameTo) {
                com.airbnb.lottie.utils.d.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + CLConstants.DOT_SALT_DELIMETER);
            }
        }
        return c0VarL;
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        com.swiggy.android.dw.schema.model.v2.b0 b0Var = (com.swiggy.android.dw.schema.model.v2.b0) this.b;
        com.swiggy.android.dw.schema.model.v2.b0 b0Var2 = (com.swiggy.android.dw.schema.model.v2.b0) this.f14457c;
        if (b0Var2 == null) {
            return b0Var;
        }
        String str = b0Var2.b;
        k1 k1Var = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        w3 w3Var = w3.INSTANCE;
        k3.Companion.getClass();
        g3 g3Var = new g3("#000000");
        new com.swiggy.android.dw.schema.model.v2.b0(str, k1Var, w3Var, 0, g3Var);
        return com.swiggy.android.dw.schema.model.v2.b0.c(b0Var, null, in.swiggy.android.widget.multisizemxn.item.n.u(b0Var.f26004c, b0Var2.f26004c, k1Var), (x3) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(b0Var.f26005d, b0Var2.f26005d, w3Var), ((k3) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new k3(b0Var.f26006e), new k3(b0Var2.f26006e), new k3(0))).f26208a, (h3) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(b0Var.f26007f, b0Var2.f26007f, g3Var), 1);
    }

    public File w() {
        if (((File) this.b) == null) {
            this.b = new File(((Context) this.f14457c).getCacheDir(), "volley");
        }
        return (File) this.b;
    }

    public void x(in.swiggy.android.view.overscroll.base.c cVar) {
        cVar.getClass();
    }

    public void y(in.swiggy.android.menupage.viewmodel.s sVar, in.swiggy.android.menupage.viewmodel.v vVar) {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        int i2;
        vVar.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) ((WeakReference) this.b).get();
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null || (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MenuFragmentViewModel")) == null || !(fragmentFindFragmentByTag instanceof MenuFragmentV4)) {
            return;
        }
        FrameLayout frameLayout = ((h0) ((MenuFragmentV4) fragmentFindFragmentByTag).t1()).B;
        frameLayout.getClass();
        if (frameLayout.getChildCount() != 0) {
            return;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f14457c)).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(new androidx.appcompat.view.d(frameLayout.getContext(), i2));
        int i3 = in.swiggy.android.menupage.databinding.n0.K;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        in.swiggy.android.menupage.databinding.n0 n0Var = (in.swiggy.android.menupage.databinding.n0) androidx.databinding.z.s(layoutInflaterFrom, in.swiggy.android.menupage.j.menu_search_layout_v4, frameLayout, false, null);
        n0Var.Z(sVar);
        n0Var.a0(vVar);
        frameLayout.addView(n0Var.f10142e);
    }

    public boolean z() {
        return androidx.compose.ui.graphics.b.a((Activity) this.b, "android.permission.RECORD_AUDIO") == 0;
    }

    private final void D() {
    }

    @Override // rx.e
    public void onNext(Object obj) {
    }

    public /* synthetic */ f(Object obj, Object obj2, boolean z, int i2) {
        this.f14456a = i2;
        this.f14457c = obj;
        this.b = obj2;
    }

    public /* synthetic */ f(int i2, Object obj, Object obj2) {
        this.f14456a = i2;
        this.b = obj;
        this.f14457c = obj2;
    }

    public f(com.swiggy.android.dw.schema.model.v2.b0 b0Var, com.swiggy.android.dw.schema.model.v2.b0 b0Var2) {
        this.f14456a = 13;
        b0Var.getClass();
        this.b = b0Var;
        this.f14457c = b0Var2;
    }

    public f(FragmentActivity fragmentActivity) {
        this.f14456a = 24;
        this.b = fragmentActivity;
        q qVarE = q.e(fragmentActivity);
        qVarE.getClass();
        this.f14457c = qVarE;
    }

    public f(ICartServiceProvider iCartServiceProvider, in.swiggy.android.listingkit.interfaces.x xVar) {
        this.f14456a = 23;
        iCartServiceProvider.getClass();
        xVar.getClass();
        this.b = iCartServiceProvider;
        this.f14457c = xVar;
    }

    public f(Activity activity, Function1 function1) {
        this.f14456a = 16;
        activity.getClass();
        this.b = activity;
        this.f14457c = function1;
    }

    public f(in.swiggy.android.view.overscroll.horizontal.a aVar) {
        this.f14456a = 22;
        this.b = aVar;
        this.f14457c = aVar.a();
    }

    public f(int i2) {
        this.f14456a = i2;
        switch (i2) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                IconColor iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                this.b = new in.swiggy.android.feature.collection.titleBar.a(iconColor, in.swiggy.android.dls.titleBar.state.f.b);
                this.f14457c = new in.swiggy.android.feature.collection.titleBar.a(iconColor, new in.swiggy.android.dls.titleBar.state.e(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE));
                break;
            case 28:
                break;
            default:
                this.b = new MutableLiveData();
                this.f14457c = new HashMap();
                break;
        }
    }

    public f(Context context, t tVar) {
        this.f14456a = 12;
        context.getClass();
        tVar.getClass();
        this.b = context;
        this.f14457c = tVar;
    }

    public f(Context context, int i2) {
        this.f14456a = i2;
        switch (i2) {
            case 11:
                this.b = new ArrayList();
                this.f14457c = context.getApplicationContext();
                break;
            case 14:
                context.getClass();
                this.b = context;
                this.f14457c = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 11));
                break;
            default:
                this.f14457c = context;
                this.b = null;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(Activity activity, in.swiggy.android.permission.d dVar) {
        this(activity, new androidx.navigation.p0(17, activity, dVar));
        this.f14456a = 16;
        activity.getClass();
        dVar.getClass();
    }

    public f(CommonTextView commonTextView) {
        this.f14456a = 4;
        this.b = commonTextView;
        this.f14457c = new androidx.emoji.widget.b(commonTextView);
    }

    public f(Function2 function2) {
        this.f14456a = 27;
        this.b = function2;
        this.f14457c = new ConcurrentHashMap();
    }
}
