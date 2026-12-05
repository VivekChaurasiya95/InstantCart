package in.swiggy.android.commons.utils;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.LocaleList;
import android.telephony.PhoneNumberUtils;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.q5;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import coil.memory.MemoryCache$Key;
import com.facebook.internal.FeatureManager$Feature;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.j7;
import in.swiggy.android.compose.screen.host.q4;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.LegacyTextStyleV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.j0;
import in.swiggy.android.instamart.discovery.landing.compose.screen.o0;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.cart.Message;
import in.swiggy.android.tejas.feature.cart.Popup;
import in.swiggy.android.widget.grid.compose.GridContentAlignmentUi;
import in.swiggy.android.widget.grid.compose.GridFooterTypeUi;
import in.swiggy.android.widget.grid.compose.k1;
import in.swiggy.android.widget.grid.compose.o1;
import in.swiggy.android.widget.grid.compose.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f31943a;
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ComposeView f31944c;

    public static float A(in.swiggy.android.commons.utils.contextservice.c cVar, Padding padding, Padding padding2, Padding padding3, float f2, int i2) {
        cVar.getClass();
        padding.getClass();
        if (i2 <= 0) {
            i2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
        }
        float left = padding.getLeft();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        int iQ = (((i2 - com.google.android.play.core.appupdate.b.Q(left, context)) - com.google.android.play.core.appupdate.b.Q(padding.getRight(), context)) - com.google.android.play.core.appupdate.b.Q(padding2.getLeft(), context)) - com.google.android.play.core.appupdate.b.Q(padding2.getRight(), context);
        float right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int iQ2 = iQ - com.google.android.play.core.appupdate.b.Q(padding3 != null ? padding3.getLeft() : 0.0f, context);
        if (padding3 != null) {
            right = padding3.getRight();
        }
        return (iQ2 - com.google.android.play.core.appupdate.b.Q(right, context)) * f2;
    }

    public static void D(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
    }

    public static void E(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
    }

    public static void F(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
    }

    public static boolean G(IFeatureFlags iFeatureFlags, boolean z, boolean z2) {
        iFeatureFlags.getClass();
        if (z2) {
            return true;
        }
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false) && z;
    }

    public static void H(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
    }

    public static final boolean I(String str, List list, Function1 function1) {
        String strB;
        String str2;
        boolean z;
        str.getClass();
        list.getClass();
        try {
            int i2 = in.swiggy.kmm.asseturlbuilder.util.a.b;
            in.swiggy.kmm.asseturlbuilder.util.h hVar = new in.swiggy.kmm.asseturlbuilder.util.h(str);
            boolean zE = Intrinsics.e(hVar.e(), "https");
            if (hVar.f84692a != "NOT CACHED") {
                str2 = hVar.f84692a;
            } else {
                int i3 = in.swiggy.kmm.asseturlbuilder.util.a.b;
                String strC = hVar.c();
                if (strC == null) {
                    strB = null;
                } else {
                    int iV = StringsKt.V(strC, '@', 0, 6);
                    int length = strC.length() - 1;
                    while (true) {
                        if (-1 < length) {
                            char cCharAt = strC.charAt(length);
                            if (':' == cCharAt) {
                                break;
                            }
                            if (cCharAt >= '0' && cCharAt <= '9') {
                                length--;
                            }
                        }
                        length = i3;
                        break;
                    }
                    String strSubstring = length == i3 ? strC.substring(iV + 1) : strC.substring(iV + 1, length);
                    int i4 = in.swiggy.kmm.asseturlbuilder.util.a.b;
                    strB = in.swiggy.dls.componentkit.view.recycler.c.b(strSubstring);
                }
                strB.getClass();
                hVar.f84692a = strB;
                str2 = strB;
            }
            String strX = StringsKt.X(str2, "www.");
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z = false;
            } else {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str3 = (String) it.next();
                        if (!Intrinsics.e(strX, str3)) {
                            if (kotlin.text.x.p(strX, CLConstants.DOT_SALT_DELIMETER + str3, false)) {
                            }
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            return zE && z;
        } catch (Exception e2) {
            function1.invoke(e2);
            return false;
        }
    }

    public static void J(IFeatureFlags iFeatureFlags, Uri uri) {
        iFeatureFlags.getClass();
        uri.getClass();
    }

    public static final void K(Context context, Uri uri, boolean z) {
        context.getClass();
        uri.getClass();
        if (!z) {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                context.startActivity(intent);
                return;
            }
            return;
        }
        try {
            androidx.browser.customtabs.e eVarH = new androidx.browser.customtabs.d(0).h();
            Intent intent2 = eVarH.f900a;
            intent2.setData(uri);
            context.startActivity(intent2, eVarH.b);
        } catch (ActivityNotFoundException unused) {
            Intent intent3 = new Intent("android.intent.action.VIEW", uri);
            if (context.getPackageManager().resolveActivity(intent3, 0) != null) {
                context.startActivity(intent3);
            }
        }
    }

    public static void L(String str, String str2, String str3) {
        HashMap mapS = com.airbnb.lottie.compose.a.s("type", "deeplink", PaymentConstants.URL, str);
        if (str3 == null) {
            str3 = "";
        }
        mapS.put("screen_name", str3);
        if (str2 == null) {
            str2 = "";
        }
        mapS.put("calling_activity_name", str2);
        try {
            NewRelic.recordCustomEvent("swiggy_generic_event", "deeplink_info", mapS);
        } catch (Throwable unused) {
        }
    }

    public static void M(String str, boolean z) {
        HashMap mapP = androidx.compose.ui.unit.a.p("type", "deeplink");
        if (str == null) {
            str = "";
        }
        mapP.put("webview_url", str);
        mapP.put("is_external", Boolean.valueOf(z));
        try {
            NewRelic.recordCustomEvent("swiggy_generic_event", "deeplink_info", mapP);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008f A[Catch: all -> 0x00c6, TryCatch #3 {all -> 0x00c6, blocks: (B:44:0x0087, B:46:0x008f, B:54:0x00b8, B:49:0x009a, B:50:0x00a0, B:53:0x00ab), top: B:71:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a A[Catch: all -> 0x00c6, TryCatch #3 {all -> 0x00c6, blocks: (B:44:0x0087, B:46:0x008f, B:54:0x00b8, B:49:0x009a, B:50:0x00a0, B:53:0x00ab), top: B:71:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0 A[Catch: all -> 0x00c6, TryCatch #3 {all -> 0x00c6, blocks: (B:44:0x0087, B:46:0x008f, B:54:0x00b8, B:49:0x009a, B:50:0x00a0, B:53:0x00ab), top: B:71:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab A[Catch: all -> 0x00c6, TryCatch #3 {all -> 0x00c6, blocks: (B:44:0x0087, B:46:0x008f, B:54:0x00b8, B:49:0x009a, B:50:0x00a0, B:53:0x00ab), top: B:71:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00bd  */
    public static Pair R(Activity activity, Intent intent) {
        Throwable th;
        Cursor cursor;
        String string;
        String name;
        String str;
        Cursor cursor2 = null;
        string = null;
        String string2 = null;
        if (activity == null || intent == null) {
            return new Pair(null, null);
        }
        try {
            Uri data = intent.getData();
            if (data != null) {
                String[] strArr = {"data1", "display_name"};
                ContentResolver contentResolver = activity.getContentResolver();
                Cursor cursorQuery = contentResolver != null ? contentResolver.query(data, strArr, null, null, null) : null;
                if (cursorQuery != null) {
                    try {
                        cursorQuery.moveToFirst();
                    } catch (Throwable th2) {
                        cursor = cursorQuery;
                        th = th2;
                        string = null;
                        try {
                            if (c.class.isAnonymousClass()) {
                                name = c.class.getName();
                                if (name.length() <= 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            } else {
                                name = c.class.getSimpleName();
                                if (name.length() <= 23) {
                                    name = name.substring(0, 23);
                                }
                            }
                            w.l(name, th);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return new Pair(string, null);
                        } catch (Throwable unused) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            return new Pair(string, null);
                        }
                    }
                }
                Integer numValueOf = cursorQuery != null ? Integer.valueOf(cursorQuery.getColumnIndex("data1")) : null;
                Integer numValueOf2 = cursorQuery != null ? Integer.valueOf(cursorQuery.getColumnIndex("display_name")) : null;
                if (numValueOf2 != null) {
                    string = cursorQuery != null ? cursorQuery.getString(numValueOf2.intValue()) : null;
                } else {
                    string = null;
                }
                if (numValueOf != null && cursorQuery != null) {
                    try {
                        string2 = cursorQuery.getString(numValueOf.intValue());
                    } catch (Throwable th3) {
                        cursor = cursorQuery;
                        th = th3;
                        if (c.class.isAnonymousClass()) {
                            name = c.class.getSimpleName();
                            if (name.length() <= 23) {
                                name = name.substring(0, 23);
                            }
                        } else {
                            name = c.class.getName();
                            if (name.length() <= 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        }
                        w.l(name, th);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return new Pair(string, null);
                    }
                }
                String str2 = string2;
                cursor2 = cursorQuery;
                str = str2;
            } else {
                str = null;
                string = null;
            }
            if (cursor2 != null) {
                cursor2.close();
            }
            return new Pair(string, str);
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
            string = null;
        }
    }

    public static final androidx.compose.ui.spatial.c S(long j2, long j3, long j4, long j5, long j6, androidx.compose.ui.p pVar, float[] fArr) {
        g1 g1VarG = androidx.compose.ui.node.k.g(pVar, 2);
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(pVar);
        boolean zI = f0VarJ.I();
        c1 c1Var = f0VarJ.G;
        if (!zI) {
            return null;
        }
        if (((g1) c1Var.f7781e) == g1VarG) {
            return new androidx.compose.ui.spatial.c(j2, j3, j4, j5, j6, pVar, fArr);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L);
        long j7 = g1VarG.f7712c;
        g1 g1Var = (g1) c1Var.f7781e;
        g1Var.getClass();
        long jT = com.facebook.appevents.c.T(g1Var.c(g1VarG, jFloatToRawIntBits, true));
        return new androidx.compose.ui.spatial.c(jT, (4294967295L & ((long) (((int) (jT & 4294967295L)) + ((int) (j7 & 4294967295L))))) | (((long) (((int) (jT >> 32)) + ((int) (j7 >> 32)))) << 32), j4, j5, j6, pVar, fArr);
    }

    public static final androidx.compose.material.pullrefresh.g T(final boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        if (androidx.compose.ui.unit.g.b(80.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) <= 0) {
            com.google.gson.internal.c.t("The refresh trigger must be greater than zero!");
            return null;
        }
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
            i0Var.t0(objU);
        }
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
        h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var);
        final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        ref$FloatRef.f87426a = dVar.v0(80.0f);
        ref$FloatRef2.f87426a = dVar.v0(56.0f);
        boolean zG = i0Var.g(d0Var);
        Object objU2 = i0Var.U();
        if (zG || objU2 == w0Var) {
            objU2 = new androidx.compose.material.pullrefresh.g(d0Var, h1VarW, ref$FloatRef2.f87426a, ref$FloatRef.f87426a);
            i0Var.t0(objU2);
        }
        final androidx.compose.material.pullrefresh.g gVar = (androidx.compose.material.pullrefresh.g) objU2;
        boolean zI = i0Var.i(gVar) | ((((i2 & 14) ^ 6) > 4 && i0Var.h(z)) || (i2 & 6) == 4) | i0Var.d(ref$FloatRef.f87426a) | i0Var.d(ref$FloatRef2.f87426a);
        Object objU3 = i0Var.U();
        if (zI || objU3 == w0Var) {
            objU3 = new Function0() { // from class: androidx.compose.material.pullrefresh.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    g gVar2 = gVar;
                    boolean zB = gVar2.b();
                    d0 d0Var2 = gVar2.f5845a;
                    q2 q2Var = gVar2.f5851h;
                    boolean z2 = z;
                    if (zB != z2) {
                        ((w2) gVar2.f5847d).setValue(Boolean.valueOf(z2));
                        q2 q2Var2 = gVar2.f5849f;
                        float fI = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        q2Var2.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        if (z2) {
                            fI = q2Var.i();
                        }
                        n.w(d0Var2, null, null, new PullRefreshState$animateIndicatorTo$1(gVar2, fI, null), 3);
                    }
                    gVar2.f5850g.j(ref$FloatRef.f87426a);
                    float f2 = ref$FloatRef2.f87426a;
                    if (q2Var.i() != f2) {
                        q2Var.j(f2);
                        if (gVar2.b()) {
                            n.w(d0Var2, null, null, new PullRefreshState$animateIndicatorTo$1(gVar2, f2, null), 3);
                        }
                    }
                    return Unit.f87273a;
                }
            };
            i0Var.t0(objU3);
        }
        androidx.compose.runtime.j.k((Function0) objU3, i0Var);
        return gVar;
    }

    public static final y2 U(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(2052107271);
        i0Var.j0(-245793221);
        i0Var.s(false);
        androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h("instamart_discovery_landing_shimmer", i0Var, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), "instamart_discovery_landing_shimmer_progress", i0Var, 29112, 0);
        i0Var.s(false);
        return h0VarB;
    }

    public static int V(int i2, int i3, int i4, in.swiggy.android.commons.utils.contextservice.c cVar) {
        boolean z;
        cVar.getClass();
        if (i3 <= 0) {
            return i3;
        }
        boolean z2 = false;
        if (com.facebook.appevents.c.f15950a) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z = false;
            } else {
                j jVar = bVar.b;
                z = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z) {
                z2 = true;
            }
        }
        if (!z2) {
            return i3;
        }
        if (i2 <= 0 || i4 <= 0 || i4 == i2) {
            return com.facebook.appevents.c.f15950a ? i3 / 2 : i3;
        }
        int i5 = (int) ((i4 / i2) * i3);
        if (i5 < 1) {
            return 1;
        }
        return i5;
    }

    public static final void W(DlsTextView dlsTextView, TextColor textColor, TextColor textColor2, float f2) {
        dlsTextView.getClass();
        if (textColor == null || textColor2 == null) {
            return;
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            dlsTextView.setTextColor(textColor);
            return;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        dlsTextView.B(textColor, textColor2, f2);
    }

    public static final void X(DlsTextView dlsTextView, TextStyleV2 textStyleV2) {
        if (textStyleV2 == null || dlsTextView == null) {
            return;
        }
        dlsTextView.setTextStyleV2(textStyleV2);
    }

    public static final void Y() {
        com.facebook.k kVar = com.facebook.k.f16347a;
        if (com.facebook.w.c()) {
            com.facebook.internal.l.a(new coil.request.f(6), FeatureManager$Feature.CrashReport);
            com.facebook.internal.l.a(new coil.request.f(7), FeatureManager$Feature.ErrorReport);
            com.facebook.internal.l.a(new coil.request.f(8), FeatureManager$Feature.AnrReport);
        }
    }

    public static String Z(String str) {
        String strStripSeparators = PhoneNumberUtils.stripSeparators(str);
        if (strStripSeparators != null) {
            return strStripSeparators.length() > 10 ? strStripSeparators.substring(strStripSeparators.length() - 10) : strStripSeparators;
        }
        return null;
    }

    public static final void a(in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar, Function1 function1, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        Function0 function2;
        function1.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1756440172);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (!i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            function2 = function0;
            i0Var.c0();
        } else {
            if (cVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.q(cVar, function1, function0, i2, 0);
                    return;
                }
                return;
            }
            function2 = function0;
            androidx.compose.ui.window.c.a(function2, null, androidx.compose.runtime.internal.g.d(1034146155, new in.swiggy.address.formV2.ui.buildingPhoto.q(cVar, function1, function2), i0Var), i0Var, ((i3 >> 6) & 14) | 384, 2);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.q(cVar, function1, function2, i2, 2);
        }
    }

    public static final LegacyTextStyleV2 a0(TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        switch (in.swiggy.android.dls.textview.m.f45217a[textStyleV2.ordinal()]) {
            case 1:
                return LegacyTextStyleV2.HERO_NEUTRAL_BLACK;
            case 2:
                return LegacyTextStyleV2.HERO_NEUTRAL_BOLD;
            case 3:
                return LegacyTextStyleV2.HEADER1_NEUTRAL_BLACK;
            case 4:
                return LegacyTextStyleV2.HEADER1_NEUTRAL_BOLD;
            case 5:
                return LegacyTextStyleV2.HEADER2_NEUTRAL_BLACK;
            case 6:
                return LegacyTextStyleV2.HEADER2_NEUTRAL_BOLD;
            case 7:
                return LegacyTextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            case 8:
                return LegacyTextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
            case 9:
                return LegacyTextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
            case 10:
                return LegacyTextStyleV2.BODY1_NEUTRAL_BLACK;
            case 11:
                return LegacyTextStyleV2.BODY1_NEUTRAL_BOLD;
            case 12:
                return LegacyTextStyleV2.BODY1_NEUTRAL_MEDIUM;
            case 13:
                return LegacyTextStyleV2.BODY1_NEUTRAL_REGULAR;
            case 14:
                return LegacyTextStyleV2.BODY2_NEUTRAL_BOLD;
            case 15:
                return LegacyTextStyleV2.BODY2_NEUTRAL_MEDIUM;
            case 16:
                return LegacyTextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 17:
                return LegacyTextStyleV2.BODY2_NEUTRAL_BLACK;
            case 18:
                return LegacyTextStyleV2.BODY3_NEUTRAL_MEDIUM;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return LegacyTextStyleV2.BODY3_NEUTRAL_REGULAR;
            case 20:
                return LegacyTextStyleV2.BODY3_NEUTRAL_BOLD;
            case 21:
                return LegacyTextStyleV2.OVERLINE_NEUTRAL_BLACK;
            case 22:
                return LegacyTextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            case 23:
                return LegacyTextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            case 24:
                return LegacyTextStyleV2.OVERLINE_NEUTRAL_BOLD;
            case 25:
                return LegacyTextStyleV2.OVERLINE_NEUTRAL_REGULAR;
            case 26:
                return LegacyTextStyleV2.CAPTION_NEUTRAL_BLACK;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return LegacyTextStyleV2.CAPTION_NEUTRAL_BOLD;
            case 28:
                return LegacyTextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            case 29:
                return LegacyTextStyleV2.HEADER_H2_BIGGER;
            case 30:
                return LegacyTextStyleV2.HEADER_H3_BIGGER;
            case 31:
                return LegacyTextStyleV2.HEADER_H4_BIGGER;
            default:
                return LegacyTextStyleV2.BODY3_NEUTRAL_MEDIUM;
        }
    }

    public static final void b(in.swiggy.address.formV2.statemanagers.buildingPhoto.j jVar, String str, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        Object objValueOf;
        Function0 function2 = function1;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1800155563);
        int i3 = i2 | (i0Var2.g(jVar) ? 4 : 2) | (i0Var2.g(str) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(nVar, jQ1, fVarB);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function8);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), 16.0f, 28.0f, 16.0f, 16.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarN);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function8);
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                if (jVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.h) {
                    objValueOf = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.h) jVar).f27954a;
                } else {
                    objValueOf = jVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.i ? ((in.swiggy.address.formV2.statemanagers.buildingPhoto.i) jVar).f27955a : Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder);
                }
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = objValueOf;
                iVar.s = str == null ? null : new MemoryCache$Key(str);
                iVar.f(str);
                objU = iVar.b();
                i0Var2.t0(objU);
            }
            coil.request.k kVar = (coil.request.k) objU;
            androidx.compose.ui.q qVarD4 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.o(nVar, 72.0f), androidx.compose.foundation.shape.g.b(8.0f)), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarD4);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD5, function8);
            coil.compose.l.a(kVar, "Photo to delete", androidx.compose.ui.draw.n.a(n2.f3607c, androidx.compose.foundation.shape.g.b(8.0f)), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var2, 1572912, 952);
            i0Var2.s(true);
            n1.a(i0Var2, n2.o(nVar, 12.0f));
            com.facebook.internal.x.g("Are you sure you want to \ndelete this photo?", TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar, 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 3510, 0, 8144);
            n1.a(i0Var2, n2.o(nVar, 22.0f));
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, "Yes delete", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792), n2.e(nVar, 1.0f), null, null, null, null, i0Var2, 48, 60);
            i0Var2.s(true);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            boolean zI = i0Var2.i(view) | ((i3 & 7168) == 2048);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                function2 = function1;
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(4, view, function2);
                i0Var2.t0(objU2);
            } else {
                function2 = function1;
            }
            androidx.compose.ui.q qVarV = in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU2);
            z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarV);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD3, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function5);
            androidx.activity.a.u(iHashCode4, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD6, function8);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_clear_filled_24dp), "Close", null, null, false, i0Var2, 48, 28);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 2, jVar, str, function0, function2);
        }
    }

    public static final String b0(SplashInstrumentationEvent splashInstrumentationEvent) {
        splashInstrumentationEvent.getClass();
        switch (in.swiggy.android.splashrevamped.c.f64617a[splashInstrumentationEvent.ordinal()]) {
            case 1:
                return "inflation";
            case 2:
                return "TransitionFromStartToMiddle";
            case 3:
                return "InflatingPreviousFragment";
            case 4:
                return "MiddleToEndState";
            case 5:
                return "MiddleToShimmerState";
            case 6:
                return "ShimmeringState";
            case 7:
                return "OverallTime";
            case 8:
                return "ReverseGeocodingTime";
            case 9:
                return "IMHomeItemVisibleTime";
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final void c(in.swiggy.android.composer.feature.egregiouscart.data.a aVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1270503045);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            boolean zE = com.facebook.appevents.c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar.j0(), 16.0f, false, aVar.f37893h, false, zE, androidx.compose.runtime.internal.g.d(1599619071, new in.swiggy.address.formV2.ui.buildingPhoto.e(aVar, i4), i0Var), i0Var, 100666368, 83);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(aVar, i2, 13);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v19 */
    public static final void d(in.swiggy.android.widget.grid.compose.b0 b0Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        androidx.compose.ui.graphics.a0 a0Var;
        float f2;
        androidx.compose.ui.g gVar;
        boolean z;
        long j2;
        androidx.compose.ui.q qVarF;
        int i3;
        androidx.compose.ui.q qVarM;
        ?? r2;
        androidx.compose.ui.graphics.a0 a0Var2;
        GridFooterTypeUi gridFooterTypeUi;
        androidx.compose.ui.q qVarH;
        androidx.compose.ui.n nVar;
        i0 i0Var2;
        long jF;
        long jD;
        b0Var.getClass();
        String str = b0Var.f71499a;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(1615168598);
        int i4 = i2 | (i0Var3.i(b0Var) ? 4 : 2) | (i0Var3.i(function1) ? 32 : 16);
        if (i0Var3.Z(i4 & 1, (i4 & 19) != 18)) {
            Object objU = i0Var3.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                objU = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            Object obj2 = obj;
            i0 i0Var4 = i0Var3;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var3).getValue()).booleanValue() ? 0.96f : 1.0f, androidx.compose.animation.core.c.i(100, 0, null, 6), "grid-footer-press", null, i0Var4, 3120, 20);
            GridFooterTypeUi gridFooterTypeUi2 = b0Var.f71501d;
            int i5 = b0Var.f71508k;
            List list = b0Var.f71509l;
            GridFooterTypeUi gridFooterTypeUi3 = GridFooterTypeUi.Label;
            boolean z2 = gridFooterTypeUi2 == gridFooterTypeUi3;
            GridFooterTypeUi gridFooterTypeUi4 = GridFooterTypeUi.Cta;
            if (gridFooterTypeUi2 == gridFooterTypeUi4) {
                i0Var4.j0(969782533);
                String str2 = b0Var.n;
                androidx.compose.ui.graphics.a0 a0VarE0 = str2 != null ? com.payu.otpparser.d.e0(str2) : null;
                if (a0VarE0 == null) {
                    i0Var4.j0(1693853277);
                    i0Var4.j0(468356887);
                    jD = com.airbnb.lottie.compose.a.D(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else {
                    i0Var4.j0(1693851293);
                    i0Var4.s(false);
                    jD = a0VarE0.f7017a;
                }
                i0Var4.s(false);
                a0Var = new androidx.compose.ui.graphics.a0(jD);
            } else {
                obj2 = obj2;
                i0Var4.j0(969863288);
                i0Var4.s(false);
                a0Var = null;
            }
            in.swiggy.android.widget.grid.compose.h0 h0Var = b0Var.f71503f;
            if (z2) {
                float f3 = h0Var.b - 3.5f;
                if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f3 = 0.0f;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
                float f4 = h0Var.f71609d - 3.5f;
                if (f4 < f2) {
                    f4 = f2;
                }
                h0Var = new in.swiggy.android.widget.grid.compose.h0(h0Var.f71607a, f3, h0Var.f71608c, f4);
            } else {
                f2 = 0.0f;
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(b0Var.f71506i);
            int i6 = v0.f71764a[b0Var.f71507j.ordinal()];
            if (i6 == 1) {
                gVar = androidx.compose.ui.b.f6881d;
            } else if (i6 == 2) {
                gVar = androidx.compose.ui.b.f6882e;
            } else {
                if (i6 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                gVar = androidx.compose.ui.b.f6883f;
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(n2.e(nVar2, 1.0f), com.payu.otpparser.d.g0(b0Var.f71502e));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function5);
            in.swiggy.android.widget.grid.compose.h0 h0Var2 = h0Var;
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function6);
            androidx.compose.ui.q qVarE = gridFooterTypeUi2 == gridFooterTypeUi3 ? n2.e(nVar2, 1.0f) : nVar2;
            boolean zG = i0Var4.g(y2VarB);
            androidx.compose.ui.graphics.a0 a0Var3 = a0Var;
            Object objU2 = i0Var4.U();
            Object obj3 = obj2;
            if (zG || objU2 == obj3) {
                objU2 = new defpackage.r(y2VarB, 19);
                i0Var4.t0(objU2);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU2), fVarB);
            androidx.compose.ui.graphics.a0 a0VarE1 = com.payu.otpparser.d.e0(b0Var.f71504g);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, a0VarE1 != null ? a0VarE1.f7017a : gridFooterTypeUi2 == gridFooterTypeUi4 ? androidx.compose.ui.graphics.a0.f7009e : androidx.compose.ui.graphics.a0.f7014j, androidx.compose.ui.graphics.i0.b);
            in.swiggy.android.widget.grid.compose.j jVar = b0Var.f71505h;
            if (jVar == null) {
                i0Var4.j0(1543639404);
                i0Var4.s(false);
                function4 = function4;
                function3 = function3;
                qVarF = null;
            } else {
                i0Var4.j0(1543639405);
                float f5 = jVar.b;
                androidx.compose.ui.graphics.a0 a0VarE2 = com.payu.otpparser.d.e0(jVar.f71630a);
                if (a0VarE2 == null) {
                    i0Var4.j0(922099672);
                    i0Var4.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z = false;
                    i0Var4.s(false);
                    long jM1 = wVar.m1();
                    i0Var4.s(false);
                    j2 = jM1;
                } else {
                    z = false;
                    i0Var4.j0(922097905);
                    i0Var4.s(false);
                    j2 = a0VarE2.f7017a;
                }
                qVarF = androidx.compose.foundation.p.f(nVar2, f5, j2, fVarB);
                i0Var4.s(z);
            }
            if (qVarF == null) {
                qVarF = nVar2;
            }
            androidx.compose.ui.q qVarThen = qVarD2.then(qVarF);
            boolean z3 = b0Var.f71510m != null;
            boolean z4 = ((i4 & 112) == 32) | ((i4 & 14) == 4 || i0Var4.i(b0Var));
            Object objU3 = i0Var4.U();
            if (z4 || objU3 == obj3) {
                objU3 = new in.swiggy.android.widget.cart.crouton.compose.p(7, (Object) b0Var, (Object) function1);
                i0Var4.t0(objU3);
            }
            androidx.compose.ui.q qVarJ2 = androidx.compose.foundation.layout.k.j(androidx.compose.foundation.p.i(qVarThen, lVar, null, z3, null, null, (Function0) objU3, 24), com.payu.otpparser.d.g0(h0Var2));
            if (gridFooterTypeUi2 == gridFooterTypeUi4) {
                i3 = 1;
                qVarM = androidx.compose.foundation.layout.k.m(f2, 10.0f, 1, nVar2);
            } else {
                i3 = 1;
                qVarM = nVar2;
            }
            androidx.compose.ui.q qVarThen2 = qVarJ2.then(qVarM);
            i2 i2VarA = g2.a(gridFooterTypeUi2 == gridFooterTypeUi3 ? androidx.compose.foundation.layout.k.f3586a : androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var4, 48);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarThen2);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function5);
            androidx.compose.runtime.j.r(i0Var4, qVarD3, function6);
            i0Var4.j0(-1559777093);
            int i7 = 0;
            i0 i0Var5 = i0Var4;
            for (Iterator it = CollectionsKt.n0(CollectionsKt.w0(list, 3)).iterator(); it.hasNext(); it = it) {
                Object next = it.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                String strV = com.payu.otpparser.d.V((String) next, i0Var5);
                androidx.compose.ui.q qVarO = n2.o(n1.h(i7 * (-18.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), 28.0f);
                androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
                i0 i0Var6 = i0Var5;
                coil.compose.l.a(strV, null, androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(qVarO, fVar), 1.0f, androidx.compose.ui.graphics.a0.f7009e, fVar), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var6, 1572912, 952);
                i3 = i3;
                i0Var5 = i0Var6;
                gridFooterTypeUi2 = gridFooterTypeUi2;
                i7 = i8;
                obj3 = obj3;
            }
            GridFooterTypeUi gridFooterTypeUi5 = gridFooterTypeUi2;
            int i9 = i3;
            Object obj4 = obj3;
            i0 i0Var7 = i0Var5;
            i0Var7.s(false);
            if (list.isEmpty()) {
                i0Var7.j0(-1124302622);
            } else {
                x0.t(i0Var7, -1559759620, nVar2, 8.0f, i0Var7);
            }
            i0Var7.s(false);
            if (a0Var3 != null) {
                i0Var7.j0(-1107794471);
                b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.f(b0Var.b, i0Var7), a0Var3.f7017a, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                int i10 = i5 < i9 ? i9 : i5;
                nVar = nVar2;
                gridFooterTypeUi = gridFooterTypeUi5;
                r2 = 0;
                a0Var2 = a0Var3;
                q5.b(str, null, 0L, 0L, null, null, 0L, null, null, 0L, 2, false, i10, 0, null, b1VarB, i0Var7, 0, 48, 55294);
                i0 i0Var8 = i0Var7;
                i0Var8.s(false);
                i0Var2 = i0Var8;
            } else {
                r2 = 0;
                a0Var2 = a0Var3;
                gridFooterTypeUi = gridFooterTypeUi5;
                i0Var7.j0(-1107477930);
                TextStyleV2 textStyleV2 = b0Var.b;
                TextColor textColor = b0Var.f71500c;
                int i11 = i5 < 1 ? 1 : i5;
                if (z2) {
                    i0Var7.j0(-1107176765);
                    Object objU4 = i0Var7.U();
                    if (objU4 == obj4) {
                        objU4 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(22);
                        i0Var7.t0(objU4);
                    }
                    qVarH = androidx.compose.ui.graphics.i0.h(nVar2, (Function1) objU4);
                    i0Var7.s(false);
                } else {
                    i0Var7.j0(-1106801014);
                    i0Var7.s(false);
                    qVarH = nVar2;
                }
                nVar = nVar2;
                com.facebook.internal.x.g(str, textStyleV2, textColor, qVarH, i11, null, 2, false, null, false, null, null, null, i0Var7, 1572864, 0, 8096);
                i0 i0Var9 = i0Var7;
                i0Var9.s(false);
                i0Var2 = i0Var9;
            }
            if (gridFooterTypeUi == GridFooterTypeUi.Cta) {
                i0Var2.j0(-1106638357);
                androidx.compose.ui.graphics.a0 a0Var4 = a0Var2;
                if (a0Var4 == null) {
                    i0Var2.j0(-1559717265);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(r2);
                    jF = wVar2.f();
                    i0Var2.s(r2);
                } else {
                    i0Var2.j0(-1559718226);
                    i0Var2.s(r2);
                    jF = a0Var4.f7017a;
                }
                long j3 = jF;
                n1.a(i0Var2, n2.s(nVar, 4.0f));
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var2, r2), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j3, 5), i0Var2, 440, 56);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var2, r2), null, n2.o(n1.h(-6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j3, 5), i0Var2, 440, 56);
            } else {
                i0Var2.j0(-1124302622);
            }
            i0Var2.s(r2);
            i0Var2.s(true);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(b0Var, function1, i2, 24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r10v10, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v11, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v12, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v14, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v9, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r16v5, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v27 */
    public static final void e(in.swiggy.android.widget.grid.compose.c0 c0Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        Function1 function2;
        in.swiggy.android.widget.grid.compose.c0 c0Var2;
        ?? r10;
        Function0 function0;
        Function2 function3;
        Function1 function4;
        androidx.compose.ui.n nVar;
        int i3;
        ?? r0;
        i0 i0Var;
        ?? r11;
        androidx.compose.ui.n nVar2;
        ?? r12;
        Object obj;
        ?? r13;
        androidx.compose.ui.q qVar;
        c0Var.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-83904234);
        int i4 = i2 | (i0Var2.g(c0Var) ? 4 : 2) | (i0Var2.i(function1) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.hapticfeedback.a aVar = (androidx.compose.ui.hapticfeedback.a) i0Var2.k(i1.f8070l);
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = n2.o(nVar3, 20.0f);
            boolean z = c0Var.v;
            boolean z2 = c0Var.w;
            int i5 = i4 & 112;
            boolean zI = i0Var2.i(aVar) | (i5 == 32);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj2 = objU;
            if (zI || objU == w0Var) {
                in.swiggy.android.widget.cart.crouton.compose.p pVar = new in.swiggy.android.widget.cart.crouton.compose.p(8, (Object) aVar, (Object) function1);
                i0Var2.t0(pVar);
                obj2 = pVar;
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarO, z, null, null, null, (Function0) obj2, 14);
            androidx.compose.ui.q qVarE = n2.e(nVar3, 1.0f);
            androidx.compose.ui.graphics.a0 a0VarE0 = com.payu.otpparser.d.e0(c0Var.r);
            androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(androidx.compose.foundation.p.d(qVarE, a0VarE0 != null ? a0VarE0.f7017a : androidx.compose.ui.graphics.a0.f7014j, androidx.compose.ui.graphics.i0.b), com.payu.otpparser.d.g0(c0Var.p));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar3);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function6);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function7);
            androidx.activity.a.u(iHashCode2, i0Var2, function8, i0Var2, function9);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function10);
            String str = c0Var.f71529e;
            Unit unit = null;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var2.j0(566055296);
                i0Var2.s(false);
                function0 = function5;
                function4 = function9;
                function3 = function10;
                i3 = 0;
                nVar = nVar3;
            } else {
                i0Var2.j0(566055297);
                function0 = function5;
                function3 = function10;
                function4 = function9;
                nVar = nVar3;
                coil.compose.l.a(com.payu.otpparser.d.V(str, i0Var2), null, in.swiggy.android.widget.compose.kit.e.m(c0Var.f71530f, c0Var.f71531g, i0Var2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                i3 = 0;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 8.0f, i0Var2, false);
            }
            r1 r1Var = new r1(1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, i3);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, r1Var);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function6);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function7);
            androidx.activity.a.u(iHashCode3, i0Var2, function8, i0Var2, function4);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function3);
            c0Var2 = c0Var;
            String str2 = c0Var2.f71528d;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var2.j0(1851941234);
                i0Var2.s(false);
                r0 = 0;
                i0Var = i0Var2;
            } else {
                i0Var2.j0(1851941235);
                r0 = 0;
                com.facebook.internal.x.g(str2, c0Var2.f71537m, c0Var2.o, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 0, 0, 8184);
                i0 i0Var3 = i0Var2;
                i0Var3.s(false);
                i0Var = i0Var3;
            }
            String str3 = c0Var2.f71526a;
            if (str3 == null) {
                i0Var.j0(1852209973);
                r11 = i0Var;
            } else {
                i0Var.j0(1852209974);
                i0 i0Var4 = i0Var;
                g(str3, c0Var2.f71532h, c0Var2.f71533i, c0Var2.f71536l, c0Var2.n, c0Var2.s, c0Var2.t, null, i0Var4, 0, 128);
                r11 = i0Var4;
            }
            r11.s(r0);
            String str4 = c0Var2.f71527c;
            if (str4 == null) {
                r11.j0(1852725844);
                r11.s(r0);
                nVar2 = nVar;
                r12 = r11;
            } else {
                r11.j0(1852725845);
                androidx.compose.ui.n nVar4 = nVar;
                nVar2 = nVar4;
                ?? r14 = r11;
                g(str4, c0Var2.f71534j, c0Var2.f71535k, c0Var2.f71537m, c0Var2.o, c0Var2.s, false, androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, c0Var2.q, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), r14, 0, 64);
                ?? r15 = r14;
                r15.s(r0);
                r12 = r15;
            }
            r12.s(true);
            in.swiggy.android.widget.grid.compose.a0 a0Var = c0Var2.u;
            if (a0Var == null) {
                r12.j0(567849607);
                r12.s(r0);
                function2 = function1;
            } else {
                r12.j0(567849608);
                int i6 = (i5 == 32 ? 1 : r0) | (r12.i(a0Var) ? 1 : 0);
                Object objU2 = r12.U();
                if (i6 != 0 || objU2 == w0Var) {
                    function2 = function1;
                    in.swiggy.android.widget.cart.crouton.compose.p pVar2 = new in.swiggy.android.widget.cart.crouton.compose.p(9, (Object) a0Var, function2);
                    r12.t0(pVar2);
                    obj = pVar2;
                } else {
                    function2 = function1;
                    obj = objU2;
                }
                f(a0Var, (Function0) obj, r12, r0);
                r12.s(r0);
            }
            if (c0Var2.v) {
                x0.t(r12, 568009506, nVar2, 8.0f, r12);
                String str5 = c0Var2.x;
                String str6 = (str5 == null || !kotlin.text.x.x(str5, "http", true)) ? null : str5;
                if (str6 == null) {
                    r12.j0(568133598);
                    r12.s(r0);
                    qVar = qVarK;
                } else {
                    r12.j0(568133599);
                    qVar = r18;
                    coil.compose.l.a(str6, null, androidx.compose.ui.draw.h.d(qVar, r20 != 0 ? 180.0f : 0.0f), null, null, null, null, r12, 48, 1016);
                    r12.s(r0);
                    unit = Unit.f87273a;
                }
                if (unit == null) {
                    r12.j0(568410770);
                    in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.o.f12124c;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                        androidx.transition.o.f12124c = bVar;
                    }
                    ?? r16 = r12;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.ui.draw.h.d(qVar, z2 ? 0.0f : 180.0f), IconColor.TEXT_COLOR_MED_EMPHASIS, false, r16, 3120, 16);
                    ?? r17 = r16;
                    r17.s(r0);
                    r13 = r17;
                } else {
                    r12.j0(849608819);
                    r12.s(r0);
                    r13 = r12;
                }
            } else {
                r12.j0(560843794);
                r13 = r12;
            }
            r13.s(r0);
            r13.s(true);
            r13.s(true);
            r10 = r13;
        } else {
            function2 = function1;
            c0Var2 = c0Var;
            i0Var2.c0();
            r10 = i0Var2;
        }
        y1 y1VarW = r10.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(c0Var2, function2, i2, 25);
        }
    }

    public static final void f(in.swiggy.android.widget.grid.compose.a0 a0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        Unit unit;
        i0 i0Var = (i0) mVar;
        i0Var.l0(14220694);
        int i3 = (i0Var.g(a0Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            TextColor textColor = a0Var.f71483e;
            boolean z2 = a0Var.f71486h;
            long jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.k(nVar, false, null, null, null, function0, 15), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z2) {
                i0Var.j0(-1091465871);
                z = false;
                h(jE, i0Var, 0);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 8.0f, i0Var, false);
            } else {
                z = false;
                i0Var.j0(-1099937520);
                i0Var.s(false);
            }
            String str = a0Var.f71481c;
            if (str == null) {
                str = "";
            }
            boolean z3 = z;
            com.facebook.internal.x.g(str, a0Var.f71482d, a0Var.f71483e, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
            i0Var = i0Var;
            if (z2) {
                i0Var.j0(-1099937520);
            } else {
                x0.t(i0Var, -1091099451, nVar, 8.0f, i0Var);
                String str2 = a0Var.f71485g;
                if (str2 == null || StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    i0Var.j0(-1091012714);
                    i0Var.s(z3);
                    unit = null;
                } else {
                    i0Var.j0(-1091012713);
                    coil.compose.l.a(com.payu.otpparser.d.V(str2, i0Var), null, n2.o(nVar, 16.0f), null, null, null, new androidx.compose.ui.graphics.q(jE, 5), i0Var, 432, 760);
                    i0Var = i0Var;
                    i0Var.s(z3);
                    unit = Unit.f87273a;
                }
                if (unit == null) {
                    i0Var.j0(-1090730737);
                    i0 i0Var2 = i0Var;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.commonsui.ui.h.ic_arrow_forward, i0Var, z3 ? 1 : 0), null, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, nVar), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jE, 5), i0Var2, 440, 56);
                    i0Var = i0Var2;
                    i0Var.s(z3);
                } else {
                    i0Var.j0(1627372924);
                    i0Var.s(z3);
                }
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(a0Var, function0, i2, 26);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v10 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v10 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v15 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v15 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v15 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v15 ??, new type: androidx.compose.runtime.i0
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
    /* JADX WARN: Failed to calculate best type for var: r11v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v18 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v18 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v18 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v18 ??, new type: androidx.compose.runtime.i0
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
    /* JADX WARN: Failed to calculate best type for var: r11v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v20 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v20 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v20 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v20 ??, new type: androidx.compose.runtime.i0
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
    /* JADX WARN: Failed to calculate best type for var: r11v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v21 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v21 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v21 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v21 ??, new type: androidx.compose.runtime.i0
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
    /* JADX WARN: Failed to calculate best type for var: r11v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v22 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v22 ??, new type: androidx.compose.runtime.i0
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
    /* JADX WARN: Failed to calculate best type for var: r11v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v25 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v25 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v26 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v26 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v27 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v27 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v9 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v9 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v10, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v15, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v9, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r24v0, types: [androidx.compose.runtime.m] */
    public static final void g(String str, String str2, String str3, TextStyleV2 textStyleV2, TextColor textColor, GridContentAlignmentUi gridContentAlignmentUi, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        boolean z2;
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        TextColor textColor2;
        androidx.compose.ui.q qVar3;
        ?? r11;
        androidx.compose.foundation.layout.g gVar;
        boolean z3;
        ?? r12;
        ?? r13;
        ?? r0 = (i0) mVar;
        r0.l0(385135685);
        int i6 = i2 | (r0.g(str) ? 4 : 2) | (r0.g(str2) ? 32 : 16) | (r0.g(str3) ? 256 : 128) | (r0.e(textStyleV2.ordinal()) ? Barcode.FORMAT_PDF417 : 1024) | (r0.e(textColor.ordinal()) ? 16384 : 8192) | (r0.e(gridContentAlignmentUi.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        int i7 = i3 & 64;
        if (i7 != 0) {
            i4 = i6 | 1572864;
            z2 = z;
        } else {
            z2 = z;
            i4 = i6 | (r0.h(z2) ? 1048576 : 524288);
        }
        int i8 = i3 & 128;
        if (i8 != 0) {
            i5 = i4 | 12582912;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i5 = i4 | (r0.g(qVar2) ? 8388608 : 4194304);
        }
        if (r0.Z(i5 & 1, (4793491 & i5) != 4793490)) {
            if (i7 != 0) {
                z2 = false;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (i8 != 0) {
                qVar2 = nVar;
            }
            androidx.compose.ui.q qVarE = n2.e(qVar2, 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            int i9 = v0.f71764a[gridContentAlignmentUi.ordinal()];
            if (i9 == 1) {
                gVar = androidx.compose.foundation.layout.k.f3586a;
            } else if (i9 == 2) {
                gVar = androidx.compose.foundation.layout.k.f3589e;
            } else {
                if (i9 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                gVar = androidx.compose.foundation.layout.k.b;
            }
            i2 i2VarA = g2.a(gVar, fVar, r0, 48);
            androidx.compose.ui.q qVar4 = qVar2;
            int iHashCode = Long.hashCode(r0.T);
            androidx.compose.runtime.internal.k kVarM = r0.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(r0, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            r0.n0();
            if (r0.S) {
                r0.l(function0);
            } else {
                r0.w0();
            }
            androidx.compose.runtime.j.r(r0, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(r0, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(r0, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(r0, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(r0, qVarD, androidx.compose.ui.node.f.f7794d);
            if (str2 == null) {
                r0.j0(-163835212);
                r0.s(false);
                r12 = r0;
                z3 = false;
            } else {
                r0.j0(-163835211);
                z3 = false;
                coil.compose.l.a(com.payu.otpparser.d.V(str2, r0), null, n2.o(nVar, 16.0f), null, null, null, null, r0, 432, 1016);
                ?? r14 = r0;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 4.0f, r14, false);
                r12 = r14;
            }
            int i10 = (i5 & 14) | 1597440;
            int i11 = i5 >> 6;
            ?? r24 = r12;
            com.facebook.internal.x.g(str, textStyleV2, textColor, null, 1, null, 2, false, null, false, null, null, null, r24, i10 | (i11 & 112) | (i11 & 896), 0, 8104);
            ?? r15 = r24;
            if (str3 == null) {
                r15.j0(-163191404);
                r13 = r15;
            } else {
                x0.t(r15, -163191403, nVar, 4.0f, r15);
                coil.compose.l.a(com.payu.otpparser.d.V(str3, r15), null, n2.o(nVar, 16.0f), null, null, null, null, r15, 432, 1016);
                r13 = r15;
            }
            r13.s(z3);
            if (z2) {
                r13.j0(-162962530);
                textColor2 = textColor;
                long jE = androidx.compose.ui.text.android.k.e(textColor2, r13);
                n1.a(r13, androidx.compose.foundation.p.c(androidx.compose.foundation.layout.k.o(n2.g(new r1(1.0f, true), 1.0f), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.10980392f, jE, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jE, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
            } else {
                textColor2 = textColor;
                r13.j0(-174435103);
            }
            r13.s(z3);
            r13.s(r13);
            qVar3 = qVar4;
            r11 = r13;
        } else {
            textColor2 = textColor;
            ?? r16 = r0;
            r16.c0();
            qVar3 = qVar2;
            r11 = r16;
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.b(str, str2, str3, textStyleV2, textColor2, gridContentAlignmentUi, z2, qVar3, i2, i3);
        }
    }

    public static final void h(long j2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1657807460);
        int i3 = (i0Var.f(j2) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.ui.n.b, 12.0f);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.c(j2, 29);
                i0Var.t0(objU);
            }
            f2.c(qVarO, (Function1) objU, i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.discovery.gifting.d(j2, i2);
        }
    }

    public static final void i(k1 k1Var, o1 o1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVarS;
        androidx.compose.ui.q qVarG;
        Function1 function1;
        Function2 function2;
        Function2 function3;
        Function0 function0;
        Function2 function4;
        Function2 function5;
        androidx.compose.ui.n nVar;
        boolean z;
        boolean z2;
        Float f2;
        Float f3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-793082258);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? i0Var.g(k1Var) : i0Var.i(k1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(o1Var) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (o1Var == null || (f3 = o1Var.f71699a) == null || (qVarS = n2.s(nVar2, f3.floatValue())) == null) {
                qVarS = nVar2;
            }
            if (o1Var == null || (f2 = o1Var.b) == null || (qVarG = n2.g(nVar2, f2.floatValue())) == null) {
                qVarG = nVar2;
            }
            androidx.compose.ui.q qVarThen = qVarS.then(qVarG);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function11);
            String str = k1Var.f71645d;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var.j0(-1144340135);
                i0Var.s(false);
                function2 = function8;
                function1 = function10;
                function3 = function9;
                function0 = function6;
                function4 = function7;
                function5 = function11;
            } else {
                i0Var.j0(-1144340134);
                function1 = function10;
                function2 = function8;
                function3 = function9;
                function0 = function6;
                function4 = function7;
                function5 = function11;
                coil.compose.l.a(com.payu.otpparser.d.V(str, i0Var), null, androidx.compose.foundation.layout.w.f3660a.b(nVar2), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(nVar2, com.payu.otpparser.d.g0(k1Var.f71654m));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, i0Var, function3, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str2 = k1Var.f71644c;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var.j0(805189981);
                i0Var.s(false);
            } else {
                i0Var.j0(805189982);
                coil.compose.l.a(com.payu.otpparser.d.V(str2, i0Var), null, in.swiggy.android.widget.compose.kit.e.m(k1Var.f71648g, k1Var.f71649h, i0Var), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                com.swiggy.gandalf.widgets.v2.h.D(nVar2, 8.0f, i0Var, false);
            }
            String str3 = k1Var.f71643a;
            if (str3 == null) {
                i0Var.j0(805580364);
                i0Var.s(false);
                z = false;
                nVar = nVar2;
                z2 = true;
            } else {
                i0Var.j0(805580365);
                nVar = nVar2;
                z = false;
                z2 = true;
                com.facebook.internal.x.g(str3, k1Var.f71650i, k1Var.f71652k, null, 2, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
                i0Var = i0Var;
                i0Var.s(false);
            }
            String str4 = k1Var.b;
            if (str4 == null) {
                i0Var.j0(805899881);
            } else {
                i0Var.j0(805899882);
                i0 i0Var2 = i0Var;
                com.facebook.internal.x.g(str4, k1Var.f71651j, k1Var.f71653l, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 2, false, null, false, null, null, null, i0Var2, 1600512, 0, 8096);
                i0Var = i0Var2;
            }
            i0Var.s(z);
            i0Var.s(z2);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(k1Var, o1Var, i2, 21);
        }
    }

    public static final void j(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-909405495);
        int i3 = i2 | 6;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(null) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            y2 y2VarU = U(i0Var, (i3 >> 3) & 14);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.p.d(k0Var, jQ1, androidx.compose.ui.graphics.i0.b));
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.fragments.j(27);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            androidx.compose.ui.q qVarV = v(k0Var, 0.3f, 1.0f, y2VarU, jQ1, null, i0Var, 438, 16);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarV);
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
            k(y2VarU, i0Var, 0);
            i0Var.s(true);
            i0Var.s(true);
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.p(qVar2, i2, 2);
        }
    }

    public static final void k(y2 y2Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.unit.d dVar;
        boolean z;
        androidx.compose.ui.q qVarH;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1869395892);
        int i4 = i2 | (i0Var.g(y2Var) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.f3607c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 6);
            androidx.compose.ui.unit.d dVar3 = dVar2;
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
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
            m(100.0f, 54, com.google.android.gms.dynamite.f.b0(i0Var).S(), i0Var, n2.p(nVar, 40.0f, 36.0f));
            n1.a(i0Var, n2.s(nVar, 28.0f));
            m(100.0f, 54, com.google.android.gms.dynamite.f.b0(i0Var).S(), i0Var, n2.p(nVar, 100.0f, 36.0f));
            n1.a(i0Var, n2.s(nVar, 100.0f));
            m(12.0f, 54, com.google.android.gms.dynamite.f.b0(i0Var).S(), i0Var, n2.o(nVar, 36.0f));
            n1.a(i0Var, n2.s(nVar, 32.0f));
            m(12.0f, 54, com.google.android.gms.dynamite.f.b0(i0Var).S(), i0Var, n2.o(nVar, 36.0f));
            i0Var.s(true);
            m(100.0f, 54, com.google.android.gms.dynamite.f.b0(i0Var).S(), i0Var, n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 64.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f));
            m(100.0f, 54, com.google.android.gms.dynamite.f.b0(i0Var).S(), i0Var, n2.p(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 80.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 80.0f, 20.0f));
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 108.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(16.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO3);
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
            i0Var.j0(2021273482);
            int i5 = 0;
            while (i5 < 3) {
                if (i5 == 2) {
                    i0Var.j0(456113856);
                    dVar = dVar3;
                    boolean zG = i0Var.g(dVar);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new j0(dVar, 1);
                        i0Var.t0(objU);
                    }
                    qVarH = androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU);
                    z = false;
                    i0Var.s(false);
                } else {
                    dVar = dVar3;
                    z = false;
                    i0Var.j0(456307730);
                    i0Var.s(false);
                    qVarH = nVar;
                }
                androidx.compose.ui.q qVarE = n2.e(qVarH, 1.0f);
                i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(z)), fVar, i0Var, 6);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(-50868688);
                for (int i6 = 0; i6 < 2; i6++) {
                    l(new r1(1.0f, true), y2Var, i0Var, (i4 << 3) & 112);
                }
                i0Var.s(false);
                i0Var.s(true);
                i5++;
                dVar3 = dVar;
            }
            i3 = 1;
            a1.x(i0Var, false, true, true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o0(y2Var, i2, i3);
        }
    }

    public static final void l(androidx.compose.ui.q qVar, y2 y2Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(611569891);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(y2Var) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarV = v(qVar, 1.0f, 0.5f, y2Var, wVar.Q1(), new androidx.compose.ui.unit.g(200.0f), i0Var, (i3 & 14) | 197040 | ((i3 << 6) & 7168), 0);
            i0Var = i0Var;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarV);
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
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 208.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jR0 = wVar2.r0();
            float f2 = 12.0f;
            m(12.0f, 54, jR0, i0Var, qVarG);
            n1.a(i0Var, n2.g(nVar, 10.0f));
            androidx.compose.ui.q qVarP = n2.p(nVar, 54.0f, 9.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            m(12.0f, 54, wVar3.r0(), i0Var, qVarP);
            n1.a(i0Var, n2.g(nVar, 8.0f));
            i0Var.j0(1088099258);
            int i4 = 0;
            while (i4 < 3) {
                androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), f2);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                m(f2, 54, wVar4.r0(), i0Var, qVarG2);
                float f3 = f2;
                if (i4 < 2) {
                    x0.D(i0Var, -1134575517, nVar, 4.0f, i0Var);
                } else {
                    i0Var.j0(-1142888973);
                }
                i0Var.s(false);
                i4++;
                f2 = f3;
            }
            float f4 = f2;
            x0.u(i0Var, false, nVar, 10.0f, i0Var);
            androidx.compose.ui.q qVarP2 = n2.p(nVar, 54.0f, 10.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            m(f4, 54, wVar5.r0(), i0Var, qVarP2);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(qVar, y2Var, i2, 10);
        }
    }

    public static final void m(float f2, int i2, long j2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        int i3;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1811028153);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        int i4 = i3 | (i0Var.f(j2) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVar, j2, androidx.compose.foundation.shape.g.b(f2)), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q4(qVar, f2, j2, i2, 2);
        }
    }

    public static final void n(String str, String str2, androidx.compose.ui.q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        str.getClass();
        str2.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2066591292);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(str2) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128) | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.q qVarN = j7.n(androidx.compose.foundation.layout.k.m(32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.c(n2.g(n2.e(qVar, 1.0f), 60.0f), new m0(0, 0L, 9187343241974906880L, null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294007874L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294007659L)))), androidx.compose.foundation.shape.g.b(12.0f), 4), androidx.compose.foundation.shape.g.b(12.0f))), function0);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                Spanned spannedFromHtml = Html.fromHtml(kotlin.text.x.t(kotlin.text.x.t(str, "<del>", "<strike>", false), "</del>", "</strike>", false), 63);
                spannedFromHtml.getClass();
                objU = in.swiggy.android.composer.utils.a.e(false, spannedFromHtml);
                i0Var2.t0(objU);
            }
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            com.facebook.internal.x.d(null, (androidx.compose.ui.text.h) objU, textStyleV2, textColor, 1, null, 2, false, null, null, false, i0Var2, 1600896, 1953);
            com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var2, ((i3 >> 3) & 14) | 432, 0, 8184);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(str, str2, qVar, function0, i2);
        }
    }

    public static final void o(in.swiggy.android.compose.screen.host.model.b bVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        long jA;
        String str;
        long jC;
        boolean z;
        androidx.compose.ui.q qVarN;
        boolean z2;
        boolean z3;
        in.swiggy.android.compose.screen.host.model.b bVar2 = bVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(593765603);
        int i3 = i2 | (i0Var.i(bVar2) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z4 = bVar2.f35288g;
            y2 y2VarA = androidx.compose.animation.core.e.a(z4 ? 16.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, i0Var, 0, 14);
            if (z4) {
                i0Var.j0(-621896490);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jA = wVar.r0();
                i0Var.s(false);
            } else {
                i0Var.j0(-621895084);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            y2 y2VarA2 = androidx.compose.animation.o1.a(jA, null, null, i0Var, 0, 14);
            i0 i0Var2 = i0Var;
            Integer num = bVar2.f35289h;
            List list = bVar2.f35285d;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    in.swiggy.android.compose.screen.host.composable.model.a aVar = num != null ? (in.swiggy.android.compose.screen.host.composable.model.a) CollectionsKt.W(num.intValue(), arrayList) : null;
                    String str2 = aVar != null ? aVar.f34773f : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = aVar != null ? aVar.f34774g : null;
                    String str4 = str3 == null ? "" : str3;
                    String str5 = aVar != null ? aVar.f34775h : null;
                    String str6 = str5 == null ? "" : str5;
                    y2 y2VarA3 = androidx.compose.animation.core.e.a((str2.length() <= 0 || !z4) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 48.0f, null, null, i0Var2, 0, 14);
                    k0 k0Var = n2.f3607c;
                    androidx.compose.ui.q qVarThen = qVar.then(k0Var);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                    String str7 = str6;
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                    String str8 = str2;
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
                    if (z4) {
                        str = str4;
                        jC = androidx.compose.ui.graphics.a0.c(0.32f, androidx.compose.ui.graphics.a0.b, 14);
                    } else {
                        str = str4;
                        jC = androidx.compose.ui.graphics.a0.f7014j;
                    }
                    u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarThen2 = androidx.compose.foundation.p.d(nVar, jC, u0Var).then(k0Var);
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (z4) {
                        i0Var2.j0(-1667854676);
                        boolean zI = i0Var2.i(bVar2);
                        Object objU = i0Var2.U();
                        if (zI || objU == w0Var) {
                            z = false;
                            objU = new in.swiggy.android.compose.screen.host.composable.d(bVar2, 0);
                            i0Var2.t0(objU);
                        } else {
                            z = false;
                        }
                        qVarN = j7.n(nVar, (Function0) objU);
                        i0Var2.s(z);
                    } else {
                        z = false;
                        i0Var2.j0(-1667851407);
                        i0Var2.s(false);
                        qVarN = nVar;
                    }
                    androidx.compose.ui.q qVarThen3 = qVarThen2.then(qVarN);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarThen3);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
                    androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), 1.0f);
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarE);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD3, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    if (!z4 || str8.length() <= 0) {
                        z2 = true;
                        z3 = false;
                        i0Var2.j0(-719137459);
                    } else {
                        i0Var2.j0(-714681333);
                        boolean zG = i0Var2.g(y2VarA3) | i0Var2.g(dVar);
                        Object objU2 = i0Var2.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.compose.screen.host.composable.e(y2VarA3, dVar);
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.q qVarG = n2.g(androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU2), 200.0f);
                        z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode4 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarG);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD4, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM4, function3);
                        androidx.activity.a.u(iHashCode4, i0Var2, function4, i0Var2, function1);
                        androidx.compose.runtime.j.r(i0Var2, qVarD4, function5);
                        in.swiggy.android.discovery.viewmodels.l.f(3072, i0Var2, n2.g(nVar, 200.0f), str8, str7, str);
                        i0Var2 = i0Var2;
                        z2 = true;
                        i0Var2.s(true);
                        z3 = false;
                    }
                    i0Var2.s(z3);
                    bVar2 = bVar;
                    i0 i0Var3 = i0Var2;
                    androidx.compose.material.f0.c(n2.e(qVar, 1.0f), androidx.compose.foundation.shape.g.d(((androidx.compose.ui.unit.g) r15.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), ((androidx.compose.ui.graphics.a0) y2VarA2.getValue()).f7017a, null, 10.0f, androidx.compose.runtime.internal.g.d(-704723432, new defpackage.o(qVar, z4, bVar2, arrayList, 10), i0Var2), i0Var3, 1769472, 24);
                    i0Var = i0Var3;
                    a1.x(i0Var, z2, z2, z2);
                    break;
                }
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.compose.screen.host.model.a aVar2 = (in.swiggy.android.compose.screen.host.model.a) next;
                String str9 = aVar2.f35273a;
                String str10 = aVar2.b;
                String str11 = aVar2.f35274c;
                String str12 = aVar2.f35275d;
                String str13 = aVar2.f35276e;
                String str14 = aVar2.f35277f;
                arrayList.add(new in.swiggy.android.compose.screen.host.composable.model.a(str9, str10, str11, str12, str13, str14, aVar2.f35278g, aVar2.f35279h, str14.length() > 0, num != null && num.intValue() == i4, aVar2.f35281j, aVar2.f35282k));
                i4 = i5;
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.s(bVar2, qVar, i2, 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0136  */
    /* JADX WARN: Code duplicated, block: B:103:0x0140  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:106:0x0148  */
    /* JADX WARN: Code duplicated, block: B:109:0x0153  */
    /* JADX WARN: Code duplicated, block: B:111:0x0158  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0164  */
    /* JADX WARN: Code duplicated, block: B:119:0x0171  */
    /* JADX WARN: Code duplicated, block: B:121:0x0176  */
    /* JADX WARN: Code duplicated, block: B:123:0x017a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0183  */
    /* JADX WARN: Code duplicated, block: B:130:0x018b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0193  */
    /* JADX WARN: Code duplicated, block: B:135:0x019c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0205  */
    /* JADX WARN: Code duplicated, block: B:159:0x020a  */
    /* JADX WARN: Code duplicated, block: B:160:0x020d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0210  */
    /* JADX WARN: Code duplicated, block: B:164:0x0214  */
    /* JADX WARN: Code duplicated, block: B:165:0x0216  */
    /* JADX WARN: Code duplicated, block: B:167:0x021a  */
    /* JADX WARN: Code duplicated, block: B:168:0x021d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0221  */
    /* JADX WARN: Code duplicated, block: B:171:0x0223  */
    /* JADX WARN: Code duplicated, block: B:173:0x0227  */
    /* JADX WARN: Code duplicated, block: B:174:0x022a  */
    /* JADX WARN: Code duplicated, block: B:176:0x022e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0231  */
    /* JADX WARN: Code duplicated, block: B:179:0x0235  */
    /* JADX WARN: Code duplicated, block: B:180:0x0239  */
    /* JADX WARN: Code duplicated, block: B:182:0x023d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0240  */
    /* JADX WARN: Code duplicated, block: B:186:0x0246  */
    /* JADX WARN: Code duplicated, block: B:187:0x0251  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:0x010a  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x011e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0123  */
    /* JADX WARN: Code duplicated, block: B:97:0x012b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0132  */
    public static final void p(final String str, androidx.compose.ui.q qVar, long j2, long j3, androidx.compose.ui.text.font.t tVar, long j4, androidx.compose.ui.text.style.j jVar, long j5, int i2, boolean z, int i3, int i4, Function1 function1, b1 b1Var, boolean z2, androidx.compose.runtime.m mVar, final int i5, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.q qVar2;
        int i9;
        long j6;
        int i10;
        int i11;
        int i12;
        long j7;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Function1 function2;
        int i34;
        int i35;
        boolean z3;
        boolean z4;
        i0 i0Var;
        final long j8;
        final androidx.compose.ui.text.style.j jVar2;
        long j9;
        int i36;
        int i37;
        final b1 b1Var2;
        boolean z5;
        final Function1 function3;
        final long j10;
        final long j11;
        final androidx.compose.ui.text.font.t tVar2;
        final int i38;
        final boolean z6;
        y1 y1VarW;
        long j12;
        androidx.compose.ui.text.font.t tVar3;
        long j13;
        androidx.compose.ui.text.style.j jVar3;
        long j14;
        int i39;
        int i40;
        Function1 function4;
        b1 b1Var3;
        Function1 function5;
        androidx.compose.ui.text.font.t tVar4;
        b1 b1Var4;
        androidx.compose.ui.q qVar3;
        int i41;
        int i42;
        androidx.compose.ui.text.style.j jVar4;
        long j15;
        long j16;
        long j17;
        int i43;
        str.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(959471616);
        if ((i5 & 6) == 0) {
            i8 = (i0Var2.g(str) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        int i44 = i7 & 2;
        if (i44 == 0) {
            if ((i5 & 48) == 0) {
                qVar2 = qVar;
                i8 |= i0Var2.g(qVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i5 & 384) == 0) {
                    j6 = j2;
                    if (i0Var2.f(j6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    i13 = i8 | 3072;
                    j7 = j3;
                } else {
                    i12 = i8;
                    j7 = j3;
                    if ((i5 & 3072) == 0) {
                        if (i0Var2.f(j7)) {
                            i14 = 2048;
                        } else {
                            i14 = 1024;
                        }
                        i12 |= i14;
                    }
                    i13 = i12;
                }
                i15 = i13 | 24576;
                i16 = i7 & 32;
                if (i16 != 0) {
                    if ((i5 & 196608) == 0) {
                        if (i0Var2.g(tVar)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i15 |= i17;
                    }
                    i18 = i15 | 1572864;
                    i19 = i7 & 128;
                    if (i19 != 0) {
                        i18 = i15 | 14155776;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var2.f(j4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i18 |= i20;
                    }
                    if ((i7 & 256) != 0) {
                        i18 |= 100663296;
                    } else if ((i5 & 100663296) == 0) {
                        if (i0Var2.g(null)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i18 |= i21;
                    }
                    i22 = i7 & 512;
                    if (i22 != 0) {
                        i18 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if (i0Var2.g(jVar)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i18 |= i23;
                    }
                    i24 = i7 & 1024;
                    if (i24 != 0) {
                        i25 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (i0Var2.f(j5)) {
                            i26 = 4;
                        } else {
                            i26 = 2;
                        }
                        i25 = i6 | i26;
                    } else {
                        i25 = i6;
                    }
                    i27 = i7 & Barcode.FORMAT_PDF417;
                    if (i27 != 0) {
                        i25 |= 48;
                    } else if ((i6 & 48) != 0) {
                        if (i0Var2.e(i2)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i25 |= i28;
                    }
                    i29 = i25;
                    i30 = i29 | 384;
                    i31 = i7 & 8192;
                    if (i31 != 0) {
                        if ((i6 & 3072) == 0) {
                            i30 |= i0Var2.e(i3) ? 2048 : 1024;
                        }
                        i32 = i30 | 24576;
                        i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                        if (i33 != 0) {
                            if ((i6 & 196608) == 0) {
                                function2 = function1;
                                i32 |= i0Var2.i(function2) ? 131072 : 65536;
                            }
                            if ((i6 & 1572864) == 0) {
                                int i45 = i32;
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0 || !i0Var2.g(b1Var)) {
                                    i43 = 524288;
                                } else {
                                    i43 = 1048576;
                                }
                                i34 = i45 | i43;
                            } else {
                                i34 = i32;
                            }
                            i35 = i34 | 12582912;
                            z3 = true;
                            if ((i18 & 306783379) == 306783378 || (i35 & 4793491) != 4793490) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (i0Var2.Z(i18 & 1, z4)) {
                                i0Var2.e0();
                                if ((i5 & 1) != 0 || i0Var2.F()) {
                                    if (i44 != 0) {
                                        qVar2 = androidx.compose.ui.n.b;
                                    }
                                    if (i9 != 0) {
                                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                                    } else {
                                        j12 = j6;
                                    }
                                    if (i11 != 0) {
                                        j7 = androidx.compose.ui.unit.o.f8739c;
                                    }
                                    if (i16 != 0) {
                                        tVar3 = null;
                                    } else {
                                        tVar3 = tVar;
                                    }
                                    if (i19 != 0) {
                                        j13 = androidx.compose.ui.unit.o.f8739c;
                                    } else {
                                        j13 = j4;
                                    }
                                    if (i22 != 0) {
                                        jVar3 = null;
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    if (i24 != 0) {
                                        j14 = androidx.compose.ui.unit.o.f8739c;
                                    } else {
                                        j14 = j5;
                                    }
                                    if (i27 != 0) {
                                        i39 = 1;
                                    } else {
                                        i39 = i2;
                                    }
                                    if (i31 != 0) {
                                        i40 = Integer.MAX_VALUE;
                                    } else {
                                        i40 = i3;
                                    }
                                    if (i33 != 0) {
                                        function4 = null;
                                    } else {
                                        function4 = function2;
                                    }
                                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                        i35 &= -3670017;
                                    } else {
                                        b1Var3 = b1Var;
                                    }
                                    z5 = true;
                                    i37 = 1;
                                    function5 = function4;
                                    long j18 = j14;
                                    tVar4 = tVar3;
                                    b1Var4 = b1Var3;
                                    qVar3 = qVar2;
                                    i41 = i35;
                                    i42 = i39;
                                    i36 = i40;
                                    long j19 = j13;
                                    jVar4 = jVar3;
                                    j15 = j7;
                                    j9 = j18;
                                    j16 = j12;
                                    j17 = j19;
                                } else {
                                    i0Var2.c0();
                                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                        i35 &= -3670017;
                                    }
                                    tVar4 = tVar;
                                    j9 = j5;
                                    z3 = z;
                                    i36 = i3;
                                    i37 = i4;
                                    b1Var4 = b1Var;
                                    z5 = z2;
                                    function5 = function2;
                                    j15 = j7;
                                    qVar3 = qVar2;
                                    j16 = j6;
                                    i41 = i35;
                                    j17 = j4;
                                    jVar4 = jVar;
                                    i42 = i2;
                                }
                                i0Var2.t();
                                i0Var = i0Var2;
                                q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                                jVar2 = jVar4;
                                i38 = i42;
                                z6 = z3;
                                function3 = function5;
                                b1Var2 = b1Var4;
                                long j20 = j17;
                                qVar2 = qVar3;
                                j11 = j16;
                                j10 = j15;
                                tVar2 = tVar4;
                                j8 = j20;
                            } else {
                                i0Var = i0Var2;
                                i0Var.c0();
                                j8 = j4;
                                jVar2 = jVar;
                                j9 = j5;
                                i36 = i3;
                                i37 = i4;
                                b1Var2 = b1Var;
                                z5 = z2;
                                function3 = function2;
                                j10 = j7;
                                j11 = j6;
                                tVar2 = tVar;
                                i38 = i2;
                                z6 = z;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                final androidx.compose.ui.q qVar4 = qVar2;
                                final long j21 = j9;
                                final int i46 = i36;
                                final int i47 = i37;
                                final boolean z7 = z5;
                                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT = j.t(i5 | 1);
                                        int iT2 = j.t(i6);
                                        in.swiggy.android.commons.utils.c.p(str, qVar4, j11, j10, tVar2, j8, jVar2, j21, i38, z6, i46, i47, function3, b1Var2, z7, (m) obj, iT, iT2, i7);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i32 = i30 | 221184;
                        function2 = function1;
                        if ((i6 & 1572864) == 0) {
                            int i48 = i32;
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                                i43 = 524288;
                            } else {
                                i43 = 524288;
                            }
                            i34 = i48 | i43;
                        } else {
                            i34 = i32;
                        }
                        i35 = i34 | 12582912;
                        z3 = true;
                        if ((i18 & 306783379) == 306783378) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (i0Var2.Z(i18 & 1, z4)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0) {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j110 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j111 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j110;
                                j16 = j12;
                                j17 = j111;
                            } else {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j112 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j113 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j112;
                                j16 = j12;
                                j17 = j113;
                            }
                            i0Var2.t();
                            i0Var = i0Var2;
                            q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                            jVar2 = jVar4;
                            i38 = i42;
                            z6 = z3;
                            function3 = function5;
                            b1Var2 = b1Var4;
                            long j22 = j17;
                            qVar2 = qVar3;
                            j11 = j16;
                            j10 = j15;
                            tVar2 = tVar4;
                            j8 = j22;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            j8 = j4;
                            jVar2 = jVar;
                            j9 = j5;
                            i36 = i3;
                            i37 = i4;
                            b1Var2 = b1Var;
                            z5 = z2;
                            function3 = function2;
                            j10 = j7;
                            j11 = j6;
                            tVar2 = tVar;
                            i38 = i2;
                            z6 = z;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            final androidx.compose.ui.q qVar5 = qVar2;
                            final long j23 = j9;
                            final int i49 = i36;
                            final int i410 = i37;
                            final boolean z8 = z5;
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = j.t(i5 | 1);
                                    int iT2 = j.t(i6);
                                    in.swiggy.android.commons.utils.c.p(str, qVar5, j11, j10, tVar2, j8, jVar2, j23, i38, z6, i49, i410, function3, b1Var2, z8, (m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i30 = i29 | 3456;
                    i32 = i30 | 24576;
                    i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i33 != 0) {
                        if ((i6 & 196608) == 0) {
                            function2 = function1;
                            i32 |= i0Var2.i(function2) ? 131072 : 65536;
                        }
                        if ((i6 & 1572864) == 0) {
                            int i411 = i32;
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                                i43 = 524288;
                            } else {
                                i43 = 524288;
                            }
                            i34 = i411 | i43;
                        } else {
                            i34 = i32;
                        }
                        i35 = i34 | 12582912;
                        z3 = true;
                        if ((i18 & 306783379) == 306783378) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (i0Var2.Z(i18 & 1, z4)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0) {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j114 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j115 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j114;
                                j16 = j12;
                                j17 = j115;
                            } else {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j116 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j117 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j116;
                                j16 = j12;
                                j17 = j117;
                            }
                            i0Var2.t();
                            i0Var = i0Var2;
                            q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                            jVar2 = jVar4;
                            i38 = i42;
                            z6 = z3;
                            function3 = function5;
                            b1Var2 = b1Var4;
                            long j24 = j17;
                            qVar2 = qVar3;
                            j11 = j16;
                            j10 = j15;
                            tVar2 = tVar4;
                            j8 = j24;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            j8 = j4;
                            jVar2 = jVar;
                            j9 = j5;
                            i36 = i3;
                            i37 = i4;
                            b1Var2 = b1Var;
                            z5 = z2;
                            function3 = function2;
                            j10 = j7;
                            j11 = j6;
                            tVar2 = tVar;
                            i38 = i2;
                            z6 = z;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            final androidx.compose.ui.q qVar6 = qVar2;
                            final long j25 = j9;
                            final int i412 = i36;
                            final int i413 = i37;
                            final boolean z9 = z5;
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = j.t(i5 | 1);
                                    int iT2 = j.t(i6);
                                    in.swiggy.android.commons.utils.c.p(str, qVar6, j11, j10, tVar2, j8, jVar2, j25, i38, z6, i412, i413, function3, b1Var2, z9, (m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i32 = i30 | 221184;
                    function2 = function1;
                    if ((i6 & 1572864) == 0) {
                        int i414 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i414 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j118 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j119 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j118;
                            j16 = j12;
                            j17 = j119;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1110 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1111 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1110;
                            j16 = j12;
                            j17 = j1111;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j26 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j26;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar7 = qVar2;
                        final long j27 = j9;
                        final int i415 = i36;
                        final int i416 = i37;
                        final boolean z10 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar7, j11, j10, tVar2, j8, jVar2, j27, i38, z6, i415, i416, function3, b1Var2, z10, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i15 = i13 | 221184;
                i18 = i15 | 1572864;
                i19 = i7 & 128;
                if (i19 != 0) {
                    i18 = i15 | 14155776;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var2.f(j4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i18 |= i20;
                }
                if ((i7 & 256) != 0) {
                    i18 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (i0Var2.g(null)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i18 |= i21;
                }
                i22 = i7 & 512;
                if (i22 != 0) {
                    i18 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (i0Var2.g(jVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i18 |= i23;
                }
                i24 = i7 & 1024;
                if (i24 != 0) {
                    i25 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (i0Var2.f(j5)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i6 | i26;
                } else {
                    i25 = i6;
                }
                i27 = i7 & Barcode.FORMAT_PDF417;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (i0Var2.e(i2)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i29 | 384;
                i31 = i7 & 8192;
                if (i31 != 0) {
                    if ((i6 & 3072) == 0) {
                        i30 |= i0Var2.e(i3) ? 2048 : 1024;
                    }
                    i32 = i30 | 24576;
                    i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i33 != 0) {
                        if ((i6 & 196608) == 0) {
                            function2 = function1;
                            i32 |= i0Var2.i(function2) ? 131072 : 65536;
                        }
                        if ((i6 & 1572864) == 0) {
                            int i417 = i32;
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                                i43 = 524288;
                            } else {
                                i43 = 524288;
                            }
                            i34 = i417 | i43;
                        } else {
                            i34 = i32;
                        }
                        i35 = i34 | 12582912;
                        z3 = true;
                        if ((i18 & 306783379) == 306783378) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (i0Var2.Z(i18 & 1, z4)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0) {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j1112 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j1113 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j1112;
                                j16 = j12;
                                j17 = j1113;
                            } else {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j1114 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j1115 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j1114;
                                j16 = j12;
                                j17 = j1115;
                            }
                            i0Var2.t();
                            i0Var = i0Var2;
                            q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                            jVar2 = jVar4;
                            i38 = i42;
                            z6 = z3;
                            function3 = function5;
                            b1Var2 = b1Var4;
                            long j28 = j17;
                            qVar2 = qVar3;
                            j11 = j16;
                            j10 = j15;
                            tVar2 = tVar4;
                            j8 = j28;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            j8 = j4;
                            jVar2 = jVar;
                            j9 = j5;
                            i36 = i3;
                            i37 = i4;
                            b1Var2 = b1Var;
                            z5 = z2;
                            function3 = function2;
                            j10 = j7;
                            j11 = j6;
                            tVar2 = tVar;
                            i38 = i2;
                            z6 = z;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            final androidx.compose.ui.q qVar8 = qVar2;
                            final long j29 = j9;
                            final int i418 = i36;
                            final int i419 = i37;
                            final boolean z11 = z5;
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = j.t(i5 | 1);
                                    int iT2 = j.t(i6);
                                    in.swiggy.android.commons.utils.c.p(str, qVar8, j11, j10, tVar2, j8, jVar2, j29, i38, z6, i418, i419, function3, b1Var2, z11, (m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i32 = i30 | 221184;
                    function2 = function1;
                    if ((i6 & 1572864) == 0) {
                        int i4110 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i4110 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1116 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1117 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1116;
                            j16 = j12;
                            j17 = j1117;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1118 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1119 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1118;
                            j16 = j12;
                            j17 = j1119;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j210 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j210;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar9 = qVar2;
                        final long j211 = j9;
                        final int i4111 = i36;
                        final int i4112 = i37;
                        final boolean z12 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar9, j11, j10, tVar2, j8, jVar2, j211, i38, z6, i4111, i4112, function3, b1Var2, z12, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i30 = i29 | 3456;
                i32 = i30 | 24576;
                i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i33 != 0) {
                    if ((i6 & 196608) == 0) {
                        function2 = function1;
                        i32 |= i0Var2.i(function2) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) == 0) {
                        int i4113 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i4113 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j11110 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j11111 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j11110;
                            j16 = j12;
                            j17 = j11111;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j11112 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j11113 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j11112;
                            j16 = j12;
                            j17 = j11113;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j212 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j212;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar10 = qVar2;
                        final long j213 = j9;
                        final int i4114 = i36;
                        final int i4115 = i37;
                        final boolean z13 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar10, j11, j10, tVar2, j8, jVar2, j213, i38, z6, i4114, i4115, function3, b1Var2, z13, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i32 = i30 | 221184;
                function2 = function1;
                if ((i6 & 1572864) == 0) {
                    int i4116 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i4116 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11114 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11115 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11114;
                        j16 = j12;
                        j17 = j11115;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11116 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11117 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11116;
                        j16 = j12;
                        j17 = j11117;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j214 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j214;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar11 = qVar2;
                    final long j215 = j9;
                    final int i4117 = i36;
                    final int i4118 = i37;
                    final boolean z14 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar11, j11, j10, tVar2, j8, jVar2, j215, i38, z6, i4117, i4118, function3, b1Var2, z14, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i8 |= 384;
            j6 = j2;
            i11 = i7 & 8;
            if (i11 != 0) {
                i13 = i8 | 3072;
                j7 = j3;
            } else {
                i12 = i8;
                j7 = j3;
                if ((i5 & 3072) == 0) {
                    if (i0Var2.f(j7)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i13 = i12;
            }
            i15 = i13 | 24576;
            i16 = i7 & 32;
            if (i16 != 0) {
                if ((i5 & 196608) == 0) {
                    if (i0Var2.g(tVar)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i15 |= i17;
                }
                i18 = i15 | 1572864;
                i19 = i7 & 128;
                if (i19 != 0) {
                    i18 = i15 | 14155776;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var2.f(j4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i18 |= i20;
                }
                if ((i7 & 256) != 0) {
                    i18 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (i0Var2.g(null)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i18 |= i21;
                }
                i22 = i7 & 512;
                if (i22 != 0) {
                    i18 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (i0Var2.g(jVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i18 |= i23;
                }
                i24 = i7 & 1024;
                if (i24 != 0) {
                    i25 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (i0Var2.f(j5)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i6 | i26;
                } else {
                    i25 = i6;
                }
                i27 = i7 & Barcode.FORMAT_PDF417;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (i0Var2.e(i2)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i29 | 384;
                i31 = i7 & 8192;
                if (i31 != 0) {
                    if ((i6 & 3072) == 0) {
                        i30 |= i0Var2.e(i3) ? 2048 : 1024;
                    }
                    i32 = i30 | 24576;
                    i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i33 != 0) {
                        if ((i6 & 196608) == 0) {
                            function2 = function1;
                            i32 |= i0Var2.i(function2) ? 131072 : 65536;
                        }
                        if ((i6 & 1572864) == 0) {
                            int i4119 = i32;
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                                i43 = 524288;
                            } else {
                                i43 = 524288;
                            }
                            i34 = i4119 | i43;
                        } else {
                            i34 = i32;
                        }
                        i35 = i34 | 12582912;
                        z3 = true;
                        if ((i18 & 306783379) == 306783378) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (i0Var2.Z(i18 & 1, z4)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0) {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j11118 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j11119 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j11118;
                                j16 = j12;
                                j17 = j11119;
                            } else {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j111110 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j111111 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j111110;
                                j16 = j12;
                                j17 = j111111;
                            }
                            i0Var2.t();
                            i0Var = i0Var2;
                            q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                            jVar2 = jVar4;
                            i38 = i42;
                            z6 = z3;
                            function3 = function5;
                            b1Var2 = b1Var4;
                            long j216 = j17;
                            qVar2 = qVar3;
                            j11 = j16;
                            j10 = j15;
                            tVar2 = tVar4;
                            j8 = j216;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            j8 = j4;
                            jVar2 = jVar;
                            j9 = j5;
                            i36 = i3;
                            i37 = i4;
                            b1Var2 = b1Var;
                            z5 = z2;
                            function3 = function2;
                            j10 = j7;
                            j11 = j6;
                            tVar2 = tVar;
                            i38 = i2;
                            z6 = z;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            final androidx.compose.ui.q qVar12 = qVar2;
                            final long j217 = j9;
                            final int i41110 = i36;
                            final int i41111 = i37;
                            final boolean z15 = z5;
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = j.t(i5 | 1);
                                    int iT2 = j.t(i6);
                                    in.swiggy.android.commons.utils.c.p(str, qVar12, j11, j10, tVar2, j8, jVar2, j217, i38, z6, i41110, i41111, function3, b1Var2, z15, (m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i32 = i30 | 221184;
                    function2 = function1;
                    if ((i6 & 1572864) == 0) {
                        int i41112 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i41112 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111112 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111113 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111112;
                            j16 = j12;
                            j17 = j111113;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111114 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111115 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111114;
                            j16 = j12;
                            j17 = j111115;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j218 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j218;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar13 = qVar2;
                        final long j219 = j9;
                        final int i41113 = i36;
                        final int i41114 = i37;
                        final boolean z16 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar13, j11, j10, tVar2, j8, jVar2, j219, i38, z6, i41113, i41114, function3, b1Var2, z16, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i30 = i29 | 3456;
                i32 = i30 | 24576;
                i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i33 != 0) {
                    if ((i6 & 196608) == 0) {
                        function2 = function1;
                        i32 |= i0Var2.i(function2) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) == 0) {
                        int i41115 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i41115 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111116 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111117 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111116;
                            j16 = j12;
                            j17 = j111117;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111118 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111119 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111118;
                            j16 = j12;
                            j17 = j111119;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j2110 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j2110;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar14 = qVar2;
                        final long j2111 = j9;
                        final int i41116 = i36;
                        final int i41117 = i37;
                        final boolean z17 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar14, j11, j10, tVar2, j8, jVar2, j2111, i38, z6, i41116, i41117, function3, b1Var2, z17, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i32 = i30 | 221184;
                function2 = function1;
                if ((i6 & 1572864) == 0) {
                    int i41118 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i41118 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111110 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111111 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111110;
                        j16 = j12;
                        j17 = j1111111;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111112 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111113 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111112;
                        j16 = j12;
                        j17 = j1111113;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j2112 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j2112;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar15 = qVar2;
                    final long j2113 = j9;
                    final int i41119 = i36;
                    final int i411110 = i37;
                    final boolean z18 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar15, j11, j10, tVar2, j8, jVar2, j2113, i38, z6, i41119, i411110, function3, b1Var2, z18, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i15 = i13 | 221184;
            i18 = i15 | 1572864;
            i19 = i7 & 128;
            if (i19 != 0) {
                i18 = i15 | 14155776;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var2.f(j4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i18 |= i20;
            }
            if ((i7 & 256) != 0) {
                i18 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (i0Var2.g(null)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i18 |= i21;
            }
            i22 = i7 & 512;
            if (i22 != 0) {
                i18 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if (i0Var2.g(jVar)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i18 |= i23;
            }
            i24 = i7 & 1024;
            if (i24 != 0) {
                i25 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (i0Var2.f(j5)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i6 | i26;
            } else {
                i25 = i6;
            }
            i27 = i7 & Barcode.FORMAT_PDF417;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i6 & 48) != 0) {
                if (i0Var2.e(i2)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i29 | 384;
            i31 = i7 & 8192;
            if (i31 != 0) {
                if ((i6 & 3072) == 0) {
                    i30 |= i0Var2.e(i3) ? 2048 : 1024;
                }
                i32 = i30 | 24576;
                i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i33 != 0) {
                    if ((i6 & 196608) == 0) {
                        function2 = function1;
                        i32 |= i0Var2.i(function2) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) == 0) {
                        int i411111 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i411111 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1111114 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1111115 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1111114;
                            j16 = j12;
                            j17 = j1111115;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1111116 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1111117 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1111116;
                            j16 = j12;
                            j17 = j1111117;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j2114 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j2114;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar16 = qVar2;
                        final long j2115 = j9;
                        final int i411112 = i36;
                        final int i411113 = i37;
                        final boolean z19 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar16, j11, j10, tVar2, j8, jVar2, j2115, i38, z6, i411112, i411113, function3, b1Var2, z19, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i32 = i30 | 221184;
                function2 = function1;
                if ((i6 & 1572864) == 0) {
                    int i411114 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i411114 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111118 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111119 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111118;
                        j16 = j12;
                        j17 = j1111119;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111110 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111111 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111110;
                        j16 = j12;
                        j17 = j11111111;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j2116 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j2116;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar17 = qVar2;
                    final long j2117 = j9;
                    final int i411115 = i36;
                    final int i411116 = i37;
                    final boolean z110 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar17, j11, j10, tVar2, j8, jVar2, j2117, i38, z6, i411115, i411116, function3, b1Var2, z110, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i30 = i29 | 3456;
            i32 = i30 | 24576;
            i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i33 != 0) {
                if ((i6 & 196608) == 0) {
                    function2 = function1;
                    i32 |= i0Var2.i(function2) ? 131072 : 65536;
                }
                if ((i6 & 1572864) == 0) {
                    int i411117 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i411117 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111112 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111113 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111112;
                        j16 = j12;
                        j17 = j11111113;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111114 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111115 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111114;
                        j16 = j12;
                        j17 = j11111115;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j2118 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j2118;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar18 = qVar2;
                    final long j2119 = j9;
                    final int i411118 = i36;
                    final int i411119 = i37;
                    final boolean z111 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar18, j11, j10, tVar2, j8, jVar2, j2119, i38, z6, i411118, i411119, function3, b1Var2, z111, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i32 = i30 | 221184;
            function2 = function1;
            if ((i6 & 1572864) == 0) {
                int i4111110 = i32;
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i43 = 524288;
                } else {
                    i43 = 524288;
                }
                i34 = i4111110 | i43;
            } else {
                i34 = i32;
            }
            i35 = i34 | 12582912;
            z3 = true;
            if ((i18 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (i0Var2.Z(i18 & 1, z4)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j11111116 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j11111117 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j11111116;
                    j16 = j12;
                    j17 = j11111117;
                } else {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j11111118 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j11111119 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j11111118;
                    j16 = j12;
                    j17 = j11111119;
                }
                i0Var2.t();
                i0Var = i0Var2;
                q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                jVar2 = jVar4;
                i38 = i42;
                z6 = z3;
                function3 = function5;
                b1Var2 = b1Var4;
                long j21110 = j17;
                qVar2 = qVar3;
                j11 = j16;
                j10 = j15;
                tVar2 = tVar4;
                j8 = j21110;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j8 = j4;
                jVar2 = jVar;
                j9 = j5;
                i36 = i3;
                i37 = i4;
                b1Var2 = b1Var;
                z5 = z2;
                function3 = function2;
                j10 = j7;
                j11 = j6;
                tVar2 = tVar;
                i38 = i2;
                z6 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final androidx.compose.ui.q qVar19 = qVar2;
                final long j21111 = j9;
                final int i4111111 = i36;
                final int i4111112 = i37;
                final boolean z112 = z5;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.p(str, qVar19, j11, j10, tVar2, j8, jVar2, j21111, i38, z6, i4111111, i4111112, function3, b1Var2, z112, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 48;
        qVar2 = qVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i5 & 384) == 0) {
                j6 = j2;
                if (i0Var2.f(j6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                i13 = i8 | 3072;
                j7 = j3;
            } else {
                i12 = i8;
                j7 = j3;
                if ((i5 & 3072) == 0) {
                    if (i0Var2.f(j7)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i13 = i12;
            }
            i15 = i13 | 24576;
            i16 = i7 & 32;
            if (i16 != 0) {
                if ((i5 & 196608) == 0) {
                    if (i0Var2.g(tVar)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i15 |= i17;
                }
                i18 = i15 | 1572864;
                i19 = i7 & 128;
                if (i19 != 0) {
                    i18 = i15 | 14155776;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var2.f(j4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i18 |= i20;
                }
                if ((i7 & 256) != 0) {
                    i18 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (i0Var2.g(null)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i18 |= i21;
                }
                i22 = i7 & 512;
                if (i22 != 0) {
                    i18 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (i0Var2.g(jVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i18 |= i23;
                }
                i24 = i7 & 1024;
                if (i24 != 0) {
                    i25 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (i0Var2.f(j5)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i6 | i26;
                } else {
                    i25 = i6;
                }
                i27 = i7 & Barcode.FORMAT_PDF417;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (i0Var2.e(i2)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i29 | 384;
                i31 = i7 & 8192;
                if (i31 != 0) {
                    if ((i6 & 3072) == 0) {
                        i30 |= i0Var2.e(i3) ? 2048 : 1024;
                    }
                    i32 = i30 | 24576;
                    i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i33 != 0) {
                        if ((i6 & 196608) == 0) {
                            function2 = function1;
                            i32 |= i0Var2.i(function2) ? 131072 : 65536;
                        }
                        if ((i6 & 1572864) == 0) {
                            int i4111113 = i32;
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                                i43 = 524288;
                            } else {
                                i43 = 524288;
                            }
                            i34 = i4111113 | i43;
                        } else {
                            i34 = i32;
                        }
                        i35 = i34 | 12582912;
                        z3 = true;
                        if ((i18 & 306783379) == 306783378) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (i0Var2.Z(i18 & 1, z4)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0) {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j111111110 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j111111111 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j111111110;
                                j16 = j12;
                                j17 = j111111111;
                            } else {
                                if (i44 != 0) {
                                    qVar2 = androidx.compose.ui.n.b;
                                }
                                if (i9 != 0) {
                                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j12 = j6;
                                }
                                if (i11 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i16 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar;
                                }
                                if (i19 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j4;
                                }
                                if (i22 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i24 != 0) {
                                    j14 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j14 = j5;
                                }
                                if (i27 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i2;
                                }
                                if (i31 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                if (i33 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i35 &= -3670017;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                z5 = true;
                                i37 = 1;
                                function5 = function4;
                                long j111111112 = j14;
                                tVar4 = tVar3;
                                b1Var4 = b1Var3;
                                qVar3 = qVar2;
                                i41 = i35;
                                i42 = i39;
                                i36 = i40;
                                long j111111113 = j13;
                                jVar4 = jVar3;
                                j15 = j7;
                                j9 = j111111112;
                                j16 = j12;
                                j17 = j111111113;
                            }
                            i0Var2.t();
                            i0Var = i0Var2;
                            q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                            jVar2 = jVar4;
                            i38 = i42;
                            z6 = z3;
                            function3 = function5;
                            b1Var2 = b1Var4;
                            long j21112 = j17;
                            qVar2 = qVar3;
                            j11 = j16;
                            j10 = j15;
                            tVar2 = tVar4;
                            j8 = j21112;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            j8 = j4;
                            jVar2 = jVar;
                            j9 = j5;
                            i36 = i3;
                            i37 = i4;
                            b1Var2 = b1Var;
                            z5 = z2;
                            function3 = function2;
                            j10 = j7;
                            j11 = j6;
                            tVar2 = tVar;
                            i38 = i2;
                            z6 = z;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            final androidx.compose.ui.q qVar110 = qVar2;
                            final long j21113 = j9;
                            final int i4111114 = i36;
                            final int i4111115 = i37;
                            final boolean z113 = z5;
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = j.t(i5 | 1);
                                    int iT2 = j.t(i6);
                                    in.swiggy.android.commons.utils.c.p(str, qVar110, j11, j10, tVar2, j8, jVar2, j21113, i38, z6, i4111114, i4111115, function3, b1Var2, z113, (m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i32 = i30 | 221184;
                    function2 = function1;
                    if ((i6 & 1572864) == 0) {
                        int i4111116 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i4111116 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111111114 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111111115 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111111114;
                            j16 = j12;
                            j17 = j111111115;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111111116 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111111117 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111111116;
                            j16 = j12;
                            j17 = j111111117;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j21114 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j21114;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar111 = qVar2;
                        final long j21115 = j9;
                        final int i4111117 = i36;
                        final int i4111118 = i37;
                        final boolean z114 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar111, j11, j10, tVar2, j8, jVar2, j21115, i38, z6, i4111117, i4111118, function3, b1Var2, z114, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i30 = i29 | 3456;
                i32 = i30 | 24576;
                i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i33 != 0) {
                    if ((i6 & 196608) == 0) {
                        function2 = function1;
                        i32 |= i0Var2.i(function2) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) == 0) {
                        int i4111119 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i4111119 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111111118 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111111119 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111111118;
                            j16 = j12;
                            j17 = j111111119;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1111111110 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1111111111 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1111111110;
                            j16 = j12;
                            j17 = j1111111111;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j21116 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j21116;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar112 = qVar2;
                        final long j21117 = j9;
                        final int i41111110 = i36;
                        final int i41111111 = i37;
                        final boolean z115 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar112, j11, j10, tVar2, j8, jVar2, j21117, i38, z6, i41111110, i41111111, function3, b1Var2, z115, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i32 = i30 | 221184;
                function2 = function1;
                if ((i6 & 1572864) == 0) {
                    int i41111112 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i41111112 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111111112 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111111113 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111111112;
                        j16 = j12;
                        j17 = j1111111113;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111111114 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111111115 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111111114;
                        j16 = j12;
                        j17 = j1111111115;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j21118 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j21118;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar113 = qVar2;
                    final long j21119 = j9;
                    final int i41111113 = i36;
                    final int i41111114 = i37;
                    final boolean z116 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar113, j11, j10, tVar2, j8, jVar2, j21119, i38, z6, i41111113, i41111114, function3, b1Var2, z116, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i15 = i13 | 221184;
            i18 = i15 | 1572864;
            i19 = i7 & 128;
            if (i19 != 0) {
                i18 = i15 | 14155776;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var2.f(j4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i18 |= i20;
            }
            if ((i7 & 256) != 0) {
                i18 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (i0Var2.g(null)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i18 |= i21;
            }
            i22 = i7 & 512;
            if (i22 != 0) {
                i18 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if (i0Var2.g(jVar)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i18 |= i23;
            }
            i24 = i7 & 1024;
            if (i24 != 0) {
                i25 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (i0Var2.f(j5)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i6 | i26;
            } else {
                i25 = i6;
            }
            i27 = i7 & Barcode.FORMAT_PDF417;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i6 & 48) != 0) {
                if (i0Var2.e(i2)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i29 | 384;
            i31 = i7 & 8192;
            if (i31 != 0) {
                if ((i6 & 3072) == 0) {
                    i30 |= i0Var2.e(i3) ? 2048 : 1024;
                }
                i32 = i30 | 24576;
                i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i33 != 0) {
                    if ((i6 & 196608) == 0) {
                        function2 = function1;
                        i32 |= i0Var2.i(function2) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) == 0) {
                        int i41111115 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i41111115 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1111111116 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1111111117 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1111111116;
                            j16 = j12;
                            j17 = j1111111117;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j1111111118 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j1111111119 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j1111111118;
                            j16 = j12;
                            j17 = j1111111119;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j211110 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j211110;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar114 = qVar2;
                        final long j211111 = j9;
                        final int i41111116 = i36;
                        final int i41111117 = i37;
                        final boolean z117 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar114, j11, j10, tVar2, j8, jVar2, j211111, i38, z6, i41111116, i41111117, function3, b1Var2, z117, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i32 = i30 | 221184;
                function2 = function1;
                if ((i6 & 1572864) == 0) {
                    int i41111118 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i41111118 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111111110 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111111111 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111111110;
                        j16 = j12;
                        j17 = j11111111111;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111111112 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111111113 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111111112;
                        j16 = j12;
                        j17 = j11111111113;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j211112 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j211112;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar115 = qVar2;
                    final long j211113 = j9;
                    final int i41111119 = i36;
                    final int i411111110 = i37;
                    final boolean z118 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar115, j11, j10, tVar2, j8, jVar2, j211113, i38, z6, i41111119, i411111110, function3, b1Var2, z118, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i30 = i29 | 3456;
            i32 = i30 | 24576;
            i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i33 != 0) {
                if ((i6 & 196608) == 0) {
                    function2 = function1;
                    i32 |= i0Var2.i(function2) ? 131072 : 65536;
                }
                if ((i6 & 1572864) == 0) {
                    int i411111111 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i411111111 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111111114 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111111115 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111111114;
                        j16 = j12;
                        j17 = j11111111115;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111111116 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111111117 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111111116;
                        j16 = j12;
                        j17 = j11111111117;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j211114 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j211114;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar116 = qVar2;
                    final long j211115 = j9;
                    final int i411111112 = i36;
                    final int i411111113 = i37;
                    final boolean z119 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar116, j11, j10, tVar2, j8, jVar2, j211115, i38, z6, i411111112, i411111113, function3, b1Var2, z119, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i32 = i30 | 221184;
            function2 = function1;
            if ((i6 & 1572864) == 0) {
                int i411111114 = i32;
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i43 = 524288;
                } else {
                    i43 = 524288;
                }
                i34 = i411111114 | i43;
            } else {
                i34 = i32;
            }
            i35 = i34 | 12582912;
            z3 = true;
            if ((i18 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (i0Var2.Z(i18 & 1, z4)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j11111111118 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j11111111119 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j11111111118;
                    j16 = j12;
                    j17 = j11111111119;
                } else {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j111111111110 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j111111111111 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j111111111110;
                    j16 = j12;
                    j17 = j111111111111;
                }
                i0Var2.t();
                i0Var = i0Var2;
                q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                jVar2 = jVar4;
                i38 = i42;
                z6 = z3;
                function3 = function5;
                b1Var2 = b1Var4;
                long j211116 = j17;
                qVar2 = qVar3;
                j11 = j16;
                j10 = j15;
                tVar2 = tVar4;
                j8 = j211116;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j8 = j4;
                jVar2 = jVar;
                j9 = j5;
                i36 = i3;
                i37 = i4;
                b1Var2 = b1Var;
                z5 = z2;
                function3 = function2;
                j10 = j7;
                j11 = j6;
                tVar2 = tVar;
                i38 = i2;
                z6 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final androidx.compose.ui.q qVar117 = qVar2;
                final long j211117 = j9;
                final int i411111115 = i36;
                final int i411111116 = i37;
                final boolean z1110 = z5;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.p(str, qVar117, j11, j10, tVar2, j8, jVar2, j211117, i38, z6, i411111115, i411111116, function3, b1Var2, z1110, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 384;
        j6 = j2;
        i11 = i7 & 8;
        if (i11 != 0) {
            i13 = i8 | 3072;
            j7 = j3;
        } else {
            i12 = i8;
            j7 = j3;
            if ((i5 & 3072) == 0) {
                if (i0Var2.f(j7)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            i13 = i12;
        }
        i15 = i13 | 24576;
        i16 = i7 & 32;
        if (i16 != 0) {
            if ((i5 & 196608) == 0) {
                if (i0Var2.g(tVar)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i15 |= i17;
            }
            i18 = i15 | 1572864;
            i19 = i7 & 128;
            if (i19 != 0) {
                i18 = i15 | 14155776;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var2.f(j4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i18 |= i20;
            }
            if ((i7 & 256) != 0) {
                i18 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (i0Var2.g(null)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i18 |= i21;
            }
            i22 = i7 & 512;
            if (i22 != 0) {
                i18 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if (i0Var2.g(jVar)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i18 |= i23;
            }
            i24 = i7 & 1024;
            if (i24 != 0) {
                i25 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (i0Var2.f(j5)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i6 | i26;
            } else {
                i25 = i6;
            }
            i27 = i7 & Barcode.FORMAT_PDF417;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i6 & 48) != 0) {
                if (i0Var2.e(i2)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i29 | 384;
            i31 = i7 & 8192;
            if (i31 != 0) {
                if ((i6 & 3072) == 0) {
                    i30 |= i0Var2.e(i3) ? 2048 : 1024;
                }
                i32 = i30 | 24576;
                i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i33 != 0) {
                    if ((i6 & 196608) == 0) {
                        function2 = function1;
                        i32 |= i0Var2.i(function2) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) == 0) {
                        int i411111117 = i32;
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i43 = 524288;
                        } else {
                            i43 = 524288;
                        }
                        i34 = i411111117 | i43;
                    } else {
                        i34 = i32;
                    }
                    i35 = i34 | 12582912;
                    z3 = true;
                    if ((i18 & 306783379) == 306783378) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (i0Var2.Z(i18 & 1, z4)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111111111112 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111111111113 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111111111112;
                            j16 = j12;
                            j17 = j111111111113;
                        } else {
                            if (i44 != 0) {
                                qVar2 = androidx.compose.ui.n.b;
                            }
                            if (i9 != 0) {
                                j12 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j12 = j6;
                            }
                            if (i11 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i16 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            if (i19 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j4;
                            }
                            if (i22 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i24 != 0) {
                                j14 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j14 = j5;
                            }
                            if (i27 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i2;
                            }
                            if (i31 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i33 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i35 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                            z5 = true;
                            i37 = 1;
                            function5 = function4;
                            long j111111111114 = j14;
                            tVar4 = tVar3;
                            b1Var4 = b1Var3;
                            qVar3 = qVar2;
                            i41 = i35;
                            i42 = i39;
                            i36 = i40;
                            long j111111111115 = j13;
                            jVar4 = jVar3;
                            j15 = j7;
                            j9 = j111111111114;
                            j16 = j12;
                            j17 = j111111111115;
                        }
                        i0Var2.t();
                        i0Var = i0Var2;
                        q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                        jVar2 = jVar4;
                        i38 = i42;
                        z6 = z3;
                        function3 = function5;
                        b1Var2 = b1Var4;
                        long j211118 = j17;
                        qVar2 = qVar3;
                        j11 = j16;
                        j10 = j15;
                        tVar2 = tVar4;
                        j8 = j211118;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j8 = j4;
                        jVar2 = jVar;
                        j9 = j5;
                        i36 = i3;
                        i37 = i4;
                        b1Var2 = b1Var;
                        z5 = z2;
                        function3 = function2;
                        j10 = j7;
                        j11 = j6;
                        tVar2 = tVar;
                        i38 = i2;
                        z6 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        final androidx.compose.ui.q qVar118 = qVar2;
                        final long j211119 = j9;
                        final int i411111118 = i36;
                        final int i411111119 = i37;
                        final boolean z1111 = z5;
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.p(str, qVar118, j11, j10, tVar2, j8, jVar2, j211119, i38, z6, i411111118, i411111119, function3, b1Var2, z1111, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i32 = i30 | 221184;
                function2 = function1;
                if ((i6 & 1572864) == 0) {
                    int i4111111110 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i4111111110 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j111111111116 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j111111111117 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j111111111116;
                        j16 = j12;
                        j17 = j111111111117;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j111111111118 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j111111111119 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j111111111118;
                        j16 = j12;
                        j17 = j111111111119;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j2111110 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j2111110;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar119 = qVar2;
                    final long j2111111 = j9;
                    final int i4111111111 = i36;
                    final int i4111111112 = i37;
                    final boolean z1112 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar119, j11, j10, tVar2, j8, jVar2, j2111111, i38, z6, i4111111111, i4111111112, function3, b1Var2, z1112, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i30 = i29 | 3456;
            i32 = i30 | 24576;
            i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i33 != 0) {
                if ((i6 & 196608) == 0) {
                    function2 = function1;
                    i32 |= i0Var2.i(function2) ? 131072 : 65536;
                }
                if ((i6 & 1572864) == 0) {
                    int i4111111113 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i4111111113 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111111111110 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111111111111 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111111111110;
                        j16 = j12;
                        j17 = j1111111111111;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111111111112 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111111111113 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111111111112;
                        j16 = j12;
                        j17 = j1111111111113;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j2111112 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j2111112;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar1110 = qVar2;
                    final long j2111113 = j9;
                    final int i4111111114 = i36;
                    final int i4111111115 = i37;
                    final boolean z1113 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar1110, j11, j10, tVar2, j8, jVar2, j2111113, i38, z6, i4111111114, i4111111115, function3, b1Var2, z1113, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i32 = i30 | 221184;
            function2 = function1;
            if ((i6 & 1572864) == 0) {
                int i4111111116 = i32;
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i43 = 524288;
                } else {
                    i43 = 524288;
                }
                i34 = i4111111116 | i43;
            } else {
                i34 = i32;
            }
            i35 = i34 | 12582912;
            z3 = true;
            if ((i18 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (i0Var2.Z(i18 & 1, z4)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j1111111111114 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j1111111111115 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j1111111111114;
                    j16 = j12;
                    j17 = j1111111111115;
                } else {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j1111111111116 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j1111111111117 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j1111111111116;
                    j16 = j12;
                    j17 = j1111111111117;
                }
                i0Var2.t();
                i0Var = i0Var2;
                q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                jVar2 = jVar4;
                i38 = i42;
                z6 = z3;
                function3 = function5;
                b1Var2 = b1Var4;
                long j2111114 = j17;
                qVar2 = qVar3;
                j11 = j16;
                j10 = j15;
                tVar2 = tVar4;
                j8 = j2111114;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j8 = j4;
                jVar2 = jVar;
                j9 = j5;
                i36 = i3;
                i37 = i4;
                b1Var2 = b1Var;
                z5 = z2;
                function3 = function2;
                j10 = j7;
                j11 = j6;
                tVar2 = tVar;
                i38 = i2;
                z6 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final androidx.compose.ui.q qVar1111 = qVar2;
                final long j2111115 = j9;
                final int i4111111117 = i36;
                final int i4111111118 = i37;
                final boolean z1114 = z5;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.p(str, qVar1111, j11, j10, tVar2, j8, jVar2, j2111115, i38, z6, i4111111117, i4111111118, function3, b1Var2, z1114, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i15 = i13 | 221184;
        i18 = i15 | 1572864;
        i19 = i7 & 128;
        if (i19 != 0) {
            i18 = i15 | 14155776;
        } else if ((i5 & 12582912) == 0) {
            if (i0Var2.f(j4)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i18 |= i20;
        }
        if ((i7 & 256) != 0) {
            i18 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            if (i0Var2.g(null)) {
                i21 = 67108864;
            } else {
                i21 = 33554432;
            }
            i18 |= i21;
        }
        i22 = i7 & 512;
        if (i22 != 0) {
            i18 |= 805306368;
        } else if ((i5 & 805306368) == 0) {
            if (i0Var2.g(jVar)) {
                i23 = 536870912;
            } else {
                i23 = 268435456;
            }
            i18 |= i23;
        }
        i24 = i7 & 1024;
        if (i24 != 0) {
            i25 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            if (i0Var2.f(j5)) {
                i26 = 4;
            } else {
                i26 = 2;
            }
            i25 = i6 | i26;
        } else {
            i25 = i6;
        }
        i27 = i7 & Barcode.FORMAT_PDF417;
        if (i27 != 0) {
            i25 |= 48;
        } else if ((i6 & 48) != 0) {
            if (i0Var2.e(i2)) {
                i28 = 32;
            } else {
                i28 = 16;
            }
            i25 |= i28;
        }
        i29 = i25;
        i30 = i29 | 384;
        i31 = i7 & 8192;
        if (i31 != 0) {
            if ((i6 & 3072) == 0) {
                i30 |= i0Var2.e(i3) ? 2048 : 1024;
            }
            i32 = i30 | 24576;
            i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i33 != 0) {
                if ((i6 & 196608) == 0) {
                    function2 = function1;
                    i32 |= i0Var2.i(function2) ? 131072 : 65536;
                }
                if ((i6 & 1572864) == 0) {
                    int i4111111119 = i32;
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i43 = 524288;
                    } else {
                        i43 = 524288;
                    }
                    i34 = i4111111119 | i43;
                } else {
                    i34 = i32;
                }
                i35 = i34 | 12582912;
                z3 = true;
                if ((i18 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j1111111111118 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j1111111111119 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j1111111111118;
                        j16 = j12;
                        j17 = j1111111111119;
                    } else {
                        if (i44 != 0) {
                            qVar2 = androidx.compose.ui.n.b;
                        }
                        if (i9 != 0) {
                            j12 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j12 = j6;
                        }
                        if (i11 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i16 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i19 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j4;
                        }
                        if (i22 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i24 != 0) {
                            j14 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j14 = j5;
                        }
                        if (i27 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i2;
                        }
                        if (i31 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i33 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i35 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                        z5 = true;
                        i37 = 1;
                        function5 = function4;
                        long j11111111111110 = j14;
                        tVar4 = tVar3;
                        b1Var4 = b1Var3;
                        qVar3 = qVar2;
                        i41 = i35;
                        i42 = i39;
                        i36 = i40;
                        long j11111111111111 = j13;
                        jVar4 = jVar3;
                        j15 = j7;
                        j9 = j11111111111110;
                        j16 = j12;
                        j17 = j11111111111111;
                    }
                    i0Var2.t();
                    i0Var = i0Var2;
                    q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                    jVar2 = jVar4;
                    i38 = i42;
                    z6 = z3;
                    function3 = function5;
                    b1Var2 = b1Var4;
                    long j2111116 = j17;
                    qVar2 = qVar3;
                    j11 = j16;
                    j10 = j15;
                    tVar2 = tVar4;
                    j8 = j2111116;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j8 = j4;
                    jVar2 = jVar;
                    j9 = j5;
                    i36 = i3;
                    i37 = i4;
                    b1Var2 = b1Var;
                    z5 = z2;
                    function3 = function2;
                    j10 = j7;
                    j11 = j6;
                    tVar2 = tVar;
                    i38 = i2;
                    z6 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final androidx.compose.ui.q qVar1112 = qVar2;
                    final long j2111117 = j9;
                    final int i41111111110 = i36;
                    final int i41111111111 = i37;
                    final boolean z1115 = z5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.p(str, qVar1112, j11, j10, tVar2, j8, jVar2, j2111117, i38, z6, i41111111110, i41111111111, function3, b1Var2, z1115, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i32 = i30 | 221184;
            function2 = function1;
            if ((i6 & 1572864) == 0) {
                int i41111111112 = i32;
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i43 = 524288;
                } else {
                    i43 = 524288;
                }
                i34 = i41111111112 | i43;
            } else {
                i34 = i32;
            }
            i35 = i34 | 12582912;
            z3 = true;
            if ((i18 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (i0Var2.Z(i18 & 1, z4)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j11111111111112 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j11111111111113 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j11111111111112;
                    j16 = j12;
                    j17 = j11111111111113;
                } else {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j11111111111114 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j11111111111115 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j11111111111114;
                    j16 = j12;
                    j17 = j11111111111115;
                }
                i0Var2.t();
                i0Var = i0Var2;
                q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                jVar2 = jVar4;
                i38 = i42;
                z6 = z3;
                function3 = function5;
                b1Var2 = b1Var4;
                long j2111118 = j17;
                qVar2 = qVar3;
                j11 = j16;
                j10 = j15;
                tVar2 = tVar4;
                j8 = j2111118;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j8 = j4;
                jVar2 = jVar;
                j9 = j5;
                i36 = i3;
                i37 = i4;
                b1Var2 = b1Var;
                z5 = z2;
                function3 = function2;
                j10 = j7;
                j11 = j6;
                tVar2 = tVar;
                i38 = i2;
                z6 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final androidx.compose.ui.q qVar1113 = qVar2;
                final long j2111119 = j9;
                final int i41111111113 = i36;
                final int i41111111114 = i37;
                final boolean z1116 = z5;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.p(str, qVar1113, j11, j10, tVar2, j8, jVar2, j2111119, i38, z6, i41111111113, i41111111114, function3, b1Var2, z1116, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i30 = i29 | 3456;
        i32 = i30 | 24576;
        i33 = i7 & MessageValidator.MAX_MESSAGE_LEN;
        if (i33 != 0) {
            if ((i6 & 196608) == 0) {
                function2 = function1;
                i32 |= i0Var2.i(function2) ? 131072 : 65536;
            }
            if ((i6 & 1572864) == 0) {
                int i41111111115 = i32;
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i43 = 524288;
                } else {
                    i43 = 524288;
                }
                i34 = i41111111115 | i43;
            } else {
                i34 = i32;
            }
            i35 = i34 | 12582912;
            z3 = true;
            if ((i18 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (i0Var2.Z(i18 & 1, z4)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j11111111111116 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j11111111111117 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j11111111111116;
                    j16 = j12;
                    j17 = j11111111111117;
                } else {
                    if (i44 != 0) {
                        qVar2 = androidx.compose.ui.n.b;
                    }
                    if (i9 != 0) {
                        j12 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j12 = j6;
                    }
                    if (i11 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i16 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i19 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j4;
                    }
                    if (i22 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i24 != 0) {
                        j14 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j14 = j5;
                    }
                    if (i27 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i2;
                    }
                    if (i31 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i33 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i35 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                    z5 = true;
                    i37 = 1;
                    function5 = function4;
                    long j11111111111118 = j14;
                    tVar4 = tVar3;
                    b1Var4 = b1Var3;
                    qVar3 = qVar2;
                    i41 = i35;
                    i42 = i39;
                    i36 = i40;
                    long j11111111111119 = j13;
                    jVar4 = jVar3;
                    j15 = j7;
                    j9 = j11111111111118;
                    j16 = j12;
                    j17 = j11111111111119;
                }
                i0Var2.t();
                i0Var = i0Var2;
                q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
                jVar2 = jVar4;
                i38 = i42;
                z6 = z3;
                function3 = function5;
                b1Var2 = b1Var4;
                long j21111110 = j17;
                qVar2 = qVar3;
                j11 = j16;
                j10 = j15;
                tVar2 = tVar4;
                j8 = j21111110;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j8 = j4;
                jVar2 = jVar;
                j9 = j5;
                i36 = i3;
                i37 = i4;
                b1Var2 = b1Var;
                z5 = z2;
                function3 = function2;
                j10 = j7;
                j11 = j6;
                tVar2 = tVar;
                i38 = i2;
                z6 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final androidx.compose.ui.q qVar1114 = qVar2;
                final long j21111111 = j9;
                final int i41111111116 = i36;
                final int i41111111117 = i37;
                final boolean z1117 = z5;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.p(str, qVar1114, j11, j10, tVar2, j8, jVar2, j21111111, i38, z6, i41111111116, i41111111117, function3, b1Var2, z1117, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i32 = i30 | 221184;
        function2 = function1;
        if ((i6 & 1572864) == 0) {
            int i41111111118 = i32;
            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                i43 = 524288;
            } else {
                i43 = 524288;
            }
            i34 = i41111111118 | i43;
        } else {
            i34 = i32;
        }
        i35 = i34 | 12582912;
        z3 = true;
        if ((i18 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (i0Var2.Z(i18 & 1, z4)) {
            i0Var2.e0();
            if ((i5 & 1) != 0) {
                if (i44 != 0) {
                    qVar2 = androidx.compose.ui.n.b;
                }
                if (i9 != 0) {
                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                } else {
                    j12 = j6;
                }
                if (i11 != 0) {
                    j7 = androidx.compose.ui.unit.o.f8739c;
                }
                if (i16 != 0) {
                    tVar3 = null;
                } else {
                    tVar3 = tVar;
                }
                if (i19 != 0) {
                    j13 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j13 = j4;
                }
                if (i22 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar;
                }
                if (i24 != 0) {
                    j14 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j14 = j5;
                }
                if (i27 != 0) {
                    i39 = 1;
                } else {
                    i39 = i2;
                }
                if (i31 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i33 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                    i35 &= -3670017;
                } else {
                    b1Var3 = b1Var;
                }
                z5 = true;
                i37 = 1;
                function5 = function4;
                long j111111111111110 = j14;
                tVar4 = tVar3;
                b1Var4 = b1Var3;
                qVar3 = qVar2;
                i41 = i35;
                i42 = i39;
                i36 = i40;
                long j111111111111111 = j13;
                jVar4 = jVar3;
                j15 = j7;
                j9 = j111111111111110;
                j16 = j12;
                j17 = j111111111111111;
            } else {
                if (i44 != 0) {
                    qVar2 = androidx.compose.ui.n.b;
                }
                if (i9 != 0) {
                    j12 = androidx.compose.ui.graphics.a0.f7015k;
                } else {
                    j12 = j6;
                }
                if (i11 != 0) {
                    j7 = androidx.compose.ui.unit.o.f8739c;
                }
                if (i16 != 0) {
                    tVar3 = null;
                } else {
                    tVar3 = tVar;
                }
                if (i19 != 0) {
                    j13 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j13 = j4;
                }
                if (i22 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar;
                }
                if (i24 != 0) {
                    j14 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j14 = j5;
                }
                if (i27 != 0) {
                    i39 = 1;
                } else {
                    i39 = i2;
                }
                if (i31 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i33 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                    i35 &= -3670017;
                } else {
                    b1Var3 = b1Var;
                }
                z5 = true;
                i37 = 1;
                function5 = function4;
                long j111111111111112 = j14;
                tVar4 = tVar3;
                b1Var4 = b1Var3;
                qVar3 = qVar2;
                i41 = i35;
                i42 = i39;
                i36 = i40;
                long j111111111111113 = j13;
                jVar4 = jVar3;
                j15 = j7;
                j9 = j111111111111112;
                j16 = j12;
                j17 = j111111111111113;
            }
            i0Var2.t();
            i0Var = i0Var2;
            q5.b(str, qVar3, j16, j15, tVar4, null, j17, null, jVar4, j9, i42, z3, i36, i37, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z5), null, 16252927), i0Var, i18 & 2147483646, i41 & 524286, 0);
            jVar2 = jVar4;
            i38 = i42;
            z6 = z3;
            function3 = function5;
            b1Var2 = b1Var4;
            long j21111112 = j17;
            qVar2 = qVar3;
            j11 = j16;
            j10 = j15;
            tVar2 = tVar4;
            j8 = j21111112;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            j8 = j4;
            jVar2 = jVar;
            j9 = j5;
            i36 = i3;
            i37 = i4;
            b1Var2 = b1Var;
            z5 = z2;
            function3 = function2;
            j10 = j7;
            j11 = j6;
            tVar2 = tVar;
            i38 = i2;
            z6 = z;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final androidx.compose.ui.q qVar1115 = qVar2;
            final long j21111113 = j9;
            final int i41111111119 = i36;
            final int i411111111110 = i37;
            final boolean z1118 = z5;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(i5 | 1);
                    int iT2 = j.t(i6);
                    in.swiggy.android.commons.utils.c.p(str, qVar1115, j11, j10, tVar2, j8, jVar2, j21111113, i38, z6, i41111111119, i411111111110, function3, b1Var2, z1118, (m) obj, iT, iT2, i7);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0161  */
    /* JADX WARN: Code duplicated, block: B:104:0x0164  */
    /* JADX WARN: Code duplicated, block: B:107:0x016a  */
    /* JADX WARN: Code duplicated, block: B:109:0x016d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0170  */
    /* JADX WARN: Code duplicated, block: B:113:0x0174  */
    /* JADX WARN: Code duplicated, block: B:114:0x0178  */
    /* JADX WARN: Code duplicated, block: B:117:0x0182  */
    /* JADX WARN: Code duplicated, block: B:120:0x0196  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:124:0x0234  */
    /* JADX WARN: Code duplicated, block: B:127:0x0257  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00da  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100  */
    /* JADX WARN: Code duplicated, block: B:86:0x0112  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0129  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133  */
    public static final void q(final androidx.compose.ui.text.h hVar, final androidx.compose.ui.q qVar, long j2, long j3, androidx.compose.ui.text.font.t tVar, long j4, androidx.compose.ui.text.style.j jVar, long j5, int i2, boolean z, int i3, int i4, Function1 function1, Map map, b1 b1Var, boolean z2, androidx.compose.runtime.m mVar, final int i5, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.q qVar2;
        long j6;
        int i9;
        int i10;
        androidx.compose.ui.text.font.t tVar2;
        int i11;
        int i12;
        int i13;
        androidx.compose.ui.text.style.j jVar2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z3;
        i0 i0Var;
        final long j7;
        final int i26;
        final int i27;
        final Function1 function2;
        final Map map2;
        final b1 b1Var2;
        final boolean z4;
        final androidx.compose.ui.text.font.t tVar3;
        final long j8;
        final androidx.compose.ui.text.style.j jVar3;
        final int i28;
        final long j9;
        final long j10;
        final boolean z5;
        y1 y1VarW;
        long j11;
        long j12;
        int i29;
        Object objU;
        Function1 function3;
        b1 b1Var3;
        b1 b1Var4;
        int i30;
        boolean z6;
        int i31;
        int i32;
        androidx.compose.ui.text.font.t tVar4;
        Map map3;
        int i33;
        boolean z7;
        long j13;
        long j14;
        int i34;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(494356342);
        if ((i5 & 6) == 0) {
            i8 = (i0Var2.g(hVar) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            qVar2 = qVar;
            i8 |= i0Var2.g(qVar2) ? 32 : 16;
        } else {
            qVar2 = qVar;
        }
        int i35 = i7 & 4;
        if (i35 == 0) {
            if ((i5 & 384) == 0) {
                j6 = j2;
                i8 |= i0Var2.f(j6) ? 256 : 128;
            }
            i9 = i8 | 27648;
            i10 = i7 & 32;
            if (i10 != 0) {
                if ((196608 & i5) == 0) {
                    tVar2 = tVar;
                    if (i0Var2.g(tVar2)) {
                        i11 = 131072;
                    } else {
                        i11 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i9 |= i11;
                }
                i12 = 114819072 | i9;
                i13 = i7 & 512;
                if (i13 != 0) {
                    if ((805306368 & i5) == 0) {
                        jVar2 = jVar;
                        if (i0Var2.g(jVar2)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i12 |= i14;
                    }
                    i15 = i6 | 6;
                    i16 = i7 & Barcode.FORMAT_PDF417;
                    if (i16 != 0) {
                        i17 = i2;
                        i19 = i6 | 54;
                        i18 = 131072;
                    } else {
                        i17 = i2;
                        if ((i6 & 48) == 0) {
                            i18 = 131072;
                            if (i0Var2.e(i17)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i15 |= i20;
                        } else {
                            i18 = 131072;
                        }
                        i19 = i15;
                    }
                    i21 = i19 | 384;
                    i22 = i7 & 8192;
                    if (i22 != 0) {
                        if ((i6 & 3072) == 0) {
                            if (i0Var2.e(i3)) {
                                i23 = Barcode.FORMAT_PDF417;
                            } else {
                                i23 = 1024;
                            }
                            i21 |= i23;
                        }
                        i24 = i21 | 1794048;
                        if ((i6 & 12582912) != 0) {
                            if ((i7 & i18) == 0 || !i0Var2.g(b1Var)) {
                                i34 = 4194304;
                            } else {
                                i34 = 8388608;
                            }
                            i24 |= i34;
                        }
                        i25 = i24 | 100663296;
                        if ((i12 & 306783379) == 306783378 || (i25 & 38347923) != 38347922) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i0Var2.Z(i12 & 1, z3)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0 || i0Var2.F()) {
                                if (i35 != 0) {
                                    j11 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j11 = j6;
                                }
                                j12 = androidx.compose.ui.unit.o.f8739c;
                                if (i10 != 0) {
                                    tVar2 = null;
                                }
                                if (i13 != 0) {
                                    jVar2 = null;
                                }
                                if (i16 != 0) {
                                    i17 = 1;
                                }
                                if (i22 != 0) {
                                    i29 = Integer.MAX_VALUE;
                                } else {
                                    i29 = i3;
                                }
                                objU = i0Var2.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                    i0Var2.t0(objU);
                                }
                                function3 = (Function1) objU;
                                Map mapC = p0.c();
                                if ((i7 & i18) != 0) {
                                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                    i25 &= -29360129;
                                } else {
                                    b1Var3 = b1Var;
                                }
                                b1Var4 = b1Var3;
                                j6 = j11;
                                i30 = i25;
                                z6 = true;
                                i31 = 1;
                                i32 = i29;
                                tVar4 = tVar2;
                                map3 = mapC;
                                i33 = i17;
                                z7 = true;
                                j13 = j12;
                                j14 = j13;
                            } else {
                                i0Var2.c0();
                                if ((i7 & i18) != 0) {
                                    i25 &= -29360129;
                                }
                                j13 = j3;
                                j12 = j4;
                                i32 = i3;
                                i31 = i4;
                                function3 = function1;
                                map3 = map;
                                b1Var4 = b1Var;
                                tVar4 = tVar2;
                                i30 = i25;
                                z6 = z;
                                z7 = z2;
                                i33 = i17;
                                j14 = j5;
                            }
                            i0Var2.t();
                            Map map4 = map3;
                            i0Var = i0Var2;
                            boolean z8 = z7;
                            long j15 = j12;
                            Function1 function4 = function3;
                            long j16 = j6;
                            q5.c(hVar, qVar2, j16, j13, tVar4, j15, jVar2, j14, i33, z6, i32, i31, map4, function4, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                            j8 = j16;
                            j9 = j13;
                            tVar3 = tVar4;
                            j7 = j15;
                            jVar3 = jVar2;
                            j10 = j14;
                            i28 = i33;
                            z5 = z6;
                            i26 = i32;
                            i27 = i31;
                            map2 = map4;
                            function2 = function4;
                            z4 = z8;
                            b1Var2 = b1Var4;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            j7 = j4;
                            i26 = i3;
                            i27 = i4;
                            function2 = function1;
                            map2 = map;
                            b1Var2 = b1Var;
                            z4 = z2;
                            tVar3 = tVar2;
                            j8 = j6;
                            jVar3 = jVar2;
                            i28 = i17;
                            j9 = j3;
                            j10 = j5;
                            z5 = z;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = j.t(i5 | 1);
                                    int iT2 = j.t(i6);
                                    in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i21 = i19 | 3456;
                    i24 = i21 | 1794048;
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & i18) == 0) {
                            i34 = 4194304;
                        } else {
                            i34 = 4194304;
                        }
                        i24 |= i34;
                    }
                    i25 = i24 | 100663296;
                    if ((i12 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i12 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC2 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC2;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        } else {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC3 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC3;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        }
                        i0Var2.t();
                        Map map5 = map3;
                        i0Var = i0Var2;
                        boolean z9 = z7;
                        long j17 = j12;
                        Function1 function5 = function3;
                        long j18 = j6;
                        q5.c(hVar, qVar2, j18, j13, tVar4, j17, jVar2, j14, i33, z6, i32, i31, map5, function5, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                        j8 = j18;
                        j9 = j13;
                        tVar3 = tVar4;
                        j7 = j17;
                        jVar3 = jVar2;
                        j10 = j14;
                        i28 = i33;
                        z5 = z6;
                        i26 = i32;
                        i27 = i31;
                        map2 = map5;
                        function2 = function5;
                        z4 = z9;
                        b1Var2 = b1Var4;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j7 = j4;
                        i26 = i3;
                        i27 = i4;
                        function2 = function1;
                        map2 = map;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        jVar3 = jVar2;
                        i28 = i17;
                        j9 = j3;
                        j10 = j5;
                        z5 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i12 = 920125440 | i9;
                jVar2 = jVar;
                i15 = i6 | 6;
                i16 = i7 & Barcode.FORMAT_PDF417;
                if (i16 != 0) {
                    i17 = i2;
                    i19 = i6 | 54;
                    i18 = 131072;
                } else {
                    i17 = i2;
                    if ((i6 & 48) == 0) {
                        i18 = 131072;
                        if (i0Var2.e(i17)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i15 |= i20;
                    } else {
                        i18 = 131072;
                    }
                    i19 = i15;
                }
                i21 = i19 | 384;
                i22 = i7 & 8192;
                if (i22 != 0) {
                    if ((i6 & 3072) == 0) {
                        if (i0Var2.e(i3)) {
                            i23 = Barcode.FORMAT_PDF417;
                        } else {
                            i23 = 1024;
                        }
                        i21 |= i23;
                    }
                    i24 = i21 | 1794048;
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & i18) == 0) {
                            i34 = 4194304;
                        } else {
                            i34 = 4194304;
                        }
                        i24 |= i34;
                    }
                    i25 = i24 | 100663296;
                    if ((i12 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i12 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC4 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC4;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        } else {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC5 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC5;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        }
                        i0Var2.t();
                        Map map6 = map3;
                        i0Var = i0Var2;
                        boolean z10 = z7;
                        long j19 = j12;
                        Function1 function6 = function3;
                        long j110 = j6;
                        q5.c(hVar, qVar2, j110, j13, tVar4, j19, jVar2, j14, i33, z6, i32, i31, map6, function6, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                        j8 = j110;
                        j9 = j13;
                        tVar3 = tVar4;
                        j7 = j19;
                        jVar3 = jVar2;
                        j10 = j14;
                        i28 = i33;
                        z5 = z6;
                        i26 = i32;
                        i27 = i31;
                        map2 = map6;
                        function2 = function6;
                        z4 = z10;
                        b1Var2 = b1Var4;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j7 = j4;
                        i26 = i3;
                        i27 = i4;
                        function2 = function1;
                        map2 = map;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        jVar3 = jVar2;
                        i28 = i17;
                        j9 = j3;
                        j10 = j5;
                        z5 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i21 = i19 | 3456;
                i24 = i21 | 1794048;
                if ((i6 & 12582912) != 0) {
                    if ((i7 & i18) == 0) {
                        i34 = 4194304;
                    } else {
                        i34 = 4194304;
                    }
                    i24 |= i34;
                }
                i25 = i24 | 100663296;
                if ((i12 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i12 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC6 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC6;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    } else {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC7 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC7;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    }
                    i0Var2.t();
                    Map map7 = map3;
                    i0Var = i0Var2;
                    boolean z11 = z7;
                    long j111 = j12;
                    Function1 function7 = function3;
                    long j112 = j6;
                    q5.c(hVar, qVar2, j112, j13, tVar4, j111, jVar2, j14, i33, z6, i32, i31, map7, function7, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                    j8 = j112;
                    j9 = j13;
                    tVar3 = tVar4;
                    j7 = j111;
                    jVar3 = jVar2;
                    j10 = j14;
                    i28 = i33;
                    z5 = z6;
                    i26 = i32;
                    i27 = i31;
                    map2 = map7;
                    function2 = function7;
                    z4 = z11;
                    b1Var2 = b1Var4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j7 = j4;
                    i26 = i3;
                    i27 = i4;
                    function2 = function1;
                    map2 = map;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    jVar3 = jVar2;
                    i28 = i17;
                    j9 = j3;
                    j10 = j5;
                    z5 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i9 = 224256 | i8;
            tVar2 = tVar;
            i12 = 114819072 | i9;
            i13 = i7 & 512;
            if (i13 != 0) {
                if ((805306368 & i5) == 0) {
                    jVar2 = jVar;
                    if (i0Var2.g(jVar2)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i12 |= i14;
                }
                i15 = i6 | 6;
                i16 = i7 & Barcode.FORMAT_PDF417;
                if (i16 != 0) {
                    i17 = i2;
                    i19 = i6 | 54;
                    i18 = 131072;
                } else {
                    i17 = i2;
                    if ((i6 & 48) == 0) {
                        i18 = 131072;
                        if (i0Var2.e(i17)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i15 |= i20;
                    } else {
                        i18 = 131072;
                    }
                    i19 = i15;
                }
                i21 = i19 | 384;
                i22 = i7 & 8192;
                if (i22 != 0) {
                    if ((i6 & 3072) == 0) {
                        if (i0Var2.e(i3)) {
                            i23 = Barcode.FORMAT_PDF417;
                        } else {
                            i23 = 1024;
                        }
                        i21 |= i23;
                    }
                    i24 = i21 | 1794048;
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & i18) == 0) {
                            i34 = 4194304;
                        } else {
                            i34 = 4194304;
                        }
                        i24 |= i34;
                    }
                    i25 = i24 | 100663296;
                    if ((i12 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i12 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC8 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC8;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        } else {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC9 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC9;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        }
                        i0Var2.t();
                        Map map8 = map3;
                        i0Var = i0Var2;
                        boolean z12 = z7;
                        long j113 = j12;
                        Function1 function8 = function3;
                        long j114 = j6;
                        q5.c(hVar, qVar2, j114, j13, tVar4, j113, jVar2, j14, i33, z6, i32, i31, map8, function8, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                        j8 = j114;
                        j9 = j13;
                        tVar3 = tVar4;
                        j7 = j113;
                        jVar3 = jVar2;
                        j10 = j14;
                        i28 = i33;
                        z5 = z6;
                        i26 = i32;
                        i27 = i31;
                        map2 = map8;
                        function2 = function8;
                        z4 = z12;
                        b1Var2 = b1Var4;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j7 = j4;
                        i26 = i3;
                        i27 = i4;
                        function2 = function1;
                        map2 = map;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        jVar3 = jVar2;
                        i28 = i17;
                        j9 = j3;
                        j10 = j5;
                        z5 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i21 = i19 | 3456;
                i24 = i21 | 1794048;
                if ((i6 & 12582912) != 0) {
                    if ((i7 & i18) == 0) {
                        i34 = 4194304;
                    } else {
                        i34 = 4194304;
                    }
                    i24 |= i34;
                }
                i25 = i24 | 100663296;
                if ((i12 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i12 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC10 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC10;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    } else {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC11 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC11;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    }
                    i0Var2.t();
                    Map map9 = map3;
                    i0Var = i0Var2;
                    boolean z13 = z7;
                    long j115 = j12;
                    Function1 function9 = function3;
                    long j116 = j6;
                    q5.c(hVar, qVar2, j116, j13, tVar4, j115, jVar2, j14, i33, z6, i32, i31, map9, function9, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                    j8 = j116;
                    j9 = j13;
                    tVar3 = tVar4;
                    j7 = j115;
                    jVar3 = jVar2;
                    j10 = j14;
                    i28 = i33;
                    z5 = z6;
                    i26 = i32;
                    i27 = i31;
                    map2 = map9;
                    function2 = function9;
                    z4 = z13;
                    b1Var2 = b1Var4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j7 = j4;
                    i26 = i3;
                    i27 = i4;
                    function2 = function1;
                    map2 = map;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    jVar3 = jVar2;
                    i28 = i17;
                    j9 = j3;
                    j10 = j5;
                    z5 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 = 920125440 | i9;
            jVar2 = jVar;
            i15 = i6 | 6;
            i16 = i7 & Barcode.FORMAT_PDF417;
            if (i16 != 0) {
                i17 = i2;
                i19 = i6 | 54;
                i18 = 131072;
            } else {
                i17 = i2;
                if ((i6 & 48) == 0) {
                    i18 = 131072;
                    if (i0Var2.e(i17)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i15 |= i20;
                } else {
                    i18 = 131072;
                }
                i19 = i15;
            }
            i21 = i19 | 384;
            i22 = i7 & 8192;
            if (i22 != 0) {
                if ((i6 & 3072) == 0) {
                    if (i0Var2.e(i3)) {
                        i23 = Barcode.FORMAT_PDF417;
                    } else {
                        i23 = 1024;
                    }
                    i21 |= i23;
                }
                i24 = i21 | 1794048;
                if ((i6 & 12582912) != 0) {
                    if ((i7 & i18) == 0) {
                        i34 = 4194304;
                    } else {
                        i34 = 4194304;
                    }
                    i24 |= i34;
                }
                i25 = i24 | 100663296;
                if ((i12 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i12 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC12 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC12;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    } else {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC13 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC13;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    }
                    i0Var2.t();
                    Map map10 = map3;
                    i0Var = i0Var2;
                    boolean z14 = z7;
                    long j117 = j12;
                    Function1 function10 = function3;
                    long j118 = j6;
                    q5.c(hVar, qVar2, j118, j13, tVar4, j117, jVar2, j14, i33, z6, i32, i31, map10, function10, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                    j8 = j118;
                    j9 = j13;
                    tVar3 = tVar4;
                    j7 = j117;
                    jVar3 = jVar2;
                    j10 = j14;
                    i28 = i33;
                    z5 = z6;
                    i26 = i32;
                    i27 = i31;
                    map2 = map10;
                    function2 = function10;
                    z4 = z14;
                    b1Var2 = b1Var4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j7 = j4;
                    i26 = i3;
                    i27 = i4;
                    function2 = function1;
                    map2 = map;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    jVar3 = jVar2;
                    i28 = i17;
                    j9 = j3;
                    j10 = j5;
                    z5 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i21 = i19 | 3456;
            i24 = i21 | 1794048;
            if ((i6 & 12582912) != 0) {
                if ((i7 & i18) == 0) {
                    i34 = 4194304;
                } else {
                    i34 = 4194304;
                }
                i24 |= i34;
            }
            i25 = i24 | 100663296;
            if ((i12 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i12 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC14 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC14;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                } else {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC15 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC15;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                }
                i0Var2.t();
                Map map11 = map3;
                i0Var = i0Var2;
                boolean z15 = z7;
                long j119 = j12;
                Function1 function11 = function3;
                long j1110 = j6;
                q5.c(hVar, qVar2, j1110, j13, tVar4, j119, jVar2, j14, i33, z6, i32, i31, map11, function11, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                j8 = j1110;
                j9 = j13;
                tVar3 = tVar4;
                j7 = j119;
                jVar3 = jVar2;
                j10 = j14;
                i28 = i33;
                z5 = z6;
                i26 = i32;
                i27 = i31;
                map2 = map11;
                function2 = function11;
                z4 = z15;
                b1Var2 = b1Var4;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j7 = j4;
                i26 = i3;
                i27 = i4;
                function2 = function1;
                map2 = map;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                jVar3 = jVar2;
                i28 = i17;
                j9 = j3;
                j10 = j5;
                z5 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 384;
        j6 = j2;
        i9 = i8 | 27648;
        i10 = i7 & 32;
        if (i10 != 0) {
            if ((196608 & i5) == 0) {
                tVar2 = tVar;
                if (i0Var2.g(tVar2)) {
                    i11 = 131072;
                } else {
                    i11 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i9 |= i11;
            }
            i12 = 114819072 | i9;
            i13 = i7 & 512;
            if (i13 != 0) {
                if ((805306368 & i5) == 0) {
                    jVar2 = jVar;
                    if (i0Var2.g(jVar2)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i12 |= i14;
                }
                i15 = i6 | 6;
                i16 = i7 & Barcode.FORMAT_PDF417;
                if (i16 != 0) {
                    i17 = i2;
                    i19 = i6 | 54;
                    i18 = 131072;
                } else {
                    i17 = i2;
                    if ((i6 & 48) == 0) {
                        i18 = 131072;
                        if (i0Var2.e(i17)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i15 |= i20;
                    } else {
                        i18 = 131072;
                    }
                    i19 = i15;
                }
                i21 = i19 | 384;
                i22 = i7 & 8192;
                if (i22 != 0) {
                    if ((i6 & 3072) == 0) {
                        if (i0Var2.e(i3)) {
                            i23 = Barcode.FORMAT_PDF417;
                        } else {
                            i23 = 1024;
                        }
                        i21 |= i23;
                    }
                    i24 = i21 | 1794048;
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & i18) == 0) {
                            i34 = 4194304;
                        } else {
                            i34 = 4194304;
                        }
                        i24 |= i34;
                    }
                    i25 = i24 | 100663296;
                    if ((i12 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i12 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC16 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC16;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        } else {
                            if (i35 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j6;
                            }
                            j12 = androidx.compose.ui.unit.o.f8739c;
                            if (i10 != 0) {
                                tVar2 = null;
                            }
                            if (i13 != 0) {
                                jVar2 = null;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i22 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i3;
                            }
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                            Map mapC17 = p0.c();
                            if ((i7 & i18) != 0) {
                                b1Var3 = (b1) i0Var2.k(q5.f5887a);
                                i25 &= -29360129;
                            } else {
                                b1Var3 = b1Var;
                            }
                            b1Var4 = b1Var3;
                            j6 = j11;
                            i30 = i25;
                            z6 = true;
                            i31 = 1;
                            i32 = i29;
                            tVar4 = tVar2;
                            map3 = mapC17;
                            i33 = i17;
                            z7 = true;
                            j13 = j12;
                            j14 = j13;
                        }
                        i0Var2.t();
                        Map map12 = map3;
                        i0Var = i0Var2;
                        boolean z16 = z7;
                        long j1111 = j12;
                        Function1 function12 = function3;
                        long j1112 = j6;
                        q5.c(hVar, qVar2, j1112, j13, tVar4, j1111, jVar2, j14, i33, z6, i32, i31, map12, function12, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                        j8 = j1112;
                        j9 = j13;
                        tVar3 = tVar4;
                        j7 = j1111;
                        jVar3 = jVar2;
                        j10 = j14;
                        i28 = i33;
                        z5 = z6;
                        i26 = i32;
                        i27 = i31;
                        map2 = map12;
                        function2 = function12;
                        z4 = z16;
                        b1Var2 = b1Var4;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        j7 = j4;
                        i26 = i3;
                        i27 = i4;
                        function2 = function1;
                        map2 = map;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        jVar3 = jVar2;
                        i28 = i17;
                        j9 = j3;
                        j10 = j5;
                        z5 = z;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = j.t(i5 | 1);
                                int iT2 = j.t(i6);
                                in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i21 = i19 | 3456;
                i24 = i21 | 1794048;
                if ((i6 & 12582912) != 0) {
                    if ((i7 & i18) == 0) {
                        i34 = 4194304;
                    } else {
                        i34 = 4194304;
                    }
                    i24 |= i34;
                }
                i25 = i24 | 100663296;
                if ((i12 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i12 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC18 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC18;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    } else {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC19 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC19;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    }
                    i0Var2.t();
                    Map map13 = map3;
                    i0Var = i0Var2;
                    boolean z17 = z7;
                    long j1113 = j12;
                    Function1 function13 = function3;
                    long j1114 = j6;
                    q5.c(hVar, qVar2, j1114, j13, tVar4, j1113, jVar2, j14, i33, z6, i32, i31, map13, function13, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                    j8 = j1114;
                    j9 = j13;
                    tVar3 = tVar4;
                    j7 = j1113;
                    jVar3 = jVar2;
                    j10 = j14;
                    i28 = i33;
                    z5 = z6;
                    i26 = i32;
                    i27 = i31;
                    map2 = map13;
                    function2 = function13;
                    z4 = z17;
                    b1Var2 = b1Var4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j7 = j4;
                    i26 = i3;
                    i27 = i4;
                    function2 = function1;
                    map2 = map;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    jVar3 = jVar2;
                    i28 = i17;
                    j9 = j3;
                    j10 = j5;
                    z5 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 = 920125440 | i9;
            jVar2 = jVar;
            i15 = i6 | 6;
            i16 = i7 & Barcode.FORMAT_PDF417;
            if (i16 != 0) {
                i17 = i2;
                i19 = i6 | 54;
                i18 = 131072;
            } else {
                i17 = i2;
                if ((i6 & 48) == 0) {
                    i18 = 131072;
                    if (i0Var2.e(i17)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i15 |= i20;
                } else {
                    i18 = 131072;
                }
                i19 = i15;
            }
            i21 = i19 | 384;
            i22 = i7 & 8192;
            if (i22 != 0) {
                if ((i6 & 3072) == 0) {
                    if (i0Var2.e(i3)) {
                        i23 = Barcode.FORMAT_PDF417;
                    } else {
                        i23 = 1024;
                    }
                    i21 |= i23;
                }
                i24 = i21 | 1794048;
                if ((i6 & 12582912) != 0) {
                    if ((i7 & i18) == 0) {
                        i34 = 4194304;
                    } else {
                        i34 = 4194304;
                    }
                    i24 |= i34;
                }
                i25 = i24 | 100663296;
                if ((i12 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i12 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC110 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC110;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    } else {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC111 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC111;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    }
                    i0Var2.t();
                    Map map14 = map3;
                    i0Var = i0Var2;
                    boolean z18 = z7;
                    long j1115 = j12;
                    Function1 function14 = function3;
                    long j1116 = j6;
                    q5.c(hVar, qVar2, j1116, j13, tVar4, j1115, jVar2, j14, i33, z6, i32, i31, map14, function14, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                    j8 = j1116;
                    j9 = j13;
                    tVar3 = tVar4;
                    j7 = j1115;
                    jVar3 = jVar2;
                    j10 = j14;
                    i28 = i33;
                    z5 = z6;
                    i26 = i32;
                    i27 = i31;
                    map2 = map14;
                    function2 = function14;
                    z4 = z18;
                    b1Var2 = b1Var4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j7 = j4;
                    i26 = i3;
                    i27 = i4;
                    function2 = function1;
                    map2 = map;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    jVar3 = jVar2;
                    i28 = i17;
                    j9 = j3;
                    j10 = j5;
                    z5 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i21 = i19 | 3456;
            i24 = i21 | 1794048;
            if ((i6 & 12582912) != 0) {
                if ((i7 & i18) == 0) {
                    i34 = 4194304;
                } else {
                    i34 = 4194304;
                }
                i24 |= i34;
            }
            i25 = i24 | 100663296;
            if ((i12 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i12 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC112 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC112;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                } else {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC113 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC113;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                }
                i0Var2.t();
                Map map15 = map3;
                i0Var = i0Var2;
                boolean z19 = z7;
                long j1117 = j12;
                Function1 function15 = function3;
                long j1118 = j6;
                q5.c(hVar, qVar2, j1118, j13, tVar4, j1117, jVar2, j14, i33, z6, i32, i31, map15, function15, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                j8 = j1118;
                j9 = j13;
                tVar3 = tVar4;
                j7 = j1117;
                jVar3 = jVar2;
                j10 = j14;
                i28 = i33;
                z5 = z6;
                i26 = i32;
                i27 = i31;
                map2 = map15;
                function2 = function15;
                z4 = z19;
                b1Var2 = b1Var4;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j7 = j4;
                i26 = i3;
                i27 = i4;
                function2 = function1;
                map2 = map;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                jVar3 = jVar2;
                i28 = i17;
                j9 = j3;
                j10 = j5;
                z5 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i9 = 224256 | i8;
        tVar2 = tVar;
        i12 = 114819072 | i9;
        i13 = i7 & 512;
        if (i13 != 0) {
            if ((805306368 & i5) == 0) {
                jVar2 = jVar;
                if (i0Var2.g(jVar2)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i12 |= i14;
            }
            i15 = i6 | 6;
            i16 = i7 & Barcode.FORMAT_PDF417;
            if (i16 != 0) {
                i17 = i2;
                i19 = i6 | 54;
                i18 = 131072;
            } else {
                i17 = i2;
                if ((i6 & 48) == 0) {
                    i18 = 131072;
                    if (i0Var2.e(i17)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i15 |= i20;
                } else {
                    i18 = 131072;
                }
                i19 = i15;
            }
            i21 = i19 | 384;
            i22 = i7 & 8192;
            if (i22 != 0) {
                if ((i6 & 3072) == 0) {
                    if (i0Var2.e(i3)) {
                        i23 = Barcode.FORMAT_PDF417;
                    } else {
                        i23 = 1024;
                    }
                    i21 |= i23;
                }
                i24 = i21 | 1794048;
                if ((i6 & 12582912) != 0) {
                    if ((i7 & i18) == 0) {
                        i34 = 4194304;
                    } else {
                        i34 = 4194304;
                    }
                    i24 |= i34;
                }
                i25 = i24 | 100663296;
                if ((i12 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i12 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC114 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC114;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    } else {
                        if (i35 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j6;
                        }
                        j12 = androidx.compose.ui.unit.o.f8739c;
                        if (i10 != 0) {
                            tVar2 = null;
                        }
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i22 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i3;
                        }
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                        Map mapC115 = p0.c();
                        if ((i7 & i18) != 0) {
                            b1Var3 = (b1) i0Var2.k(q5.f5887a);
                            i25 &= -29360129;
                        } else {
                            b1Var3 = b1Var;
                        }
                        b1Var4 = b1Var3;
                        j6 = j11;
                        i30 = i25;
                        z6 = true;
                        i31 = 1;
                        i32 = i29;
                        tVar4 = tVar2;
                        map3 = mapC115;
                        i33 = i17;
                        z7 = true;
                        j13 = j12;
                        j14 = j13;
                    }
                    i0Var2.t();
                    Map map16 = map3;
                    i0Var = i0Var2;
                    boolean z110 = z7;
                    long j1119 = j12;
                    Function1 function16 = function3;
                    long j11110 = j6;
                    q5.c(hVar, qVar2, j11110, j13, tVar4, j1119, jVar2, j14, i33, z6, i32, i31, map16, function16, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                    j8 = j11110;
                    j9 = j13;
                    tVar3 = tVar4;
                    j7 = j1119;
                    jVar3 = jVar2;
                    j10 = j14;
                    i28 = i33;
                    z5 = z6;
                    i26 = i32;
                    i27 = i31;
                    map2 = map16;
                    function2 = function16;
                    z4 = z110;
                    b1Var2 = b1Var4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    j7 = j4;
                    i26 = i3;
                    i27 = i4;
                    function2 = function1;
                    map2 = map;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    jVar3 = jVar2;
                    i28 = i17;
                    j9 = j3;
                    j10 = j5;
                    z5 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i5 | 1);
                            int iT2 = j.t(i6);
                            in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i21 = i19 | 3456;
            i24 = i21 | 1794048;
            if ((i6 & 12582912) != 0) {
                if ((i7 & i18) == 0) {
                    i34 = 4194304;
                } else {
                    i34 = 4194304;
                }
                i24 |= i34;
            }
            i25 = i24 | 100663296;
            if ((i12 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i12 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC116 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC116;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                } else {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC117 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC117;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                }
                i0Var2.t();
                Map map17 = map3;
                i0Var = i0Var2;
                boolean z111 = z7;
                long j11111 = j12;
                Function1 function17 = function3;
                long j11112 = j6;
                q5.c(hVar, qVar2, j11112, j13, tVar4, j11111, jVar2, j14, i33, z6, i32, i31, map17, function17, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                j8 = j11112;
                j9 = j13;
                tVar3 = tVar4;
                j7 = j11111;
                jVar3 = jVar2;
                j10 = j14;
                i28 = i33;
                z5 = z6;
                i26 = i32;
                i27 = i31;
                map2 = map17;
                function2 = function17;
                z4 = z111;
                b1Var2 = b1Var4;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j7 = j4;
                i26 = i3;
                i27 = i4;
                function2 = function1;
                map2 = map;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                jVar3 = jVar2;
                i28 = i17;
                j9 = j3;
                j10 = j5;
                z5 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 = 920125440 | i9;
        jVar2 = jVar;
        i15 = i6 | 6;
        i16 = i7 & Barcode.FORMAT_PDF417;
        if (i16 != 0) {
            i17 = i2;
            i19 = i6 | 54;
            i18 = 131072;
        } else {
            i17 = i2;
            if ((i6 & 48) == 0) {
                i18 = 131072;
                if (i0Var2.e(i17)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i15 |= i20;
            } else {
                i18 = 131072;
            }
            i19 = i15;
        }
        i21 = i19 | 384;
        i22 = i7 & 8192;
        if (i22 != 0) {
            if ((i6 & 3072) == 0) {
                if (i0Var2.e(i3)) {
                    i23 = Barcode.FORMAT_PDF417;
                } else {
                    i23 = 1024;
                }
                i21 |= i23;
            }
            i24 = i21 | 1794048;
            if ((i6 & 12582912) != 0) {
                if ((i7 & i18) == 0) {
                    i34 = 4194304;
                } else {
                    i34 = 4194304;
                }
                i24 |= i34;
            }
            i25 = i24 | 100663296;
            if ((i12 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i12 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC118 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC118;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                } else {
                    if (i35 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j6;
                    }
                    j12 = androidx.compose.ui.unit.o.f8739c;
                    if (i10 != 0) {
                        tVar2 = null;
                    }
                    if (i13 != 0) {
                        jVar2 = null;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i22 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i3;
                    }
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                    Map mapC119 = p0.c();
                    if ((i7 & i18) != 0) {
                        b1Var3 = (b1) i0Var2.k(q5.f5887a);
                        i25 &= -29360129;
                    } else {
                        b1Var3 = b1Var;
                    }
                    b1Var4 = b1Var3;
                    j6 = j11;
                    i30 = i25;
                    z6 = true;
                    i31 = 1;
                    i32 = i29;
                    tVar4 = tVar2;
                    map3 = mapC119;
                    i33 = i17;
                    z7 = true;
                    j13 = j12;
                    j14 = j13;
                }
                i0Var2.t();
                Map map18 = map3;
                i0Var = i0Var2;
                boolean z112 = z7;
                long j11113 = j12;
                Function1 function18 = function3;
                long j11114 = j6;
                q5.c(hVar, qVar2, j11114, j13, tVar4, j11113, jVar2, j14, i33, z6, i32, i31, map18, function18, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
                j8 = j11114;
                j9 = j13;
                tVar3 = tVar4;
                j7 = j11113;
                jVar3 = jVar2;
                j10 = j14;
                i28 = i33;
                z5 = z6;
                i26 = i32;
                i27 = i31;
                map2 = map18;
                function2 = function18;
                z4 = z112;
                b1Var2 = b1Var4;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                j7 = j4;
                i26 = i3;
                i27 = i4;
                function2 = function1;
                map2 = map;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                jVar3 = jVar2;
                i28 = i17;
                j9 = j3;
                j10 = j5;
                z5 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i5 | 1);
                        int iT2 = j.t(i6);
                        in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i21 = i19 | 3456;
        i24 = i21 | 1794048;
        if ((i6 & 12582912) != 0) {
            if ((i7 & i18) == 0) {
                i34 = 4194304;
            } else {
                i34 = 4194304;
            }
            i24 |= i34;
        }
        i25 = i24 | 100663296;
        if ((i12 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var2.Z(i12 & 1, z3)) {
            i0Var2.e0();
            if ((i5 & 1) != 0) {
                if (i35 != 0) {
                    j11 = androidx.compose.ui.graphics.a0.f7015k;
                } else {
                    j11 = j6;
                }
                j12 = androidx.compose.ui.unit.o.f8739c;
                if (i10 != 0) {
                    tVar2 = null;
                }
                if (i13 != 0) {
                    jVar2 = null;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i22 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i3;
                }
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                    i0Var2.t0(objU);
                }
                function3 = (Function1) objU;
                Map mapC1110 = p0.c();
                if ((i7 & i18) != 0) {
                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                    i25 &= -29360129;
                } else {
                    b1Var3 = b1Var;
                }
                b1Var4 = b1Var3;
                j6 = j11;
                i30 = i25;
                z6 = true;
                i31 = 1;
                i32 = i29;
                tVar4 = tVar2;
                map3 = mapC1110;
                i33 = i17;
                z7 = true;
                j13 = j12;
                j14 = j13;
            } else {
                if (i35 != 0) {
                    j11 = androidx.compose.ui.graphics.a0.f7015k;
                } else {
                    j11 = j6;
                }
                j12 = androidx.compose.ui.unit.o.f8739c;
                if (i10 != 0) {
                    tVar2 = null;
                }
                if (i13 != 0) {
                    jVar2 = null;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i22 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i3;
                }
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(20);
                    i0Var2.t0(objU);
                }
                function3 = (Function1) objU;
                Map mapC1111 = p0.c();
                if ((i7 & i18) != 0) {
                    b1Var3 = (b1) i0Var2.k(q5.f5887a);
                    i25 &= -29360129;
                } else {
                    b1Var3 = b1Var;
                }
                b1Var4 = b1Var3;
                j6 = j11;
                i30 = i25;
                z6 = true;
                i31 = 1;
                i32 = i29;
                tVar4 = tVar2;
                map3 = mapC1111;
                i33 = i17;
                z7 = true;
                j13 = j12;
                j14 = j13;
            }
            i0Var2.t();
            Map map19 = map3;
            i0Var = i0Var2;
            boolean z113 = z7;
            long j11115 = j12;
            Function1 function19 = function3;
            long j11116 = j6;
            q5.c(hVar, qVar2, j11116, j13, tVar4, j11115, jVar2, j14, i33, z6, i32, i31, map19, function19, b1.b(b1Var4, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z7), null, 16252927), i0Var, i12 & 2147483646, (i30 & 65534) | ((i30 >> 3) & 458752) | ((i30 << 3) & 3670016), 0);
            j8 = j11116;
            j9 = j13;
            tVar3 = tVar4;
            j7 = j11115;
            jVar3 = jVar2;
            j10 = j14;
            i28 = i33;
            z5 = z6;
            i26 = i32;
            i27 = i31;
            map2 = map19;
            function2 = function19;
            z4 = z113;
            b1Var2 = b1Var4;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            j7 = j4;
            i26 = i3;
            i27 = i4;
            function2 = function1;
            map2 = map;
            b1Var2 = b1Var;
            z4 = z2;
            tVar3 = tVar2;
            j8 = j6;
            jVar3 = jVar2;
            i28 = i17;
            j9 = j3;
            j10 = j5;
            z5 = z;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(i5 | 1);
                    int iT2 = j.t(i6);
                    in.swiggy.android.commons.utils.c.q(hVar, qVar, j8, j9, tVar3, j7, jVar3, j10, i28, z5, i26, i27, function2, map2, b1Var2, z4, (m) obj, iT, iT2, i7);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static androidx.core.os.i t(androidx.core.os.i iVar, androidx.core.os.i iVar2) {
        if (iVar == null || iVar.f9805a.f9806a.isEmpty()) {
            return androidx.core.os.i.b;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i2 = 0;
        while (i2 < iVar2.c() + iVar.c()) {
            Locale localeB = i2 < iVar.c() ? iVar.b(i2) : iVar2.b(i2 - iVar.c());
            if (localeB != null) {
                linkedHashSet.add(localeB);
            }
            i2++;
        }
        return new androidx.core.os.i(new androidx.core.os.j(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
    }

    public static com.google.android.play.core.splitinstall.a u(Context context) {
        com.google.android.material.snackbar.e eVar;
        synchronized (com.google.android.play.core.splitinstall.o.class) {
            try {
                if (com.google.android.play.core.splitinstall.o.f22828a == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    com.google.android.play.core.splitinstall.o.f22828a = new com.google.android.material.snackbar.e(new com.amazon.android.apay.commonlibrary.browsinglib.browsing.c(context, false));
                }
                eVar = com.google.android.play.core.splitinstall.o.f22828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (com.google.android.play.core.splitinstall.a) ((com.google.android.play.core.splitinstall.internal.n) eVar.b).mo238zza();
    }

    public static final androidx.compose.ui.q v(androidx.compose.ui.q qVar, float f2, float f3, y2 y2Var, long j2, androidx.compose.ui.unit.g gVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        qVar.getClass();
        y2Var.getClass();
        Float fValueOf = null;
        androidx.compose.ui.unit.g gVar2 = (i3 & 16) != 0 ? null : gVar;
        if (gVar2 == null) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(-1366571715);
            i0Var.s(false);
        } else {
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(-1366571714);
            float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(gVar2.f8729a);
            i0Var2.s(false);
            fValueOf = Float.valueOf(fV0);
        }
        Pair[] pairArr = {new Pair(Float.valueOf(0.25f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(f2, j2, 14))), new Pair(Float.valueOf(0.4995f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(f3, j2, 14))), new Pair(Float.valueOf(0.5005f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(f3, j2, 14))), new Pair(Float.valueOf(0.75f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(f2, j2, 14)))};
        androidx.compose.ui.q qVarJ = androidx.compose.ui.graphics.i0.j(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 458751);
        i0 i0Var3 = (i0) mVar;
        boolean zG = i0Var3.g(fValueOf) | ((((i2 & 7168) ^ 3072) > 2048 && i0Var3.g(y2Var)) || (i2 & 3072) == 2048) | i0Var3.i(pairArr);
        Object objU = i0Var3.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new in.swiggy.android.dls.compose.filterchip.dropdown.a(10, fValueOf, y2Var, pairArr);
            i0Var3.t0(objU);
        }
        return androidx.compose.ui.draw.h.b(qVarJ, (Function1) objU);
    }

    public static final long w(float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = f7 - f2;
        float f9 = -f3;
        float f10 = ((f4 * f8) - (f5 * f9)) + f2 + f6;
        float f11 = f4 * f9;
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11 + (f5 * f8) + f3)) & 4294967295L);
    }

    public static void x(ICartService iCartService) {
        in.swiggy.android.tejas.oldapi.models.cart.v0 v0VarJ0;
        String str;
        in.swiggy.android.tejas.oldapi.models.cart.v0 v0VarJ1;
        in.swiggy.android.tejas.feature.cart.a aVar;
        Message message;
        Popup inline;
        iCartService.getClass();
        if (iCartService.getCart() == null || iCartService.getCart().j0() == null) {
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        String message2 = (cart == null || (v0VarJ1 = cart.j0()) == null || (aVar = v0VarJ1.cancellationMessage) == null || (message = aVar.getMessage()) == null || (inline = message.getInline()) == null) ? null : inline.getMessage();
        if (message2 != null) {
            message2.length();
        }
        iCartService.getCart().M().getClass();
        iCartService.getCart().M().getClass();
        iCartService.getCart().f0();
        iCartService.getCart().M().getClass();
        iCartService.getCart().M().getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService.getCart();
        if (cart2 != null && (v0VarJ0 = cart2.j0()) != null && (str = v0VarJ0.discountMessage) != null) {
            StringsKt.u0(str).toString();
        }
        String str2 = iCartService.getCart().j0().discountMessageType;
        String str3 = iCartService.getCart().j0().mCouponCode;
    }

    public static String y(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("is_html_cache_eligible");
        return value == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : value;
    }

    public static int z(AppType appType) {
        appType.getClass();
        return in.swiggy.android.apputils.a.f30267a[appType.ordinal()] == 1 ? in.swiggy.dls.componentkit.f.profile_icon_toing : in.swiggy.dls.componentkit.f.dls_ck_ic_profile;
    }

    public int B(View view) {
        return 0;
    }

    public int C() {
        return 0;
    }

    public abstract void O(int i2);

    public abstract void P(View view, int i2, int i3);

    public abstract void Q(View view, float f2, float f3);

    public abstract boolean c0(View view, int i2);

    public abstract int r(View view, int i2);

    public abstract int s(View view, int i2);

    public void N(View view, int i2) {
    }
}
