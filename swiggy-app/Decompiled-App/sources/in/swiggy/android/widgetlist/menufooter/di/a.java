package in.swiggy.android.widgetlist.menufooter.di;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.a1;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.core.view.g1;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import com.airbnb.lottie.j0;
import com.android.volley.p;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.dynamite.f;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.messaging.Constants;
import com.moengage.pushbase.activities.d;
import com.moengage.richnotification.internal.builder.i;
import com.moengage.sdk.debugger.MoEDebuggerActivity;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.bindingadapters.r;
import in.swiggy.android.commonsui.glide.e;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.compose.search.navigation.h0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.searchsuggestion.utils.IMAutoSuggestionVariant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.rig.compose.f1;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.dls.im.componentkit.items.y0;
import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f79550a = "2.1.0";
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ConfigParameters f79551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f79552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f79553e;

    public static final boolean A(long j2) {
        return (j2 & 2) != 0;
    }

    public static final boolean B(long j2) {
        return (j2 & 1) != 0;
    }

    public static final void C(ImageView imageView, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        imageView.getClass();
        bucketKey$BucketKeyValue.getClass();
        imageView.setImageDrawable(null);
        if ((imageView.getHeight() == 0 || imageView.getWidth() == 0) && !Intrinsics.e(imageView.getTag(), "ALREADY_POSTED")) {
            imageView.post(new d(25, imageView, str, bucketKey$BucketKeyValue));
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                e eVar = (e) c.d(imageView.getContext());
                eVar.getClass();
                l lVar = (l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue));
                Context context = imageView.getContext();
                context.getClass();
                lVar.R(new r(context, 0, str)).a(new in.swiggy.android.commonsui.glide.b()).P(imageView);
            }
            try {
                k kVar = Result.b;
                imageView.setTag(null);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                new Result.Failure(th);
            }
        } catch (Throwable th2) {
            try {
                w.l("TrackOrderBindingAdapters", th2);
            } finally {
                try {
                    k kVar3 = Result.b;
                    imageView.setTag(null);
                } catch (Throwable th3) {
                    k kVar4 = Result.b;
                    new Result.Failure(th3);
                }
            }
        }
    }

    public static final void D(ImageCard imageCard, g gVar, h hVar, String str) {
        imageCard.getClass();
        str.getClass();
        hVar.getClass();
        gVar.getClass();
        if (j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
            o6.w(imageCard, gVar, hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        }
    }

    public static MultiVariantItemImageHalfCard E(Bundle bundle) {
        MultiVariantItemImageHalfCard multiVariantItemImageHalfCard = new MultiVariantItemImageHalfCard();
        multiVariantItemImageHalfCard.setArguments(bundle);
        return multiVariantItemImageHalfCard;
    }

    public static final q F(q qVar, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.ui.j.a(qVar, t1.a(), new e0(2, function0));
    }

    public static String G(String str, JSONObject jSONObject) {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        String strOptString = jSONObject.optString(str, "");
        strOptString.getClass();
        if (StringsKt.T(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public static in.swiggy.android.notificationkit.models.c H(String str) {
        if (str == null || StringsKt.T(str)) {
            return new in.swiggy.android.notificationkit.models.c();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strG = G("chipText", jSONObject);
            String strG2 = G("heroImageUrl", jSONObject);
            String strG3 = G("themeColor", jSONObject);
            boolean zOptBoolean = jSONObject.optBoolean("alertOnUpdate", false);
            Integer numValueOf = null;
            Integer numValueOf2 = (!jSONObject.has("progress") || jSONObject.isNull("progress")) ? null : Integer.valueOf(jSONObject.optInt("progress"));
            if (jSONObject.has("progressMax") && !jSONObject.isNull("progressMax")) {
                numValueOf = Integer.valueOf(jSONObject.optInt("progressMax"));
            }
            return new in.swiggy.android.notificationkit.models.c(strG, strG3, zOptBoolean, strG2, numValueOf2, numValueOf, jSONObject.optBoolean("indeterminate", false), G("startIcon", jSONObject), G("endIcon", jSONObject), G("trackerIcon", jSONObject), I(jSONObject.optJSONArray("actions")));
        } catch (Exception e2) {
            w.l("LiveUpdateMetaParser", e2);
            return new in.swiggy.android.notificationkit.models.c();
        }
    }

    public static List I(JSONArray jSONArray) {
        String strG;
        String strG2;
        Object failure;
        if (jSONArray == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && (strG = G(EntityTileTextContainer.TITLE, jSONObjectOptJSONObject)) != null && (strG2 = G("deeplink", jSONObjectOptJSONObject)) != null) {
                String strG3 = G("icon", jSONObjectOptJSONObject);
                String strG4 = G("actionKey", jSONObjectOptJSONObject);
                if (strG4 == null) {
                    try {
                        k kVar = Result.b;
                        String lastPathSegment = Uri.parse(strG2).getLastPathSegment();
                        if (lastPathSegment == null) {
                            lastPathSegment = "";
                        }
                        String upperCase = lastPathSegment.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        failure = upperCase.replace('-', '_');
                        failure.getClass();
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    strG4 = (String) (failure instanceof Result.Failure ? "" : failure);
                }
                arrayList.add(new in.swiggy.android.notificationkit.models.b(48, strG, strG2, strG3, strG4, null));
            }
        }
        return arrayList;
    }

    public static com.android.volley.a J(com.android.volley.e eVar) {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        long j6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = eVar.b;
        if (map == null) {
            return null;
        }
        String str = (String) map.get(PayU3DS2Constants.DATE);
        long jK = str != null ? K(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i2 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z = false;
            j3 = 0;
            j4 = 0;
            while (i2 < strArrSplit.length) {
                String strTrim = strArrSplit[i2].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j3 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j4 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z = true;
                }
                i2++;
            }
            j2 = 0;
            i2 = 1;
        } else {
            j2 = 0;
            z = false;
            j3 = 0;
            j4 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jK2 = str3 != null ? K(str3) : j2;
        String str4 = (String) map.get("Last-Modified");
        long jK3 = str4 != null ? K(str4) : j2;
        String str5 = (String) map.get("ETag");
        if (i2 != 0) {
            long j7 = (j3 * 1000) + jCurrentTimeMillis;
            j6 = z ? j7 : (j4 * 1000) + j7;
            j5 = j7;
        } else {
            j5 = (jK <= j2 || jK2 < jK) ? j2 : (jK2 - jK) + jCurrentTimeMillis;
            j6 = j5;
        }
        com.android.volley.a aVar = new com.android.volley.a();
        aVar.f14879a = eVar.f14897a;
        aVar.b = str5;
        aVar.f14883f = j5;
        aVar.f14882e = j6;
        aVar.f14880c = jK;
        aVar.f14881d = jK3;
        aVar.f14884g = map;
        aVar.f14885h = eVar.f14898c;
        return aVar;
    }

    public static long K(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException e2) {
            if ("0".equals(str) || "-1".equals(str)) {
                p.d("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            LogInstrumentation.e("Volley", p.a("Unable to parse dateStr: %s, falling back to 0", str), e2);
            return 0L;
        }
    }

    public static final List L(androidx.sqlite.c cVar) {
        int iJ = com.facebook.appevents.internal.e.j(cVar, "id");
        int iJ2 = com.facebook.appevents.internal.e.j(cVar, "seq");
        int iJ3 = com.facebook.appevents.internal.e.j(cVar, Constants.MessagePayloadKeys.FROM);
        int iJ4 = com.facebook.appevents.internal.e.j(cVar, "to");
        ListBuilder listBuilderB = z.b();
        while (cVar.s1()) {
            listBuilderB.add(new androidx.room.util.b((int) cVar.getLong(iJ), (int) cVar.getLong(iJ2), cVar.R0(iJ3), cVar.R0(iJ4)));
        }
        return CollectionsKt.r0(z.a(listBuilderB));
    }

    public static final androidx.room.util.e M(androidx.sqlite.a aVar, String str, boolean z) {
        androidx.sqlite.c cVarU1 = aVar.u1("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iJ = com.facebook.appevents.internal.e.j(cVarU1, "seqno");
            int iJ2 = com.facebook.appevents.internal.e.j(cVarU1, "cid");
            int iJ3 = com.facebook.appevents.internal.e.j(cVarU1, "name");
            int iJ4 = com.facebook.appevents.internal.e.j(cVarU1, "desc");
            if (iJ != -1 && iJ2 != -1 && iJ3 != -1 && iJ4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (cVarU1.s1()) {
                    if (((int) cVarU1.getLong(iJ2)) >= 0) {
                        int i2 = (int) cVarU1.getLong(iJ);
                        String strR0 = cVarU1.R0(iJ3);
                        String str2 = cVarU1.getLong(iJ4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i2), strR0);
                        linkedHashMap2.put(Integer.valueOf(i2), str2);
                    }
                }
                List listS0 = CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(4), linkedHashMap.entrySet());
                ArrayList arrayList = new ArrayList(b0.q(listS0, 10));
                Iterator it = listS0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listE0 = CollectionsKt.E0(arrayList);
                List listS1 = CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(5), linkedHashMap2.entrySet());
                ArrayList arrayList2 = new ArrayList(b0.q(listS1, 10));
                Iterator it2 = listS1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                androidx.room.util.e eVar = new androidx.room.util.e(str, z, listE0, CollectionsKt.E0(arrayList2));
                f.S(cVarU1, null);
                return eVar;
            }
            f.S(cVarU1, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                f.S(cVarU1, th);
                throw th2;
            }
        }
    }

    public static final void N(TextView textView, int i2) {
        textView.getClass();
        textView.setMaxWidth((int) TypedValue.applyDimension(1, i2, textView.getResources().getDisplayMetrics()));
    }

    public static final void O(View view, in.swiggy.android.listingkit.model.a aVar) {
        view.getClass();
        aVar.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(aVar.b);
        TypedArray typedArrayObtainStyledAttributes = view.getContext().getTheme().obtainStyledAttributes(new int[]{aVar.f55439a, aVar.f55440c});
        typedArrayObtainStyledAttributes.getClass();
        gradientDrawable.setColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        gradientDrawable.setStroke(aVar.f55441d, typedArrayObtainStyledAttributes.getColor(1, 0));
        typedArrayObtainStyledAttributes.recycle();
        view.setBackground(gradientDrawable);
    }

    public static void P(boolean z) {
        f79552d = z;
    }

    public static final void Q(View view, boolean z, boolean z2) {
        int i2;
        view.getClass();
        if (z2) {
            i2 = 0;
        } else {
            i2 = z ? 8 : 4;
        }
        view.setVisibility(i2);
    }

    public static final void R(MoEDebuggerActivity moEDebuggerActivity, com.moengage.sdk.debugger.internal.model.a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", aVar.f24864a);
            intent.putExtra("android.intent.extra.TEXT", o(aVar));
            if (intent.resolveActivity(moEDebuggerActivity.getPackageManager()) != null) {
                moEDebuggerActivity.startActivity(intent);
            }
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new i(19), 4);
        }
    }

    public static final long S(m mVar, int i2) {
        return f.F0(4294967296L, i2 / ((androidx.compose.ui.unit.d) ((i0) mVar).k(i1.f8066h)).s0());
    }

    public static final y0 T(in.swiggy.android.instamart_base.store.i iVar, boolean z, String str, String str2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar2, BusinessLine businessLine) {
        str2.getClass();
        jVar.getClass();
        iVar2.getClass();
        businessLine.getClass();
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, null, null, false, false, 1022);
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commonsui.ui.f.transparent, false, BucketKey$BucketKeyValue.PASSIVE, false, 24);
        int color = 0;
        if (!iVar.f54241e) {
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            try {
                color = Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR);
            } catch (Exception e2) {
                w.l("ColorUtils", e2);
            }
            return new y0(str2, textColor, color, new in.swiggy.android.dls.imageloading.e("", aVarA, gVarC));
        }
        if (!z) {
            TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
            try {
                color = Color.parseColor("#B6B6B6");
            } catch (Exception e3) {
                w.l("ColorUtils", e3);
            }
            return new y0(str, textColor2, color, new in.swiggy.android.dls.imageloading.e("", aVarA, gVarC));
        }
        String str3 = iVar.f54238a;
        TextColor textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(iVar.f54239c, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        String str4 = iVar.b;
        str4.getClass();
        try {
            color = Color.parseColor(str4);
        } catch (Exception e4) {
            w.l("ColorUtils", e4);
        }
        return new y0(str3, textColorG, color, new in.swiggy.android.dls.imageloading.e("", aVarA, gVarC));
    }

    public static final q U(long j2, q qVar) {
        qVar.getClass();
        return androidx.compose.ui.draw.h.a(qVar, new androidx.compose.foundation.text.c(j2, 6));
    }

    public static String V(int i2) {
        if (i2 == 0) {
            return "THROTTLE_BACKGROUND";
        }
        if (i2 == 1) {
            return "THROTTLE_ALWAYS";
        }
        if (i2 == 2) {
            return "THROTTLE_NEVER";
        }
        kotlinx.io.a.w();
        return null;
    }

    public static final void a(String str, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1422121931);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            n nVar = n.b;
            q qVarW = n2.w(nVar, null, 3);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarW);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.ic_check_filled, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            n1.a(i0Var, n2.s(nVar, 6.0f));
            x.g(str, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.COLOR_POSITIVE, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 432, 0, 8184);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.f(str, i2, 7);
        }
    }

    public static final void b(Function0 function0, Function0 function1, m mVar, int i2) {
        i0 i0Var;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(801007026);
        int i3 = i2 | (i0Var2.i(function0) ? 4 : 2) | (i0Var2.i(function1) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            n nVar = n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, 10.0f, 12.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_block_app, i0Var2, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.app_blocked), null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 8, 124);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.blocked_screen_title), androidx.compose.foundation.layout.k.l(nVar, 22.0f, 18.0f), f.b0(i0Var2).B(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(f.q0(i0Var2).f44734c, i0Var2), false, i0Var2, 48, 0, 196088);
            in.swiggy.android.composer.common.g.e(0, i0Var2, a1.h(1.0f, androidx.compose.foundation.layout.k.m(15.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), false), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.blocked_screen_short_message), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.blocked_screen_complete_message));
            in.swiggy.android.instamart_widgets.di.a.b(0, i0Var2, androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.n(nVar, 6.0f, 25.5f, 6.0f, 20.0f), false, null, null, null, function0, 15), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.exit_app));
            q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.it_is_mistake_message), null, f.b0(i0Var2).f(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(f.q0(i0Var2).q, i0Var2), false, i0Var2, 0, 0, 196602);
            String upperCase = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.let_us_know).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            long jI = f.b0(i0Var2).I();
            b1 b1VarK = in.swiggy.android.composer.common.g.k(f.q0(i0Var2).B, i0Var2);
            q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(21, function1);
                i0Var2.t0(objU);
            }
            in.swiggy.android.commons.utils.c.p(upperCase, androidx.compose.foundation.p.k(qVarO3, false, null, null, null, (Function0) objU, 15), jI, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1VarK, false, i0Var2, 0, 0, 196600);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.h(function0, function1, i2, 3);
        }
    }

    public static final void c(in.swiggy.grouporder.states.g gVar, boolean z, m mVar, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(870671871);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(gVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            f.p0(i0Var).getClass();
            f.p0(i0Var).getClass();
            q qVarN = androidx.compose.foundation.layout.k.n(nVar, 20.0f, 32.0f, 20.0f, 32.0f);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            x.g(gVar.f84562a, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            f.p0(i0Var).getClass();
            x.g(gVar.b, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar, 22.0f));
            androidx.camera.core.c.a(gVar.f84563c, gVar.f84564d, null, i0Var, 0);
            i0Var.s(true);
            if (z) {
                z2 = true;
                z3 = false;
                i0Var.j0(1123353437);
            } else {
                i0Var.j0(1125426624);
                q qVarE = n2.e(nVar, 1.0f);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                z3 = false;
                o.b(0, i0Var, null, gVar.f84565e);
                z2 = true;
                i0Var.s(true);
            }
            i0Var.s(z3);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.a0(i2, z, gVar, 7);
        }
    }

    public static final void d(in.swiggy.android.widget.unserviceable.restaurant.compose.c cVar, Function0 function0, m mVar, int i2) {
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-978019455);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        n nVar = n.b;
        int i4 = i3 | (i0Var.g(nVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            d0Var.getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(24.0f);
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_6dp);
            float f3 = Build.VERSION.SDK_INT < 28 ? 2.0f : fJ;
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.widget.commons.e.shadow_ambient_2);
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.widget.commons.e.shadow_spot_2);
            y2 y2Var = (y2) i0Var.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            h1 h1VarW = t.w(function0, i0Var);
            q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.d(androidx.compose.foundation.layout.k.n(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "info_container"), 16.0f, 4.0f, 16.0f, 16.0f), f3, fVarB, true, jN, jN2), jQ1, fVarB);
            boolean zG = i0Var.g(y2Var) | i0Var.g(h1VarW);
            Object objU = i0Var.U();
            int i5 = 3;
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new h0(i5, h1VarW, y2Var);
                i0Var.t0(objU);
            }
            q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(qVarD, null, null, false, null, null, (Function0) objU, 28), 20.0f, 16.0f, 16.0f, 16.0f);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            f(cVar, in.swiggy.android.widget.compose.kit.e.j(nVar, "images"), i0Var, i4 & 14);
            n1.a(i0Var, n2.g(nVar, 8.0f));
            in.swiggy.android.widget.label.compose.f fVar = cVar.f78953f;
            if (fVar == null) {
                i0Var.j0(-596791048);
                i0Var.s(false);
                f2 = fJ;
            } else {
                i0Var.j0(-596791047);
                f2 = fJ;
                com.facebook.appevents.iap.t.d(fVar, null, null, i0Var, 0, 6);
                i0Var.s(false);
            }
            n1.a(i0Var, n2.g(nVar, f2));
            e(cVar.f78950c, cVar.f78954g, function0, i0Var, (i4 << 3) & 896);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.unserviceable.restaurant.compose.d(cVar, function0, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(String str, String str2, Function0 function0, m mVar, int i2) {
        int i3;
        i0 i0Var;
        boolean z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(330158103);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function0) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            y2 y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            h1 h1VarW = t.w(function0, i0Var2);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long j2 = wVar.j();
            float fJ = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_3dp);
            i0Var2.j0(1043118094);
            d0 d0Var = (d0) i0Var2.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var2.s(false);
            d0Var.getClass();
            String str3 = str2 == null ? "" : str2;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n.b, "cta");
            boolean zG = i0Var2.g(y2Var) | i0Var2.g(h1VarW);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.android.compose.instamart.giftcard.customization.ui.k(2, y2Var, h1VarW);
                i0Var2.t0(objU);
            }
            q qVarB = f0.b(qVarJ, str, y2Var, (PointerInputEventHandler) objU);
            boolean zG2 = i0Var2.g(y2Var) | i0Var2.g(h1VarW);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var) {
                z = false;
                objU2 = new in.swiggy.android.widget.unserviceable.restaurant.compose.e(0 == true ? 1 : 0, h1VarW, y2Var);
                i0Var2.t0(objU2);
            } else {
                z = false;
            }
            q qVarB2 = androidx.compose.ui.semantics.r.b(qVarB, z, (Function1) objU2);
            boolean zD = i0Var2.d(fJ) | i0Var2.d(2.0f) | i0Var2.f(j2);
            Object objU3 = i0Var2.U();
            if (zD || objU3 == w0Var) {
                objU3 = new in.swiggy.android.dls.compose.tooltip.g(fJ, j2, 4);
                i0Var2.t0(objU3);
            }
            i0Var = i0Var2;
            x.g(str3, textStyleV2, textColor, androidx.compose.ui.draw.h.c(qVarB2, (Function1) objU3), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f1(str, str2, function0, i2, 3);
        }
    }

    public static final void f(in.swiggy.android.widget.unserviceable.restaurant.compose.c cVar, q qVar, m mVar, int i2) {
        String str;
        kotlinx.collections.immutable.b bVar = cVar.f78952e;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1484328162);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(24.0f);
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_3dp);
            int iD = kotlin.ranges.r.d(bVar.size(), 1, 3);
            q qVarG = n2.g(n2.s(qVar, ((iD - 1) * 22) + 46), 46.0f);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            q qVarH = n1.h(-fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarG);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            androidx.compose.foundation.shape.f fVar = fVarB;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarH);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-734389680);
            int i4 = 0;
            while (i4 < iD) {
                String str2 = (String) CollectionsKt.W(i4, bVar);
                if (str2 == null) {
                    str2 = "";
                }
                in.swiggy.android.dls.imageloading.a aVar = cVar.f78955h;
                q qVarH2 = n1.h(i4 * 22, f2, 2, n.b);
                if (i4 != 0) {
                    str = i4 != 1 ? "icon3_layout" : "icon2_layout";
                } else {
                    str = "icon1_layout";
                }
                androidx.compose.foundation.shape.f fVar2 = fVar;
                fVar = fVar2;
                in.swiggy.android.dls.compose.imagecard.g.b(str2, aVar, androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(n2.o(in.swiggy.android.widget.compose.kit.e.j(qVarH2, str), 46.0f), jQ1, fVar2), fJ, jQ1, fVar2), null, null, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 1597440, 16264);
                i4++;
                jQ1 = jQ1;
                bVar = bVar;
                fJ = fJ;
                iD = iD;
                f2 = f2;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(cVar, qVar, i2, 24);
        }
    }

    public static final void g(in.swiggy.android.widget.unserviceable.restaurant.compose.c cVar, Function0 function0, q qVar, m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-409873738);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | 384;
        byte b2 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(150789483, new in.swiggy.android.widget.unserviceable.restaurant.compose.d(cVar, function0, b2, b2), i0Var), i0Var, 54);
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.text.info.widget.compose.b(cVar, function0, qVar2, i2, 2);
        }
    }

    public static final void h(View view) {
        view.getClass();
        if (!(view instanceof CardView)) {
            in.swiggy.android.feature.logout.a.c(view);
            return;
        }
        CardView cardView = (CardView) view;
        com.squareup.wire.a aVar = new com.squareup.wire.a(29);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(cardView, aVar);
        if (cardView.isAttachedToWindow()) {
            cardView.requestApplyInsets();
        } else {
            cardView.addOnAttachStateChangeListener(new com.google.android.material.internal.m(5));
        }
    }

    public static final void i(ShapeableImageView shapeableImageView, in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.k kVar) {
        shapeableImageView.getClass();
        if (kVar == null) {
            return;
        }
        String str = kVar.s;
        float f2 = kVar.t;
        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
        mVar.c(androidx.compose.ui.contentcapture.b.c(kVar.u, shapeableImageView.getContext()));
        shapeableImageView.setShapeAppearanceModel(mVar.a());
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || StringsKt.T(str)) {
            shapeableImageView.setStrokeWidth(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            shapeableImageView.setStrokeColor(null);
        } else {
            shapeableImageView.setStrokeWidth(androidx.compose.ui.contentcapture.b.c(f2, shapeableImageView.getContext()));
            Context context = shapeableImageView.getContext();
            context.getClass();
            shapeableImageView.setStrokeColor(ColorStateList.valueOf(in.swiggy.android.dlsutils.a.d(context, str, 0, null)));
        }
    }

    public static final int j(long j2, long j3) {
        boolean zB = B(j2);
        if (zB != B(j3)) {
            return zB ? -1 : 1;
        }
        int iSignum = (int) Math.signum(p(j2) - p(j3));
        if (Math.min(p(j2), p(j3)) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && A(j2) != A(j3)) {
            return A(j2) ? -1 : 1;
        }
        return iSignum;
    }

    public static final void k(DLSLottieAnimationView dLSLottieAnimationView, in.swiggy.android.lottieloader.l lVar, Boolean bool, Boolean bool2) {
        ObservableField observableField;
        Map map;
        ImageView.ScaleType scaleType;
        ObservableField observableField2;
        dLSLottieAnimationView.getClass();
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool3)) {
            ViewGroup.LayoutParams layoutParams = dLSLottieAnimationView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.height = -1;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
            ViewParent parent = dLSLottieAnimationView.getParent();
            if (parent != null) {
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.setPadding(0, 0, 0, 0);
                }
            }
            dLSLottieAnimationView.setLayoutParams(marginLayoutParams);
            if (lVar == null || (observableField2 = lVar.s) == null || (scaleType = (ImageView.ScaleType) observableField2.b) == null) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            }
            dLSLottieAnimationView.setScaleType(scaleType);
        }
        if (Intrinsics.e(bool2, bool3)) {
            dLSLottieAnimationView.setRepeatCount(0);
            dLSLottieAnimationView.k();
            dLSLottieAnimationView.c(new in.swiggy.android.clusterwidget.b(7, lVar, dLSLottieAnimationView));
        }
        if (lVar == null || (observableField = lVar.r) == null || (map = (Map) observableField.b) == null) {
            dLSLottieAnimationView.setTextDelegate(null);
            return;
        }
        if (map.isEmpty()) {
            dLSLottieAnimationView.setTextDelegate(null);
            return;
        }
        Context applicationContext = dLSLottieAnimationView.getContext().getApplicationContext();
        if (applicationContext == null) {
            applicationContext = dLSLottieAnimationView.getContext();
        }
        applicationContext.getClass();
        dLSLottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(applicationContext));
        j0 j0Var = new j0(dLSLottieAnimationView);
        for (Map.Entry entry : map.entrySet()) {
            j0Var.a((String) entry.getKey(), (String) entry.getValue());
        }
        dLSLottieAnimationView.setTextDelegate(j0Var);
    }

    public static final long l(androidx.compose.foundation.pager.f0 f0Var) {
        return kotlin.math.c.c(f0Var.k() * f0Var.p()) + (((long) f0Var.f4370d.d()) * ((long) f0Var.p()));
    }

    public static boolean m(int[] iArr, int[] iArr2) {
        if (iArr.length != iArr2.length) {
            return false;
        }
        boolean z = true;
        for (int length = iArr.length - 1; length >= 0; length--) {
            z &= iArr[length] == iArr2[length];
        }
        return z;
    }

    public static final float n(float f2) {
        float f3 = f2 - 6.0f;
        return androidx.compose.ui.unit.g.b(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) >= 0 ? f3 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final String o(com.moengage.sdk.debugger.internal.model.a aVar) {
        return kotlin.text.r.c("\n        Status: " + aVar.b + "\n        Log Level: " + aVar.f24865c + "\n        Start Time: " + aVar.f24866d + "\n        End Time: " + aVar.f24867e + "\n        Time Zone: " + aVar.f24872j + "\n        Workspace Id: " + aVar.f24868f + "\n        SDK Environment: " + aVar.f24869g + "\n        Device Id: " + aVar.f24870h + "\n        Unique Id: " + aVar.f24871i + "\n    ");
    }

    public static final float p(long j2) {
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    public static PrintPreviewFragment q(Bundle bundle) {
        PrintPreviewFragment printPreviewFragment = new PrintPreviewFragment();
        printPreviewFragment.setArguments(bundle);
        return printPreviewFragment;
    }

    public static final IMAutoSuggestionVariant r(IFeatureFlags iFeatureFlags, String str) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("im_auto_suggest_v2_enabled");
        if (value != null && !Boolean.parseBoolean(value)) {
            return IMAutoSuggestionVariant.STANDARD;
        }
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -169359218) {
                if (iHashCode != 2715) {
                    if (iHashCode == 2716 && str.equals("V2")) {
                        return IMAutoSuggestionVariant.EMBEDDINGS;
                    }
                } else if (str.equals("V1")) {
                    return IMAutoSuggestionVariant.STANDARD;
                }
            } else if (str.equals("V2_INDENTED")) {
                return IMAutoSuggestionVariant.NESTED;
            }
        }
        return IMAutoSuggestionVariant.STANDARD;
    }

    public static boolean s() {
        return f79552d;
    }

    public static final com.moengage.core.internal.model.t t(Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString("appId")) == null) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new i(20), 7);
            return null;
        }
        com.moengage.core.internal.model.t tVarB = com.moengage.core.internal.q.b(kotlin.text.x.p(string, "_DEBUG", false) ? string.substring(0, StringsKt.R(string, "_DEBUG", 0, false, 6)) : string);
        if (tVarB == null) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new i(21), 7);
            return null;
        }
        boolean z = tVarB.f24462a.b;
        if (kotlin.text.x.p(string, "_DEBUG", false) && !z) {
            kotlinx.io.a.y("Live Environment Integration cannot be verified in Debug Build");
            return null;
        }
        if (kotlin.text.x.p(string, "_DEBUG", false) || !z) {
            return tVarB;
        }
        kotlinx.io.a.y("Test Environment Integration cannot be verified in Release Build");
        return null;
    }

    public static void u() {
        kotlin.time.q qVar = kotlin.time.q.f87589d;
    }

    public static String v() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    public static String w() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    public static String x(Context context, int i2) {
        if (i2 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i2);
        } catch (Exception unused) {
            return androidx.camera.camera2.internal.l.i(i2, "?");
        }
    }

    public static String y(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static final String z(TimeZone timeZone, long j2) {
        timeZone.getClass();
        int offset = timeZone.getOffset(j2);
        return androidx.camera.camera2.internal.l.v(new StringBuilder("UTC "), offset >= 0 ? "+" : "-", String.format(Locale.ENGLISH, "%02.0f:%02.0f", Arrays.copyOf(new Object[]{Double.valueOf(Math.abs(offset / 3600000)), Double.valueOf(Math.abs((offset / 60000) % 60))}, 2)));
    }

    @Override // androidx.core.view.g1
    public void onAnimationCancel(View view) {
    }
}
