package org.slf4j.helpers;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.textclassifier.TextClassification;
import android.widget.LinearLayout;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.animation.core.j0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.text.g1;
import androidx.compose.material.k1;
import androidx.compose.material.m2;
import androidx.compose.material.r0;
import androidx.compose.material.x4;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.core.app.a1;
import androidx.core.view.x0;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.h;
import com.android.volley.p;
import com.facebook.internal.x;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyFCMListenerService;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.nh;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dodineoutwidgets.models.TagDisplayType;
import in.swiggy.android.feature.print.viewmodels.d0;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.menu.common.components.compose.MenuItemGradientDirection;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$DismissSource;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$FailureReason;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageFailureReason;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageSlot;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageSource;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageStatus;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$PermissionEvent;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$SkipReason;
import in.swiggy.android.notificationkit.utils.i;
import in.swiggy.android.notificationkit.utils.k;
import in.swiggy.android.services.ChatBubbleServiceV2;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.track.editreceiverdetails.data.FieldUpdateState;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.dls.componentkit.l;
import java.io.IOException;
import java.io.InputStream;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.k0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import org.apache.commons.io.FilenameUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f90832a = null;
    public static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f90833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f90834d;

    public static PendingIntent A(Context context, Intent intent) {
        return PendingIntent.getActivity(context, 0, intent, 201326592);
    }

    public static MiniOverlayFragment B(Bundle bundle) {
        MiniOverlayFragment miniOverlayFragment = new MiniOverlayFragment();
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("dismissWithActivity", false);
        miniOverlayFragment.setArguments(bundle);
        return miniOverlayFragment;
    }

    public static com.android.volley.e C(h hVar, List list) {
        com.android.volley.a cacheEntry = hVar.getCacheEntry();
        if (cacheEntry == null) {
            return new com.android.volley.e(null, true, list);
        }
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(((com.android.volley.c) it.next()).f14892a);
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List list2 = cacheEntry.f14885h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (com.android.volley.c cVar : cacheEntry.f14885h) {
                    if (!treeSet.contains(cVar.f14892a)) {
                        arrayList.add(cVar);
                    }
                }
            }
        } else if (!cacheEntry.f14884g.isEmpty()) {
            for (Map.Entry entry : cacheEntry.f14884g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new com.android.volley.c((String) entry.getKey(), (String) entry.getValue()));
                }
            }
        }
        return new com.android.volley.e(cacheEntry.f14879a, true, arrayList);
    }

    public static JSONObject D(Context context) throws JSONException {
        context.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("landing_url", "");
        jSONObject.put("notification_source", "");
        jSONObject.put("notification_service", "");
        jSONObject.putOpt("device_manufacturer", Build.MANUFACTURER);
        jSONObject.putOpt("device_model_number", Build.MODEL);
        jSONObject.putOpt("network_provider", ((TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)).getNetworkOperatorName());
        jSONObject.putOpt("android_version", Build.VERSION.RELEASE);
        jSONObject.putOpt("network_type", m.z(context));
        jSONObject.put("notification_id", "");
        return jSONObject;
    }

    public static final void E(LifecycleOwner lifecycleOwner, z zVar, in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b bVar, in.swiggy.android.crosspollination.feature.bottommediasheet.a aVar) {
        bVar.getClass();
        in.swiggy.android.crosspollination.databinding.b bVar2 = zVar instanceof in.swiggy.android.crosspollination.databinding.b ? (in.swiggy.android.crosspollination.databinding.b) zVar : null;
        if (bVar2 != null) {
            bVar2.J(lifecycleOwner);
            bVar2.Z(bVar);
            bVar2.x.setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(aVar, 2));
        }
    }

    public static byte[] F(InputStream inputStream, int i2, com.android.volley.toolbox.a aVar) throws Throwable {
        byte[] bArrA;
        com.android.volley.toolbox.f fVar = new com.android.volley.toolbox.f(aVar, i2);
        try {
            bArrA = aVar.a(1024);
            while (true) {
                try {
                    int i3 = inputStream.read(bArrA);
                    if (i3 == -1) {
                        break;
                    }
                    fVar.write(bArrA, 0, i3);
                } catch (Throwable th) {
                    th = th;
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        p.d("Error occurred when closing InputStream", new Object[0]);
                    }
                    aVar.b(bArrA);
                    fVar.close();
                    throw th;
                }
            }
            byte[] byteArray = fVar.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                p.d("Error occurred when closing InputStream", new Object[0]);
            }
            aVar.b(bArrA);
            fVar.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArrA = null;
        }
    }

    public static final void G(androidx.compose.foundation.text.contextmenu.builder.a aVar, Object obj, String str, int i2, Function1 function1) {
        aVar.f4583a.a(new androidx.compose.foundation.text.contextmenu.data.d(obj, str, i2, function1));
    }

    public static String H(Collection collection) {
        StringBuilder sb = new StringBuilder();
        Object[] array = collection.toArray();
        for (int i2 = 0; i2 < array.length; i2++) {
            if (i2 != 0) {
                if (i2 < array.length - 1) {
                    sb.append(", ");
                } else if (i2 == array.length - 1) {
                    sb.append(" or ");
                }
            }
            sb.append(array[i2].toString());
        }
        return sb.toString();
    }

    public static JSONObject I(Context context, int i2, String str) throws JSONException {
        JSONObject jSONObjectD = D(context);
        jSONObjectD.putOpt("notification_source", "live_update");
        jSONObjectD.putOpt("category", str);
        jSONObjectD.putOpt("notification_id", String.valueOf(i2));
        return jSONObjectD;
    }

    public static void J(DeepLinkActivity deepLinkActivity, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, Bundle bundle) {
        try {
            JSONObject jSONObjectD = D(deepLinkActivity);
            jSONObjectD.put("notification_source", "icon_shortcuts");
            jSONObjectD.putOpt("landing_url", str2);
            jSONObjectD.put("item_id", str);
            v(jSONObjectD, bundle);
            jSONObjectD.put("notification_source", "icon_shortcuts");
            jSONObjectD.putOpt("landing_url", str2);
            jSONObjectD.put("item_id", str);
            U(aVar, "push_notification_clicked", jSONObjectD);
        } catch (Exception e2) {
            w.l("PnAnalyticsEventUtils", e2);
        }
    }

    public static void K(Context context, Bundle bundle, in.swiggy.android.analytics.interfaces.a aVar) throws JSONException {
        context.getClass();
        String string = bundle.getString("landing_activity");
        if (string == null || string.length() == 0) {
            return;
        }
        JSONObject jSONObjectD = D(context);
        f0(bundle.getString("landing_activity"), bundle.getString("pushFrom"), bundle.getString("category"), bundle.getString("rating_type"), bundle.getString("metaInfo"), jSONObjectD);
        U(aVar, "push_notification_clicked", jSONObjectD);
    }

    public static void L(Context context, in.swiggy.android.analytics.interfaces.a aVar, int i2, LiveUpdateTracker$DismissSource liveUpdateTracker$DismissSource, String str, String str2) {
        context.getClass();
        aVar.getClass();
        liveUpdateTracker$DismissSource.getClass();
        u(aVar, true, liveUpdateTracker$DismissSource == LiveUpdateTracker$DismissSource.BACKEND ? "dismiss" : "dismiss-user", j(i2, context, str, str2));
    }

    public static void M(Context context, in.swiggy.android.analytics.interfaces.a aVar, String str, int i2, LiveUpdateTracker$ImageSlot liveUpdateTracker$ImageSlot, LiveUpdateTracker$ImageStatus liveUpdateTracker$ImageStatus, LiveUpdateTracker$ImageSource liveUpdateTracker$ImageSource, LiveUpdateTracker$ImageFailureReason liveUpdateTracker$ImageFailureReason) throws JSONException {
        context.getClass();
        aVar.getClass();
        str.getClass();
        liveUpdateTracker$ImageSlot.getClass();
        liveUpdateTracker$ImageStatus.getClass();
        JSONObject jSONObjectI = I(context, i2, str);
        jSONObjectI.putOpt("live_update_image_slot", liveUpdateTracker$ImageSlot.name());
        jSONObjectI.putOpt("live_update_image_status", liveUpdateTracker$ImageStatus.name());
        jSONObjectI.putOpt("live_update_image_source", liveUpdateTracker$ImageSource != null ? liveUpdateTracker$ImageSource.name() : null);
        jSONObjectI.putOpt("live_update_image_failure_reason", liveUpdateTracker$ImageFailureReason != null ? liveUpdateTracker$ImageFailureReason.name() : null);
        W(aVar, "live-update-hero-image", jSONObjectI);
    }

    public static void N(Context context, in.swiggy.android.analytics.interfaces.a aVar, int i2, String str, String str2) {
        context.getClass();
        aVar.getClass();
        u(aVar, false, "-", j(i2, context, str, str2));
    }

    public static void O(Context context, in.swiggy.android.analytics.interfaces.a aVar, String str, LiveUpdateTracker$PermissionEvent liveUpdateTracker$PermissionEvent, i iVar) throws JSONException {
        String str2;
        context.getClass();
        aVar.getClass();
        str.getClass();
        liveUpdateTracker$PermissionEvent.getClass();
        int i2 = k.f60457a[liveUpdateTracker$PermissionEvent.ordinal()];
        if (i2 == 1) {
            str2 = "live-update-permission-prompt-shown";
        } else if (i2 == 2) {
            str2 = "live-update-permission-granted";
        } else if (i2 == 3) {
            str2 = "live-update-permission-denied";
        } else if (i2 == 4) {
            str2 = "live-update-permission-settings-opened";
        } else {
            if (i2 != 5) {
                androidx.work.impl.model.p.j();
                return;
            }
            str2 = "live-update-permission-cooldown-skipped";
        }
        JSONObject jSONObjectI = I(context, 0, str);
        jSONObjectI.putOpt("live_update_permission_gate", iVar != null ? iVar.getClass().getSimpleName() : null);
        W(aVar, str2, jSONObjectI);
    }

    public static void P(Context context, in.swiggy.android.analytics.interfaces.a aVar, String str, int i2, LiveUpdateTracker$SkipReason liveUpdateTracker$SkipReason) throws JSONException {
        context.getClass();
        aVar.getClass();
        str.getClass();
        liveUpdateTracker$SkipReason.getClass();
        JSONObject jSONObjectI = I(context, i2, str);
        jSONObjectI.putOpt("live_update_skip_reason", liveUpdateTracker$SkipReason.name());
        W(aVar, "live-update-render-skipped", jSONObjectI);
    }

    public static void Q(Context context, in.swiggy.android.analytics.interfaces.a aVar, String str, int i2, String str2, String str3, LiveUpdateTracker$FailureReason liveUpdateTracker$FailureReason) throws JSONException {
        context.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        liveUpdateTracker$FailureReason.getClass();
        JSONObject jSONObjectI = I(context, i2, str);
        jSONObjectI.putOpt("landing_url", str3);
        jSONObjectI.putOpt("live_update_action_key", str2);
        jSONObjectI.putOpt("live_update_route_fail_reason", liveUpdateTracker$FailureReason.name());
        W(aVar, "live-update-route-failed", jSONObjectI);
    }

    public static void R(Context context, in.swiggy.android.analytics.interfaces.a aVar, int i2, String str, String str2, String str3, String str4, String str5) throws JSONException {
        context.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        JSONObject jSONObjectJ = j(i2, context, str4, str5);
        jSONObjectJ.putOpt("landing_url", str2);
        if (str3 != null) {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                str = str3;
            }
        }
        u(aVar, true, str, jSONObjectJ);
    }

    public static void S(Context context, Bundle bundle, in.swiggy.android.analytics.interfaces.a aVar) {
        bundle.getClass();
        try {
            JSONObject jSONObjectD = D(context);
            jSONObjectD.put("notification_source", "MoEngage");
            jSONObjectD.put("gcm_campaign_id", bundle.getString("gcm_campaign_id"));
            jSONObjectD.put("landing_url", bundle.getString("gcm_webUrl"));
            U(aVar, "push_notification_clicked", jSONObjectD);
        } catch (Exception e2) {
            w.l("PnAnalyticsEventUtils", e2);
        }
    }

    public static void T(SwiggyFCMListenerService swiggyFCMListenerService, in.swiggy.android.analytics.interfaces.a aVar, Map map, boolean z) throws JSONException {
        boolean zE;
        aVar.getClass();
        map.getClass();
        JSONObject jSONObjectD = D(swiggyFCMListenerService);
        if (z) {
            jSONObjectD.put("notification_source", "MoEngage");
            String str = (String) map.get("moe_app_id");
            if (str != null) {
                jSONObjectD.put("moe_app_id", str);
            }
            String str2 = (String) map.get("gcm_subtext");
            if (str2 != null) {
                jSONObjectD.put("gcm_subtext", str2);
            }
            String str3 = (String) map.get("gcm_notificationType");
            if (str3 != null) {
                jSONObjectD.put("gcm_notificationType", str3);
            }
            String str4 = (String) map.get("moe_cid_attr");
            if (str4 != null) {
                jSONObjectD.put("moe_cid_attr", str4);
            }
            String str5 = (String) map.get("push_from");
            if (str5 != null) {
                jSONObjectD.put("push_from", str5);
            }
            String str6 = (String) map.get("gcm_title");
            if (str6 != null) {
                jSONObjectD.put("gcm_title", str6);
            }
            String str7 = (String) map.get("moe_push_service");
            if (str7 != null) {
                jSONObjectD.put("moe_push_service", str7);
            }
            String str8 = (String) map.get("gcm_webUrl");
            if (str8 != null) {
                jSONObjectD.put("landing_url", str8);
            }
            String str9 = (String) map.get("gcm_campaign_id");
            if (str9 != null) {
                jSONObjectD.put("gcm_campaign_id", str9);
            }
            String str10 = (String) map.get("moe_channel_id");
            if (str10 != null) {
                jSONObjectD.put("moe_channel_id", str10);
            }
        } else {
            f0((String) map.get("landing_activity"), (String) map.get("pushFrom"), (String) map.get("category"), (String) map.get("rating_type"), (String) map.get("metaInfo"), jSONObjectD);
        }
        if (Intrinsics.e(map.get("template_type"), IconShortcutsBuilder.TEMPLATE_TYPE)) {
            zE = true;
        } else {
            String str11 = (String) map.get("icon_shortcuts_payload");
            if (str11 == null) {
                zE = false;
            } else {
                try {
                    zE = Intrinsics.e(new JSONObject(str11).optString("template_type"), IconShortcutsBuilder.TEMPLATE_TYPE);
                } catch (Exception e2) {
                    w.l("PnAnalyticsEventUtils", e2);
                    zE = false;
                }
            }
        }
        if (zE) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObjectD.putOpt((String) entry.getKey(), (String) entry.getValue());
            }
            y((String) map.get("icon_shortcuts_payload"), jSONObjectD);
            String strW = w((String) map.get("moe_cid_attr"));
            if (strW != null) {
                jSONObjectD.put("campaign_name", strW);
            }
        }
        W(aVar, new a1(swiggyFCMListenerService).b.areNotificationsEnabled() ? "push_notification_received" : "push_notification_blocked", jSONObjectD);
    }

    public static void U(in.swiggy.android.analytics.interfaces.a aVar, String str, JSONObject jSONObject) {
        aVar.getClass();
        aVar.d(aVar.f(9999, "notification", str, "-", v.q(jSONObject)));
    }

    public static void V(Context context, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3, String str4, String str5) throws JSONException {
        context.getClass();
        aVar.getClass();
        JSONObject jSONObjectD = D(context);
        f0(str, str2, str3, str4, str5, jSONObjectD);
        U(aVar, "push_notification_dismissed", jSONObjectD);
    }

    public static void W(in.swiggy.android.analytics.interfaces.a aVar, String str, JSONObject jSONObject) {
        aVar.getClass();
        aVar.a(aVar.f(9999, "notification", str, "-", v.q(jSONObject)));
    }

    public static int X(int i2, int i3, int i4) {
        int iC0 = c0(i2, i4);
        int iC1 = c0(i3, i4);
        int i5 = 0;
        if (iC1 != 0) {
            int iT = 1 << t(i4);
            while (iC0 != 0) {
                if (((byte) (iC0 & 1)) == 1) {
                    i5 ^= iC1;
                }
                iC0 >>>= 1;
                iC1 <<= 1;
                if (iC1 >= iT) {
                    iC1 ^= i4;
                }
            }
        }
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void a(in.swiggy.dls.componentkit.orderitemcard.models.c cVar, float f2, q qVar, ThemeType themeType, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        long jD0;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-310585657);
        int i3 = 16;
        int i4 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | 384 | (i0Var.e(themeType == null ? -1 : themeType.ordinal()) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            int i5 = l.rating;
            String str = cVar.f81372a;
            float f3 = cVar.b;
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(i5, new Object[]{str, Integer.valueOf((int) f3)}, i0Var);
            n nVar = n.b;
            q qVarN = androidx.compose.foundation.p.n(nVar, false, 3);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            String str2 = cVar.f81372a;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 7);
            boolean zG = i0Var.g(strZ);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.p(strZ, i3);
                i0Var.t0(objU);
            }
            ?? r0 = 0;
            x.g(str2, textStyleV2, textColor, r.a(qVarO, (Function1) objU), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            i0Var = i0Var;
            if (themeType == ThemeType.TOING) {
                i0Var.j0(1797023327);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD0 = wVar.d0();
                i0Var.s(false);
            } else {
                i0Var.j0(1797024314);
                i0Var.s(false);
                jD0 = in.swiggy.dls.componentkit.orderitemcard.ui.a.f81402d;
            }
            long j2 = jD0;
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i0Var.j0(-1434429317);
            IntRange intRangeK = kotlin.ranges.r.k(0, 5);
            ArrayList arrayList = new ArrayList(b0.q(intRangeK, 10));
            Iterator it = intRangeK.iterator();
            int i6 = 0;
            while (((kotlin.ranges.j) it).f87490c) {
                ((k0) it).nextInt();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                ?? r7 = ((float) i6) < f3 ? 1 : r0;
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_rating_star_bordered, i0Var, r0);
                long j3 = r7 != 0 ? j2 : androidx.compose.ui.graphics.a0.f7015k;
                Context context = ((View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f)).getContext();
                context.getClass();
                ArrayList arrayList2 = arrayList;
                k1.b(cVarA0, null, n2.o((!in.swiggy.android.foodcartcommons.services.c.H(context) || r7 == 0) ? nVar : androidx.compose.foundation.p.d(nVar, androidx.compose.ui.graphics.a0.f7012h, androidx.compose.ui.graphics.i0.b), f2), j3, i0Var, 56, 0);
                arrayList2.add(Unit.f87273a);
                arrayList = arrayList2;
                i6 = i7;
                r0 = 0;
            }
            androidx.appcompat.widget.a1.x(i0Var, r0, true, true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.g(cVar, f2, qVar2, themeType, i2, 3);
        }
    }

    public static final long b(float f2, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
    }

    public static String b0(String str, Throwable th) {
        StackTraceElement stackTraceElement;
        th.getClass();
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            String string = th.getClass().toString();
            string.getClass();
            String str2 = (String) CollectionsKt.c0(StringsKt.d0(string, new char[]{FilenameUtils.EXTENSION_SEPARATOR}));
            stackTrace.getClass();
            int length = stackTrace.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    stackTraceElement = null;
                    break;
                }
                stackTraceElement = stackTrace[i2];
                String className = stackTraceElement.getClassName();
                className.getClass();
                if (StringsKt.K(className, "swiggy", false)) {
                    break;
                }
                i2++;
            }
            if (stackTraceElement == null) {
                return "";
            }
            return str2 + RemoteSettings.FORWARD_SLASH_STRING + stackTraceElement.getFileName() + RemoteSettings.FORWARD_SLASH_STRING + stackTraceElement.getMethodName() + RemoteSettings.FORWARD_SLASH_STRING + stackTraceElement.getLineNumber();
        } catch (Exception e2) {
            w.l(str, e2);
            return "";
        }
    }

    public static int c0(int i2, int i3) {
        if (i3 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        while (t(i2) >= t(i3)) {
            i2 ^= i3 << (t(i2) - t(i3));
        }
        return i2;
    }

    public static final void d(e0 e0Var, e0 e0Var2, in.swiggy.android.track.editreceiverdetails.handlers.a aVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(786719011);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(e0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(e0Var2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = ((FieldUpdateState) t.d(e0Var, i0Var, i3 & 14).getValue()).getFieldState().f37691a;
            String str2 = ((FieldUpdateState) t.d(e0Var2, i0Var, (i3 >> 3) & 14).getValue()).getFieldState().f37691a;
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(26);
                i0Var.t0(objU);
            }
            androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(-568542548, new in.swiggy.android.feature.landing.service.b(7, str, str2, aVar), i0Var), i0Var, 390, 2);
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 27, e0Var, e0Var2, aVar, qVar2);
        }
    }

    public static final int d0(Context context, String str) {
        context.getClass();
        if (str == null || StringsKt.T(str)) {
            return 0;
        }
        if (!in.swiggy.android.dlsutils.e.h(str)) {
            return in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str, "button_background_primary"));
        }
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final void e(in.swiggy.grouporder.states.f fVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        fVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1128107110);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(fVar) ? 4 : 2);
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
            q qVarD = j.d(i0Var, nVar);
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
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarN = androidx.compose.foundation.layout.k.n(nVar, 20.0f, 28.0f, 20.0f, 32.0f);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarN);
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
            x.g(fVar.f84558a, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            x.g(fVar.b, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 36.0f, 5), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(fVar.f84559c, i0Var, 0), null, n2.o(nVar, 180.0f).then(new b1(androidx.compose.ui.b.n)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            n1.a(i0Var, n2.g(nVar, 48.0f));
            androidx.camera.core.c.a(fVar.f84560d, null, null, i0Var, 0);
            i0Var.s(true);
            if (z) {
                z2 = true;
                z3 = false;
                i0Var.j0(1028872578);
            } else {
                i0Var.j0(1031410238);
                q qVarE = n2.e(nVar, 1.0f);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = j.d(i0Var, qVarO);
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
                o.b(0, i0Var, null, fVar.f84561e);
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
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.a0(i2, z, fVar, 8);
        }
    }

    public static void e0(UntouchableView untouchableView, String str, View view) {
        untouchableView.getClass();
        x0.o(untouchableView, new in.swiggy.android.commonsui.bindingadapters.n(2, str, view));
    }

    public static final void f(final String str, final String str2, final List list, final MenuItemGradientDirection menuItemGradientDirection, final TextColor textColor, final TextColor textColor2, final TextColor textColor3, final TextStyleV2 textStyleV2, final TextStyleV2 textStyleV3, final boolean z, q qVar, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var;
        final q qVar2;
        Object failure;
        m0 m0VarZ;
        String str3;
        q qVarD;
        str.getClass();
        list.getClass();
        menuItemGradientDirection.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1719370042);
        int i3 = (i2 & 6) == 0 ? (i0Var2.g(str) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(list) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.e(menuItemGradientDirection.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.e(textColor.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.e(textColor2.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.e(textColor3.ordinal()) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var2.e(textStyleV2.ordinal()) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= i0Var2.e(textStyleV3.ordinal()) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= i0Var2.h(z) ? 536870912 : 268435456;
        }
        if (i0Var2.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            Float fG = kotlin.text.w.g(str);
            float fFloatValue = fG != null ? fG.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            boolean z2 = (i3 & 14) == 4;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = NumberFormat.getNumberInstance().format(fFloatValue);
                i0Var2.t0(objU);
            }
            String str4 = (String) objU;
            TextColor textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            TextColor textColor5 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
            boolean zG = i0Var2.g(list);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str5 = (String) it.next();
                    try {
                        kotlin.k kVar = Result.b;
                        failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str5)));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) failure;
                    if (a0Var != null) {
                        arrayList.add(a0Var);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!androidx.compose.ui.graphics.a0.d(((androidx.compose.ui.graphics.a0) obj).f7017a, androidx.compose.ui.graphics.a0.f7014j)) {
                        arrayList2.add(obj);
                    }
                }
                i0Var2.t0(arrayList2);
                objU2 = arrayList2;
            }
            List list2 = (List) objU2;
            if (list2.size() >= 2) {
                i0Var2.j0(-1247736175);
                i0Var2.s(false);
                switch (in.swiggy.android.menu.common.components.compose.b.f55733a[menuItemGradientDirection.ordinal()]) {
                    case 1:
                        m0VarZ = com.moengage.pushbase.a.W(list2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 2:
                        m0VarZ = com.moengage.pushbase.a.W(CollectionsKt.n0(list2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 3:
                        m0VarZ = com.moengage.pushbase.a.z(list2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 4:
                        m0VarZ = com.moengage.pushbase.a.z(CollectionsKt.n0(list2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 5:
                        m0VarZ = new m0(0, 0L, 9187343241974906880L, null, list2);
                        break;
                    case 6:
                        m0VarZ = new m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(list2));
                        break;
                    case 7:
                        m0VarZ = new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))), null, list2);
                        break;
                    case 8:
                        m0VarZ = new m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY))), null, list2);
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
            } else if (list.isEmpty()) {
                i0Var2.j0(-1247733782);
                i0Var2.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                i0Var2.s(false);
                androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.k0(), i0Var2, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                i0Var2.s(false);
                m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar2.k0(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1247727526);
                i0Var2.s(false);
                long j2 = androidx.compose.ui.graphics.a0.f7014j;
                m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            }
            m0 m0Var = m0VarZ;
            n nVar = n.b;
            if (z) {
                i0Var2.j0(-24720974);
                i0Var2.s(false);
                str3 = null;
                qVarD = androidx.compose.foundation.p.c(nVar, m0Var, null, 6);
            } else {
                str3 = null;
                i0Var2.j0(-24659780);
                int i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
                if (3.0f <= fFloatValue && fFloatValue < 4.0f) {
                    i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
                } else if (fFloatValue >= 4.0f) {
                    i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
                }
                qVarD = androidx.compose.foundation.p.d(nVar, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i4), androidx.compose.ui.graphics.i0.b);
                i0Var2.s(false);
            }
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.draw.n.a(n2.g(nVar, 16.0f), androidx.compose.foundation.shape.g.b(6.0f)).then(qVarD), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var2, 0), null, n2.o(nVar, 9.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(z ? textColor : textColor4, i0Var2), 5), i0Var2, 440, 56);
            i0Var = i0Var2;
            n1.a(i0Var, n2.s(nVar, 2.0f));
            str4.getClass();
            x.g(str4, z ? textStyleV2 : TextStyleV2.OVERLINE_NEUTRAL_BOLD, z ? textColor2 : textColor4, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
            String str6 = (str2 == null || StringsKt.T(str2)) ? str3 : str2;
            if (str6 == null) {
                i0Var.j0(-1427073347);
            } else {
                com.swiggy.assure.v1.x0.t(i0Var, -1427073346, nVar, 2.0f, i0Var);
                x.g(str6, z ? textStyleV3 : TextStyleV2.OVERLINE_NEUTRAL_BOLD, z ? textColor3 : textColor5, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.menu.common.components.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    g.f(str, str2, list, menuItemGradientDirection, textColor, textColor2, textColor3, textStyleV2, textStyleV3, z, qVar2, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static void f0(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) throws JSONException {
        jSONObject.putOpt("landing_url", str);
        jSONObject.putOpt("notification_source", str2);
        jSONObject.putOpt("category", str3);
        jSONObject.putOpt("rating_type", str4);
        if (str5 != null) {
            jSONObject.putOpt("notification_id", new JSONObject(str5).optString("messageId"));
        }
    }

    public static final void g(Function1 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        Function1 function2;
        int i4;
        Function1 function3;
        Function1 function4;
        h1 h1Var;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1147391957);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            function2 = function1;
        } else {
            function2 = function1;
            i4 = i2 | (i0Var.i(function2) ? 4 : 2);
        }
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (i5 != 0) {
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.compose.search.result.overlays.x(13);
                    i0Var.t0(objU);
                }
                function4 = (Function1) objU;
            } else {
                function4 = function2;
            }
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.whitelist_submit_response);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.whitelist_submiting_response);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = t.p(strA);
                i0Var.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.share_reason_with_us), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5), com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).f44744m, i0Var), false, i0Var, 48, 0, 196600);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = t.p("");
                i0Var.t0(objU3);
            }
            h1 h1Var3 = (h1) objU3;
            f2 f2Var = (f2) i0Var.k(i1.q);
            String str = (String) h1Var3.getValue();
            r0 r0VarE = x4.e(0L, com.google.android.gms.dynamite.f.b0(i0Var).I(), com.google.android.gms.dynamite.f.b0(i0Var).I(), 0L, 0L, 0L, i0Var, 2097111);
            androidx.compose.foundation.text.h1 h1Var4 = new androidx.compose.foundation.text.h1(3, 0, 7, 118);
            boolean zG = i0Var.g(f2Var);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new in.swiggy.android.commonsui.ui.arch.c(f2Var, 12);
                i0Var.t0(objU4);
            }
            g1 g1Var = new g1((Function1) objU4, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62);
            q qVarE = n2.e(n2.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7), 144.0f), 1.0f);
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                h1Var = h1Var3;
                objU5 = new androidx.compose.foundation.text.n(21, h1Var);
                i0Var.t0(objU5);
            } else {
                h1Var = h1Var3;
            }
            h1 h1Var5 = h1Var;
            m2.a(str, (Function1) objU5, qVarE, false, null, in.swiggy.android.composer.feature.appBlocking.ui.c.f37809a, null, h1Var4, g1Var, 0, 0, null, r0VarE, i0Var, 12583344);
            String str2 = (String) h1Var2.getValue();
            boolean zG2 = i0Var.g(strA2) | ((i4 & 14) == 4);
            Object objU6 = i0Var.U();
            if (zG2 || objU6 == w0Var) {
                Function1 function5 = function4;
                j0 j0Var = new j0(function5, strA2, h1Var5, h1Var2, 18);
                function3 = function5;
                i0Var.t0(j0Var);
                objU6 = j0Var;
            } else {
                function3 = function4;
            }
            in.swiggy.android.instamart_widgets.di.a.b(0, i0Var, androidx.compose.foundation.p.k(nVar, false, null, null, null, (Function0) objU6, 15), str2);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.will_receive_internal_team_response), n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 25.0f, 5), 1.0f), com.google.android.gms.dynamite.f.b0(i0Var).M1(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).o, i0Var), false, i0Var, 48, 0, 196088);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
            function3 = function2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(i2, i3, function3);
        }
    }

    public static void g0(Context context) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = context.startService(new Intent(context, (Class<?>) ChatBubbleServiceV2.class));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.e("ChatBubbleServiceV2", thA.getMessage());
        }
    }

    public static byte[] h(byte[] bArr, int i2) {
        byte[] bArr2;
        int length = bArr.length;
        int i3 = 0;
        boolean z = (i2 & 2) == 0;
        int i4 = z ? 19 : -1;
        int i5 = (length / 3) * 4;
        if (length % 3 > 0) {
            i5 += 4;
        }
        if (z && length > 0) {
            i5 += ((length - 1) / 57) + 1;
        }
        byte[] bArr3 = new byte[i5];
        int i6 = i4;
        int i7 = 0;
        while (true) {
            int i8 = i3 + 3;
            bArr2 = com.wibmo.threeds2.sdk.util.d.f27285a;
            if (i8 > length) {
                break;
            }
            int i9 = (bArr[i3 + 2] & 255) | ((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8);
            bArr3[i7] = bArr2[(i9 >> 18) & 63];
            bArr3[i7 + 1] = bArr2[(i9 >> 12) & 63];
            bArr3[i7 + 2] = bArr2[(i9 >> 6) & 63];
            bArr3[i7 + 3] = bArr2[i9 & 63];
            int i10 = i7 + 4;
            i6--;
            if (i6 == 0) {
                i7 += 5;
                bArr3[i10] = 10;
                i6 = 19;
            } else {
                i7 = i10;
            }
            i3 = i8;
        }
        if (i3 == length - 1) {
            int i11 = (bArr[i3] & 255) << 4;
            bArr3[i7] = bArr2[(i11 >> 6) & 63];
            bArr3[i7 + 1] = bArr2[i11 & 63];
            int i12 = i7 + 3;
            bArr3[i7 + 2] = 61;
            int i13 = i7 + 4;
            bArr3[i12] = 61;
            if (z) {
                bArr3[i13] = 10;
                return bArr3;
            }
        } else if (i3 == length - 2) {
            int i14 = ((bArr[i3 + 1] & 255) << 2) | ((bArr[i3] & 255) << 10);
            bArr3[i7] = bArr2[(i14 >> 12) & 63];
            bArr3[i7 + 1] = bArr2[(i14 >> 6) & 63];
            int i15 = i7 + 3;
            bArr3[i7 + 2] = bArr2[i14 & 63];
            int i16 = i7 + 4;
            bArr3[i15] = 61;
            if (z) {
                bArr3[i16] = 10;
                return bArr3;
            }
        } else if (z && i7 > 0 && i6 != 19) {
            bArr3[i7] = 10;
        }
        return bArr3;
    }

    public static void h0(Context context) {
        context.stopService(new Intent(context, (Class<?>) ChatBubbleServiceV2.class));
    }

    public static final void i0(androidx.compose.foundation.text.contextmenu.builder.a aVar, Object obj, TextClassification textClassification, int i2) {
        aVar.f4583a.a(new androidx.compose.foundation.text.contextmenu.data.h(obj, textClassification, i2));
    }

    public static JSONObject j(int i2, Context context, String str, String str2) throws JSONException {
        JSONObject jSONObjectD = D(context);
        jSONObjectD.putOpt("notification_source", "live_update");
        jSONObjectD.putOpt("widget_variant", str);
        jSONObjectD.putOpt("category", str2);
        jSONObjectD.putOpt("notification_id", String.valueOf(i2));
        return jSONObjectD;
    }

    public static final kotlinx.collections.immutable.b j0(Iterable iterable) {
        iterable.getClass();
        kotlinx.collections.immutable.b bVar = iterable instanceof kotlinx.collections.immutable.b ? (kotlinx.collections.immutable.b) iterable : null;
        return bVar == null ? l0(iterable) : bVar;
    }

    public static final int k(LinearLayout linearLayout) {
        int iIntValue;
        if (!linearLayout.isLayoutRequested()) {
            if (linearLayout.getMeasuredWidth() > 0) {
                return linearLayout.getMeasuredWidth();
            }
            if (linearLayout.getWidth() > 0) {
                return linearLayout.getWidth();
            }
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            Integer numValueOf = Integer.valueOf(layoutParams.width);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        Object parent = linearLayout.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return 0;
        }
        if (!view.isLayoutRequested() && view.getMeasuredWidth() > 0) {
            iIntValue = view.getMeasuredWidth();
        } else {
            if (view.isLayoutRequested() || view.getWidth() <= 0) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    Integer numValueOf2 = Integer.valueOf(layoutParams2.width);
                    if (numValueOf2.intValue() <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue = numValueOf2.intValue();
                    }
                }
                return 0;
            }
            iIntValue = view.getWidth();
        }
        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int paddingLeft = (((iIntValue - view.getPaddingLeft()) - view.getPaddingRight()) - (marginLayoutParams != null ? marginLayoutParams.getMarginStart() : 0)) - (marginLayoutParams != null ? marginLayoutParams.getMarginEnd() : 0);
        if (paddingLeft < 0) {
            return 0;
        }
        return paddingLeft;
    }

    public static final kotlinx.collections.immutable.e k0(Map map) {
        map.getClass();
        kotlinx.collections.immutable.e eVar = map instanceof kotlinx.collections.immutable.e ? (kotlinx.collections.immutable.e) map : null;
        if (eVar != null) {
            return eVar;
        }
        kotlinx.collections.immutable.d dVar = map instanceof kotlinx.collections.immutable.d ? (kotlinx.collections.immutable.d) map : null;
        kotlinx.collections.immutable.e eVarBuild = dVar != null ? dVar.build() : null;
        if (eVarBuild != null) {
            return eVarBuild;
        }
        kotlinx.collections.immutable.implementations.persistentOrderedMap.b bVar = kotlinx.collections.immutable.implementations.persistentOrderedMap.b.f87658g;
        bVar.getClass();
        kotlinx.collections.immutable.implementations.persistentOrderedMap.c cVar = new kotlinx.collections.immutable.implementations.persistentOrderedMap.c(bVar);
        cVar.putAll(map);
        return cVar.build();
    }

    public static final void l(LinearLayout linearLayout, List list) {
        ArrayList arrayList;
        Iterator it;
        int i2;
        int iMakeMeasureSpec;
        int i3;
        long jLongValue;
        ViewGroup.LayoutParams layoutParams;
        int i4;
        linearLayout.getClass();
        linearLayout.removeAllViews();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((in.swiggy.android.dodineoutwidgets.models.b) obj).f46613a.isEmpty()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            linearLayout.setVisibility(8);
            return;
        }
        int i5 = 0;
        linearLayout.setVisibility(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        Context context = linearLayout.getContext();
        context.getClass();
        in.swiggy.android.dodineoutwidgets.bindingadapters.a aVar = new in.swiggy.android.dodineoutwidgets.bindingadapters.a(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
        int iK = k(linearLayout);
        if (iK <= 0 && (layoutParams = linearLayout.getLayoutParams()) != null && ((i4 = layoutParams.width) == -1 || i4 == 0 || i4 > 0)) {
            androidx.core.view.z.a(linearLayout, new in.swiggy.android.dodineoutwidgets.bindingadapters.g(linearLayout, linearLayout, list, 0));
            return;
        }
        Iterator it2 = arrayList.iterator();
        int i6 = iK;
        while (it2.hasNext()) {
            in.swiggy.android.dodineoutwidgets.models.b bVar = (in.swiggy.android.dodineoutwidgets.models.b) it2.next();
            TagDisplayType tagDisplayType = bVar.b;
            ArrayList arrayList2 = bVar.f46613a;
            int i7 = in.swiggy.android.dodineoutwidgets.bindingadapters.f.f46542a[tagDisplayType.ordinal()];
            int i8 = Integer.MIN_VALUE;
            int i9 = aVar.f46531a;
            if (i7 == 1) {
                it = it2;
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    View viewN = n(context, (in.swiggy.android.dodineoutwidgets.models.c) it3.next(), aVar, i6);
                    if (viewN != null) {
                        if (i6 > 0) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
                            i2 = 0;
                        } else {
                            i2 = 0;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        }
                        viewN.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(viewN.getMeasuredWidth(), i9);
                        layoutParams2.setMarginEnd(dimensionPixelSize);
                        linearLayout.addView(viewN, layoutParams2);
                        if (i6 > 0) {
                            int measuredWidth = (i6 - viewN.getMeasuredWidth()) - dimensionPixelSize;
                            if (measuredWidth < 0) {
                                measuredWidth = i2;
                            }
                            i6 = measuredWidth;
                        }
                    }
                }
            } else {
                if (i7 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                ArrayList<LinearLayout> arrayList3 = new ArrayList();
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    LinearLayout linearLayoutN = n(context, (in.swiggy.android.dodineoutwidgets.models.c) it4.next(), aVar, i6);
                    if (linearLayoutN != null) {
                        arrayList3.add(linearLayoutN);
                    }
                }
                if (arrayList3.isEmpty()) {
                    it = it2;
                    i3 = i5;
                } else {
                    int measuredWidth2 = i5;
                    for (LinearLayout linearLayout2 : arrayList3) {
                        Iterator it5 = it2;
                        linearLayout2.measure(i6 > 0 ? View.MeasureSpec.makeMeasureSpec(i6, i8) : View.MeasureSpec.makeMeasureSpec(i5, i5), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                        if (linearLayout2.getMeasuredWidth() > measuredWidth2) {
                            measuredWidth2 = linearLayout2.getMeasuredWidth();
                        }
                        it2 = it5;
                        i5 = 0;
                        i8 = Integer.MIN_VALUE;
                    }
                    it = it2;
                    in.swiggy.android.dodineoutwidgets.views.b bVar2 = new in.swiggy.android.dodineoutwidgets.views.b(context);
                    int i10 = i6;
                    long j2 = bVar.f46614c;
                    bVar2.f47038g++;
                    in.swiggy.android.commonsui.swipeslider.e eVar = bVar2.f47037f;
                    if (eVar != null) {
                        bVar2.f47034c.removeCallbacks(eVar);
                    }
                    bVar2.f47037f = null;
                    bVar2.b();
                    bVar2.f47033a = arrayList3;
                    bVar2.b = 0;
                    Long lValueOf = Long.valueOf(j2);
                    if (j2 <= 0) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                        if (jLongValue < 40) {
                            jLongValue = 40;
                        }
                    } else {
                        jLongValue = 80;
                    }
                    bVar2.f47036e = jLongValue;
                    bVar2.removeAllViews();
                    if (!arrayList3.isEmpty()) {
                        bVar2.a((View) arrayList3.get(0));
                        if (arrayList3.size() > 1 && bVar2.isAttachedToWindow()) {
                            bVar2.c();
                        }
                    }
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(measuredWidth2, i9);
                    layoutParams3.setMarginEnd(dimensionPixelSize);
                    linearLayout.addView(bVar2, layoutParams3);
                    if (i10 > 0) {
                        i6 = (i10 - measuredWidth2) - dimensionPixelSize;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                    } else {
                        i6 = i10;
                    }
                }
                i5 = i3;
                it2 = it;
            }
            i3 = 0;
            i5 = i3;
            it2 = it;
        }
        in.swiggy.android.dodineoutwidgets.bindingadapters.e eVar2 = new in.swiggy.android.dodineoutwidgets.bindingadapters.e(linearLayout, list, 1);
        ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
        if (layoutParams4 != null) {
            int i11 = layoutParams4.width;
            if (i11 == -1 || i11 == 0 || i11 > 0) {
                linearLayout.post(new androidx.activity.q(linearLayout, iK, eVar2, 11));
            }
        }
    }

    public static final kotlinx.collections.immutable.implementations.immutableList.a l0(Iterable iterable) {
        iterable.getClass();
        kotlinx.collections.immutable.implementations.immutableList.a aVar = iterable instanceof kotlinx.collections.immutable.implementations.immutableList.a ? (kotlinx.collections.immutable.implementations.immutableList.a) iterable : null;
        if (aVar != null) {
            return aVar;
        }
        kotlinx.collections.immutable.implementations.immutableList.d dVar = iterable instanceof kotlinx.collections.immutable.implementations.immutableList.d ? (kotlinx.collections.immutable.implementations.immutableList.d) iterable : null;
        kotlinx.collections.immutable.implementations.immutableList.a aVarA = dVar != null ? dVar.a() : null;
        if (aVarA != null) {
            return aVarA;
        }
        kotlinx.collections.immutable.implementations.immutableList.g gVar = kotlinx.collections.immutable.implementations.immutableList.g.b;
        gVar.getClass();
        if (iterable instanceof Collection) {
            return gVar.a((Collection) iterable);
        }
        kotlinx.collections.immutable.implementations.immutableList.d dVarB = gVar.b();
        f0.u(iterable, dVarB);
        return dVarB.a();
    }

    public static final void m(LinearLayout linearLayout, List list) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        linearLayout.getClass();
        linearLayout.removeAllViews();
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        Context context = linearLayout.getContext();
        context.getClass();
        in.swiggy.android.dodineoutwidgets.bindingadapters.a aVar = new in.swiggy.android.dodineoutwidgets.bindingadapters.a(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
        int iK = k(linearLayout);
        if (iK <= 0 && (layoutParams = linearLayout.getLayoutParams()) != null && ((i2 = layoutParams.width) == -1 || i2 == 0 || i2 > 0)) {
            androidx.core.view.z.a(linearLayout, new in.swiggy.android.dodineoutwidgets.bindingadapters.g(linearLayout, linearLayout, list, 1));
            return;
        }
        Iterator it = list.iterator();
        int measuredWidth = iK;
        while (it.hasNext()) {
            View viewN = n(context, (in.swiggy.android.dodineoutwidgets.models.c) it.next(), aVar, measuredWidth);
            if (viewN != null) {
                int iMakeMeasureSpec = measuredWidth > 0 ? View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0);
                int i3 = aVar.f46531a;
                viewN.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(viewN.getMeasuredWidth(), i3);
                layoutParams2.setMarginEnd(dimensionPixelSize);
                linearLayout.addView(viewN, layoutParams2);
                if (measuredWidth > 0 && (measuredWidth = (measuredWidth - viewN.getMeasuredWidth()) - dimensionPixelSize) < 0) {
                    measuredWidth = 0;
                }
            }
        }
        in.swiggy.android.dodineoutwidgets.bindingadapters.e eVar = new in.swiggy.android.dodineoutwidgets.bindingadapters.e(linearLayout, list, 0);
        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
        if (layoutParams3 != null) {
            int i4 = layoutParams3.width;
            if (i4 == -1 || i4 == 0 || i4 > 0) {
                linearLayout.post(new androidx.activity.q(linearLayout, iK, eVar, 11));
            }
        }
    }

    public static final void m0(in.swiggy.android.feature.print.model.l lVar, androidx.compose.runtime.m mVar, int i2) {
        lVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1053850131);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-775263262, new d0(lVar), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(lVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final LinearLayout n(Context context, in.swiggy.android.dodineoutwidgets.models.c cVar, in.swiggy.android.dodineoutwidgets.bindingadapters.a aVar, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int color;
        int i7 = aVar.f46533d;
        cVar.getClass();
        TextInfoV2 textInfoV2 = cVar.f46655a;
        in.swiggy.android.dls.imageloading.e eVar = cVar.b;
        String title = textInfoV2 != null ? textInfoV2.getTitle() : null;
        if ((title == null || StringsKt.T(title)) && eVar == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int i8 = aVar.f46531a;
        int i9 = aVar.f46534e;
        int i10 = aVar.b;
        linearLayout.setMinimumHeight(i8);
        int i11 = aVar.f46532c;
        linearLayout.setPadding(i10, i11, i10, i11);
        GradientDrawable gradientDrawable = new GradientDrawable();
        String str = cVar.f46656c;
        String str2 = cVar.f46658e;
        float f2 = cVar.f46659f;
        gradientDrawable.setColor(d0(context, str));
        CornerRadius cornerRadius = cVar.f46657d;
        if (cornerRadius != null) {
            i4 = 1;
            float fC = androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopLeft(), context);
            i3 = 0;
            float fC2 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopRight(), context);
            float fC3 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomRight(), context);
            float fC4 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomLeft(), context);
            i5 = 2;
            gradientDrawable.setCornerRadii(new float[]{fC, fC, fC2, fC2, fC3, fC3, fC4, fC4});
        } else {
            i3 = 0;
            i4 = 1;
            i5 = 2;
        }
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !StringsKt.T(str2)) {
            gradientDrawable.setStroke((int) androidx.compose.ui.contentcapture.b.c(f2, context), d0(context, str2));
        }
        linearLayout.setBackground(gradientDrawable);
        if (eVar != null) {
            AppCompatImageView appCompatImageView = new AppCompatImageView(context);
            in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar, i7, -1, 8);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i7, i7);
            String title2 = textInfoV2 != null ? textInfoV2.getTitle() : null;
            if (title2 != null && !StringsKt.T(title2)) {
                layoutParams.setMarginEnd(i9);
            }
            linearLayout.addView(appCompatImageView, layoutParams);
        }
        String title3 = textInfoV2 != null ? textInfoV2.getTitle() : null;
        if (title3 != null && !StringsKt.T(title3)) {
            if (i2 > 0) {
                i6 = (i2 - (i10 * 2)) - (eVar != null ? i7 + i9 : i3);
                if (i6 < 0) {
                    i6 = i3;
                }
            } else {
                i6 = i3;
            }
            DlsTextView dlsTextView = new DlsTextView(context, null, i5, 0 == true ? 1 : 0);
            androidx.compose.ui.contentcapture.b.j(dlsTextView, g0.c(textInfoV2));
            dlsTextView.setTextStyleV2(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
            boolean z = i3;
            dlsTextView.setIncludeFontPadding(z);
            dlsTextView.setGravity(16);
            dlsTextView.setMaxLines(i4);
            dlsTextView.setEllipsize(TextUtils.TruncateAt.END);
            if (i6 > 0) {
                dlsTextView.setMaxWidth(i6);
            }
            String color2 = textInfoV2.getColor();
            Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
            if (color2 != null && (patternCompile.matcher(color2).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(color2)).matches())) {
                if (color2 == null) {
                    color2 = "";
                }
                try {
                    color = Color.parseColor(color2);
                } catch (Exception unused) {
                    color = z ? 1 : 0;
                }
                dlsTextView.setTextColor(color);
            }
            linearLayout.addView(dlsTextView);
        }
        return linearLayout;
    }

    public static final void n0(MaterialCardView materialCardView, com.google.android.material.shape.o oVar) {
        materialCardView.getClass();
        if (oVar == null) {
            return;
        }
        materialCardView.post(new in.swiggy.android.widget.commons.bindingadapters.b(materialCardView, oVar, 1));
    }

    public static boolean o(String str) {
        return nh.a(str);
    }

    public static void o0(int i2) {
        boolean z = true;
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                i2 = 2;
            } else {
                z = false;
            }
        }
        com.google.android.gms.common.internal.c0.c(z, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i2));
    }

    public static final boolean p(IFeatureFlags iFeatureFlags) {
        String value;
        iFeatureFlags.getClass();
        String value2 = iFeatureFlags.getValue("xp_price_per_unit");
        return value2 != null && com.facebook.appevents.j.O(value2, false) && (value = iFeatureFlags.getValue("android_price_per_unit_enabled")) != null && com.facebook.appevents.j.O(value, false);
    }

    public static String p0(int i2) {
        if (i2 == 0) {
            return "GRANULARITY_PERMISSION_LEVEL";
        }
        if (i2 == 1) {
            return "GRANULARITY_COARSE";
        }
        if (i2 == 2) {
            return "GRANULARITY_FINE";
        }
        kotlinx.io.a.w();
        return null;
    }

    public static Intent q(Context context, in.swiggy.android.commonapp.navigator.l lVar, in.swiggy.android.commonapp.navigator.k kVar) {
        context.getClass();
        lVar.getClass();
        if (kVar != null) {
            in.swiggy.android.commonapp.search.compose.routing.c cVar = (in.swiggy.android.commonapp.search.compose.routing.c) kVar;
            CommonAppApplication commonAppApplication = cVar.f31734a;
            Intent intent = null;
            try {
                SearchRoute searchRouteB = cVar.b(lVar, cVar.c());
                if (searchRouteB != null) {
                    Intent intentD = lVar.d(commonAppApplication, ComposeHostActivity.class);
                    Activity activityM = commonAppApplication.m();
                    if ((activityM instanceof ComposeHostActivity) && !(((ComposeHostActivity) activityM).J0().b() instanceof SearchRoute)) {
                        intentD.setFlags(intentD.getFlags() & (-536870913));
                    }
                    intentD.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("compose_host_initial_route", searchRouteB);
                    intentD.putExtras(bundle);
                    in.swiggy.android.commonapp.search.compose.routing.c.d(searchRouteB);
                    intent = intentD;
                }
            } catch (Exception unused) {
            }
            if (intent != null) {
                return intent;
            }
        }
        return lVar.d(context, SearchActivity.class);
    }

    public static in.swiggy.android.commonapp.navigator.l r(Context context, Bundle bundle) {
        context.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("-", "explore");
        in.swiggy.android.commonapp.navigator.l lVar = new in.swiggy.android.commonapp.navigator.l(bundle != null ? new Bundle(bundle) : new Bundle(), null, null, 536870912, 22);
        lVar.c(context);
        return lVar;
    }

    public static final boolean s(String str, String str2) {
        str.getClass();
        if (Intrinsics.e(str, str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < str.length()) {
                char cCharAt = str.charAt(i2);
                int i5 = i4 + 1;
                if (i4 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i3++;
                    } else if (cCharAt == ')' && (i3 = i3 - 1) == 0 && i4 != str.length() - 1) {
                    }
                    i2++;
                    i4 = i5;
                }
            }
            if (i3 == 0) {
                return Intrinsics.e(StringsKt.u0(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static int t(int i2) {
        int i3 = -1;
        while (i2 != 0) {
            i3++;
            i2 >>>= 1;
        }
        return i3;
    }

    public static void u(in.swiggy.android.analytics.interfaces.a aVar, boolean z, String str, JSONObject jSONObject) {
        String strReplace = "live-notification".replace('-', '_');
        strReplace.getClass();
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, "live-notification", strReplace.concat(z ? "_click" : "_impression"), str, v.q(jSONObject));
        if (z) {
            aVar.d(cVarF);
        } else {
            aVar.a(cVarF);
        }
    }

    public static void v(JSONObject jSONObject, Bundle bundle) throws JSONException {
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet != null) {
            for (String str : setKeySet) {
                String string = bundle.getString(str);
                if (string != null) {
                    jSONObject.putOpt(str, string);
                }
            }
        }
        y(bundle.getString("icon_shortcuts_payload"), jSONObject);
        String string2 = bundle.getString("moe_cid_attr");
        if (string2 == null) {
            string2 = jSONObject.optString("moe_cid_attr");
        }
        String strW = w(string2);
        if (strW != null) {
            jSONObject.put("campaign_name", strW);
        }
        String string3 = bundle.getString("campaign_name");
        if (string3 != null) {
            if (string3.length() <= 0) {
                string3 = null;
            }
            if (string3 != null) {
                jSONObject.put("campaign_name", string3);
            }
        }
    }

    public static String w(String str) {
        if (str != null && !StringsKt.T(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("moe_campaign_name");
                strOptString.getClass();
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    return strOptString;
                }
                String strOptString2 = jSONObject.optString("moe_f_pname");
                strOptString2.getClass();
                if (strOptString2.length() > 0) {
                    return strOptString2;
                }
            } catch (Exception e2) {
                w.l("PnAnalyticsEventUtils", e2);
            }
        }
        return null;
    }

    public static final String x(String str) {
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

    public static void y(String str, JSONObject jSONObject) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            Iterator<String> itKeys = jSONObject2.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.putOpt(next, jSONObject2.optString(next));
                }
            }
        } catch (Exception e2) {
            w.l("PnAnalyticsEventUtils", e2);
        }
    }

    public static final String z(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? kotlin.text.r.b(CollectionsKt.b0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public void a0(RecyclerView recyclerView, int i2, int i3, int i4, int i5, int i6, int i7) {
        Z(i2, i4, i5, i6, i7);
    }

    public void Y(int i2) {
    }

    public void Z(int i2, int i3, int i4, int i5, int i6) {
    }
}
