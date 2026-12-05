package com.payu.crashlogger;

import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.l;
import androidx.camera.camera2.internal.u1;
import androidx.camera.core.b0;
import androidx.collection.i;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.text.selection.s;
import androidx.compose.foundation.text.selection.t;
import androidx.compose.material.d0;
import androidx.compose.material.e4;
import androidx.compose.material.f0;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.graphics.Path$Direction;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.p0;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.x0;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.model.p;
import androidx.work.impl.model.v;
import androidx.work.impl.model.x;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.util.f;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.api.common.CarrierType;
import com.newrelic.agent.android.harvest.AgentHealth;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.oplus.flashbacksdk.m;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import in.swiggy.android.trackkit.constants.TrackGeekStatCapabilityEnum;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.grid.compose.GridContentAlignmentUi;
import in.swiggy.android.widget.grid.compose.c0;
import in.swiggy.android.widget.grid.compose.h0;
import in.swiggy.android.widget.grid.compose.y;
import in.swiggy.kmm.asseturlbuilder.assettransformers.AssetProvider;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public static Intent A(Context context, String str) {
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) OrderDetailsActivity.class);
        intent.putExtra("issueType", str);
        intent.putExtra("is_by_order_id", true);
        return intent;
    }

    public static final long B(in.swiggy.android.commons.remoteConfig.a aVar) {
        aVar.getClass();
        return ((in.swiggy.android.config.c) aVar).b("android_pl_version", 149L);
    }

    public static final u1 C(x0 x0Var, int i2, int i3, int i4, long j2, boolean z, boolean z2) {
        t tVar;
        if (z) {
            tVar = null;
        } else {
            int i5 = a1.f8308c;
            int i6 = (int) (j2 >> 32);
            int i7 = (int) (4294967295L & j2);
            tVar = new t(new s(androidx.camera.core.c.s(x0Var, i6), i6, 1L), new s(androidx.camera.core.c.s(x0Var, i7), i7, 1L), a1.g(j2));
        }
        return new u1(z2, tVar, new i(i2, i3, i4, x0Var));
    }

    public static final g D(x xVar, UUID uuid) {
        xVar.getClass();
        uuid.getClass();
        List listC = z.c(String.valueOf(uuid));
        StringBuilder sbY = l.y("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = listC.size();
        coil3.svg.internal.a.f(size, sbY);
        sbY.append(")");
        androidx.room.x xVarA = androidx.room.x.a(size, sbY.toString());
        Iterator it = listC.iterator();
        int i2 = 1;
        int i3 = 1;
        while (it.hasNext()) {
            xVarA.n0(i3, (String) it.next());
            i3++;
        }
        return kotlinx.coroutines.flow.i.i(new androidx.work.impl.model.t(androidx.room.b.b(xVar.f12671a, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, new v(xVar, xVarA, i2)), 0));
    }

    public static in.swiggy.dls.componentkit.snackbar.helpers.c E(AssetProvider assetProvider, String str, List list, List list2, List list3) {
        assetProvider.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        if (in.swiggy.kmm.asseturlbuilder.a.f84689a[assetProvider.ordinal()] == 1) {
            return new in.swiggy.dls.componentkit.snackbar.helpers.c(10);
        }
        p.j();
        return null;
    }

    public static final void F(com.google.android.gms.maps.model.e eVar, in.swiggy.android.track.v4.data.mapwidget.model.a aVar, in.swiggy.android.track.v4.service.s sVar, Function1 function1) {
        String str = aVar.f66484a;
        if (str != null) {
            int i2 = in.swiggy.android.track.i.other_pin;
            in.swiggy.android.track.v4.service.extension.maps.b bVar = new in.swiggy.android.track.v4.service.extension.maps.b(eVar, aVar, sVar, function1);
            FragmentActivity activity = sVar.f67289d.getActivity();
            if (activity == null) {
                return;
            }
            try {
                in.swiggy.android.commonsui.glide.e eVar2 = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(activity).h(activity);
                eVar2.getClass();
                int iApplyDimension = (int) TypedValue.applyDimension(1, 34.0f, activity.getResources().getDisplayMetrics());
                SharedPreferences sharedPreferences = sVar.f67290e;
                TrackGeekStatCapabilityEnum trackGeekStatCapabilityEnum = TrackGeekStatCapabilityEnum.NONE;
                sharedPreferences.getClass();
                trackGeekStatCapabilityEnum.getClass();
                N(eVar2, in.swiggy.android.commons.utils.imageutil.g.m(iApplyDimension, -1, 416, BusinessLine.Food, str, false, false, false, false), i2, iApplyDimension, iApplyDimension, bVar);
            } catch (Exception e2) {
                w.l("TrackMapHandlerService", e2);
            }
        }
    }

    public static boolean G(Context context) {
        context.getClass();
        return (Settings.Secure.getInt(context.getContentResolver(), (String) m.s.getF87262a(), 0) == 1) && (Settings.Secure.getInt(context.getContentResolver(), (String) m.t.getF87262a(), 0) == 1);
    }

    public static boolean H(IFeatureFlags iFeatureFlags) {
        return com.airbnb.lottie.compose.a.C(iFeatureFlags, "menu_prefetch_enabled", false);
    }

    public static boolean I(i0 i0Var, float f2, float f3) {
        if (i0Var instanceof p0) {
            androidx.compose.ui.geometry.c cVar = ((p0) i0Var).f7200c;
            if (cVar.f6993a <= f2 && f2 < cVar.f6994c && cVar.b <= f3 && f3 < cVar.f6995d) {
                return true;
            }
        } else {
            if (!(i0Var instanceof q0)) {
                if (i0Var instanceof o0) {
                    return J(f2, f3, ((o0) i0Var).f7199c);
                }
                p.j();
                return false;
            }
            androidx.compose.ui.geometry.d dVar = ((q0) i0Var).f7216c;
            float f4 = dVar.f6996a;
            long j2 = dVar.f7000f;
            long j3 = dVar.f7002h;
            long j4 = dVar.f7001g;
            float f5 = dVar.f6998d;
            float f6 = dVar.b;
            float f7 = dVar.f6997c;
            long j5 = dVar.f6999e;
            if (f2 >= f4 && f2 < f7 && f3 >= f6 && f3 < f5) {
                int i2 = (int) (j5 >> 32);
                int i3 = (int) (j2 >> 32);
                if (Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2) <= dVar.b()) {
                    int i4 = (int) (j3 >> 32);
                    int i5 = (int) (j4 >> 32);
                    if (Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4) <= dVar.b()) {
                        int i6 = (int) (j5 & 4294967295L);
                        int i7 = (int) (j3 & 4294967295L);
                        if (Float.intBitsToFloat(i7) + Float.intBitsToFloat(i6) <= dVar.a()) {
                            int i8 = (int) (j2 & 4294967295L);
                            int i9 = (int) (j4 & 4294967295L);
                            if (Float.intBitsToFloat(i9) + Float.intBitsToFloat(i8) <= dVar.a()) {
                                float fIntBitsToFloat = Float.intBitsToFloat(i2) + f4;
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i6) + f6;
                                float fIntBitsToFloat3 = f7 - Float.intBitsToFloat(i3);
                                float fIntBitsToFloat4 = Float.intBitsToFloat(i8) + f6;
                                float fIntBitsToFloat5 = f7 - Float.intBitsToFloat(i5);
                                float fIntBitsToFloat6 = f5 - Float.intBitsToFloat(i9);
                                float fIntBitsToFloat7 = f5 - Float.intBitsToFloat(i7);
                                float fIntBitsToFloat8 = Float.intBitsToFloat(i4) + f4;
                                if (f2 < fIntBitsToFloat && f3 < fIntBitsToFloat2) {
                                    return K(f2, f3, fIntBitsToFloat, fIntBitsToFloat2, dVar.f6999e);
                                }
                                if (f2 < fIntBitsToFloat8 && f3 > fIntBitsToFloat7) {
                                    return K(f2, f3, fIntBitsToFloat8, fIntBitsToFloat7, dVar.f7002h);
                                }
                                if (f2 > fIntBitsToFloat3 && f3 < fIntBitsToFloat4) {
                                    return K(f2, f3, fIntBitsToFloat3, fIntBitsToFloat4, dVar.f7000f);
                                }
                                if (f2 <= fIntBitsToFloat5 || f3 <= fIntBitsToFloat6) {
                                    return true;
                                }
                                return K(f2, f3, fIntBitsToFloat5, fIntBitsToFloat6, dVar.f7001g);
                            }
                        }
                    }
                }
                androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                androidx.compose.ui.graphics.l.d(lVarA, dVar);
                return J(f2, f3, lVarA);
            }
        }
        return false;
    }

    public static final boolean J(float f2, float f3, androidx.compose.ui.graphics.l lVar) {
        float f4 = f2 - 0.005f;
        float f5 = f3 - 0.005f;
        float f6 = f2 + 0.005f;
        float f7 = f3 + 0.005f;
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        Path$Direction path$Direction = Path$Direction.CounterClockwise;
        if (Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6) || Float.isNaN(f7)) {
            androidx.compose.ui.graphics.p.c("Invalid rectangle, make sure no value is NaN");
        }
        if (lVarA.b == null) {
            lVarA.b = new RectF();
        }
        RectF rectF = lVarA.b;
        rectF.getClass();
        rectF.set(f4, f5, f6, f7);
        Path path = lVarA.f7125a;
        RectF rectF2 = lVarA.b;
        rectF2.getClass();
        path.addRect(rectF2, androidx.compose.ui.graphics.p.b(path$Direction));
        androidx.compose.ui.graphics.l lVarA2 = androidx.compose.ui.graphics.p.a();
        lVarA2.j(lVar, lVarA, 1);
        boolean zIsEmpty = lVarA2.f7125a.isEmpty();
        lVarA2.l();
        lVarA.l();
        return !zIsEmpty;
    }

    public static final boolean K(float f2, float f3, float f4, float f5, long j2) {
        float f6 = f2 - f4;
        float f7 = f3 - f5;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return ((f7 * f7) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f6 * f6) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static float L(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static final void M(ImageCard imageCard, String str, in.swiggy.android.dls.imageloading.d dVar) {
        imageCard.getClass();
        str.getClass();
        dVar.getClass();
        o6.w(imageCard, dVar.b, dVar.f45172a.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
    }

    public static void N(in.swiggy.android.commonsui.glide.e eVar, String str, int i2, int i3, int i4, in.swiggy.android.track.v4.service.extension.maps.b bVar) {
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
        eVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        in.swiggy.android.commonsui.glide.d dVarP0 = ((in.swiggy.android.commonsui.glide.d) eVar.y().Y(str)).p0(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue));
        dVarP0.getClass();
        in.swiggy.android.commonsui.glide.d dVarF0 = dVarP0.f0((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().l());
        dVarF0.Q(new in.swiggy.android.track.v4.service.extension.maps.c(bVar, eVar, i2, i3, i4), null, dVarF0, f.f15609a);
    }

    public static float O(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return androidx.core.widget.d.c(edgeEffect, f2, f3);
        }
        androidx.core.widget.c.a(edgeEffect, f2, f3);
        return f2;
    }

    public static in.swiggy.android.services.network.model.a P(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String string = jSONArray.getString(i2);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            return new in.swiggy.android.services.network.model.a(arrayList);
        } catch (JSONException e2) {
            w.l("NetworkPreHeatWorker", e2);
            return null;
        }
    }

    public static final void Q(g0 g0Var) {
        g0Var.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    public static final TextColor R(String str, String str2) {
        if (str == null || StringsKt.T(str)) {
            str = str2;
        } else {
            Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
            if (patternCompile.matcher(str).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str)).matches()) {
                str = str2;
            }
        }
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    public static String S(int i2) {
        if (i2 != -1) {
            return i2 != 0 ? String.valueOf(i2) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    public static final long T(long j2, float f2, float f3, float f4, long j3) {
        int i2 = (int) (j2 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) - Float.intBitsToFloat(i2);
        int i3 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L)) - Float.intBitsToFloat(i3);
        float fIntBitsToFloat3 = (((fIntBitsToFloat * f2) + Float.intBitsToFloat(i2)) - (fIntBitsToFloat2 * f3)) + f4;
        float f5 = fIntBitsToFloat2 * f2;
        float fIntBitsToFloat4 = f5 + (fIntBitsToFloat * f3) + Float.intBitsToFloat(i3);
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L);
    }

    public static final c0 U(GridHeaderData gridHeaderData) {
        String title;
        Padding padding;
        Integer subtitleTopPadding;
        if (gridHeaderData != null && !gridHeaderData.getHideHeader() && (title = gridHeaderData.getTitle()) != null && title.length() != 0) {
            HeaderStyling headerStyling = gridHeaderData.getHeaderStyling();
            if ((headerStyling != null ? headerStyling.getImageStyle() : null) == null) {
                HeaderStyling headerStyling2 = gridHeaderData.getHeaderStyling();
                if (headerStyling2 == null || (padding = headerStyling2.getPadding()) == null) {
                    padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                CollapseConfig collapseConfig = gridHeaderData.getCollapseConfig();
                CTA action = gridHeaderData.getAction();
                HeaderStyling headerStyling3 = gridHeaderData.getHeaderStyling();
                TextStyleV2 textStyleV2H = y.h(headerStyling3 != null ? headerStyling3.getTitleTypography() : null, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD);
                HeaderStyling headerStyling4 = gridHeaderData.getHeaderStyling();
                TextStyleV2 textStyleV2H2 = y.h(headerStyling4 != null ? headerStyling4.getSubtitleTypography() : null, TextStyleV2.BODY1_NEUTRAL_REGULAR);
                String title2 = gridHeaderData.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                textStyleV2H.getClass();
                Set set = y.f71787a;
                if (set.contains(textStyleV2H)) {
                    Locale locale = Locale.ROOT;
                    title2 = o6.q(locale, title2, locale);
                }
                String subtitle = gridHeaderData.getSubtitle();
                String strQ = subtitle != null ? subtitle : "";
                textStyleV2H2.getClass();
                if (set.contains(textStyleV2H2)) {
                    Locale locale2 = Locale.ROOT;
                    strQ = o6.q(locale2, strQ, locale2);
                }
                String str = strQ;
                h0 h0Var = new h0(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
                HeaderStyling headerStyling5 = gridHeaderData.getHeaderStyling();
                TextColor textColorR = R(headerStyling5 != null ? headerStyling5.getTitleColor() : null, "text_color_highest_emphasis");
                HeaderStyling headerStyling6 = gridHeaderData.getHeaderStyling();
                TextColor textColorR2 = R(headerStyling6 != null ? headerStyling6.getSubtitleColor() : null, "text_color_med_emphasis");
                HeaderStyling headerStyling7 = gridHeaderData.getHeaderStyling();
                String str2 = title2;
                return new c0(str2, str2, str, null, null, new e2(40.0f), new e2(40.0f), null, null, null, null, textStyleV2H, textStyleV2H2, textColorR, textColorR2, h0Var, (headerStyling7 == null || (subtitleTopPadding = headerStyling7.getSubtitleTopPadding()) == null) ? 4.0f : subtitleTopPadding.intValue(), null, GridContentAlignmentUi.Start, false, null, false, false, null, null, collapseConfig != null && collapseConfig.getEnabled(), collapseConfig != null && collapseConfig.isCollapsed(), action != null ? action.getText() : null, (action == null || kotlin.text.x.q(action.getType(), CTAData.TYPE_TRANSITION, true)) ? false : true);
            }
        }
        return null;
    }

    public static final void V(in.swiggy.android.track.v4.service.s sVar) {
        Bitmap bitmapU = u(sVar, null, sVar.q, in.swiggy.android.track.i.batched_order_icon);
        if (bitmapU == null) {
            return;
        }
        ArrayList arrayList = sVar.s;
        if (arrayList.isEmpty()) {
            return;
        }
        ((com.google.android.gms.maps.model.e) arrayList.get(0)).d(in.swiggy.android.widget.clustercard.di.a.o(bitmapU));
    }

    public static final void W(int i2, int i3, List list) {
        if (i2 <= 0) {
            return;
        }
        int iD = r.d(i2 - i3, 0, i2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.dls.common_component_kit.util.viewAnimationHelper.d dVar = (in.swiggy.dls.common_component_kit.util.viewAnimationHelper.d) it.next();
            View view = dVar.f79790a;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                int i4 = dVar.b - iD;
                int minimumHeight = view.getMinimumHeight();
                if (i4 < minimumHeight) {
                    i4 = minimumHeight;
                }
                layoutParams.height = i4;
                view.requestLayout();
            }
        }
    }

    public static final void a(q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1847976473);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarG = n2.g(qVar, 82.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarG);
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
            n nVar = n.b;
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 77.0f, 13.0f));
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 29.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 99.0f, 16.0f));
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 56.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 27.0f, 11.0f));
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 69.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 45.0f, 13.0f));
            h(8.0f, 6, i0Var, n2.p(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 53.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 76.0f, 32.0f));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 18);
        }
    }

    public static final void b(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1725554025);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(n2.e(nVar, 1.0f), 82.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarM);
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
            a(j2.a(nVar, 1.0f), i0Var, 0);
            n1.a(i0Var, n2.s(nVar, 16.0f));
            a(j2.a(nVar, 1.0f), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 6);
        }
    }

    public static final void c(q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-371882924);
        int i3 = i2 | 6;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            qVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(qVar, 1.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarM);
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
            h(16.0f, 6, i0Var, androidx.compose.foundation.layout.c.a(1.0f, n2.e(j2.a(qVar, 1.0f), 1.0f), false));
            n1.a(i0Var, n2.s(qVar, 16.0f));
            h(16.0f, 6, i0Var, androidx.compose.foundation.layout.c.a(1.0f, n2.e(j2.a(qVar, 1.0f), 1.0f), false));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 17);
        }
    }

    public static final void d(String str, String str2, String str3, boolean z, boolean z2, ThemeType themeType, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        ThemeType themeType2;
        Function0 function1;
        boolean z3;
        ThemeColorMode themeColorMode;
        str.getClass();
        str2.getClass();
        str3.getClass();
        themeType.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1186910526);
        int i3 = 16;
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(str3) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z2) ? 16384 : 8192) | (i0Var.e(themeType.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function0) ? 1048576 : 524288);
        if (i0Var.Z(i4 & 1, (i4 & 599187) != 599186)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.action_select_delivery_instructions_switch_button);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.action_unselect_delivery_instructions_switch_button);
            if (!z) {
                strA2 = strA;
            }
            boolean z4 = (i4 & 3670016) == 1048576;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z4 || objU == w0Var) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(28, function0);
                i0Var.t0(objU);
            }
            n nVar = n.b;
            q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.k(nVar, z2, strA2, null, null, (Function0) objU, 12), 16.0f, 14.0f, 16.0f, 14.0f);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.search.result.overlays.x(i3);
                i0Var.t0(objU2);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarN, true, (Function1) objU2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            i0Var.k0(604399723);
            coil.compose.j jVarH = coil.compose.b.h(str3, i0Var, 8);
            i0Var.s(false);
            androidx.compose.foundation.p.a(jVarH, null, n2.s(n2.g(nVar, 28.0f), 28.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 432, 120);
            q qVarH = androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true);
            int i5 = 0;
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            z2 z2Var = d0.f5512a;
            long jD = ((androidx.compose.material.c0) i0Var.k(z2Var)).d();
            z2 z2Var2 = s5.b;
            in.swiggy.android.commons.utils.c.p(str, null, jD, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var.k(z2Var2)).f5932i, false, i0Var, i4 & 14, 0, 196602);
            in.swiggy.android.commons.utils.c.p(str2, com.google.android.gms.ads.y.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 0.7f), ((androidx.compose.material.c0) i0Var.k(z2Var)).d(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var.k(z2Var2)).f5933j, false, i0Var, ((i4 >> 3) & 14) | 48, 0, 196600);
            i0Var = i0Var;
            i0Var.s(true);
            if (z2) {
                i0Var.j0(626115458);
                themeType2 = themeType;
                if (themeType2 == ThemeType.INSTAMART_LIGHT) {
                    themeColorMode = ThemeColorMode.InstamartLight;
                } else {
                    themeColorMode = themeType2 == ThemeType.TOING ? ThemeColorMode.TOING : ThemeColorMode.Light;
                }
                z3 = z;
                function1 = function0;
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(894269774, new in.swiggy.android.composer.feature.deliveryInstructions.ui.e(z3, function1, i5), i0Var), i0Var, 48);
            } else {
                z3 = z;
                themeType2 = themeType;
                function1 = function0;
                i0Var.j0(623277284);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            themeType2 = themeType;
            function1 = function0;
            z3 = z;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e4(str, str2, str3, z3, z2, themeType2, function1, i2);
        }
    }

    public static final void e(q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2016380606);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            androidx.compose.animation.core.h0 h0VarB = androidx.compose.animation.core.u1.b(androidx.compose.animation.core.u1.h("menu_full_shimmer", i0Var, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1200, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), "menu_full_shimmer_progress", i0Var, 29112, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            k0 k0Var = n2.f3607c;
            q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.p.d(qVar.then(k0Var), jQ1, i0.b));
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.meals.compose.factory.f(9);
                i0Var.t0(objU);
            }
            q qVarA = androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarA);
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
            q qVarB2 = h.b(i0.h(k0Var, new in.swiggy.android.widget.meals.compose.factory.f(10)), new in.swiggy.android.dls.compose.tooltip.g(((Number) h0VarB.getValue()).floatValue(), jQ1, 3));
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarB2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            q qVarV = n2.v(qVarE, fVar, true);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            k kVarM3 = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarV);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            g(i0Var, 0);
            n1.a(i0Var, n2.g(nVar, 16.0f));
            h(12.0f, 54, i0Var, n2.g(n2.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 1.0f), 46.0f));
            n1.a(i0Var, n2.g(nVar, 12.0f));
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            k kVarM4 = i0Var.m();
            q qVarD4 = j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            h(8.0f, 54, i0Var, n2.p(nVar, 84.0f, 32.0f));
            n1.a(i0Var, n2.s(nVar, 8.0f));
            h(8.0f, 54, i0Var, n2.p(nVar, 84.0f, 32.0f));
            com.swiggy.assure.v1.x0.u(i0Var, true, nVar, 27.0f, i0Var);
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 148.0f, 20.0f));
            n1.a(i0Var, n2.g(nVar, 17.0f));
            c(null, i0Var, 0);
            b(i0Var, 0);
            n1.a(i0Var, n2.g(nVar, 20.0f));
            c(null, i0Var, 0);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 16);
        }
    }

    public static final void f(String str, in.swiggy.android.dls.imageloading.h hVar, int i2, float f2, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var;
        str.getClass();
        hVar.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1817726398);
        int i4 = (i0Var2.g(str) ? 4 : 2) | i3 | (i0Var2.g(hVar) ? 32 : 16) | (i0Var2.e(i2) ? 256 : 128);
        if ((i3 & 3072) == 0) {
            i4 |= i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i5 = i4 | (i0Var2.g(null) ? 16384 : 8192) | (i0Var2.g(null) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if ((74899 & i5) == 74898 && i0Var2.I()) {
            i0Var2.c0();
            i0Var = i0Var2;
        } else {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            i0Var2.j0(-1746271574);
            boolean z = ((i5 & 14) == 4) | ((i5 & 112) == 32) | ((i5 & 896) == 256);
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = hVar.b(i2, 0, str);
                i0Var2.t0(objU);
            }
            i0Var2.s(false);
            coil.request.i iVar = new coil.request.i(context);
            iVar.f13340c = (String) objU;
            coil.request.k kVarB = iVar.b();
            i0Var2.j0(-1216601575);
            i0Var2.s(false);
            i0Var2.j0(-1216599815);
            i0Var2.s(false);
            i0Var = i0Var2;
            coil.compose.l.b(kVarB, null, n2.z(n2.g(n.b, f2), null, 3), null, null, null, null, null, null, o.b, null, i0Var, 48, 6, 15328);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.g(str, hVar, i2, f2, i3);
        }
    }

    public static final void g(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1453742148);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            n nVar = n.b;
            q qVarG = n2.g(n2.e(nVar, 1.0f), 250.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(qVarG, wVar.r0(), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, 28.0f, 3));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarD);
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
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(18.0f, n2.g(n2.e(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), 12.0f), 1.0f), 144.0f), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarI, wVar2.Q1(), i0.b), i0Var, 0);
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, 28.0f, 126.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 210.0f, 20.0f));
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, 28.0f, 152.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 170.0f, 16.0f));
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.menu.full.shimmer.compose.a.ic_menu_full_shimmer_one_logo, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA0, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 28.0f, 196.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 32.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.a0.c(0.2f, wVar3.I(), 14), 5), i0Var, 440, 56);
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, 68.5f, 196.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 113.0f, 13.0f));
            h(50.0f, 54, i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, 68.5f, 213.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 62.0f, 11.0f));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 7);
        }
    }

    public static final void h(float f2, int i2, androidx.compose.runtime.m mVar, q qVar) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-593098195);
        if ((i2 & 48) == 0) {
            i3 = (i0Var.g(qVar) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(f2, qVar, i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarI, wVar.r0(), i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.toing.w(f2, qVar, i2, i4);
        }
    }

    public static final void i(String str, boolean z, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-367285292);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            q qVarA = h.a(n2.e(n.b, 1.0f), new androidx.compose.foundation.text.c(i0.b(436340236), 13));
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            f0.c(qVarA, fVarD, wVar.Q1(), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(706325239, new in.swiggy.android.dosplitbill.presentation.ui.components.g(qVar, z, str, function0), i0Var), i0Var, 1769472, 24);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dosplitbill.presentation.ui.components.g(str, z, function0, qVar, i2);
        }
    }

    public static String j(Context context) {
        String string = Settings.Secure.getString(context != null ? context.getContentResolver() : null, "android_id");
        if (string != null && string.length() != 0) {
            Locale locale = Locale.ROOT;
            locale.getClass();
            if (string != null) {
                String lowerCase = string.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type java.lang.String");
                    return null;
                }
                if (!lowerCase.contentEquals("9774d56d682e549c")) {
                    return string;
                }
            } else {
                com.google.gson.internal.c.s("null cannot be cast to non-null type java.lang.String");
            }
        }
        return null;
    }

    public static String k(String str) {
        Field field;
        Field field2;
        try {
            ClassLoader classLoader = d.class.getClassLoader();
            Object obj = null;
            Class<?> clsLoadClass = classLoader != null ? classLoader.loadClass(str) : null;
            StringBuilder sb = new StringBuilder("Version Name");
            sb.append((clsLoadClass == null || (field2 = clsLoadClass.getField("VERSION_NAME")) == null) ? null : field2.get(clsLoadClass));
            m(sb.toString());
            if (clsLoadClass != null && (field = clsLoadClass.getField("VERSION_NAME")) != null) {
                obj = field.get(clsLoadClass);
            }
            return String.valueOf(obj);
        } catch (Exception e2) {
            m(e.class.getCanonicalName() + "Exception " + e2.getMessage());
            return "";
        }
    }

    public static b2 l(Context context) {
        ArrayList arrayList = new ArrayList();
        String property = System.getProperty("os.arch");
        if (property != null) {
            arrayList.add(property);
        }
        b2 b2Var = new b2();
        String str = "";
        b2Var.f20060a = "";
        b2Var.f20061c = "";
        b2Var.f20062d = "";
        b2Var.f20064f = "";
        b2Var.f20065g = "";
        b2Var.f20067i = "";
        b2Var.f20069k = "";
        b2Var.f20070l = "";
        b2Var.f20071m = "";
        b2Var.f20060a = String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        b2Var.f20061c = Build.BRAND;
        ActivityManager.MemoryInfo memoryInfo = null;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        Integer numValueOf = intentRegisterReceiver != null ? Integer.valueOf(intentRegisterReceiver.getIntExtra("plugged", -1)) : null;
        b2Var.b = (numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 4);
        Object systemService = context.getSystemService("connectivity");
        if (systemService == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.net.ConnectivityManager");
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        if (connectivityManager.getActiveNetwork() != null) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(0)) {
                    str = Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE;
                } else if (networkCapabilities.hasTransport(1)) {
                    str = "wifi";
                } else {
                    str = networkCapabilities.hasTransport(3) ? CarrierType.ETHERNET : "no internet";
                }
            }
        } else {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                activeNetworkInfo.getType();
            }
        }
        b2Var.f20062d = str;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo2);
                memoryInfo = memoryInfo2;
            }
        } catch (Throwable unused) {
        }
        if (memoryInfo != null) {
            b2Var.f20068j = Long.valueOf(memoryInfo.totalMem);
            b2Var.f20063e = Long.valueOf(memoryInfo.availMem);
            b2Var.f20066h = Boolean.valueOf(memoryInfo.lowMemory);
        }
        b2Var.f20064f = j(context);
        b2Var.f20065g = Locale.getDefault().getDisplayLanguage();
        b2Var.f20067i = Build.MANUFACTURER;
        b2Var.f20069k = Build.MODEL;
        b2Var.f20070l = Build.ID;
        b2Var.f20071m = Settings.Global.getString(context.getContentResolver(), "device_name");
        return b2Var;
    }

    public static void m(String str) {
        int iMin;
        if (str == null || str.length() == 0) {
            return;
        }
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int iQ = StringsKt.Q(str, '\n', i2, 4);
            if (iQ == -1) {
                iQ = length;
            }
            while (true) {
                iMin = Math.min(iQ, i2 + 4000);
                if (Log.isLoggable("PAYU", 2)) {
                    LogInstrumentation.v("PAYU", str.substring(i2, iMin));
                }
                if (iMin >= iQ) {
                    break;
                } else {
                    i2 = iMin;
                }
            }
            i2 = iMin + 1;
        }
    }

    public static com.facebook.appevents.ml.d n(JSONObject jSONObject) {
        float[] fArr;
        float[] fArr2;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("use_case");
            String string2 = jSONObject.getString("asset_uri");
            String strOptString = jSONObject.optString("rules_uri", null);
            int i2 = jSONObject.getInt("version_id");
            com.facebook.appevents.ml.f fVar = com.facebook.appevents.ml.f.f16198a;
            JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
            Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
            if (set.contains(com.facebook.appevents.ml.f.class)) {
                fArr2 = null;
            } else {
                try {
                    if (set.contains(fVar) || jSONArray == null) {
                        fArr = null;
                        fArr2 = fArr;
                    } else {
                        try {
                            fArr = new float[jSONArray.length()];
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                try {
                                    String string3 = jSONArray.getString(i3);
                                    string3.getClass();
                                    fArr[i3] = Float.parseFloat(string3);
                                } catch (JSONException unused) {
                                }
                            }
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, fVar);
                            fArr = null;
                        }
                        fArr2 = fArr;
                    }
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.ml.f.class);
                    fArr2 = null;
                }
            }
            string.getClass();
            string2.getClass();
            return new com.facebook.appevents.ml.d(string, string2, strOptString, i2, fArr2);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static final String o(String str) {
        str.getClass();
        return CollectionsKt.b0(StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 0, 6, null), " ", null, null, new in.swiggy.android.dagger.generated.c(17), 30);
    }

    public static final void p() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        defpackage.e.f("Compose navigation state must be accessed from the main thread");
    }

    public static final void q(in.swiggy.android.track.v4.service.s sVar) {
        ArrayList<com.google.android.gms.maps.model.e> arrayList = sVar.s;
        for (com.google.android.gms.maps.model.e eVar : arrayList) {
            eVar.getClass();
            try {
                eVar.f21305a.zzB(false);
                eVar.c();
            } catch (RemoteException e2) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                return;
            }
        }
        arrayList.clear();
    }

    public static String r(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            return bundle != null ? bundle.getString(context.getString(b.payu_sentry_url), "https://sentry.payu.in/api/32/store/") : "https://sentry.payu.in/api/32/store/";
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023 A[Catch: NameNotFoundException -> 0x001e, TryCatch #0 {NameNotFoundException -> 0x001e, blocks: (B:4:0x000d, B:6:0x0013, B:11:0x0023, B:13:0x0027, B:15:0x0035, B:18:0x003c, B:19:0x004c, B:21:0x0052), top: B:25:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[Catch: NameNotFoundException -> 0x001e, LOOP:0: B:19:0x004c->B:21:0x0052, LOOP_END, TRY_LEAVE, TryCatch #0 {NameNotFoundException -> 0x001e, blocks: (B:4:0x000d, B:6:0x0013, B:11:0x0023, B:13:0x0027, B:15:0x0035, B:18:0x003c, B:19:0x004c, B:21:0x0052), top: B:25:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public static ArrayList s(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        String string;
        Iterator it;
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.payu.");
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
                } else {
                    applicationInfo = null;
                }
                bundle = applicationInfo != null ? applicationInfo.metaData : null;
                if (bundle != null && (string = bundle.getString(context.getString(b.payu_sentry_package_name), "")) != null && !StringsKt.T(string)) {
                    it = StringsKt__StringsKt.split$default(string, new String[]{CLConstants.SALT_DELIMETER}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                LogInstrumentation.v(AgentHealth.DEFAULT_KEY, String.valueOf(e2.getMessage()));
            }
        } else {
            applicationInfo = null;
            if (applicationInfo != null) {
            }
            if (bundle != null) {
                it = StringsKt__StringsKt.split$default(string, new String[]{CLConstants.SALT_DELIMETER}, false, 0, 6, null).iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            }
        }
        return arrayList;
    }

    public static void t(com.facebook.appevents.ml.d dVar, ArrayList arrayList) {
        File[] fileArrListFiles;
        String str = dVar.f16190a;
        int i2 = dVar.f16192d;
        File fileA = com.facebook.appevents.ml.h.a();
        if (fileA != null && (fileArrListFiles = fileA.listFiles()) != null && fileArrListFiles.length != 0) {
            String str2 = str + '_' + i2;
            for (File file : fileArrListFiles) {
                String name = file.getName();
                name.getClass();
                if (kotlin.text.x.x(name, str, false) && !kotlin.text.x.x(name, str2, false)) {
                    file.delete();
                }
            }
        }
        String str3 = str + '_' + i2;
        String str4 = dVar.b;
        b0 b0Var = new b0(arrayList, 13);
        File file2 = new File(com.facebook.appevents.ml.h.a(), str3);
        if (str4 == null || file2.exists()) {
            b0Var.b(file2);
        } else {
            AsyncTaskInstrumentation.execute(new com.facebook.appevents.internal.k(str4, file2, b0Var), new String[0]);
        }
    }

    public static final Bitmap u(in.swiggy.android.track.v4.service.s sVar, Bitmap bitmap, String str, int i2) {
        Context context = sVar.f67289d.getF30397e();
        if (context == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.android.track.k.map_marker_annotation_view, (ViewGroup) null, false);
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(in.swiggy.android.track.j.marker_image_view);
        if (bitmap != null) {
            appCompatImageView.setImageBitmap(bitmap);
        } else {
            appCompatImageView.setImageResource(i2);
        }
        DlsTextView dlsTextView = (DlsTextView) viewInflate.findViewById(in.swiggy.android.track.j.annotation_text);
        dlsTextView.setVisibility(8);
        if (str != null && !StringsKt.T(str)) {
            dlsTextView.setVisibility(0);
            dlsTextView.setText(str);
        }
        viewInflate.measure(0, 0);
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1, PorterDuff.Mode.SRC_IN);
        Drawable background = viewInflate.getBackground();
        if (background != null) {
            background.draw(canvas);
        }
        viewInflate.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static final com.google.android.gms.maps.model.e v(in.swiggy.android.track.v4.service.s sVar, String str, int i2, LatLng latLng, boolean z, in.swiggy.android.track.v4.utils.f fVar) {
        Bitmap bitmapU;
        com.google.android.gms.maps.g gVar = sVar.f67297l;
        if (gVar != null && (bitmapU = u(sVar, null, str, i2)) != null) {
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmapU);
            markerOptions.x1(latLng);
            markerOptions.f21243i = z;
            markerOptions.a(0.5f);
            com.google.android.gms.maps.model.e eVarB = gVar.b(markerOptions);
            if (eVarB != null) {
                eVarB.g(fVar);
                return eVarB;
            }
        }
        return null;
    }

    public static float w(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? androidx.core.widget.d.b(edgeEffect) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final SpannableString x(TextSpan textSpan, int i2, in.swiggy.android.commonsui.view.fonts.d dVar) {
        SpannableString spannableString = new SpannableString(textSpan != null ? textSpan.getText() : null);
        spannableString.setSpan(new ForegroundColorSpan(in.swiggy.android.instamart_widgets.di.b.V(textSpan != null ? textSpan.getColor() : null, i2)), 0, spannableString.length(), 17);
        if (Intrinsics.e(textSpan != null ? textSpan.getBold() : null, Boolean.TRUE) && dVar != null) {
            spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.Bold)), 0, spannableString.length(), 17);
        }
        return spannableString;
    }

    public static final SpannableString y(List list, int i2, in.swiggy.android.commonsui.view.fonts.d dVar) {
        String strE;
        String strE2;
        ArrayList arrayList = new ArrayList();
        String strL = "";
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TextSpan textSpan = (TextSpan) it.next();
                arrayList.add(Integer.valueOf(strL.length()));
                strL = com.airbnb.lottie.compose.a.l(strL, textSpan != null ? textSpan.getText() : null);
            }
        }
        SpannableString spannableString = new SpannableString(strL);
        if (strL.length() > 0 && list != null) {
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                TextSpan textSpan2 = (TextSpan) obj;
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(in.swiggy.android.instamart_widgets.di.b.V(textSpan2 != null ? textSpan2.getColor() : null, i2));
                Object obj2 = arrayList.get(i3);
                obj2.getClass();
                spannableString.setSpan(foregroundColorSpan, ((Number) obj2).intValue(), ((Number) arrayList.get(i3)).intValue() + ((textSpan2 == null || (strE2 = textSpan2.getText()) == null) ? 0 : strE2.length()), 17);
                if (Intrinsics.e(textSpan2 != null ? textSpan2.getBold() : null, Boolean.TRUE) && dVar != null) {
                    androidx.compose.ui.text.android.style.l lVar = new androidx.compose.ui.text.android.style.l(dVar.a(Font.Bold));
                    Object obj3 = arrayList.get(i3);
                    obj3.getClass();
                    spannableString.setSpan(lVar, ((Number) obj3).intValue(), ((Number) arrayList.get(i3)).intValue() + ((textSpan2 == null || (strE = textSpan2.getText()) == null) ? 0 : strE.length()), 17);
                }
                i3 = i4;
            }
        }
        return spannableString;
    }

    public static Intent z(ContextWrapper contextWrapper, String str) {
        contextWrapper.getClass();
        str.getClass();
        Intent intentA = A(contextWrapper, str);
        intentA.putExtra("is_for_refunds", true);
        return intentA;
    }
}
