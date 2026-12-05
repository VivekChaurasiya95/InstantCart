package in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.c0;
import androidx.compose.animation.core.g0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.l;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.i0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.f;
import androidx.constraintlayout.core.widgets.j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.work.impl.model.p;
import com.amazon.identity.auth.device.authorization.m;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.internal.e;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.play.core.splitcompat.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.moengage.core.internal.data.reports.q;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.model.d;
import com.moengage.richnotification.internal.h;
import com.moengage.richnotification.internal.i;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.w2;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.home.protobuf.Dimension$RelativeDimensionReference;
import com.swiggy.gandalf.home.protobuf.Dimension$Type;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.composer.feature.addressHalfCard.util.AddressHalfcardHelper$TextType;
import in.swiggy.android.contextualtriggerkit.models.TriggerReason;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.icon.compose.b;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imCart.shipment.ServiceabilityStatus;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageFailureReason;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageSource;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageStatus;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.view.SearchRecyclerView;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static m f79013a;
    public static long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b f79014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f79015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f79016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f79017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f79018g;

    public static final x2 A(x2 x2Var, x2 x2Var2, x2 x2Var3) {
        String str = "";
        Map map = null;
        if ((x2Var instanceof t2) && (x2Var2 instanceof t2)) {
            t2 t2Var = new t2(30, str, map);
            t2 t2Var2 = (t2) x2Var;
            t2 t2Var3 = (t2) x2Var2;
            String str2 = (String) B(t2Var2.b, t2Var3.b, "");
            Float f2 = (Float) B(t2Var2.f26258c, t2Var3.f26258c, null);
            Float f3 = (Float) B(t2Var2.f26259d, t2Var3.f26259d, null);
            boolean zBooleanValue = ((Boolean) B(Boolean.valueOf(t2Var2.f26260e), Boolean.valueOf(t2Var3.f26260e), true)).booleanValue();
            Map map2 = (Map) B(t2Var2.f26261f, t2Var3.f26261f, t2Var.f26261f);
            str2.getClass();
            return new t2(str2, f2, f3, zBooleanValue, map2);
        }
        boolean z = x2Var instanceof w2;
        if (z && (x2Var2 instanceof w2)) {
            new w2(EmptyList.f87280a);
            w2 w2Var = (w2) x2Var;
            w2 w2Var2 = (w2) x2Var2;
            return w2.a(w2Var, CollectionsKt.j0(w2Var2.b, w2Var.b), (String) B(w2Var.f26278c, w2Var2.f26278c, ""), (Float) B(w2Var.f26279d, w2Var2.f26279d, null), (Float) B(w2Var.f26280e, w2Var2.f26280e, null), ((Boolean) B(Boolean.valueOf(w2Var.f26281f), Boolean.valueOf(w2Var2.f26281f), true)).booleanValue(), (Map) B(w2Var.f26283h, w2Var2.f26283h, null), 32);
        }
        if (!z || !(x2Var2 instanceof t2)) {
            return (x2) B(x2Var, x2Var2, x2Var3);
        }
        new w2(EmptyList.f87280a);
        w2 w2Var3 = (w2) x2Var;
        t2 t2Var4 = (t2) x2Var2;
        return w2.a(w2Var3, CollectionsKt.k0(t2Var4.b, w2Var3.b), null, (Float) B(w2Var3.f26279d, t2Var4.f26258c, null), (Float) B(w2Var3.f26280e, t2Var4.f26259d, null), ((Boolean) B(Boolean.valueOf(w2Var3.f26281f), Boolean.valueOf(t2Var4.f26260e), true)).booleanValue(), (Map) B(w2Var3.f26283h, t2Var4.f26261f, null), 34);
    }

    public static final Object B(Object obj, Object obj2, Object obj3) {
        return Intrinsics.e(obj2, obj3) ? obj : obj2;
    }

    public static TextColor C(in.swiggy.android.composer.feature.addressHalfCard.data.a aVar, AddressHalfcardHelper$TextType addressHalfcardHelper$TextType) {
        aVar.getClass();
        addressHalfcardHelper$TextType.getClass();
        if (!aVar.f37794d) {
            return TextColor.TEXT_COLOR_DISABLED;
        }
        int i2 = in.swiggy.android.composer.feature.addressHalfCard.util.a.f37802a[addressHalfcardHelper$TextType.ordinal()];
        if (i2 == 1) {
            return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (i2 == 2) {
            return TextColor.TEXT_COLOR_MED_EMPHASIS;
        }
        if (i2 == 3) {
            return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        p.j();
        return null;
    }

    public static final void D(Context context, t tVar) {
        context.getClass();
        try {
            i(context, tVar);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new i(3), 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[RETURN] */
    public static final boolean E(c cVar) {
        for (Object obj : (Set) cVar.b) {
            Locale locale = Locale.ROOT;
            String upperCase = ((String) obj).toUpperCase(locale);
            upperCase.getClass();
            e.n();
            String upperCase2 = Build.MANUFACTURER.toUpperCase(locale);
            upperCase2.getClass();
            if (upperCase.equals(upperCase2)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    public static final boolean F(d dVar, t tVar) {
        boolean z;
        String string;
        tVar.getClass();
        com.google.android.exoplayer2.text.cea.i iVar = new com.google.android.exoplayer2.text.cea.i(tVar.a());
        com.moengage.pushbase.model.a aVar = dVar.f24762j;
        Bundle bundle = (Bundle) dVar.f24754c;
        if (aVar.f24725d) {
            String string2 = null;
            try {
                String string3 = bundle.getString("moeFeatures");
                if (string3 != null) {
                    JSONObject jSONObject = new JSONObject(string3).getJSONObject("richPush");
                    string = !jSONObject.has("collapsed") ? null : jSONObject.getJSONObject("collapsed").getString("type");
                }
            } catch (Throwable th) {
                g.a((g) iVar.b, 1, th, null, new com.moengage.pushbase.internal.repository.local.a(iVar, 25), 4);
            }
            try {
                String string4 = bundle.getString("moeFeatures");
                if (string4 != null) {
                    JSONObject jSONObject2 = new JSONObject(string4).getJSONObject("richPush");
                    if (jSONObject2.has("expanded")) {
                        string2 = jSONObject2.getJSONObject("expanded").getString("type");
                    }
                }
            } catch (Throwable th2) {
                g.a((g) iVar.b, 1, th2, null, new com.moengage.pushbase.internal.repository.local.a(iVar, 24), 4);
            }
            if (((string == null || StringsKt.T(string)) && (string2 == null || StringsKt.T(string2))) || !(((string2 == null || StringsKt.T(string2)) && CollectionsKt.N(h.f24812a, string)) || (((string == null || StringsKt.T(string)) && CollectionsKt.N(h.b, string2)) || CollectionsKt.N(h.f24812a, string) || CollectionsKt.N(h.b, string2)))) {
                z = false;
            } else {
                if (!Intrinsics.e(string, "timer") && !Intrinsics.e(string2, "timer") && !Intrinsics.e(string, "timerWithProgressbar")) {
                    Intrinsics.e(string2, "timerWithProgressbar");
                }
                z = true;
            }
        } else {
            z = false;
        }
        g.a(tVar.a(), 0, null, null, new q(z, 5), 7);
        return z;
    }

    public static final boolean G(DoTextInfoV2 doTextInfoV2) {
        return (doTextInfoV2 == null || !doTextInfoV2.f79603d || StringsKt.T(doTextInfoV2.f79601a)) ? false : true;
    }

    public static final androidx.room.coroutines.d H(in.swiggy.android.web.intentChooser.a aVar, String str, int i2) {
        str.getClass();
        return new androidx.room.coroutines.d(aVar, str, i2);
    }

    public static final androidx.room.coroutines.d I(in.swiggy.android.web.intentChooser.a aVar) {
        return new androidx.room.coroutines.d(aVar);
    }

    public static coil.g J(Context context) {
        context.getClass();
        coil.d dVar = new coil.d(context);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new coil.decode.q());
        arrayList5.add(new in.swiggy.android.commonsui.imagedecoders.coil.avif.a(context));
        arrayList4.add(new Pair(new coil.fetch.a(9), String.class));
        arrayList4.add(new Pair(new coil.fetch.a(10), Uri.class));
        arrayList4.add(new Pair(new coil.fetch.a(7), String.class));
        arrayList4.add(new Pair(new coil.fetch.a(8), Uri.class));
        dVar.f13118d = new coil.b(coil.util.c.c(arrayList), coil.util.c.c(arrayList2), coil.util.c.c(arrayList3), coil.util.c.c(arrayList4), coil.util.c.c(arrayList5));
        return dVar.c();
    }

    public static final View K(androidx.compose.ui.node.i iVar) {
        if (!((androidx.compose.ui.p) iVar).f7911a.n) {
            androidx.compose.ui.internal.a.c("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) i0.a(k.j(iVar));
    }

    public static final void L(View view, String str, CornerRadius cornerRadius) {
        if ((str == null || str.length() == 0) && cornerRadius == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                Context context = view.getContext();
                context.getClass();
                Integer numT = T(context, str);
                gradientDrawable.setColor(numT != null ? numT.intValue() : 0);
            }
        }
        if (cornerRadius != null) {
            float f2 = view.getResources().getDisplayMetrics().density;
            gradientDrawable.setCornerRadii(new float[]{cornerRadius.getTopLeft() * f2, cornerRadius.getTopLeft() * f2, cornerRadius.getTopRight() * f2, cornerRadius.getTopRight() * f2, cornerRadius.getBottomRight() * f2, cornerRadius.getBottomRight() * f2, cornerRadius.getBottomLeft() * f2, cornerRadius.getBottomLeft() * f2});
        }
        view.setBackground(gradientDrawable);
    }

    public static final void M(SearchRecyclerView searchRecyclerView, int i2, boolean z) {
        searchRecyclerView.getClass();
        if (searchRecyclerView.getPaddingTop() == i2) {
            return;
        }
        boolean z2 = z && !searchRecyclerView.canScrollVertically(-1);
        searchRecyclerView.setPadding(searchRecyclerView.getPaddingLeft(), i2, searchRecyclerView.getPaddingRight(), searchRecyclerView.getPaddingBottom());
        if (z2) {
            d1 layoutManager = searchRecyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.t1(0, 0);
            }
        }
    }

    public static final void N(View view) {
        view.getClass();
        view.setLayerType(1, null);
    }

    /* JADX WARN: Code duplicated, block: B:192:0x034f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0387  */
    public static boolean O(f fVar, androidx.constraintlayout.core.widgets.analyzer.c cVar) {
        androidx.constraintlayout.core.widgets.analyzer.q qVar;
        androidx.constraintlayout.core.widgets.analyzer.q qVar2;
        int iC;
        int iC2;
        androidx.constraintlayout.core.widgets.analyzer.q qVar3;
        androidx.constraintlayout.core.widgets.analyzer.q qVar4;
        boolean z;
        ArrayList arrayList = fVar.u0;
        androidx.constraintlayout.core.c cVar2 = fVar.A0;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= size) {
                int i5 = 0;
                ArrayList arrayList2 = null;
                ArrayList<androidx.constraintlayout.core.widgets.k> arrayList3 = null;
                ArrayList arrayList4 = null;
                ArrayList<androidx.constraintlayout.core.widgets.k> arrayList5 = null;
                ArrayList arrayList6 = null;
                ArrayList arrayList7 = null;
                while (i5 < size) {
                    androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) arrayList.get(i5);
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar.U;
                    int i6 = i2;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[i6];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[i4];
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = eVar.U;
                    int i7 = i4;
                    if (!W(constraintWidget$DimensionBehaviour, constraintWidget$DimensionBehaviour2, constraintWidget$DimensionBehaviourArr2[i6], constraintWidget$DimensionBehaviourArr2[i7])) {
                        f.b0(eVar, cVar, fVar.P0);
                    }
                    boolean z2 = eVar instanceof j;
                    if (z2) {
                        j jVar = (j) eVar;
                        if (jVar.y0 == 0) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(jVar);
                        }
                        z = z2;
                        if (jVar.y0 == i7) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(jVar);
                        }
                    } else {
                        z = z2;
                    }
                    if (eVar instanceof androidx.constraintlayout.core.widgets.k) {
                        if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
                            androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) eVar;
                            if (aVar.Z() == 0) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(aVar);
                            }
                            if (aVar.Z() == 1) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(aVar);
                            }
                        } else {
                            androidx.constraintlayout.core.widgets.k kVar = (androidx.constraintlayout.core.widgets.k) eVar;
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(kVar);
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            arrayList5.add(kVar);
                        }
                    }
                    if (eVar.J.f9168f == null && eVar.L.f9168f == null && !z && !(eVar instanceof androidx.constraintlayout.core.widgets.a)) {
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        arrayList6.add(eVar);
                    }
                    if (eVar.K.f9168f == null && eVar.M.f9168f == null && eVar.N.f9168f == null && !z && !(eVar instanceof androidx.constraintlayout.core.widgets.a)) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        arrayList7.add(eVar);
                    }
                    i5++;
                    i2 = i6;
                    i4 = 1;
                }
                int i8 = i2;
                ArrayList<androidx.constraintlayout.core.widgets.analyzer.q> arrayList8 = new ArrayList();
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        n((j) it.next(), i8, arrayList8, null);
                    }
                }
                int i9 = i8;
                androidx.constraintlayout.core.widgets.analyzer.q qVar5 = null;
                if (arrayList3 != null) {
                    for (androidx.constraintlayout.core.widgets.k kVar2 : arrayList3) {
                        androidx.constraintlayout.core.widgets.analyzer.q qVarN = n(kVar2, i9, arrayList8, qVar5);
                        kVar2.W(i9, qVarN, arrayList8);
                        qVarN.b(arrayList8);
                        qVar5 = null;
                        i9 = 0;
                    }
                }
                HashSet hashSet = fVar.k(ConstraintAnchor$Type.LEFT).f9164a;
                if (hashSet != null) {
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        n(((androidx.constraintlayout.core.widgets.c) it2.next()).f9166d, 0, arrayList8, null);
                    }
                }
                HashSet hashSet2 = fVar.k(ConstraintAnchor$Type.RIGHT).f9164a;
                if (hashSet2 != null) {
                    Iterator it3 = hashSet2.iterator();
                    while (it3.hasNext()) {
                        n(((androidx.constraintlayout.core.widgets.c) it3.next()).f9166d, 0, arrayList8, null);
                    }
                }
                HashSet hashSet3 = fVar.k(ConstraintAnchor$Type.CENTER).f9164a;
                if (hashSet3 != null) {
                    Iterator it4 = hashSet3.iterator();
                    while (it4.hasNext()) {
                        n(((androidx.constraintlayout.core.widgets.c) it4.next()).f9166d, 0, arrayList8, null);
                    }
                }
                androidx.constraintlayout.core.widgets.analyzer.q qVar6 = null;
                if (arrayList6 != null) {
                    Iterator it5 = arrayList6.iterator();
                    while (it5.hasNext()) {
                        n((androidx.constraintlayout.core.widgets.e) it5.next(), 0, arrayList8, null);
                    }
                }
                if (arrayList4 != null) {
                    Iterator it6 = arrayList4.iterator();
                    while (it6.hasNext()) {
                        n((j) it6.next(), 1, arrayList8, null);
                    }
                }
                int i10 = 1;
                if (arrayList5 != null) {
                    for (androidx.constraintlayout.core.widgets.k kVar3 : arrayList5) {
                        androidx.constraintlayout.core.widgets.analyzer.q qVarN2 = n(kVar3, i10, arrayList8, qVar6);
                        kVar3.W(i10, qVarN2, arrayList8);
                        qVarN2.b(arrayList8);
                        qVar6 = null;
                        i10 = 1;
                    }
                }
                HashSet hashSet4 = fVar.k(ConstraintAnchor$Type.TOP).f9164a;
                if (hashSet4 != null) {
                    Iterator it7 = hashSet4.iterator();
                    while (it7.hasNext()) {
                        n(((androidx.constraintlayout.core.widgets.c) it7.next()).f9166d, 1, arrayList8, null);
                    }
                }
                HashSet hashSet5 = fVar.k(ConstraintAnchor$Type.BASELINE).f9164a;
                if (hashSet5 != null) {
                    Iterator it8 = hashSet5.iterator();
                    while (it8.hasNext()) {
                        n(((androidx.constraintlayout.core.widgets.c) it8.next()).f9166d, 1, arrayList8, null);
                    }
                }
                HashSet hashSet6 = fVar.k(ConstraintAnchor$Type.BOTTOM).f9164a;
                if (hashSet6 != null) {
                    Iterator it9 = hashSet6.iterator();
                    while (it9.hasNext()) {
                        n(((androidx.constraintlayout.core.widgets.c) it9.next()).f9166d, 1, arrayList8, null);
                    }
                }
                HashSet hashSet7 = fVar.k(ConstraintAnchor$Type.CENTER).f9164a;
                if (hashSet7 != null) {
                    Iterator it10 = hashSet7.iterator();
                    while (it10.hasNext()) {
                        n(((androidx.constraintlayout.core.widgets.c) it10.next()).f9166d, 1, arrayList8, null);
                    }
                }
                if (arrayList7 != null) {
                    Iterator it11 = arrayList7.iterator();
                    while (it11.hasNext()) {
                        n((androidx.constraintlayout.core.widgets.e) it11.next(), 1, arrayList8, null);
                    }
                }
                for (int i11 = 0; i11 < size; i11++) {
                    androidx.constraintlayout.core.widgets.e eVar2 = (androidx.constraintlayout.core.widgets.e) arrayList.get(i11);
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = eVar2.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr3[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && constraintWidget$DimensionBehaviourArr3[1] == constraintWidget$DimensionBehaviour4) {
                        int i12 = eVar2.s0;
                        int size2 = arrayList8.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size2) {
                                qVar3 = null;
                                break;
                            }
                            qVar3 = (androidx.constraintlayout.core.widgets.analyzer.q) arrayList8.get(i13);
                            if (i12 == qVar3.b) {
                                break;
                            }
                            i13++;
                        }
                        int i14 = eVar2.t0;
                        int size3 = arrayList8.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size3) {
                                qVar4 = null;
                                break;
                            }
                            qVar4 = (androidx.constraintlayout.core.widgets.analyzer.q) arrayList8.get(i15);
                            if (i14 == qVar4.b) {
                                break;
                            }
                            i15++;
                        }
                        if (qVar3 != null && qVar4 != null) {
                            qVar3.d(0, qVar4);
                            qVar4.f9139c = 2;
                            arrayList8.remove(qVar3);
                        }
                    }
                }
                if (arrayList8.size() > 1) {
                    if (fVar.U[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        qVar = null;
                        int i16 = 0;
                        for (androidx.constraintlayout.core.widgets.analyzer.q qVar7 : arrayList8) {
                            if (qVar7.f9139c != 1 && (iC2 = qVar7.c(cVar2, 0)) > i16) {
                                qVar = qVar7;
                                i16 = iC2;
                            }
                        }
                        if (qVar != null) {
                            fVar.O(ConstraintWidget$DimensionBehaviour.FIXED);
                            fVar.S(i16);
                        } else {
                            qVar = null;
                        }
                    } else {
                        qVar = null;
                    }
                    if (fVar.U[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        androidx.constraintlayout.core.widgets.analyzer.q qVar8 = null;
                        int i17 = 0;
                        for (androidx.constraintlayout.core.widgets.analyzer.q qVar9 : arrayList8) {
                            if (qVar9.f9139c != 0 && (iC = qVar9.c(cVar2, 1)) > i17) {
                                qVar8 = qVar9;
                                i17 = iC;
                            }
                        }
                        if (qVar8 != null) {
                            fVar.Q(ConstraintWidget$DimensionBehaviour.FIXED);
                            fVar.N(i17);
                            qVar2 = qVar8;
                        } else {
                            qVar2 = null;
                        }
                    } else {
                        qVar2 = null;
                    }
                    if (qVar != null || qVar2 != null) {
                        return true;
                    }
                }
                return false;
            }
            androidx.constraintlayout.core.widgets.e eVar3 = (androidx.constraintlayout.core.widgets.e) arrayList.get(i3);
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr4 = fVar.U;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr4[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr4[1];
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr5 = eVar3.U;
            if (!W(constraintWidget$DimensionBehaviour5, constraintWidget$DimensionBehaviour6, constraintWidget$DimensionBehaviourArr5[0], constraintWidget$DimensionBehaviourArr5[1]) || (eVar3 instanceof androidx.constraintlayout.core.widgets.h)) {
                return false;
            }
            i3++;
        }
    }

    public static final String P(TriggerReason triggerReason) {
        triggerReason.getClass();
        int i2 = in.swiggy.android.contextualtriggerkit.models.f.f39077a[triggerReason.ordinal()];
        if (i2 == 1) {
            return "time";
        }
        if (i2 == 2) {
            return "search";
        }
        if (i2 != 3) {
            return null;
        }
        return "menu_visits";
    }

    public static final String Q(BackSource backSource) {
        backSource.getClass();
        int i2 = in.swiggy.android.searchresultskit.a.f64142a[backSource.ordinal()];
        if (i2 == 1) {
            return "device_back_button";
        }
        if (i2 == 2) {
            return "UI_back_button";
        }
        if (i2 == 3) {
            return "gray_area";
        }
        p.j();
        return null;
    }

    public static final Integer R(Context context, int i2) {
        if (i2 == -1) {
            return -1;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.valueOf((int) androidx.compose.ui.contentcapture.b.d(context, numValueOf.intValue()));
        }
        return null;
    }

    public static final Integer S(Context context, int i2) {
        if (i2 == -1) {
            return -2;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.valueOf((int) androidx.compose.ui.contentcapture.b.d(context, numValueOf.intValue()));
        }
        return null;
    }

    public static final Integer T(Context context, String str) {
        Object failure;
        if (StringsKt.T(str)) {
            return null;
        }
        if (!in.swiggy.android.dlsutils.e.h(str)) {
            return Integer.valueOf(in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str, "button_background_primary")));
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(Color.parseColor(str));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (Integer) (failure instanceof Result.Failure ? null : failure);
    }

    public static final ServiceabilityStatus U(int i2) {
        return i2 == 2 ? ServiceabilityStatus.SERVICEABLE : ServiceabilityStatus.UNSERVICEABLE;
    }

    public static void V(Context context, in.swiggy.android.notificationkit.utils.c cVar, LiveUpdateTracker$ImageStatus liveUpdateTracker$ImageStatus, DataSource dataSource, LiveUpdateTracker$ImageFailureReason liveUpdateTracker$ImageFailureReason) {
        LiveUpdateTracker$ImageSource liveUpdateTracker$ImageSource;
        if (cVar == null) {
            return;
        }
        int i2 = dataSource == null ? -1 : in.swiggy.android.notificationkit.utils.a.f60441a[dataSource.ordinal()];
        if (i2 == -1) {
            liveUpdateTracker$ImageSource = null;
        } else if (i2 == 1) {
            liveUpdateTracker$ImageSource = LiveUpdateTracker$ImageSource.MEMORY_CACHE;
        } else if (i2 == 2 || i2 == 3 || i2 == 4) {
            liveUpdateTracker$ImageSource = LiveUpdateTracker$ImageSource.DISK_CACHE;
        } else {
            if (i2 != 5) {
                p.j();
                return;
            }
            liveUpdateTracker$ImageSource = LiveUpdateTracker$ImageSource.REMOTE;
        }
        LiveUpdateTracker$ImageSource liveUpdateTracker$ImageSource2 = liveUpdateTracker$ImageSource;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        com.bumptech.glide.d.H(applicationContext, new in.swiggy.android.notificationkit.pushnotification.i(cVar.f60445a, cVar.b, cVar.f60446c, cVar.f60447d, liveUpdateTracker$ImageStatus, liveUpdateTracker$ImageSource2, liveUpdateTracker$ImageFailureReason));
    }

    public static boolean W(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.FIXED;
        return (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour6)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour5));
    }

    public static final void a(in.swiggy.grouporder.e eVar, String str, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1762581390);
        int i3 = (i0Var.i(eVar) ? 4 : 2) | i2 | (i0Var.g(str) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.f3607c, a0.f7009e, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.grouporder.c.back_arrow, i0Var, 0);
            androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(a0.b, 5);
            n nVar = n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(z2.m(nVar), 20.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarG = n2.g(qVarO, 24.0f);
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarS = n2.s(qVarG, 24.0f);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.widget_item_textbanner.c(eVar, 19);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.p.a(cVarA0, null, in.swiggy.android.composer.utils.a.c(qVarS, (Function0) objU), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var, 1572920, 56);
            n1.a(i0Var, n2.c(nVar, 1.0f));
            androidx.camera.core.impl.utils.executor.i.h(new in.swiggy.grouporder.states.j(), str, w.f3660a.a(n2.g(n2.e(nVar, 1.0f), i4), androidx.compose.ui.b.f6882e), i0Var, i3 & 112);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.grouporder.screens.b(eVar, str, i2);
        }
    }

    public static final void b(List list, boolean z, boolean z2, ThemeType themeType, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z3;
        Object next;
        in.swiggy.dls.componentkit.orderitemcard.models.g gVar;
        androidx.compose.foundation.layout.f fVar;
        float f2;
        float f3;
        in.swiggy.dls.componentkit.orderitemcard.models.g gVar2;
        u0 u0Var;
        int i4;
        float f4;
        float f5;
        androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
        list.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(208670469);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.e(themeType == null ? -1 : themeType.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            if (list.isEmpty()) {
                z3 = false;
                i0Var.j0(1682602077);
            } else {
                i0Var.j0(1684583783);
                n nVar = n.b;
                if (z) {
                    i0Var.j0(1684475624);
                    androidx.camera.core.impl.utils.executor.i.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 2, i0Var, androidx.compose.foundation.layout.k.o(nVar, 8.0f, 12.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8));
                } else {
                    i0Var.j0(1682602077);
                }
                i0Var.s(false);
                boolean zG = i0Var.g(list);
                Object objU = i0Var.U();
                if (zG || objU == l.f6605a) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        gVar = (in.swiggy.dls.componentkit.orderitemcard.models.g) next;
                        if ((gVar instanceof in.swiggy.dls.componentkit.orderitemcard.models.b) && ((in.swiggy.dls.componentkit.orderitemcard.models.b) gVar).f81369f) {
                            break;
                        }
                    } while (!(gVar instanceof in.swiggy.dls.componentkit.orderitemcard.models.a));
                    objU = (in.swiggy.dls.componentkit.orderitemcard.models.g) next;
                    i0Var.t0(objU);
                }
                in.swiggy.dls.componentkit.orderitemcard.models.g gVar3 = (in.swiggy.dls.componentkit.orderitemcard.models.g) objU;
                u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
                androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.k.f3586a;
                if (gVar3 == null) {
                    i0Var.j0(1684902462);
                    i0Var.s(false);
                    fVar = fVar3;
                    z3 = false;
                } else {
                    i0Var.j0(1684902463);
                    if (gVar3 instanceof in.swiggy.dls.componentkit.orderitemcard.models.a) {
                        i0Var.j0(1509171348);
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(nVar, in.swiggy.dls.componentkit.orderitemcard.ui.a.f81403e, u0Var2), 10.0f, list.size() > 1 ? 6.0f : 12.0f, 10.0f, list.size() == 1 ? 6.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), 1.0f);
                        i2 i2VarA = g2.a(fVar3, fVar2, i0Var, 48);
                        fVar = fVar3;
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                        z3 = false;
                        in.swiggy.android.widgetlist.menufooter.di.a.a(((in.swiggy.dls.componentkit.orderitemcard.models.a) gVar3).f81364a, i0Var, 0);
                        i0Var.s(true);
                    } else {
                        fVar = fVar3;
                        z3 = false;
                        i0Var.j0(1506816619);
                    }
                    i0Var.s(z3);
                    i0Var.s(z3);
                }
                int i5 = 6;
                if (list.size() > 1 || gVar3 == null) {
                    i0Var.j0(1685547325);
                    androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(nVar, in.swiggy.dls.componentkit.orderitemcard.ui.a.f81403e, u0Var2);
                    List list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                f2 = 12.0f;
                                break;
                            } else if (((in.swiggy.dls.componentkit.orderitemcard.models.g) it2.next()) instanceof in.swiggy.dls.componentkit.orderitemcard.models.a) {
                                f2 = 8.0f;
                                break;
                            }
                        }
                    } else {
                        f2 = 12.0f;
                        break;
                    }
                    androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.foundation.layout.k.n(qVarD2, f2, 12.0f, 12.0f, 8.0f), 1.0f);
                    androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(782179144, new in.swiggy.android.widget.entity.masthead.compose.i(i5, list, themeType), i0Var);
                    f3 = 12.0f;
                    gVar2 = gVar3;
                    u0Var = u0Var2;
                    i4 = 48;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z2.a(qVarE2, null, false, fVarD, i0Var, 3072, 6);
                    z3 = false;
                    i0Var.s(false);
                } else {
                    i0Var.j0(1682602077);
                    i0Var.s(z3);
                    gVar2 = gVar3;
                    u0Var = u0Var2;
                    i4 = 48;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f3 = 12.0f;
                }
                if (gVar2 == null) {
                    i0Var.j0(1687696337);
                } else {
                    i0Var.j0(1687696338);
                    if (gVar2 instanceof in.swiggy.dls.componentkit.orderitemcard.models.b) {
                        i0Var.j0(583748670);
                        androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(nVar, in.swiggy.dls.componentkit.orderitemcard.ui.a.f81403e, u0Var);
                        if (z2) {
                            f5 = f4;
                        } else {
                            f5 = list.size() > 1 ? 6.0f : f3;
                        }
                        androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.n(qVarD3, 8.0f, f5, 8.0f, 8.0f), 1.0f);
                        i2 i2VarA2 = g2.a(fVar, fVar2, i0Var, i4);
                        int iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarE3);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function1);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                        y.b(null, (in.swiggy.dls.componentkit.orderitemcard.models.b) gVar2, null, i0Var, 6);
                        i0Var.s(true);
                        z3 = false;
                        i0Var.s(false);
                    } else {
                        z3 = false;
                        i0Var.j0(578623316);
                        i0Var.s(false);
                    }
                }
                i0Var.s(z3);
            }
            i0Var.s(z3);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.header.a(list, z, z2, themeType, i2, 5);
        }
    }

    public static final void c(in.swiggy.android.accounts.components.data.pastOrder.a aVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2062916117);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            in.swiggy.dls.componentkit.orderitemcard.models.k kVar = aVar.V;
            i0Var.j0(-352845170);
            com.bumptech.glide.f.b(kVar, null, themeType, i0Var, 8);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g0(aVar, i2, 27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v3, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void d(in.swiggy.android.widget.text.info.widget.compose.kit.b bVar, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.compose.kit.y yVar2;
        Object obj;
        ?? r8;
        long jQ1;
        int i3;
        Function1 function1;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        u0 u0Var;
        Function0 function0;
        ?? r2;
        ?? r9;
        float f2;
        ?? r10;
        ?? r11;
        String str;
        Object failure;
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1969315508);
        int i4 = i2 | (i0Var.g(bVar) ? 4 : 2) | (i0Var.g(yVar) ? 32 : 16) | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            String str2 = bVar.n;
            boolean z = bVar.f78837k;
            boolean z2 = bVar.q;
            boolean z3 = bVar.f78833g;
            i0Var.j0(1699962507);
            if (str2 == null || StringsKt.T(str2)) {
                i0Var.j0(1623725708);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jQ1 = wVar.Q1();
                i0Var.s(false);
                i0Var.s(false);
            } else {
                i0Var.j0(1616076055);
                i0Var.s(false);
                try {
                    kotlin.k kVar = Result.b;
                    failure = new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str2)));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                Object a0Var = new a0(wVar2.Q1());
                if (failure instanceof Result.Failure) {
                    failure = a0Var;
                }
                i0Var.s(false);
                jQ1 = ((a0) failure).f7017a;
            }
            n nVar = n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, jQ1, u0Var2), 16.0f, 40.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function10);
            if (z3) {
                i0Var.j0(1864629651);
                String str3 = bVar.f78830d;
                TextStyleV2 textStyleV2 = bVar.f78832f;
                if (textStyleV2 == null) {
                    textStyleV2 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                }
                i3 = i4;
                function1 = function9;
                r2 = 0;
                function2 = function10;
                function3 = function6;
                function4 = function7;
                u0Var = u0Var2;
                function0 = function5;
                x.g(str3, textStyleV2, bVar.f78831e, in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), EntityTileTextContainer.TITLE), 2, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                r9 = i0Var;
            } else {
                i3 = i4;
                function1 = function9;
                function2 = function10;
                function3 = function6;
                function4 = function7;
                u0Var = u0Var2;
                function0 = function5;
                r2 = 0;
                i0Var.j0(1861484856);
                r9 = i0Var;
            }
            r9.s(r2);
            Double d2 = bVar.o;
            Double d3 = bVar.p;
            if (r16 == 0 || d2 == null || d3 == null) {
                r9.j0(1861484856);
            } else {
                r9.j0(1865141089);
                f(d2.doubleValue(), d3.doubleValue(), androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3 ? 20.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), r9, 0);
            }
            r9.s(r2);
            String str4 = bVar.f78838l;
            ?? r5 = (str4 == null || StringsKt.T(str4) || (str = bVar.f78839m) == null || StringsKt.T(str)) ? r2 : 1;
            if (z == 0 && r5 == 0) {
                r9.j0(1861484856);
                r9.s(r2);
                yVar2 = yVar;
                r11 = r9;
            } else {
                r9.j0(1865760903);
                if (z2) {
                    f2 = 24.0f;
                } else {
                    f2 = z3 != 0 ? 44.0f : 12.0f;
                }
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(5.0f, true, new c0((boolean) r2)), androidx.compose.ui.b.f6887j, r9, 54);
                int iHashCode2 = Long.hashCode(r9.T);
                androidx.compose.runtime.internal.k kVarM2 = r9.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(r9, qVarO2);
                r9.n0();
                if (r9.S) {
                    r9.l(function0);
                } else {
                    r9.w0();
                }
                androidx.compose.runtime.j.r(r9, i2VarA, function3);
                androidx.compose.runtime.j.r(r9, kVarM2, function4);
                androidx.activity.a.u(iHashCode2, r9, function8, r9, function1);
                androidx.compose.runtime.j.r(r9, qVarD2, function2);
                if (z) {
                    r9.j0(-1741110517);
                    String str5 = bVar.f78834h;
                    TextStyleV2 textStyleV3 = bVar.f78836j;
                    if (textStyleV3 == null) {
                        textStyleV3 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                    }
                    ?? r16 = r9;
                    x.g(str5, textStyleV3, bVar.f78835i, in.swiggy.android.widget.compose.kit.e.j(new r1(1.0f, true), "address"), 0, null, 0, false, null, false, null, null, null, r16, 0, 0, 8176);
                    r10 = r16;
                } else {
                    r9.j0(-1745901567);
                    r10 = r9;
                }
                r10.s(r2);
                yVar2 = yVar;
                e(bVar, yVar2, r10, i3 & 126);
                r10.s(true);
                r10.s(r2);
                r11 = r10;
            }
            if (bVar.r) {
                r11.j0(1861484856);
            } else {
                x0.D(r11, 1866779501, nVar, 32.0f, r11);
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 1.0f);
                r11.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) r11.k(in.swiggy.android.dls.compose.theme.i0.b);
                r11.s(r2);
                r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(qVarG, wVar3.w1(), u0Var), "partition"), r11, r2);
            }
            r11.s(r2);
            r11.s(true);
            obj = nVar;
            r8 = r11;
        } else {
            yVar2 = yVar;
            i0Var.c0();
            obj = qVar;
            r8 = i0Var;
        }
        y1 y1VarW = r8.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.text.info.widget.compose.b(bVar, yVar2, obj, i2, 0);
        }
    }

    public static final void e(final in.swiggy.android.widget.text.info.widget.compose.kit.b bVar, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function2 function2;
        y1 y1VarW;
        String str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(936177467);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str2 = bVar.f78838l;
            if (str2 == null || StringsKt.T(str2) || (str = bVar.f78839m) == null || StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.text.info.widget.compose.e
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            int i7 = i2;
                            in.swiggy.android.widget.compose.kit.y yVar2 = yVar;
                            in.swiggy.android.widget.text.info.widget.compose.kit.b bVar2 = bVar;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.e(bVar2, yVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                    break;
                                default:
                                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.e(bVar2, yVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(32.0f);
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, str2, false, false, false, false);
                iVar.d(true);
                coil.request.k kVarB = iVar.b();
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(wVar.B(), 5);
                androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.o(n.b, 32.0f), "cta_image");
                i5 = (i3 & 112) == 32 ? 1 : 0;
                Object objU = i0Var.U();
                if (i5 != 0 || objU == l.f6605a) {
                    objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 27);
                    i0Var.t0(objU);
                }
                coil.compose.l.a(kVarB, null, androidx.compose.foundation.p.k(qVarJ, false, null, null, null, (Function0) objU, 15), null, null, o.b, qVar, i0Var, 1572912, 696);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.text.info.widget.compose.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i4;
                    int i7 = i2;
                    in.swiggy.android.widget.compose.kit.y yVar2 = yVar;
                    in.swiggy.android.widget.text.info.widget.compose.kit.b bVar2 = bVar;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.e(bVar2, yVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                        default:
                            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.e(bVar2, yVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void f(final double d2, final double d3, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(665437733);
        int i3 = (i0Var.c(d2) ? 4 : 2) | i2 | (i0Var.c(d3) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(in.swiggy.android.widget.compose.kit.e.j(qVar, "mapView"), 124.0f), androidx.compose.foundation.shape.g.b(16.0f));
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new Function1() { // from class: in.swiggy.android.widget.text.info.widget.compose.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Context context = (Context) obj;
                        context.getClass();
                        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
                        googleMapOptions.f21177k = Boolean.TRUE;
                        MapView mapView = new MapView(context, googleMapOptions);
                        mapView.b(null);
                        mapView.f();
                        final double d4 = d2;
                        final double d5 = d3;
                        mapView.a(new com.google.android.gms.maps.i() { // from class: in.swiggy.android.widget.text.info.widget.compose.f
                            @Override // com.google.android.gms.maps.i
                            public final void a(com.google.android.gms.maps.g gVar) {
                                LatLng latLng = new LatLng(d4, d5);
                                MarkerOptions markerOptions = new MarkerOptions();
                                markerOptions.f21236a = latLng;
                                gVar.b(markerOptions);
                                gVar.i(in.swiggy.android.utils.toolargetool.d.y(latLng, 15.0f));
                                gVar.h().I(false);
                                gVar.h().L(false);
                            }
                        });
                        return mapView;
                    }
                };
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(9);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.viewinterop.g.b(function1, qVarA, null, (Function1) objU2, null, i0Var, 3072, 20);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(d2, d3, qVar, i2) { // from class: in.swiggy.android.widget.text.info.widget.compose.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ double f78814a;
                public final /* synthetic */ double b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f78815c;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f(this.f78814a, this.b, this.f78815c, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static void g(m mVar) {
        f79013a = mVar;
        if (mVar == null) {
            b = 0L;
        } else {
            b = new Date().getTime();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(LinearLayout linearLayout, DoTextInfoV2 doTextInfoV2, int i2, Integer num) {
        Context context = linearLayout.getContext();
        context.getClass();
        DlsTextView dlsTextView = new DlsTextView(context, null, 2, 0 == true ? 1 : 0);
        dlsTextView.setIncludeFontPadding(false);
        androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2);
        dlsTextView.setSingleLine(false);
        dlsTextView.setMaxLines(num.intValue());
        dlsTextView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = i2;
        linearLayout.addView(dlsTextView, layoutParams);
    }

    public static final void i(Context context, t tVar) {
        context.getClass();
        if (com.moengage.pushbase.internal.o.f24705a == null) {
            synchronized (com.moengage.pushbase.internal.o.class) {
                try {
                    com.moengage.pushbase.internal.o oVar = com.moengage.pushbase.internal.o.f24705a;
                    if (oVar == null) {
                        oVar = new com.moengage.pushbase.internal.o();
                    }
                    com.moengage.pushbase.internal.o.f24705a = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        androidx.appcompat.view.f fVar = com.moengage.pushbase.internal.l.c(context, tVar).f24719a;
        t tVar2 = (t) fVar.b;
        g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 11), 7);
        ArrayList<Bundle> arrayList = new ArrayList();
        Cursor cursorB = null;
        try {
            cursorB = ((com.moengage.core.internal.model.database.a) fVar.f370d).b.b("PUSH_REPOST_CAMPAIGNS", new com.google.android.gms.cloudmessaging.l(new String[]{"campaign_payload"}, new androidx.work.impl.model.e(12, "expiry_time >=? ", new String[]{String.valueOf(System.currentTimeMillis())}), null, 0, 60));
            if (cursorB != null && cursorB.moveToFirst()) {
                do {
                    Bundle bundleB = ((com.airbnb.lottie.network.f) fVar.f371e).B(cursorB);
                    if (bundleB != null) {
                        arrayList.add(bundleB);
                    }
                } while (cursorB.moveToNext());
            }
            if (cursorB != null) {
                cursorB.close();
            }
        } catch (Throwable th2) {
            try {
                g.a(tVar2.a(), 1, th2, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 11), 4);
                if (cursorB != null) {
                }
            } catch (Throwable th3) {
                if (cursorB != null) {
                    cursorB.close();
                }
                throw th3;
            }
        }
        g.a(tVar.a(), 0, null, null, new androidx.compose.foundation.pager.b(arrayList, 1), 7);
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        for (Bundle bundle : arrayList) {
            String strT = androidx.appcompat.app.d0.t(bundle);
            if (StringsKt.T(strT)) {
                g.a(tVar.a(), 0, null, null, new i(4), 7);
            } else {
                notificationManager.cancel(strT, 17987);
                v0.c(context, bundle, tVar);
            }
        }
    }

    public static int j(kotlin.time.d dVar, kotlin.time.d dVar2) {
        dVar2.getClass();
        long jS = dVar.s(dVar2);
        kotlin.time.f.b.getClass();
        return kotlin.time.f.c(jS, 0L);
    }

    public static boolean k(File file, String str) {
        file.getClass();
        File[] fileArrListFiles = file.listFiles();
        if (str != null && !StringsKt.T(str) && fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (Intrinsics.e(file2.getName(), "lottie_network_cache") && file2.listFiles() != null) {
                    File[] fileArrListFiles2 = file2.listFiles();
                    fileArrListFiles2.getClass();
                    for (File file3 : fileArrListFiles2) {
                        if (Intrinsics.e(file3.getName(), "lottie_cache_" + com.airbnb.lottie.compose.a.m("\\W+", str, "") + (kotlin.text.x.p(str, ".lottie", false) ? ".zip" : AbstractFileStore.FILE_SUFFIX))) {
                            return true;
                        }
                    }
                    break;
                }
            }
        }
        return false;
    }

    public static final boolean l() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static final String m(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                return new JSONObject(jSONArray.get(0).toString()).get("l1NodeVal").toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static androidx.constraintlayout.core.widgets.analyzer.q n(androidx.constraintlayout.core.widgets.e eVar, int i2, ArrayList arrayList, androidx.constraintlayout.core.widgets.analyzer.q qVar) {
        int i3;
        int i4 = i2 == 0 ? eVar.s0 : eVar.t0;
        if (i4 != -1 && (qVar == null || i4 != qVar.b)) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                androidx.constraintlayout.core.widgets.analyzer.q qVar2 = (androidx.constraintlayout.core.widgets.analyzer.q) arrayList.get(i5);
                if (qVar2.b == i4) {
                    if (qVar != null) {
                        qVar.d(i2, qVar2);
                        arrayList.remove(qVar);
                    }
                    qVar = qVar2;
                    break;
                }
            }
        } else if (i4 != -1) {
            return qVar;
        }
        if (qVar == null) {
            if (eVar instanceof androidx.constraintlayout.core.widgets.k) {
                androidx.constraintlayout.core.widgets.k kVar = (androidx.constraintlayout.core.widgets.k) eVar;
                int i6 = 0;
                while (true) {
                    if (i6 >= kVar.v0) {
                        i3 = -1;
                        break;
                    }
                    androidx.constraintlayout.core.widgets.e eVar2 = kVar.u0[i6];
                    if ((i2 == 0 && (i3 = eVar2.s0) != -1) || (i2 == 1 && (i3 = eVar2.t0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        androidx.constraintlayout.core.widgets.analyzer.q qVar3 = (androidx.constraintlayout.core.widgets.analyzer.q) arrayList.get(i7);
                        if (qVar3.b == i3) {
                            qVar = qVar3;
                            break;
                        }
                    }
                }
            }
            if (qVar == null) {
                qVar = new androidx.constraintlayout.core.widgets.analyzer.q();
                qVar.f9138a = new ArrayList();
                qVar.f9140d = null;
                qVar.f9141e = -1;
                int i8 = androidx.constraintlayout.core.widgets.analyzer.q.f9137f;
                androidx.constraintlayout.core.widgets.analyzer.q.f9137f = i8 + 1;
                qVar.b = i8;
                qVar.f9139c = i2;
            }
            arrayList.add(qVar);
        }
        if (qVar.a(eVar)) {
            if (eVar instanceof j) {
                j jVar = (j) eVar;
                jVar.x0.c(jVar.y0 == 0 ? 1 : 0, qVar, arrayList);
            }
            int i9 = qVar.b;
            if (i2 == 0) {
                eVar.s0 = i9;
                eVar.J.c(i2, qVar, arrayList);
                eVar.L.c(i2, qVar, arrayList);
            } else {
                eVar.t0 = i9;
                eVar.K.c(i2, qVar, arrayList);
                eVar.N.c(i2, qVar, arrayList);
                eVar.M.c(i2, qVar, arrayList);
            }
            eVar.Q.c(i2, qVar, arrayList);
        }
        return qVar;
    }

    public static final Bitmap o(Context context) {
        context.getClass();
        try {
            in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
            Drawable applicationLogo = context.getPackageManager().getApplicationLogo(context.getApplicationInfo());
            if (applicationLogo == null) {
                applicationLogo = context.getPackageManager().getApplicationIcon(context.getApplicationInfo());
                applicationLogo.getClass();
            }
            return in.swiggy.android.commons.utils.imageutil.g.c(applicationLogo);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.h("ImageUtil", e2.getMessage());
            return BitmapFactoryInstrumentation.decodeResource(context.getResources(), in.swiggy.android.commonsui.ui.h.swiggy_launcher_icon);
        }
    }

    public static final String p(Context context) throws PackageManager.NameNotFoundException {
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
        applicationInfo.getClass();
        CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfo);
        applicationLabel.getClass();
        return (String) applicationLabel;
    }

    public static final Bitmap q(Context context, String str, int i2, int i3, in.swiggy.android.notificationkit.utils.c cVar) {
        context.getClass();
        if (str.length() <= 4 || !Patterns.WEB_URL.matcher(str).matches()) {
            V(context, cVar, LiveUpdateTracker$ImageStatus.FAILED, null, LiveUpdateTracker$ImageFailureReason.INVALID_URL);
            return null;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            Bitmap bitmap = (Bitmap) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.d(context.getApplicationContext()).k().X(str).C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.PASSIVE))).g(com.bumptech.glide.load.engine.o.b)).K(new in.swiggy.android.notificationkit.utils.b(ref$ObjectRef, str, i2, i3)).a0(i2, i3).get();
            V(context, cVar, LiveUpdateTracker$ImageStatus.LOADED, (DataSource) ref$ObjectRef.f87429a, null);
            return bitmap;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.h("ImageUtil", "live_update_image_failed url=" + str + " " + e2.getMessage());
            V(context, cVar, LiveUpdateTracker$ImageStatus.FAILED, null, LiveUpdateTracker$ImageFailureReason.FETCH_FAILED);
            return null;
        }
    }

    public static final int r(int i2, int i3, t tVar) {
        tVar.getClass();
        Set set = h.f24813c;
        e.n();
        String upperCase = Build.MANUFACTURER.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (set.contains(upperCase)) {
            g.a(tVar.a(), 0, null, null, new i(7), 7);
            return i2;
        }
        g.a(tVar.a(), 0, null, null, new i(8), 7);
        return i3;
    }

    public static org.bouncycastle.asn1.k s(String str) {
        if (str.equals("SHA-256")) {
            return org.bouncycastle.asn1.nist.b.f89331a;
        }
        if (str.equals("SHA-512")) {
            return org.bouncycastle.asn1.nist.b.f89332c;
        }
        if (str.equals("SHAKE128")) {
            return org.bouncycastle.asn1.nist.b.f89340k;
        }
        if (str.equals("SHAKE256")) {
            return org.bouncycastle.asn1.nist.b.f89341l;
        }
        com.google.gson.internal.c.t("unrecognized digest: ".concat(str));
        return null;
    }

    public static String t(boolean z) {
        return z ? "item_customization_preselect_lottie_toing" : "item_customization_preselect_lottie";
    }

    public static final int u(androidx.compose.foundation.pager.z zVar) {
        return (int) (zVar.f4442e == Orientation.Vertical ? zVar.e() & 4294967295L : zVar.e() >> 32);
    }

    public static final String v(Dimension$RelativeDimensionReference dimension$RelativeDimensionReference) {
        dimension$RelativeDimensionReference.getClass();
        return dimension$RelativeDimensionReference instanceof Dimension$RelativeDimensionReference.Unrecognized ? "UNRECOGNIZED" : dimension$RelativeDimensionReference.toString();
    }

    public static final String w(Dimension$Type dimension$Type) {
        dimension$Type.getClass();
        return dimension$Type instanceof Dimension$Type.Unrecognized ? "UNRECOGNIZED" : dimension$Type.toString();
    }

    public static String x(int i2) {
        switch (i2) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                return androidx.camera.camera2.internal.l.u(new StringBuilder(String.valueOf(i2).length() + 21), "unknown status code: ", i2);
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    public static final int y(int i2, int i3, t tVar) {
        tVar.getClass();
        if (E(tVar.b().f24497e)) {
            g.a(tVar.a(), 0, null, null, new i(5), 7);
            return i3;
        }
        g.a(tVar.a(), 0, null, null, new i(6), 7);
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0059  */
    public static final LinkedHashMap z(Map map, Map map2) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(map.keySet());
        linkedHashSet.addAll(map2.keySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : linkedHashSet) {
            com.swiggy.android.dw.schema.properties.q mVar = (com.swiggy.android.dw.schema.properties.q) map.get(str);
            com.swiggy.android.dw.schema.properties.q qVar = (com.swiggy.android.dw.schema.properties.q) map2.get(str);
            if (mVar == null) {
                mVar = qVar;
            } else if (qVar != null) {
                if ((mVar instanceof com.swiggy.android.dw.schema.properties.m) && (qVar instanceof com.swiggy.android.dw.schema.properties.m)) {
                    mVar = new com.swiggy.android.dw.schema.properties.m(p0.k(((com.swiggy.android.dw.schema.properties.m) mVar).b, ((com.swiggy.android.dw.schema.properties.m) qVar).b));
                } else {
                    mVar = qVar;
                }
            }
            if (mVar != null) {
                linkedHashMap.put(str, mVar);
            }
        }
        return linkedHashMap;
    }
}
