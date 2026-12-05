package in.swiggy.android.discovery;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.util.TypedValue;
import android.view.DragEvent;
import android.view.View;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.e0;
import androidx.collection.j0;
import androidx.collection.l0;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.o;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.o1;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.s0;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.datastore.preferences.protobuf.ByteString;
import coil.size.Scale;
import com.facebook.appevents.j;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.android.dw.schema.properties.g1;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.instamart.discovery.landing.compose.screen.k2;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.track.v4.data.trackactions.i;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.grid.compose.h0;
import in.swiggy.android.widget.grid.compose.l1;
import in.swiggy.android.widget.grid.compose.y;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageCornerSize;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageSize;
import in.swiggy.dls.componentkit.basecrouton.models.f0;
import in.swiggy.dls.componentkit.basecrouton.models.n0;
import in.swiggy.dls.componentkit.basecrouton.models.p0;
import in.swiggy.dls.componentkit.basecrouton.models.r0;
import in.swiggy.dls.componentkit.basecrouton.models.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.u0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ArrayList f41632a;

    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[Catch: Exception -> 0x00b2, TryCatch #1 {Exception -> 0x00b2, blocks: (B:32:0x0076, B:34:0x0085, B:36:0x008f, B:38:0x0095, B:40:0x009a, B:47:0x00ac, B:48:0x00af), top: B:85:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[Catch: Exception -> 0x00b2, TryCatch #1 {Exception -> 0x00b2, blocks: (B:32:0x0076, B:34:0x0085, B:36:0x008f, B:38:0x0095, B:40:0x009a, B:47:0x00ac, B:48:0x00af), top: B:85:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4 A[Catch: Exception -> 0x0118, TRY_ENTER, TryCatch #0 {Exception -> 0x0118, blocks: (B:3:0x0002, B:6:0x0015, B:18:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0060, B:26:0x0068, B:30:0x0071, B:50:0x00b4, B:52:0x00b9, B:54:0x00bf, B:57:0x00d3, B:61:0x00dd, B:64:0x00e5, B:70:0x00f5, B:72:0x00fb, B:74:0x0104, B:76:0x010c, B:55:0x00c7, B:8:0x001b, B:10:0x0021, B:11:0x0028, B:13:0x002e, B:14:0x0033, B:16:0x0039), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7 A[Catch: Exception -> 0x0118, TryCatch #0 {Exception -> 0x0118, blocks: (B:3:0x0002, B:6:0x0015, B:18:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0060, B:26:0x0068, B:30:0x0071, B:50:0x00b4, B:52:0x00b9, B:54:0x00bf, B:57:0x00d3, B:61:0x00dd, B:64:0x00e5, B:70:0x00f5, B:72:0x00fb, B:74:0x0104, B:76:0x010c, B:55:0x00c7, B:8:0x001b, B:10:0x0021, B:11:0x0028, B:13:0x002e, B:14:0x0033, B:16:0x0039), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3 A[Catch: Exception -> 0x0118, TryCatch #0 {Exception -> 0x0118, blocks: (B:3:0x0002, B:6:0x0015, B:18:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0060, B:26:0x0068, B:30:0x0071, B:50:0x00b4, B:52:0x00b9, B:54:0x00bf, B:57:0x00d3, B:61:0x00dd, B:64:0x00e5, B:70:0x00f5, B:72:0x00fb, B:74:0x0104, B:76:0x010c, B:55:0x00c7, B:8:0x001b, B:10:0x0021, B:11:0x0028, B:13:0x002e, B:14:0x0033, B:16:0x0039), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd A[Catch: Exception -> 0x0118, TryCatch #0 {Exception -> 0x0118, blocks: (B:3:0x0002, B:6:0x0015, B:18:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0060, B:26:0x0068, B:30:0x0071, B:50:0x00b4, B:52:0x00b9, B:54:0x00bf, B:57:0x00d3, B:61:0x00dd, B:64:0x00e5, B:70:0x00f5, B:72:0x00fb, B:74:0x0104, B:76:0x010c, B:55:0x00c7, B:8:0x001b, B:10:0x0021, B:11:0x0028, B:13:0x002e, B:14:0x0033, B:16:0x0039), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f5 A[Catch: Exception -> 0x0118, TryCatch #0 {Exception -> 0x0118, blocks: (B:3:0x0002, B:6:0x0015, B:18:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0060, B:26:0x0068, B:30:0x0071, B:50:0x00b4, B:52:0x00b9, B:54:0x00bf, B:57:0x00d3, B:61:0x00dd, B:64:0x00e5, B:70:0x00f5, B:72:0x00fb, B:74:0x0104, B:76:0x010c, B:55:0x00c7, B:8:0x001b, B:10:0x0021, B:11:0x0028, B:13:0x002e, B:14:0x0033, B:16:0x0039), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb A[Catch: Exception -> 0x0118, TryCatch #0 {Exception -> 0x0118, blocks: (B:3:0x0002, B:6:0x0015, B:18:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0060, B:26:0x0068, B:30:0x0071, B:50:0x00b4, B:52:0x00b9, B:54:0x00bf, B:57:0x00d3, B:61:0x00dd, B:64:0x00e5, B:70:0x00f5, B:72:0x00fb, B:74:0x0104, B:76:0x010c, B:55:0x00c7, B:8:0x001b, B:10:0x0021, B:11:0x0028, B:13:0x002e, B:14:0x0033, B:16:0x0039), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0104 A[Catch: Exception -> 0x0118, TryCatch #0 {Exception -> 0x0118, blocks: (B:3:0x0002, B:6:0x0015, B:18:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0060, B:26:0x0068, B:30:0x0071, B:50:0x00b4, B:52:0x00b9, B:54:0x00bf, B:57:0x00d3, B:61:0x00dd, B:64:0x00e5, B:70:0x00f5, B:72:0x00fb, B:74:0x0104, B:76:0x010c, B:55:0x00c7, B:8:0x001b, B:10:0x0021, B:11:0x0028, B:13:0x002e, B:14:0x0033, B:16:0x0039), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0118 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00af A[ADDED_TO_REGION, EDGE_INSN: B:88:0x00af->B:48:0x00af BREAK  A[LOOP:0: B:39:0x0098->B:47:0x00ac], REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x00d8, please report this as an issue */
    public static String A(String str) {
        String strT;
        boolean z;
        HttpUrl httpUrl;
        int length;
        int iQ;
        int i2;
        int i3;
        char cCharAt;
        ArrayList arrayListL;
        String string;
        String strQueryParameter;
        String strQueryParameter2;
        String string2;
        List<String> listPathSegments;
        try {
            str.getClass();
            if (x.x(str, "swiggy://", false)) {
                strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else {
                if (!x.x(str, "toing://", false)) {
                    if (x.x(str, "instamart://", false)) {
                        strT = x.t(str, "instamart://", "https://www.swiggy.com/", false);
                    } else {
                        strT = str;
                        z = false;
                    }
                    httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
                    if (!x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                        try {
                            length = str.length();
                            iQ = StringsKt.Q(str, ':', 0, 6);
                            i2 = iQ + 2;
                            if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                                int i4 = iQ + 3;
                                i3 = i4;
                                while (i3 < length) {
                                    cCharAt = str.charAt(i3);
                                    if (cCharAt != '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    }
                                    i3++;
                                }
                                str.substring(i4, i3);
                            }
                        } catch (Exception unused) {
                        }
                    } else if (httpUrl != null) {
                        httpUrl.getHost();
                    }
                    if (httpUrl != null) {
                        httpUrl.query();
                    }
                    if (httpUrl != null || (listPathSegments = httpUrl.pathSegments()) == null) {
                        arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        arrayListL = new ArrayList(listPathSegments);
                    }
                    if (httpUrl != null) {
                        httpUrl.encodedPath();
                    }
                    if (z) {
                        String str2 = (String) CollectionsKt.W(1, arrayListL);
                        return (str2 == null || (string = StringsKt.u0(str2).toString()) == null) ? "" : string;
                    }
                    if (httpUrl != null) {
                        strQueryParameter = httpUrl.queryParameter("collection_id");
                    } else {
                        strQueryParameter = null;
                    }
                    if (strQueryParameter != null && (string2 = StringsKt.u0(strQueryParameter).toString()) != null) {
                        return string2;
                    }
                    strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter("collectionId") : null;
                    if (strQueryParameter2 != null) {
                        return StringsKt.u0(strQueryParameter2).toString();
                    }
                    return "";
                }
                strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
            }
            z = true;
            httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
            if (x.x(str, "swiggy://", false)) {
                length = str.length();
                iQ = StringsKt.Q(str, ':', 0, 6);
                i2 = iQ + 2;
                if (length > i2) {
                    int i5 = iQ + 3;
                    i3 = i5;
                    while (i3 < length) {
                        cCharAt = str.charAt(i3);
                        if (cCharAt != '#') {
                            break;
                        }
                        break;
                    }
                    str.substring(i5, i3);
                }
            } else {
                length = str.length();
                iQ = StringsKt.Q(str, ':', 0, 6);
                i2 = iQ + 2;
                if (length > i2) {
                    int i6 = iQ + 3;
                    i3 = i6;
                    while (i3 < length) {
                        cCharAt = str.charAt(i3);
                        if (cCharAt != '#') {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                    str.substring(i6, i3);
                }
            }
            if (httpUrl != null) {
                httpUrl.query();
            }
            if (httpUrl != null) {
                arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                arrayListL = a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            }
            if (httpUrl != null) {
                httpUrl.encodedPath();
            }
            if (z) {
                String str3 = (String) CollectionsKt.W(1, arrayListL);
                if (str3 == null) {
                    return "";
                }
            }
            if (httpUrl != null) {
                strQueryParameter = httpUrl.queryParameter("collection_id");
            } else {
                strQueryParameter = null;
            }
            if (strQueryParameter != null) {
                return string2;
            }
            if (httpUrl != null) {
            }
            if (strQueryParameter2 != null) {
                return StringsKt.u0(strQueryParameter2).toString();
            }
            return "";
        } catch (Exception unused2) {
            return "";
        }
    }

    public static SuggesterFragment B(Bundle bundle) {
        SuggesterFragment suggesterFragment = new SuggesterFragment();
        suggesterFragment.setArguments(bundle);
        return suggesterFragment;
    }

    public static final boolean C(List list, List list2) {
        list.getClass();
        list2.getClass();
        if (list.isEmpty() != list2.isEmpty()) {
            return false;
        }
        return CollectionsKt.I0(list).containsAll(CollectionsKt.I0(list2));
    }

    public static final void D(String str, Function1 function1) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        function1.invoke(str);
    }

    public static boolean E(AppCompatEditText appCompatEditText, DragEvent dragEvent) {
        Activity activity;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && x0.g(appCompatEditText) != null) {
            Context context = appCompatEditText.getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + appCompatEditText);
                return false;
            }
            if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                return e0.a(dragEvent, appCompatEditText, activity);
            }
        }
        return false;
    }

    public static boolean F(AppCompatEditText appCompatEditText, int i2) {
        androidx.core.view.d cVar;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31 || x0.g(appCompatEditText) == null || !(i2 == 16908322 || i2 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) appCompatEditText.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i3 >= 31) {
                cVar = new androidx.core.view.c(primaryClip, 1);
            } else {
                androidx.core.view.e eVar = new androidx.core.view.e();
                eVar.b = primaryClip;
                eVar.f9897c = 1;
                cVar = eVar;
            }
            cVar.d(i2 != 16908322 ? 1 : 0);
            x0.k(appCompatEditText, cVar.build());
        }
        return true;
    }

    public static Map G(LinkedHashMap linkedHashMap) {
        Float fF0 = CollectionsKt.f0(linkedHashMap.values());
        if (fF0 != null) {
            float fFloatValue = fF0.floatValue();
            if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap2.put(((Map.Entry) it.next()).getKey(), Float.valueOf(0.1f));
                }
                return linkedHashMap2;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(o0.a(linkedHashMap.size()));
            float f2 = Float.MAX_VALUE;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                float fFloatValue2 = (((Number) entry.getValue()).floatValue() / fFloatValue) * 1.0f;
                if (fFloatValue2 < f2 && fFloatValue2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = fFloatValue2;
                }
                linkedHashMap3.put(key, Float.valueOf(fFloatValue2));
            }
            float f3 = f2 * 0.1f;
            linkedHashMap = new LinkedHashMap(o0.a(linkedHashMap3.size()));
            for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                Object key2 = entry2.getKey();
                float fFloatValue3 = ((Number) entry2.getValue()).floatValue();
                if (fFloatValue3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue3 = f3;
                }
                linkedHashMap.put(key2, Float.valueOf(fFloatValue3));
            }
        }
        return linkedHashMap;
    }

    public static final String H(String str) {
        str.getClass();
        String string = StringsKt.u0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    public static final void I(SwiggyEditTextView swiggyEditTextView, boolean z) {
        swiggyEditTextView.getClass();
        if (z) {
            Editable text = swiggyEditTextView.getText();
            swiggyEditTextView.setSelection(text != null ? text.length() : 0);
        }
    }

    public static void J(Intent intent, String str) {
        str.getClass();
        intent.getClass();
        Bundle bundle = new Bundle();
        K(str, bundle, false);
        intent.putExtras(bundle);
    }

    public static void K(String str, Bundle bundle, boolean z) {
        String name;
        boolean z2;
        boolean zO;
        str.getClass();
        try {
            Uri uri = Uri.parse(str);
            bundle.putString("collection_id", A(str));
            String queryParameter = uri.getQueryParameter("has_its_own_bottom_bar");
            if (queryParameter != null) {
                z2 = false;
                zO = j.O(queryParameter, false);
            } else {
                z2 = false;
                zO = false;
            }
            bundle.putBoolean("has_its_own_bottom_bar", zO);
            String queryParameter2 = uri.getQueryParameter("activity_controlled_bottom_bar");
            bundle.putBoolean("activity_controlled_bottom_bar", queryParameter2 != null ? j.O(queryParameter2, z2) : false);
            String queryParameter3 = uri.getQueryParameter("tags");
            String string = queryParameter3 != null ? StringsKt.u0(queryParameter3).toString() : null;
            bundle.putString("tags", string);
            String queryParameter4 = uri.getQueryParameter("screen_type");
            bundle.putString("screen_type", queryParameter4 != null ? StringsKt.u0(queryParameter4).toString() : null);
            String queryParameter5 = uri.getQueryParameter("layout_type");
            bundle.putString("layout_type", queryParameter5 != null ? StringsKt.u0(queryParameter5).toString() : null);
            String queryParameter6 = uri.getQueryParameter("subPage");
            bundle.putString("subPage", queryParameter6 != null ? StringsKt.u0(queryParameter6).toString() : null);
            bundle.putString("deeplink", str);
            bundle.putString("launchReferrer", str);
            if (Intrinsics.e(string, CollectionType.QUICKS.getValue()) || Intrinsics.e(string, CollectionType.QUICKS_OFFERZONE.getValue())) {
                bundle.putBoolean("launch_collection_pager_fragment", true);
            } else {
                bundle.putBoolean("launch_discovery_fragment", true);
            }
            bundle.putBoolean("launch_discovery_wrapper_fragment", Intrinsics.e(uri.getQueryParameter("launch_discovery_wrapper_fragment"), "true"));
            String queryParameter7 = uri.getQueryParameter("show_location");
            bundle.putString("show_location", queryParameter7 != null ? StringsKt.u0(queryParameter7).toString() : null);
            String queryParameter8 = uri.getQueryParameter("header_title");
            bundle.putString("header_title", queryParameter8 != null ? StringsKt.u0(queryParameter8).toString() : null);
            String queryParameter9 = uri.getQueryParameter("source_page");
            bundle.putString("source_page", queryParameter9 != null ? StringsKt.u0(queryParameter9).toString() : null);
            String queryParameter10 = uri.getQueryParameter("id");
            bundle.putString("id", queryParameter10 != null ? StringsKt.u0(queryParameter10).toString() : null);
            bundle.putBoolean("excludePageTabs", j.O(uri.getQueryParameter("excludePageTabs"), false));
            bundle.putString("source_widget_type", uri.getQueryParameter("source_widget_type"));
            bundle.putString("source_banner_id", uri.getQueryParameter("source_banner_id"));
            bundle.putBoolean("IS_LAUNCHED_FROM_HOME", z);
            bundle.putString("redirectionLink", uri.getQueryParameter("post_payment_redirection_link"));
            bundle.putString("IS_HALF_CARD_OPEN", uri.getQueryParameter("half_card_open"));
            bundle.putString("type", uri.getQueryParameter("type"));
            String queryParameter11 = uri.getQueryParameter("tags");
            bundle.putString("landing_deeplink_tags", queryParameter11 != null ? StringsKt.u0(queryParameter11).toString() : null);
            String queryParameter12 = uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
            bundle.putString(CollectionLinkProcessor.QUERY_PARAM_REST_ID, queryParameter12 != null ? StringsKt.u0(queryParameter12).toString() : null);
            String queryParameter13 = uri.getQueryParameter("menu_item_id");
            bundle.putString("menu_item_id", queryParameter13 != null ? StringsKt.u0(queryParameter13).toString() : null);
            String queryParameter14 = uri.getQueryParameter("menu_scroll_identifier_id");
            bundle.putString("menu_scroll_identifier_id", queryParameter14 != null ? StringsKt.u0(queryParameter14).toString() : null);
            bundle.putString("bg_color", uri.getQueryParameter("bg_color"));
            bundle.putString("deeplink", str);
            String queryParameter15 = uri.getQueryParameter("tags");
            bundle.putString("collection_deeplink_tags", queryParameter15 != null ? StringsKt.u0(queryParameter15).toString() : null);
            String queryParameter16 = uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED);
            bundle.putBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, queryParameter16 != null ? Boolean.parseBoolean(queryParameter16) : false);
            String queryParameter17 = uri.getQueryParameter("category");
            bundle.putString("category", queryParameter17 != null ? StringsKt.u0(queryParameter17).toString() : null);
            bundle.putString("delivery_date", uri.getQueryParameter("delivery_date"));
            bundle.putString("duration_offset", uri.getQueryParameter("duration_offset"));
            bundle.putString("tooltip_freq", uri.getQueryParameter("tooltip_freq"));
            bundle.putString("metaMap", Uri.encode(uri.getQueryParameter("metaMap")));
            bundle.putString("trackingId", uri.getQueryParameter("trackingId"));
        } catch (Exception e2) {
            if (b.class.isAnonymousClass()) {
                name = b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
    }

    public static final Object L(l0 l0Var) {
        if (l0Var.h()) {
            com.google.gson.internal.c.u("List is empty.");
            return null;
        }
        int i2 = l0Var.b - 1;
        Object objF = l0Var.f(i2);
        l0Var.k(i2);
        return objF;
    }

    public static final androidx.compose.ui.graphics.a0 M(Context context, String str) {
        Object failure;
        int i2;
        Object failure2;
        context.getClass();
        if (in.swiggy.android.dlsutils.e.h(str)) {
            try {
                k kVar = Result.b;
                failure = new androidx.compose.ui.graphics.a0(i0.b(Color.parseColor(str)));
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            return (androidx.compose.ui.graphics.a0) (failure instanceof Result.Failure ? null : failure);
        }
        int iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(iF, typedValue, true) || (i2 = typedValue.resourceId) == 0) {
            return null;
        }
        try {
            k kVar3 = Result.b;
            failure2 = new androidx.compose.ui.graphics.a0(i0.b(context.getColor(i2)));
        } catch (Throwable th2) {
            k kVar4 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        return (androidx.compose.ui.graphics.a0) (failure2 instanceof Result.Failure ? null : failure2);
    }

    public static final void N(String str) {
        try {
            com.facebook.internal.instrument.errorreport.a aVar = new com.facebook.internal.instrument.errorreport.a(str);
            if ((aVar.b == null || aVar.f16299c == null) ? false : true) {
                coil3.svg.internal.a.b0(aVar.f16298a, aVar.toString());
            }
        } catch (Exception unused) {
        }
    }

    public static void O(View view, String str, Boolean bool, View view2, String str2, String str3, int i2) {
        Boolean bool2 = Boolean.TRUE;
        String str4 = (i2 & 2) != 0 ? null : CLConstants.DOT_SALT_DELIMETER;
        Boolean bool3 = (i2 & 4) != 0 ? null : bool;
        Boolean bool4 = (i2 & 8) != 0 ? null : bool2;
        View view3 = (i2 & 16) != 0 ? null : view2;
        String str5 = (i2 & 32) != 0 ? null : str2;
        String str6 = (i2 & 64) != 0 ? null : str3;
        view.getClass();
        x0.o(view, new in.swiggy.dls.componentkit.a11y.a(str6, str, str4, bool3, bool4, view3, str5));
    }

    public static final void P(AppCompatCheckBox appCompatCheckBox, boolean z) {
        appCompatCheckBox.getClass();
        appCompatCheckBox.setChecked(z);
    }

    public static final void Q(TextInputLayout textInputLayout, boolean z, String str) {
        textInputLayout.getClass();
        str.getClass();
        if (!z) {
            textInputLayout.setErrorEnabled(false);
        } else {
            textInputLayout.setError(str);
            textInputLayout.requestFocus();
        }
    }

    public static final l0 R(l0 l0Var, o1 o1Var) {
        int i2 = 1;
        if (l0Var.b > 1) {
            Comparable comparable = (Comparable) o1Var.invoke(l0Var.f(0));
            int i3 = l0Var.b;
            int i4 = 1;
            while (i4 < i3) {
                Comparable comparable2 = (Comparable) o1Var.invoke(l0Var.f(i4));
                if (comparable.compareTo(comparable2) > 0) {
                    l0 l0Var2 = new l0(l0Var.b);
                    Object[] objArr = l0Var.f2162a;
                    int i5 = l0Var.b;
                    for (int i6 = 0; i6 < i5; i6++) {
                        l0Var2.a(objArr[i6]);
                    }
                    j0 j0Var = l0Var2.f2163c;
                    if (j0Var == null) {
                        j0Var = new j0(l0Var2);
                        l0Var2.f2163c = j0Var;
                    }
                    if (j0Var.f2155a.b > 1) {
                        kotlin.collections.e0.t(j0Var, new androidx.camera.core.streamsharing.a(o1Var, i2));
                    }
                    return l0Var2;
                }
                i4++;
                comparable = comparable2;
            }
        }
        return l0Var;
    }

    public static final void S(ShimmerFrameLayout shimmerFrameLayout, boolean z) {
        shimmerFrameLayout.getClass();
        if (z) {
            shimmerFrameLayout.showShimmer(true);
        } else {
            shimmerFrameLayout.hideShimmer();
        }
    }

    public static final h T(i iVar, String str, m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(-237585410);
        boolean z = false;
        if (iVar == null) {
            h hVar = new h(str);
            i0Var.s(false);
            return hVar;
        }
        String str2 = iVar.f66740a;
        if (str2.length() == 0) {
            h hVar2 = new h(str);
            i0Var.s(false);
            return hVar2;
        }
        String str3 = iVar.b;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = iVar.f66741c;
        String str5 = str4 != null ? str4 : "";
        long jE = androidx.compose.ui.text.android.k.e(W(iVar.f66743e, TextColor.TEXT_COLOR_LOW_EMPHASIS), i0Var);
        long jE2 = androidx.compose.ui.text.android.k.e(W(iVar.f66742d, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS), i0Var);
        t tVar = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_BOLD, i0Var).f8379a.f8634c;
        if (str3.length() == 0 || str5.length() == 0) {
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            int i2 = dVar.i(new s0(jE, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
            try {
                dVar.c(x.t(str2, " | ", " ", false));
                dVar.f(i2);
                h hVarJ = dVar.j();
                i0Var.s(false);
                return hVarJ;
            } catch (Throwable th) {
                dVar.f(i2);
                throw th;
            }
        }
        androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
        int length = 0;
        while (length < str2.length()) {
            int iR = StringsKt.R(str2, str3, length, z, 4);
            if (iR == -1) {
                m(dVar2, str2.substring(length), jE);
                break;
            }
            m(dVar2, str2.substring(length, iR), jE);
            int length2 = str3.length() + iR;
            String str6 = str3;
            int iR2 = StringsKt.R(str2, str5, length2, false, 4);
            if (iR2 == -1) {
                m(dVar2, str2.substring(iR), jE);
                break;
            }
            int i3 = dVar2.i(new s0(jE2, 0L, tVar, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
            try {
                dVar2.c(x.t(str2.substring(length2, iR2), " | ", " ", false));
                dVar2.f(i3);
                length = str5.length() + iR2;
                str3 = str6;
                z = false;
            } catch (Throwable th2) {
                dVar2.f(i3);
                throw th2;
            }
        }
        h hVarJ2 = dVar2.j();
        i0Var.s(false);
        return hVarJ2;
    }

    public static final float U(m mVar, int i2) {
        return ((androidx.compose.ui.unit.d) ((androidx.compose.runtime.i0) mVar).k(i1.f8066h)).n0(i2);
    }

    public static final l1 V(SeparatorStyle separatorStyle, boolean z) {
        if (separatorStyle == null || separatorStyle.getHeight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || StringsKt.T(separatorStyle.getColor())) {
            return null;
        }
        String color = separatorStyle.getColor();
        Set set = y.f71787a;
        color.getClass();
        if (!new Regex("^#([A-Fa-f0-9]{3}|[A-Fa-f0-9]{4}|[A-Fa-f0-9]{6}|[A-Fa-f0-9]{8})$").f(color)) {
            return null;
        }
        String color2 = separatorStyle.getColor();
        float height = separatorStyle.getHeight();
        Padding padding = separatorStyle.getPadding();
        return new l1(color2, height, new h0(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()), null, z, 8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final TextColor W(String str, TextColor textColor) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1104656971:
                    if (lowerCase.equals("text_color_low_emphasis")) {
                        return TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    break;
                case -747140547:
                    if (lowerCase.equals("text_color_med_emphasis")) {
                        return TextColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                    break;
                case -215558252:
                    if (lowerCase.equals("special_button_text")) {
                        return TextColor.SPECIAL_BUTTON_TEXT;
                    }
                    break;
                case 496955787:
                    if (lowerCase.equals("text_color_high_emphasis")) {
                        return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    break;
                case 1770335077:
                    if (lowerCase.equals("text_color_highest_emphasis")) {
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    break;
            }
        }
        return textColor;
    }

    public static final String X(String str, XmlResourceParser xmlResourceParser) {
        for (int i2 = 0; i2 < xmlResourceParser.getAttributeCount(); i2++) {
            if (xmlResourceParser.getAttributeName(i2).equals(str)) {
                return xmlResourceParser.getAttributeValue(i2);
            }
        }
        return null;
    }

    public static final void Y(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 != 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static final void a(in.swiggy.android.track.v4.data.trackactions.a aVar, q qVar, m mVar, int i2) {
        q qVar2;
        androidx.compose.runtime.i0 i0Var;
        Function2 function2;
        Function2 function3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1292913200);
        int i3 = i2 | (i0Var2.g(aVar) ? 4 : 2) | 48;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function6);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            q qVarO = n2.o(nVar, 40.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            String str = aVar.f66694a;
            if (str == null || StringsKt.T(str)) {
                i0Var = i0Var2;
                function2 = function6;
                function3 = function7;
                i0Var.j0(-1053876580);
            } else {
                i0Var2.j0(-1050380958);
                i0Var = i0Var2;
                function2 = function6;
                function3 = function7;
                in.swiggy.android.foodcartcommons.services.c.b(aVar.f66694a, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 48, 12);
            }
            i0Var.s(false);
            i0Var.s(true);
            r1 r1Var = new r1(1.0f, true);
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            q qVarO2 = androidx.compose.foundation.layout.k.o(r1Var, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var, function2, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function3);
            i0Var2 = i0Var;
            qVar2 = nVar;
            com.facebook.internal.x.d(null, T(aVar.f66696d, aVar.b, i0Var), TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, 0, null, 0, false, null, null, false, i0Var2, 3456, 2033);
            n1.a(i0Var2, n2.g(qVar2, 3.0f));
            boolean z = false;
            d(T(aVar.f66697e, aVar.f66695c, i0Var2), null, i0Var2, 0);
            i0Var2.s(true);
            if (aVar.f66698f != null) {
                i0Var2.j0(-52664211);
                i0Var2.j0(1043118094);
                d0 d0Var2 = (d0) i0Var2.k(z2Var);
                i0Var2.s(false);
                d0Var2.getClass();
                q qVarO3 = androidx.compose.foundation.layout.k.o(qVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                Object objU = i0Var2.U();
                w0 w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                boolean z2 = (i3 & 14) == 4;
                Object objU2 = i0Var2.U();
                if (z2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.searchresults.shimmer.a(aVar, 21);
                    i0Var2.t0(objU2);
                }
                com.facebook.internal.x.g(aVar.f66698f, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.SPECIAL_BUTTON_TEXT, p.i(qVarO3, lVar, null, false, null, null, (Function0) objU2, 28), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                i0Var2 = i0Var2;
                z = false;
            } else {
                i0Var2.j0(-57028298);
            }
            i0Var2.s(z);
            i0Var2.s(true);
        } else {
            i0Var2.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(aVar, qVar2, i2, 9);
        }
    }

    public static final void b(in.swiggy.android.track.v4.data.trackactions.b bVar, q qVar, m mVar, int i2) {
        List list = bVar.f66700a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-188324812);
        int i3 = (i0Var.i(bVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(qVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            q qVarD = p.d(qVarJ, jQ1, androidx.compose.foundation.shape.g.b(16.0f));
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarK = androidx.compose.foundation.layout.k.k(qVarD, 16.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1793496368);
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                a((in.swiggy.android.track.v4.data.trackactions.a) obj, null, i0Var, 0);
                if (i4 < list.size() - 1) {
                    i0Var.j0(980438252);
                    i0Var.j0(1043118094);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    d0 d0Var = (d0) i0Var.k(z2Var);
                    n nVar = n.b;
                    n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, d0Var, nVar, 16.0f));
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.e.m(0, 1, i0Var, null);
                    i0Var.j0(1043118094);
                    n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(z2Var), nVar, 16.0f));
                } else {
                    i0Var.j0(977598559);
                }
                i0Var.s(false);
                i4 = i5;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(bVar, qVar, i2, 8);
        }
    }

    public static final void c(String str, String str2, Function1 function1, m mVar, int i2) {
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-454491379);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            n nVar = n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarG = n2.g(n2.s(nVar, 24.0f), 19.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            Object objInvoke = function1.invoke(str2);
            i0Var.k0(604400716);
            coil.request.i iVar = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
            iVar.f13340c = objInvoke;
            iVar.u = Integer.valueOf(in.swiggy.android.composer.c.ic_dot_5);
            coil.compose.j jVarH = coil.compose.b.h(iVar.b(), i0Var, 8);
            i0Var.s(false);
            p.a(jVarH, "", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 48, 124);
            i0Var.s(true);
            q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1.0f, 2);
            i0Var.j0(1076531830);
            g0 g0Var = (g0) i0Var.k(in.swiggy.android.dls.compose.theme.l0.f44793a);
            i0Var.s(false);
            b1 b1VarK = in.swiggy.android.composer.common.g.k(g0Var.f44743l, i0Var);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(str, qVarO2, wVar.j(), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1VarK, false, i0Var, i3 & 14, 0, 196088);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(str, str2, function1, i2, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    public static final void d(h hVar, q qVar, m mVar, int i2) {
        ?? r0;
        q qVar2;
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        boolean z4;
        h hVar2 = hVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(943124693);
        int i3 = i2 | (i0Var.g(hVar2) ? 4 : 2) | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & 14;
            boolean z5 = i4 == 4;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            Object obj2 = objU;
            if (z5 || objU == w0Var) {
                h1 h1VarP = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(h1VarP);
                obj2 = h1VarP;
            }
            h1 h1Var = (h1) obj2;
            boolean z6 = i4 == 4;
            Object objU2 = i0Var.U();
            Object obj3 = objU2;
            if (z6 || objU2 == w0Var) {
                h1 h1VarP2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(h1VarP2);
                obj3 = h1VarP2;
            }
            h1 h1Var2 = (h1) obj3;
            w1 w1VarI = androidx.compose.animation.core.c.i(180, 0, null, 6);
            n nVar = n.b;
            q qVarJ = o.j(nVar, w1VarI, 2);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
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
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-2094247681);
                qVar2 = nVar;
                com.facebook.internal.x.d(null, hVar2, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, 0, null, 0, false, null, null, false, i0Var, ((i3 << 3) & 112) | 3456, 2033);
                i0Var.s(false);
                z2 = true;
                hVar2 = hVar;
                z4 = false;
            } else {
                i0Var.j0(-2094002161);
                q qVarE = n2.e(nVar, 1.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function5, 1.0f, false);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                boolean zG = i0Var.g(h1Var2);
                Object objU3 = i0Var.U();
                Object obj4 = objU3;
                if (zG || objU3 == w0Var) {
                    in.swiggy.android.dls.compose.filterchip.dropdown.k kVar = new in.swiggy.android.dls.compose.filterchip.dropdown.k(9, h1Var2);
                    i0Var.t0(kVar);
                    obj4 = kVar;
                }
                hVar2 = hVar;
                com.facebook.internal.x.d(r1VarH, hVar2, textStyleV2, textColor, 1, null, 2, false, (Function1) obj4, null, false, i0Var, ((i3 << 3) & 112) | 1600896, 1696);
                if (((Boolean) h1Var2.getValue()).booleanValue()) {
                    i0Var.j0(1334079197);
                    boolean zG2 = i0Var.g(h1Var);
                    Object objU4 = i0Var.U();
                    if (zG2 || objU4 == w0Var) {
                        z3 = false;
                        in.swiggy.android.track.v4.ui.orderinfo.widgets.a aVar = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(false ? 1 : 0, h1Var);
                        i0Var.t0(aVar);
                        obj = aVar;
                    } else {
                        z3 = false;
                        obj = objU4;
                    }
                    qVar2 = nVar;
                    q qVarO = androidx.compose.foundation.layout.k.o(p.k(nVar, false, null, null, null, (Function0) obj, 15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    z2 = true;
                    com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.track.n.track_actions_more), TextStyleV2.BODY2_NEUTRAL_BOLD, textColor, qVarO, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
                    z = z3;
                } else {
                    qVar2 = nVar;
                    z = false;
                    z2 = true;
                    i0Var.j0(1327876283);
                }
                i0Var.s(z);
                i0Var.s(z2);
                i0Var.s(z);
                z4 = z;
            }
            i0Var.s(z2);
            r0 = z4;
        } else {
            r0 = 0;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.track.v4.ui.orderinfo.widgets.b(hVar2, qVar2, i2, r0);
        }
    }

    public static final void e(in.swiggy.android.widget.page.header.compose.a aVar, in.swiggy.android.widget.compose.kit.y yVar, q qVar, m mVar, int i2) {
        int i3;
        q qVar2;
        aVar.getClass();
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1987649420);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(aVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 131) != 130)) {
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(aVar.f76015e, i0Var, 0);
            n nVar = n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "item_collection_header");
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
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
            coil.compose.l.b(aVar.f76014d, null, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.c.a(aVar.f76016f, n2.e(nVar, 1.0f), false), "img_item_collection_header"), cVarA0, cVarA0, null, null, null, null, androidx.compose.ui.layout.o.b, null, i0Var, 36912, 6, 15328);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(aVar, yVar, qVar2, i2, 12);
        }
    }

    public static final void f(m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-884873202);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            n nVar = n.b;
            q qVarThen = wVar.a(nVar, gVar).then(n2.f3607c);
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            q qVarC = p.c(androidx.compose.ui.draw.n.a(qVarThen, androidx.compose.foundation.shape.g.b(12.0f)), com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.85f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.9f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14)), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var).Q1()), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var).Q1()), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var).Q1()), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.9f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.85f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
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
            q qVarA = wVar.a(nVar, gVar);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new c0(false)), fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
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
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_16dp), "Error", null, IconColor.COLOR_NEGATIVE, false, i0Var, 3120, 20);
            com.facebook.internal.x.g("Voice recording failed to load", TextStyleV2.OVERLINE_NEUTRAL_BLACK, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8184);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g1(i2, 24);
        }
    }

    public static final void g(VoiceRecordingState voiceRecordingState, Function1 function1, m mVar, int i2) {
        String str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1737616728);
        int i3 = (i0Var.e(voiceRecordingState.ordinal()) ? 32 : 16) | i2 | (i0Var.i(function1) ? 256 : 128);
        boolean z = false;
        if (i0Var.Z(i3 & 1, (i3 & 145) != 144)) {
            int i4 = i3 & 112;
            boolean z2 = i4 == 32;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z2 || objU == w0Var) {
                int i5 = in.swiggy.address.formV2.ui.voice.b.f28338a[voiceRecordingState.ordinal()];
                if (i5 != 7) {
                    str = i5 != 8 ? "" : "RECORD AGAIN";
                } else {
                    str = "RETRY";
                }
                objU = str;
                i0Var.t0(objU);
            }
            String str2 = (String) objU;
            boolean z3 = ((i3 & 896) == 256) | (i4 == 32);
            Object objU2 = i0Var.U();
            if (z3 || objU2 == w0Var) {
                objU2 = new com.moengage.pushbase.internal.action.b(voiceRecordingState, function1, z, 12);
                i0Var.t0(objU2);
            }
            q qVarV = v.v(n.b, (Function0) objU2);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new c0(false)), fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarV);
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
            com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.SPECIAL_BUTTON_TEXT, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.home.bookinghud.f.f48997a;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_refresh_12dp);
                in.swiggy.android.feature.home.bookinghud.f.f48997a = bVar;
            }
            i0Var = i0Var;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str2, null, IconColor.SPECIAL_BUTTON_TEXT, false, i0Var, 3072, 20);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(voiceRecordingState, function1, i2, 11);
        }
    }

    public static final void h(m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-958967776);
        int i3 = i2 & 1;
        if (i0Var.Z(i3, i3 != 0)) {
            k0 k0Var = n2.f3607c;
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            q qVarC = p.c(androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(12.0f)), com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.85f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.9f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14)), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var).Q1()), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.9f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.85f, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            q qVarA = androidx.compose.ui.j.a(qVarC, t1.a(), new androidx.compose.foundation.gestures.v(androidx.compose.foundation.shape.g.b(12.0f), 9));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            com.facebook.internal.x.g("LOADING...", TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_DISABLED, androidx.compose.foundation.layout.w.f3660a.a(n.b, androidx.compose.ui.b.f6882e), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g1(i2, 23);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v23 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v25 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v11 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v2 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v3 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v6 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v8 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v9 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r16v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r41v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r41v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v18 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r41v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r41v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void i(androidx.compose.ui.q r34, androidx.compose.ui.q r35, in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState r36, in.swiggy.address.formV2.statemanagers.common.e0 r37, java.lang.String r38, kotlin.jvm.functions.Function1 r39, androidx.compose.runtime.m r40, int r41) {
        /*
            Method dump skipped, instruction units count: 1534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.b.i(androidx.compose.ui.q, androidx.compose.ui.q, in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState, in.swiggy.address.formV2.statemanagers.common.e0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.m, int):void");
    }

    public static boolean j(String str) {
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null || string.length() == 0) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^#([A-Fa-f0-9]{6})$");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        return matcher.matches();
    }

    public static final k2 k(c2 c2Var) {
        if (c2Var instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) {
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) c2Var;
            return new k2(kVar.r, kVar.s, kVar.f72657j, kVar.f72654g, kVar.f72653f);
        }
        if (!(c2Var instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.j)) {
            return null;
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) c2Var;
        return new k2(jVar.s, jVar.t, jVar.f72646j, jVar.f72643g, jVar.f72642f);
    }

    public static final void l(String str) {
        if (f41632a == null) {
            f41632a = new ArrayList();
        }
        ArrayList arrayList = f41632a;
        if (arrayList != null) {
            arrayList.add(str);
        }
        w.e("LocationHalfCard", str);
    }

    public static final void m(androidx.compose.ui.text.d dVar, String str, long j2) {
        int i2 = dVar.i(new s0(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
        try {
            dVar.c(x.t(str, " | ", " ", false));
        } finally {
            dVar.f(i2);
        }
    }

    public static final in.swiggy.dls.componentkit.basecrouton.models.i n(List list, in.swiggy.android.mrocrouton.d dVar, in.swiggy.android.commonsui.utils.dls.g gVar, int i2, in.swiggy.android.mvvm.services.k kVar, Function0 function0, Function0 function1) {
        String strB0;
        list.getClass();
        dVar.getClass();
        kVar.getClass();
        List listX0 = CollectionsKt.x0(3, list);
        ArrayList arrayList = new ArrayList(b0.q(listX0, 10));
        Iterator it = listX0.iterator();
        while (it.hasNext()) {
            arrayList.add(new f0(((in.swiggy.android.mrocrouton.a) it.next()).f57478c, gVar, LeadingImageSize.MEDIUM, LeadingImageCornerSize.MEDIUM, Integer.valueOf(i2)));
        }
        if (list.isEmpty()) {
            strB0 = "";
        } else if (list.size() <= 2) {
            strB0 = CollectionsKt.b0(new u0(list), ", ", null, null, new in.swiggy.android.menupage.viewmodel.q(8), 30);
        } else {
            strB0 = ((in.swiggy.android.mrocrouton.a) CollectionsKt.c0(list)).b + " & " + (list.size() - 1) + " more";
        }
        return new in.swiggy.dls.componentkit.basecrouton.models.i(new r0(new in.swiggy.dls.componentkit.basecrouton.models.o0(strB0, new p0(null, TextStyleV2.BODY3_NEUTRAL_BOLD, true, null, 17))), (in.swiggy.dls.componentkit.basecrouton.models.o0) null, new in.swiggy.dls.componentkit.basecrouton.models.e0(arrayList, LeadingImageSize.MEDIUM, list.size() <= 2 ? 12 : 6, LeadingImageCornerSize.LARGE, dVar.f57492e), new in.swiggy.dls.componentkit.basecrouton.models.u0(u.f80156c, function0, 4), new in.swiggy.dls.componentkit.basecrouton.models.a(new in.swiggy.dls.componentkit.basecrouton.models.o0(kVar.getString(in.swiggy.android.mrocrouton.f.mro_checkout_all), new p0(dVar.f57493f, null, false, null, 30)), null, function1, null, 2042), (in.swiggy.dls.componentkit.basecrouton.models.i0) null, (n0) null, new in.swiggy.dls.componentkit.basecrouton.models.d(function0, null, function0, function0, 2), (in.swiggy.dls.componentkit.basecrouton.models.h0) null, (Icon) null, dVar.f57489a, (String) null, 7010);
    }

    public static in.swiggy.dls.componentkit.basecrouton.models.z o(List list, in.swiggy.android.mrocrouton.d dVar, in.swiggy.android.commonsui.utils.dls.g gVar, int i2, in.swiggy.android.mvvm.services.k kVar, final Function1 function1, final Function1 function2, final Function1 function3, Function0 function0, Function0 function4, Function0 function5) {
        final int i3 = 0;
        list.getClass();
        kVar.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            final in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) it.next();
            String str = aVar.f57477a;
            r0 r0Var = new r0(new in.swiggy.dls.componentkit.basecrouton.models.o0(aVar.b, null));
            in.swiggy.dls.componentkit.basecrouton.models.o0 o0Var = new in.swiggy.dls.componentkit.basecrouton.models.o0(kVar.getString(in.swiggy.android.mrocrouton.f.mro_view_full_menu), new p0(null, null, true, null, 27));
            f0 f0Var = new f0(aVar.f57478c, gVar, LeadingImageSize.MEDIUM, LeadingImageCornerSize.MEDIUM, Integer.valueOf(i2));
            in.swiggy.dls.componentkit.basecrouton.models.u0 u0Var = new in.swiggy.dls.componentkit.basecrouton.models.u0(in.swiggy.dls.componentkit.basecrouton.models.w.f80160c, new Function0() { // from class: in.swiggy.android.mrocrouton.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    a aVar2 = aVar;
                    Function1 function6 = function1;
                    switch (i4) {
                        case 0:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 1:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 2:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 3:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 4:
                            function6.invoke(aVar2.f57477a);
                            break;
                        default:
                            function6.invoke(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, 4);
            final int i4 = 1;
            final int i5 = 2;
            Iterator it2 = it;
            final int i6 = 3;
            final int i7 = 4;
            final int i8 = 5;
            arrayList.add(new in.swiggy.dls.componentkit.basecrouton.models.i(r0Var, o0Var, f0Var, u0Var, new in.swiggy.dls.componentkit.basecrouton.models.a(new in.swiggy.dls.componentkit.basecrouton.models.o0(kVar.getString(in.swiggy.android.mrocrouton.f.mro_view_cart), new p0(dVar.f57494g, null, false, null, 30)), new in.swiggy.dls.componentkit.basecrouton.models.o0(aVar.f57482g, new p0(dVar.f57495h, null, false, null, 30)), new Function0() { // from class: in.swiggy.android.mrocrouton.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = i4;
                    a aVar2 = aVar;
                    Function1 function6 = function2;
                    switch (i9) {
                        case 0:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 1:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 2:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 3:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 4:
                            function6.invoke(aVar2.f57477a);
                            break;
                        default:
                            function6.invoke(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, null, 2040), (in.swiggy.dls.componentkit.basecrouton.models.i0) null, (n0) null, new in.swiggy.dls.componentkit.basecrouton.models.d(new Function0() { // from class: in.swiggy.android.mrocrouton.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = i5;
                    a aVar2 = aVar;
                    Function1 function6 = function3;
                    switch (i9) {
                        case 0:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 1:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 2:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 3:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 4:
                            function6.invoke(aVar2.f57477a);
                            break;
                        default:
                            function6.invoke(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0() { // from class: in.swiggy.android.mrocrouton.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = i6;
                    a aVar2 = aVar;
                    Function1 function6 = function3;
                    switch (i9) {
                        case 0:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 1:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 2:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 3:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 4:
                            function6.invoke(aVar2.f57477a);
                            break;
                        default:
                            function6.invoke(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0() { // from class: in.swiggy.android.mrocrouton.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = i7;
                    a aVar2 = aVar;
                    Function1 function6 = function3;
                    switch (i9) {
                        case 0:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 1:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 2:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 3:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 4:
                            function6.invoke(aVar2.f57477a);
                            break;
                        default:
                            function6.invoke(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0() { // from class: in.swiggy.android.mrocrouton.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = i8;
                    a aVar2 = aVar;
                    Function1 function6 = function3;
                    switch (i9) {
                        case 0:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 1:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 2:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 3:
                            function6.invoke(aVar2.f57477a);
                            break;
                        case 4:
                            function6.invoke(aVar2.f57477a);
                            break;
                        default:
                            function6.invoke(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }), new in.swiggy.dls.componentkit.basecrouton.models.h0(new in.swiggy.dls.componentkit.basecrouton.models.e(in.swiggy.android.commonsui.ui.g.dimen_42dp), false, 0, 0), (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, str, 5728));
            i3 = 0;
            list2 = list2;
            it = it2;
        }
        int i9 = i3;
        List list3 = list2;
        in.swiggy.dls.componentkit.basecrouton.models.x xVar = new in.swiggy.dls.componentkit.basecrouton.models.x(new in.swiggy.dls.componentkit.basecrouton.models.o0(kVar.getString(in.swiggy.android.mrocrouton.f.mro_clear_all), null), null, function0);
        in.swiggy.dls.componentkit.basecrouton.models.o0 o0Var2 = new in.swiggy.dls.componentkit.basecrouton.models.o0(kVar.getString(in.swiggy.android.mrocrouton.f.mro_checkout_all), null);
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            i9 += ((in.swiggy.android.mrocrouton.a) it3.next()).f57479d;
        }
        Iterator it4 = list3.iterator();
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (it4.hasNext()) {
            d2 += ((in.swiggy.android.mrocrouton.a) it4.next()).f57480e;
        }
        return new in.swiggy.dls.componentkit.basecrouton.models.z(arrayList, new in.swiggy.dls.componentkit.basecrouton.models.x(o0Var2, new in.swiggy.dls.componentkit.basecrouton.models.o0(p((int) d2, i9, true), null), function4), xVar, function5, function5, null, new in.swiggy.dls.componentkit.basecrouton.models.y(in.swiggy.android.mrocrouton.e.shadow_footer_top, new in.swiggy.dls.componentkit.basecrouton.models.k0(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp))), new in.swiggy.dls.componentkit.basecrouton.models.k0(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp))), dVar.f57491d, dVar.f57490c, dVar.f57496i, dVar.f57497j));
    }

    public static final String p(double d2, int i2, boolean z) {
        String str = i2 == 1 ? "item" : FirebaseAnalytics.Param.ITEMS;
        return (z ? "Total " : "") + i2 + " " + str + " • ₹" + ((int) d2);
    }

    public static final in.swiggy.dls.componentkit.basecrouton.models.i r(in.swiggy.android.mrocrouton.a aVar, in.swiggy.android.mrocrouton.d dVar, in.swiggy.android.commonsui.utils.dls.g gVar, int i2, in.swiggy.android.mvvm.services.k kVar, Function0 function0, Function0 function1, Function0 function2) {
        aVar.getClass();
        dVar.getClass();
        kVar.getClass();
        return new in.swiggy.dls.componentkit.basecrouton.models.i(new r0(new in.swiggy.dls.componentkit.basecrouton.models.o0(aVar.b, null)), new in.swiggy.dls.componentkit.basecrouton.models.o0(kVar.getString(in.swiggy.android.mrocrouton.f.mro_view_full_menu), new p0(null, null, true, null, 27)), new f0(aVar.f57478c, gVar, LeadingImageSize.MEDIUM, LeadingImageCornerSize.MEDIUM, Integer.valueOf(i2)), new in.swiggy.dls.componentkit.basecrouton.models.u0(in.swiggy.dls.componentkit.basecrouton.models.w.f80160c, function0, 4), new in.swiggy.dls.componentkit.basecrouton.models.a(new in.swiggy.dls.componentkit.basecrouton.models.o0(kVar.getString(in.swiggy.android.mrocrouton.f.mro_view_cart), new p0(dVar.f57494g, null, false, null, 30)), new in.swiggy.dls.componentkit.basecrouton.models.o0(aVar.f57482g, new p0(dVar.f57495h, null, false, null, 30)), function1, null, 2040), (in.swiggy.dls.componentkit.basecrouton.models.i0) null, (n0) null, new in.swiggy.dls.componentkit.basecrouton.models.d(function2, function2, function2, function2), (in.swiggy.dls.componentkit.basecrouton.models.h0) null, (Icon) null, dVar.b, (String) null, 7008);
    }

    public static final double s(int i2, int i3, int i4, int i5, Scale scale) {
        double d2 = ((double) i4) / ((double) i2);
        double d3 = ((double) i5) / ((double) i3);
        int i6 = coil.decode.f.f13129a[scale.ordinal()];
        if (i6 == 1) {
            return Math.max(d2, d3);
        }
        if (i6 == 2) {
            return Math.min(d2, d3);
        }
        androidx.work.impl.model.p.j();
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static final Intent t(Application application, Intent intent) {
        String stringExtra;
        Object failure;
        application.getClass();
        intent.getClass();
        if (!intent.getBooleanExtra("launched_from_deeplink_activity", false) || !Intrinsics.e(intent.getStringExtra("landingActivity"), "buydeal") || (stringExtra = intent.getStringExtra("deeplink")) == null) {
            return null;
        }
        try {
            k kVar = Result.b;
            failure = Uri.parse(stringExtra).getQueryParameter(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str = (String) failure;
        if (str == null) {
            return null;
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        String strK = defpackage.w.k("swiggydiners://details/", Uri.encode(str));
        Intent intent2 = new Intent(application, (Class<?>) DineoutRestaurantDetailActivity.class);
        intent2.putExtra("deeplink", strK);
        intent2.putExtra("landingActivity", "details");
        return intent2;
    }

    public static final boolean u(int i2, int i3) {
        return i2 == i3;
    }

    public static String v(ByteString byteString) {
        StringBuilder sb = new StringBuilder(byteString.size());
        for (int i2 = 0; i2 < byteString.size(); i2++) {
            byte bA = byteString.a(i2);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final long w(long j2, float f2, float f3, long j3) {
        long jF = androidx.compose.ui.geometry.b.f(j3, j2);
        int i2 = (int) (jF >> 32);
        int i3 = (int) (jF & 4294967295L);
        float fIntBitsToFloat = (Float.intBitsToFloat(i2) * f2) - (Float.intBitsToFloat(i3) * f3);
        return androidx.compose.ui.geometry.b.g(j2, (((long) Float.floatToRawIntBits((Float.intBitsToFloat(i3) * f2) + (Float.intBitsToFloat(i2) * f3))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public static final void x(ObservableBoolean observableBoolean, boolean z) {
        observableBoolean.getClass();
        observableBoolean.f(z);
        observableBoolean.b();
    }

    public static final void y(ObservableField observableField, Object obj) {
        observableField.getClass();
        observableField.f(obj);
        observableField.b();
    }

    public static final void z(ObservableInt observableInt, int i2) {
        observableInt.getClass();
        observableInt.f(i2);
        observableInt.b();
    }
}
