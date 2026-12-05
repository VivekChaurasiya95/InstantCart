package in.swiggy.android.menupage.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.s0;
import androidx.compose.material.f0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.fragment.app.FragmentActivity;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.a0;
import coil.request.CachePolicy;
import coil.request.k;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.engine.GlideException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.t7;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.collection.c0;
import in.swiggy.android.feature.home.SyncAdIdWorker;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerBottomSheet;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerCollection;
import in.swiggy.android.splashold.fragment.SplashLocationFragment;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import io.ktor.http.n;
import io.ktor.http.y;
import io.ktor.http.z;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f56306a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f56307c;

    public static final void A(y yVar, String str) {
        List listG0;
        yVar.getClass();
        if (StringsKt.T(str)) {
            listG0 = EmptyList.f87280a;
        } else {
            listG0 = str.equals(RemoteSettings.FORWARD_SLASH_STRING) ? z.f86241a : CollectionsKt.G0(StringsKt.d0(str, new char[]{IOUtils.DIR_SEPARATOR_UNIX}));
        }
        listG0.getClass();
        yVar.f86238h = listG0;
    }

    public static void B(PopupWindow popupWindow) {
        popupWindow.setWindowLayoutType(2);
    }

    public static final void C(LinearLayout linearLayout, Boolean bool, Boolean bool2, c0 c0Var) {
        linearLayout.getClass();
        if (c0Var == null) {
            return;
        }
        linearLayout.animate().cancel();
        if (bool2.booleanValue()) {
            if (linearLayout.getVisibility() != 8) {
                linearLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                linearLayout.setTranslationY(-linearLayout.getHeight());
                linearLayout.setVisibility(8);
            }
            c0Var.invoke(Boolean.TRUE);
            return;
        }
        if (!bool.booleanValue()) {
            if (linearLayout.getVisibility() == 8 && linearLayout.getAlpha() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                c0Var.invoke(Boolean.FALSE);
                return;
            } else {
                linearLayout.animate().setDuration(400L).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-linearLayout.getHeight()).withEndAction(new in.swiggy.android.imPdp.views.g(11, linearLayout, c0Var)).start();
                return;
            }
        }
        linearLayout.setVisibility(0);
        if (linearLayout.getAlpha() == 1.0f && linearLayout.getTranslationY() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            c0Var.invoke(Boolean.TRUE);
            return;
        }
        if (linearLayout.getTranslationY() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            linearLayout.setTranslationY(-linearLayout.getHeight());
        }
        linearLayout.animate().setDuration(400L).alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).withEndAction(new in.swiggy.android.imOverlay.ui.b(c0Var, 5)).start();
    }

    public static final boolean D(Set set) {
        set.getClass();
        Set set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            in.swiggy.android.dish.impl.c cVar = ((t7) it.next()).f40346a;
            if (cVar.f43728a) {
                cVar.a();
                return true;
            }
        }
        return false;
    }

    public static void E(Context context, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("ad_id_sync_time_in_minutes");
        long j2 = value != null ? Long.parseLong(value) : Long.parseLong("360");
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            m.l(m.y(applicationContext, m.o0(iFeatureFlags)), "SyncAdIdWorker", ExistingPeriodicWorkPolicy.UPDATE, (a0) new androidx.work.z(SyncAdIdWorker.class, j2, TimeUnit.MINUTES).b());
        }
    }

    public static final void F(DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2) {
        dlsTextView.getClass();
        if (doTextInfoV2 == null) {
            dlsTextView.setText("");
            dlsTextView.setVisibility(8);
        } else {
            dlsTextView.setVisibility(0);
            DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView, doTextInfoV2);
            dlsTextView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            dlsTextView.animate().alpha(1.0f).setDuration(900L).start();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public static final androidx.compose.ui.platform.a1 G(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public static final float H(float f2, Resources resources) {
        return TypedValue.applyDimension(1, f2, resources != null ? resources.getDisplayMetrics() : null);
    }

    public static final float I(int i2, Resources resources) {
        resources.getClass();
        return TypedValue.applyDimension(1, i2, resources.getDisplayMetrics());
    }

    public static final void a(LatLng latLng, final CameraPosition cameraPosition, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        y2 y2Var;
        Object objH;
        LatLng latLng2 = latLng;
        cameraPosition.getClass();
        float f2 = cameraPosition.b;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-873732345);
        int i3 = (i0Var2.i(latLng2) ? 4 : 2) | i2 | (i0Var2.i(cameraPosition) ? 32 : 16);
        final int i4 = 0;
        final int i5 = 1;
        int i6 = 5;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean zD = i0Var2.d(f2);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zD || objU == w0Var) {
                objU = t.h(new Function0() { // from class: in.swiggy.android.atlas.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i4;
                        CameraPosition cameraPosition2 = cameraPosition;
                        switch (i7) {
                            case 0:
                                float f3 = cameraPosition2.b;
                                return Double.valueOf(f3 < 18.0f ? Math.pow(2.0d, 18.0f - f3) : 1.0d);
                            default:
                                float f4 = cameraPosition2.b;
                                return Double.valueOf(f4 > 18.0f ? Math.pow(2.0d, f4 - 18.0f) : 1.0d);
                        }
                    }
                });
                i0Var2.t0(objU);
            }
            y2 y2Var2 = (y2) objU;
            boolean zD2 = i0Var2.d(f2);
            Object objU2 = i0Var2.U();
            if (zD2 || objU2 == w0Var) {
                objU2 = t.h(new Function0() { // from class: in.swiggy.android.atlas.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i5;
                        CameraPosition cameraPosition2 = cameraPosition;
                        switch (i7) {
                            case 0:
                                float f3 = cameraPosition2.b;
                                return Double.valueOf(f3 < 18.0f ? Math.pow(2.0d, 18.0f - f3) : 1.0d);
                            default:
                                float f4 = cameraPosition2.b;
                                return Double.valueOf(f4 > 18.0f ? Math.pow(2.0d, f4 - 18.0f) : 1.0d);
                        }
                    }
                });
                i0Var2.t0(objU2);
            }
            y2 y2Var3 = (y2) objU2;
            h0 h0VarB = u1.b(u1.h(null, i0Var2, 1), 2.0f, 20.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(2000, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), null, i0Var2, 4536, 8);
            boolean zC = i0Var2.c(((Number) y2Var2.getValue()).doubleValue()) | i0Var2.c(((Number) y2Var3.getValue()).doubleValue());
            Object objU3 = i0Var2.U();
            if (zC || objU3 == w0Var) {
                y2Var = y2Var2;
                objH = t.h(new in.swiggy.android.atlas.b(y2Var, y2Var3, 0));
                i0Var2.t0(objH);
            } else {
                objH = objU3;
                y2Var = y2Var2;
            }
            y2 y2Var4 = (y2) objH;
            boolean zC2 = i0Var2.c(((Number) y2Var.getValue()).doubleValue()) | i0Var2.c(((Number) y2Var3.getValue()).doubleValue()) | i0Var2.d(((Number) ((w2) h0VarB.f2554d).getValue()).floatValue());
            Object objU4 = i0Var2.U();
            if (zC2 || objU4 == w0Var) {
                objU4 = t.h(new in.swiggy.android.accounts.components.ui.header.m(i6, h0VarB, y2Var, y2Var3));
                i0Var2.t0(objU4);
            }
            int i7 = i3 & 14;
            com.google.maps.android.compose.d.a(latLng2, androidx.compose.ui.graphics.i0.c(4280910591L), ((Number) y2Var4.getValue()).doubleValue(), androidx.compose.ui.graphics.i0.c(4280910591L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, i0Var2, i7 | 805331328, 1506);
            latLng2 = latLng;
            com.google.maps.android.compose.d.a(latLng2, androidx.compose.ui.graphics.i0.b(1713996543), ((Number) ((y2) objU4).getValue()).doubleValue(), 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, i0Var2, i7 | 806879616, 1458);
            i0Var = i0Var2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(latLng2, cameraPosition, i2, i6);
        }
    }

    public static final int b(boolean z, boolean z2, boolean z3) {
        return (z ? 1 : 0) | ((z2 ? 1 : 0) << 1) | ((z3 ? 1 : 0) << 2);
    }

    public static final void c(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.internal.f fVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(679967105);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            fVar2 = fVar;
            f0.i(in.swiggy.android.composer.theme.colors.a.f38995a, in.swiggy.android.composer.theme.typography.a.f39003a, null, fVar2, i0Var, 3126, 4);
        } else {
            fVar2 = fVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s0(fVar2, i2, 9);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void d(y yVar, StringBuilder sb) {
        List listC;
        sb.append(yVar.d().f86106a);
        String str = yVar.d().f86106a;
        switch (str.hashCode()) {
            case -1081572750:
                if (str.equals("mailto")) {
                    StringBuilder sb2 = new StringBuilder();
                    String str2 = yVar.f86235e;
                    String str3 = yVar.f86236f;
                    if (str2 != null) {
                        sb2.append(str2);
                        if (str3 != null) {
                            sb2.append(':');
                            sb2.append(str3);
                        }
                        sb2.append("@");
                    }
                    CharSequence string = sb2.toString();
                    CharSequence charSequence = yVar.f86232a;
                    sb.append(":");
                    sb.append(string);
                    sb.append(charSequence);
                    return;
                }
                break;
            case 114715:
                if (str.equals("tel")) {
                    CharSequence charSequence2 = yVar.f86232a;
                    sb.append(":");
                    sb.append(charSequence2);
                    return;
                }
                break;
            case 3076010:
                if (str.equals("data")) {
                    CharSequence charSequence3 = yVar.f86232a;
                    sb.append(":");
                    sb.append(charSequence3);
                    return;
                }
                break;
            case 3143036:
                if (str.equals("file")) {
                    CharSequence charSequence4 = yVar.f86232a;
                    String strQ = q(yVar);
                    sb.append("://");
                    sb.append(charSequence4);
                    if (!StringsKt.h0(strQ, IOUtils.DIR_SEPARATOR_UNIX)) {
                        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                    }
                    sb.append((CharSequence) strQ);
                    return;
                }
                break;
            case 92611469:
                if (str.equals("about")) {
                    CharSequence charSequence5 = yVar.f86232a;
                    sb.append(":");
                    sb.append(charSequence5);
                    return;
                }
                break;
        }
        sb.append("://");
        sb.append(n(yVar));
        String strQ2 = q(yVar);
        n nVar = yVar.f86239i;
        boolean z = yVar.b;
        strQ2.getClass();
        nVar.getClass();
        if (!StringsKt.T(strQ2) && !x.x(strQ2, RemoteSettings.FORWARD_SLASH_STRING, false)) {
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        }
        sb.append((CharSequence) strQ2);
        if (!((Map) nVar.b).isEmpty() || z) {
            sb.append("?");
        }
        Set<Map.Entry> setA = nVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setA) {
            String str4 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listC = kotlin.collections.z.c(new Pair(str4, null));
            } else {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Pair(str4, (String) it.next()));
                }
                listC = arrayList2;
            }
            kotlin.collections.f0.u(listC, arrayList);
        }
        CollectionsKt.Z(arrayList, sb, "&", new io.ktor.client.b(4), 60);
        if (yVar.f86237g.length() > 0) {
            sb.append('#');
            sb.append(yVar.f86237g);
        }
    }

    public static void e(Context context, Throwable th) {
        try {
            com.google.android.gms.common.internal.c0.i(context);
        } catch (Exception e2) {
            LogInstrumentation.e("CrashUtils", "Error adding exception to DropBox!", e2);
        }
    }

    public static final String f(String str, String str2, List list, int i2, MenuItem menuItem) {
        list.getClass();
        menuItem.getClass();
        return i.j(i.o(i.n(i.k(str, "restaurantid", str2), list), String.valueOf(i2)), menuItem);
    }

    public static final k g(int i2, int i3, Context context, String str) {
        context.getClass();
        str.getClass();
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        String strM = in.swiggy.android.commons.utils.imageutil.g.m(i2, i3, 480, null, str, false, false, false, false);
        coil.request.i iVar = new coil.request.i(context);
        iVar.f13340c = strM;
        iVar.f(strM);
        iVar.f13344g = strM;
        CachePolicy cachePolicy = CachePolicy.ENABLED;
        iVar.p = cachePolicy;
        iVar.q = cachePolicy;
        return iVar.b();
    }

    public static void h(int i2, long[] jArr, long[] jArr2) {
        jArr2[i2] = jArr[0];
        jArr2[i2 + 1] = jArr[1];
        jArr2[i2 + 2] = jArr[2];
        jArr2[i2 + 3] = jArr[3];
        jArr2[i2 + 4] = jArr[4];
        jArr2[i2 + 5] = jArr[5];
        jArr2[i2 + 6] = jArr[6];
    }

    public static final void i(MenuNavEntryBottomSheetDialogFragment menuNavEntryBottomSheetDialogFragment, String str) {
        try {
            FirebaseCrashlytics.getInstance().recordException(new IllegalStateException(str.concat(" dismissed: launchBundle was null")));
        } catch (Exception e2) {
            w.l(str, e2);
        }
        try {
            menuNavEntryBottomSheetDialogFragment.dismissAllowingStateLoss();
        } catch (Exception e3) {
            w.l(str, e3);
        }
    }

    public static final float j(float f2, Context context) {
        Resources resources;
        return TypedValue.applyDimension(1, f2, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
    }

    public static final float k(Context context, int i2) {
        Resources resources;
        return TypedValue.applyDimension(1, i2, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
    }

    public static final Float l(String str) {
        String value;
        str.getClass();
        kotlin.text.n nVarB = new Regex("\\d+(\\.\\d+)?").b(str);
        if (nVarB == null || (value = nVarB.getValue()) == null) {
            return null;
        }
        return kotlin.text.w.g(value);
    }

    public static String m(long j2, long j3, long j4, String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 68696666) {
                if (iHashCode != 73463418) {
                    if (iHashCode == 2138002304 && str.equals("HH:MM:SS")) {
                        return String.format("%02dh %02dm %02ds", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)}, 3));
                    }
                } else if (str.equals("MM:SS")) {
                    return String.format("%02dm %02ds", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4)}, 2));
                }
            } else if (str.equals("HH:MM")) {
                return String.format("%02dh %02dm", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
            }
        }
        return String.format("%02dh %02dm %02ds", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)}, 3));
    }

    public static final String n(y yVar) {
        yVar.getClass();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        String str = yVar.f86235e;
        String str2 = yVar.f86236f;
        if (str != null) {
            sb2.append(str);
            if (str2 != null) {
                sb2.append(':');
                sb2.append(str2);
            }
            sb2.append("@");
        }
        sb.append(sb2.toString());
        sb.append(yVar.f86232a);
        int i2 = yVar.f86233c;
        if (i2 != 0 && i2 != yVar.d().b) {
            sb.append(":");
            sb.append(String.valueOf(yVar.f86233c));
        }
        return sb.toString();
    }

    public static final androidx.compose.ui.g o(int i2) {
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        com.swiggy.android.dw.schema.properties.f.Companion.getClass();
        if (i2 == 1) {
            return gVar;
        }
        if (i2 == 2) {
            return androidx.compose.ui.b.b;
        }
        if (i2 == 3) {
            return androidx.compose.ui.b.f6880c;
        }
        if (i2 == 4) {
            return androidx.compose.ui.b.f6881d;
        }
        if (i2 == 5) {
            return androidx.compose.ui.b.f6882e;
        }
        if (i2 == 6) {
            return androidx.compose.ui.b.f6883f;
        }
        if (i2 == 7) {
            return androidx.compose.ui.b.f6884g;
        }
        if (i2 == 8) {
            return androidx.compose.ui.b.f6885h;
        }
        return i2 == 9 ? androidx.compose.ui.b.f6886i : gVar;
    }

    public static int p(SharedPreferences sharedPreferences) {
        return Integer.valueOf(sharedPreferences.getInt("DeCXFTUETooltipShownCountV2", 0)).intValue();
    }

    public static final String q(y yVar) {
        List list = yVar.f86238h;
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) CollectionsKt.U(list)).length() == 0 ? RemoteSettings.FORWARD_SLASH_STRING : (String) CollectionsKt.U(list);
        }
        return CollectionsKt.b0(list, RemoteSettings.FORWARD_SLASH_STRING, null, null, null, 62);
    }

    public static final String r(Throwable th) {
        String message;
        String message2;
        Object next;
        if (th instanceof GlideException) {
            GlideException glideException = (GlideException) th;
            ArrayList arrayListD = glideException.d();
            if (!arrayListD.isEmpty()) {
                Iterator it = arrayListD.iterator();
                while (it.hasNext()) {
                    if (((Throwable) it.next()) instanceof SocketTimeoutException) {
                        return "Timeout while loading image";
                    }
                }
            }
            ArrayList arrayListD2 = glideException.d();
            if (!arrayListD2.isEmpty()) {
                Iterator it2 = arrayListD2.iterator();
                while (it2.hasNext()) {
                    if (((Throwable) it2.next()) instanceof UnknownHostException) {
                        return "Host not found";
                    }
                }
            }
            ArrayList arrayListD3 = glideException.d();
            if (!arrayListD3.isEmpty()) {
                Iterator it3 = arrayListD3.iterator();
                while (it3.hasNext()) {
                    if (((Throwable) it3.next()) instanceof SocketException) {
                        return "Connection aborted due to network issue";
                    }
                }
            }
            ArrayList arrayListD4 = glideException.d();
            if (!arrayListD4.isEmpty()) {
                Iterator it4 = arrayListD4.iterator();
                while (it4.hasNext()) {
                    if (((Throwable) it4.next()) instanceof ConnectException) {
                        return "Failed to connect to server";
                    }
                }
            }
            ArrayList arrayListD5 = glideException.d();
            if (!arrayListD5.isEmpty()) {
                Iterator it5 = arrayListD5.iterator();
                while (it5.hasNext()) {
                    if (((Throwable) it5.next()) instanceof HttpException) {
                        Iterator it6 = glideException.d().iterator();
                        do {
                            if (!it6.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it6.next();
                        } while (!(((Throwable) next) instanceof HttpException));
                        HttpException httpException = next instanceof HttpException ? (HttpException) next : null;
                        return defpackage.w.j(httpException != null ? Integer.valueOf(httpException.f15105a) : "Unknown Error", "HTTP error ");
                    }
                }
            }
            Throwable th2 = (Throwable) CollectionsKt.firstOrNull(glideException.d());
            if (th2 != null && (message2 = th2.getMessage()) != null && !StringsKt.T(message2)) {
                return message2;
            }
        } else {
            if (th instanceof SocketTimeoutException) {
                return "Timeout while loading image";
            }
            if (th instanceof UnknownHostException) {
                return "Host not found";
            }
            if (th instanceof SocketException) {
                return "Connection aborted due to network issue";
            }
            if (th instanceof ConnectException) {
                return "Failed to connect to server";
            }
            if (th instanceof HttpException) {
                return androidx.camera.camera2.internal.l.i(((HttpException) th).f15105a, "HTTP error ");
            }
            if (th != null && (message = th.getMessage()) != null && !StringsKt.T(message)) {
                return message;
            }
        }
        return "Unknown Error";
    }

    public static MenuFragmentV4 s(String str, String[] strArr, PostableMenuRequest postableMenuRequest, String str2, String str3, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        MenuFragmentV4 menuFragmentV4 = new MenuFragmentV4();
        bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
        bundle.putStringArray("category_tab", strArr);
        bundle.putParcelable("postable_data", postableMenuRequest);
        bundle.putString("launchReferrer", str2);
        bundle.putString("source", str3);
        menuFragmentV4.setArguments(bundle);
        return menuFragmentV4;
    }

    public static in.swiggy.android.ondevicellm.food.i t() {
        return (in.swiggy.android.ondevicellm.food.i) in.swiggy.android.ondevicellm.food.i.f61146c.getF87262a();
    }

    public static final String u(int i2, String str) {
        if (str != null) {
            return str.length() > i2 ? androidx.camera.camera2.internal.l.o(StringsKt.w0(kotlin.text.b0.I(i2, str)).toString(), "...") : StringsKt.w0(str).toString();
        }
        return null;
    }

    public static final String v(int i2, String str) {
        if (str == null) {
            return null;
        }
        if (str.length() > i2) {
            return androidx.camera.camera2.internal.l.o(StringsKt.w0(kotlin.text.b0.I(i2, str)).toString(), "...,");
        }
        return x.p(str, ",", false) ? str : str.concat(",");
    }

    public static String w(String str) {
        Object failure;
        if (StringsKt.T(str)) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new JSONObject(str).optString("itemId");
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str2 = (String) failure;
        if (str2 == null || StringsKt.T(str2)) {
            return null;
        }
        return str2;
    }

    public static SplashLocationFragment x() {
        return new SplashLocationFragment();
    }

    public static void y(HashMap map, ArrayList arrayList, FragmentActivity fragmentActivity) {
        fragmentActivity.getClass();
        if (fragmentActivity.getSupportFragmentManager().findFragmentByTag("GridMarkerBottomSheet") != null) {
            return;
        }
        Object obj = map != null ? map.get("grid_marker_data") : null;
        GridMarkerCollection gridMarkerCollection = obj instanceof GridMarkerCollection ? (GridMarkerCollection) obj : null;
        Object obj2 = map != null ? map.get("grid_marker_position") : null;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (gridMarkerCollection != null) {
            GridMarkerBottomSheet gridMarkerBottomSheet = new GridMarkerBottomSheet();
            gridMarkerBottomSheet.H1(true, false, true, false);
            Bundle bundle = new Bundle();
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "grid_marker_data", gridMarkerCollection);
            bundle.putInt("grid_marker_position", iIntValue);
            if (arrayList != null) {
                in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentData", arrayList);
            }
            gridMarkerBottomSheet.setArguments(bundle);
            in.swiggy.android.dodineoutwidgets.di.a.M(gridMarkerBottomSheet, fragmentActivity.getSupportFragmentManager(), "GridMarkerBottomSheet", false);
        }
    }

    public static final void z(DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2, boolean z) {
        dlsTextView.getClass();
        doTextInfoV2.getClass();
        boolean z2 = doTextInfoV2.f79603d;
        if (z) {
            dlsTextView.setVisibility(z2 ? 0 : 8);
        } else {
            dlsTextView.setVisibility(z2 ? 0 : 4);
        }
        dlsTextView.setText(doTextInfoV2.f79601a);
        dlsTextView.setTextColor(doTextInfoV2.b);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }
}
