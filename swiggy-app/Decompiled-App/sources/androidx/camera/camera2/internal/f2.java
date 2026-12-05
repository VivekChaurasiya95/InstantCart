package androidx.camera.camera2.internal;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.SystemClock;
import android.util.Size;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.animation.LinearInterpolator;
import android.widget.RemoteViews;
import androidx.camera.core.impl.SessionConfig$SessionError;
import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.widget.instamart.item.component.SwiggyFlowView;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ImageFormat;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ImageQuality;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ScaleType;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.Segment;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 implements in.swiggy.android.widget.commons.grid.a, in.swiggy.android.widget.instamart.item.component.k0, in.swiggy.android.widgetitem.dishfirst.analytics.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1067a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1071f;

    public f2(in.swiggy.android.partialcart.o oVar, LifecycleOwner lifecycleOwner, String str, ConstraintLayout constraintLayout, ComposeView composeView, Function0 function0, Function0 function1, Function1 function2, Function0 function3) {
        oVar.getClass();
        lifecycleOwner.getClass();
        str.getClass();
        constraintLayout.getClass();
        composeView.getClass();
        this.f1067a = oVar;
        this.b = lifecycleOwner;
        this.f1068c = str;
        this.f1069d = function2;
        this.f1070e = function3;
        this.f1071f = new in.swiggy.android.foodcart.partialcart.c(constraintLayout, composeView, function0, function1, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.google.android.exoplayer2.source.h0 J(com.google.android.exoplayer2.o1 o1Var, ImmutableList immutableList, com.google.android.exoplayer2.source.h0 h0Var, com.google.android.exoplayer2.a2 a2Var) {
        com.google.android.exoplayer2.c2 c2VarA = o1Var.A();
        int iL = o1Var.L();
        Object objL = c2VarA.p() ? null : c2VarA.l(iL);
        int iB = (o1Var.e() || c2VarA.p()) ? -1 : c2VarA.f(iL, a2Var, false).b(com.google.android.exoplayer2.util.x.D(o1Var.q0()) - a2Var.f16861e);
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            com.google.android.exoplayer2.source.h0 h0Var2 = (com.google.android.exoplayer2.source.h0) immutableList.get(i2);
            if (W(h0Var2, objL, o1Var.e(), o1Var.x(), o1Var.P(), iB)) {
                return h0Var2;
            }
        }
        if (immutableList.isEmpty() && h0Var != null && W(h0Var, objL, o1Var.e(), o1Var.x(), o1Var.P(), iB)) {
            return h0Var;
        }
        return null;
    }

    public static kotlinx.coroutines.flow.n O(f2 f2Var, String str, String str2, String str3, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        boolean zG = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f2Var.b)).g();
        in.swiggy.android.donetwork.api.a aVar = (in.swiggy.android.donetwork.api.a) f2Var.f1067a;
        return in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, zG ? aVar.a(str, str2, str3) : aVar.b(str, str2, str3), (in.swiggy.android.tejas.api.c) f2Var.f1069d, (in.swiggy.android.donetwork.transformers.c) f2Var.f1068c, (in.swiggy.android.donetwork.transformers.b) f2Var.f1070e, (in.swiggy.android.dodigitalmenu.transformers.c) f2Var.f1071f, null, 66);
    }

    public static String Q(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar) {
        return CollectionsKt.b0(kotlin.collections.a0.j(aVar.getMenuItem().getRestaurant().mId, aVar.getMenuItem().getMenuItem().mId), "~", null, null, null, 62);
    }

    public static int V(float f2, int i2, int i3) {
        float fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        int i4 = (i2 >> 24) & 255;
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        return ((int) ((fC * ((i3 & 255) - i7)) + i7)) | (((int) (((((i3 >> 24) & 255) - i4) * fC) + i4)) << 24) | (((int) (((((i3 >> 16) & 255) - i5) * fC) + i5)) << 16) | (((int) (((((i3 >> 8) & 255) - i6) * fC) + i6)) << 8);
    }

    public static boolean W(com.google.android.exoplayer2.source.h0 h0Var, Object obj, boolean z, int i2, int i3, int i4) {
        Object obj2 = h0Var.f18409a;
        int i5 = h0Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i5 == i2 && h0Var.f18410c == i3) {
            return true;
        }
        return !z && i5 == -1 && h0Var.f18412e == i4;
    }

    public static void X(androidx.constraintlayout.motion.widget.f0 f0Var) {
        androidx.constraintlayout.widget.v sharedValues = ConstraintLayout.getSharedValues();
        int i2 = f0Var.u;
        in.swiggy.android.commonsui.ui.fragment.e eVar = new in.swiggy.android.commonsui.ui.fragment.e(8);
        HashMap map = sharedValues.f9544a;
        HashSet hashSet = (HashSet) map.get(Integer.valueOf(i2));
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(Integer.valueOf(i2), hashSet);
        }
        hashSet.add(new WeakReference(eVar));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    public static String e0(String str, boolean z, boolean z2) {
        String strSubstring;
        String string;
        int i2;
        if (StringsKt.T(str)) {
            return "";
        }
        Regex regex = in.swiggy.kmm.asseturlbuilder.v2.transformer.core.a.f84740a;
        int iQ = StringsKt.Q(str, '?', 0, 6);
        char c2 = '=';
        if (iQ < 0) {
            strSubstring = str;
        } else {
            strSubstring = str.substring(0, iQ);
            List listD0 = StringsKt.d0(str.substring(iQ + 1), new char[]{'&'});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (!Intrinsics.e(in.swiggy.kmm.asseturlbuilder.v2.transformer.core.a.a(StringsKt.n0((String) obj, '=')), "dark")) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                strSubstring = defpackage.w.m(strSubstring, "?", CollectionsKt.b0(arrayList, "&", null, null, null, 62));
            }
        }
        if (z) {
            String strI0 = StringsKt.i0('?', str, "");
            Integer num = null;
            if (strI0.length() == 0) {
                string = null;
                break;
            }
            Iterator it = StringsKt.d0(strI0, new char[]{'&'}).iterator();
            while (true) {
                if (!it.hasNext()) {
                    string = null;
                    break;
                }
                String str2 = (String) it.next();
                if (Intrinsics.e(in.swiggy.kmm.asseturlbuilder.v2.transformer.core.a.a(StringsKt.n0(str2, c2)), "dark")) {
                    String strA = in.swiggy.kmm.asseturlbuilder.v2.transformer.core.a.a(StringsKt.i0(c2, str2, ""));
                    if (StringsKt.T(strA)) {
                        strA = null;
                    }
                    if (strA != null) {
                        StringBuilder sb = new StringBuilder();
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < strA.length()) {
                            if (strA.charAt(i3) == '%' && (i2 = i3 + 2) < strA.length() && in.swiggy.kmm.asseturlbuilder.v2.transformer.core.a.b(strA.charAt(i3 + 1)) && in.swiggy.kmm.asseturlbuilder.v2.transformer.core.a.b(strA.charAt(i2))) {
                                if (i4 < i3) {
                                    int i5 = in.swiggy.kmm.asseturlbuilder.util.a.b;
                                    sb.append(in.swiggy.dls.componentkit.view.recycler.c.d(strA.substring(i4, i3), "/%+"));
                                }
                                i4 = i3 + 3;
                                sb.append((CharSequence) strA, i3, i4);
                                i3 = i4;
                            } else {
                                i3++;
                            }
                        }
                        if (i4 < strA.length()) {
                            int i6 = in.swiggy.kmm.asseturlbuilder.util.a.b;
                            sb.append(in.swiggy.dls.componentkit.view.recycler.c.d(strA.substring(i4), "/%+"));
                        }
                        string = sb.toString();
                    } else {
                        string = null;
                    }
                } else {
                    string = null;
                }
                if (string != null) {
                    break;
                }
                c2 = '=';
            }
            if (string != null) {
                return string;
            }
            if (z2 && strSubstring.length() != 0) {
                int iQ2 = StringsKt.Q(strSubstring, '?', 0, 6);
                String strSubstring2 = iQ2 < 0 ? strSubstring : strSubstring.substring(0, iQ2);
                String strSubstring3 = iQ2 >= 0 ? strSubstring.substring(iQ2) : "";
                int iV = StringsKt.V(strSubstring2, IOUtils.DIR_SEPARATOR_UNIX, 0, 6) + 1;
                int iV2 = StringsKt.V(strSubstring2, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
                Integer numValueOf = Integer.valueOf(iV2);
                if (iV2 <= iV) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    int iP = StringsKt.P(iV, strSubstring2, "%2e", true);
                    Integer numValueOf2 = Integer.valueOf(iP);
                    if (iP > iV) {
                        num = numValueOf2;
                    }
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : num != null ? num.intValue() : strSubstring2.length();
                String strSubstring4 = strSubstring2.substring(0, iIntValue);
                if (!kotlin.text.x.p(strSubstring4, "_dark", false)) {
                    return l.p(strSubstring4, "_dark", strSubstring2.substring(iIntValue), strSubstring3);
                }
            }
        }
        return strSubstring;
    }

    public static void g0(RemoteViews remoteViews, boolean z, boolean z2) {
        int i2;
        if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
            int i3 = com.moengage.richnotification.b.message;
            if (z2) {
                i2 = 2;
            } else {
                i2 = z ? 9 : 11;
            }
            remoteViews.setInt(i3, "setMaxLines", i2);
            return;
        }
        if (z2) {
            remoteViews.setBoolean(com.moengage.richnotification.b.message, "setSingleLine", true);
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", 1);
        } else {
            remoteViews.setBoolean(com.moengage.richnotification.b.message, "setSingleLine", false);
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", z ? 10 : 12);
        }
    }

    public static final void h0(f2 f2Var, String str, String str2, float f2) {
        DlsTextView dlsTextView = (DlsTextView) f2Var.f1067a;
        CharSequence text = dlsTextView.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return;
        }
        float fMeasureText = dlsTextView.getPaint().measureText(string);
        Float fValueOf = fMeasureText > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(fMeasureText) : null;
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : dlsTextView.getWidth();
        if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        int color = Color.parseColor(str);
        int color2 = Color.parseColor(str2);
        float f3 = f2 % 1.0f;
        float f4 = f3 < 0.5f ? f3 * 2.0f : 2.0f - (f3 * 2.0f);
        float f5 = 0.2f * fFloatValue;
        dlsTextView.getPaint().setShader(new LinearGradient(-f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue - f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{V(f4, color, color2), V(f4, color2, color)}, (float[]) null, Shader.TileMode.CLAMP));
        dlsTextView.invalidate();
        ((DlsIcon) f2Var.b).setImageTintList(ColorStateList.valueOf(f3 < 0.5f ? V(f3 * 2.0f, color, color2) : V((f3 - 0.5f) * 2.0f, color2, color)));
    }

    public static final void i0(f2 f2Var, String str, String str2) {
        DlsTextView dlsTextView = (DlsTextView) f2Var.f1067a;
        CharSequence text = dlsTextView.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return;
        }
        float fMeasureText = dlsTextView.getPaint().measureText(string);
        Float fValueOf = fMeasureText > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(fMeasureText) : null;
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : dlsTextView.getWidth();
        if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float f2 = 0.2f * fFloatValue;
        dlsTextView.getPaint().setShader(new LinearGradient(-f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue - f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{Color.parseColor(str), Color.parseColor(str2)}, (float[]) null, Shader.TileMode.CLAMP));
        dlsTextView.invalidate();
    }

    public static final void j0(f2 f2Var, in.swiggy.android.widget.instamart.item.component.shoppingList.b bVar, String str, String str2) {
        f2Var.B();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f);
        bVar.getClass();
        valueAnimatorOfFloat.setDuration(2500L);
        valueAnimatorOfFloat.setRepeatCount(0);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.dls.filterchip.active.a(5, f2Var, str, str2));
        valueAnimatorOfFloat.addListener(new in.swiggy.android.widget.instamart.item.component.shoppingList.c(0, f2Var, str, str2));
        valueAnimatorOfFloat.start();
        f2Var.f1068c = valueAnimatorOfFloat;
    }

    public static com.google.android.exoplayer2.upstream.cache.l n(DataInputStream dataInputStream) throws IOException {
        int i2 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < i2; i3++) {
            String utf = dataInputStream.readUTF();
            int i4 = dataInputStream.readInt();
            if (i4 < 0) {
                kotlinx.io.a.B(androidx.appcompat.widget.a1.i(31, i4, "Invalid value size: "));
                return null;
            }
            int iMin = Math.min(i4, 10485760);
            byte[] bArrCopyOf = com.google.android.exoplayer2.util.x.f19763f;
            int i5 = 0;
            while (i5 != i4) {
                int i6 = i5 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                dataInputStream.readFully(bArrCopyOf, i5, iMin);
                iMin = Math.min(i4 - i6, 10485760);
                i5 = i6;
            }
            map.put(utf, bArrCopyOf);
        }
        return new com.google.android.exoplayer2.upstream.cache.l(map);
    }

    public static in.swiggy.dls.im.componentkit.models.i o0(in.swiggy.dls.im.componentkit.models.i iVar, Integer num, Integer num2, Integer num3, Float f2) {
        in.swiggy.dls.im.componentkit.models.d dVar;
        if (num == null && num2 == null && num3 == null && f2 == null) {
            return iVar;
        }
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (iVar instanceof in.swiggy.dls.im.componentkit.models.h) {
            dVar = ((in.swiggy.dls.im.componentkit.models.h) iVar).b;
        } else if (iVar instanceof in.swiggy.dls.im.componentkit.models.f) {
            dVar = ((in.swiggy.dls.im.componentkit.models.f) iVar).f84218a;
        } else {
            if (!(iVar instanceof in.swiggy.dls.im.componentkit.models.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            dVar = ((in.swiggy.dls.im.componentkit.models.g) iVar).f84223c;
        }
        if (dVar == null) {
            dVar = new in.swiggy.dls.im.componentkit.models.d(new CornerRadius(fValueOf, fValueOf, fValueOf, fValueOf), new in.swiggy.dls.im.componentkit.models.e(3), 0, 12);
        }
        CornerRadius cornerRadius = f2 != null ? new CornerRadius(f2, f2, f2, f2) : dVar.f84214a;
        in.swiggy.dls.im.componentkit.models.e eVarA = dVar.b;
        if (num3 != null) {
            eVarA = in.swiggy.dls.im.componentkit.models.e.a(eVarA, num3.intValue());
        }
        int iIntValue = num2 != null ? num2.intValue() : dVar.f84215c;
        float f3 = dVar.f84216d;
        cornerRadius.getClass();
        eVarA.getClass();
        in.swiggy.dls.im.componentkit.models.d dVar2 = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, eVarA, iIntValue, f3);
        in.swiggy.dls.im.componentkit.models.c aVar = num != null ? new in.swiggy.dls.im.componentkit.models.a(num.intValue()) : null;
        if (iVar instanceof in.swiggy.dls.im.componentkit.models.h) {
            in.swiggy.dls.im.componentkit.models.h hVar = (in.swiggy.dls.im.componentkit.models.h) iVar;
            if (aVar == null) {
                aVar = hVar.f84228e;
            }
            return in.swiggy.dls.im.componentkit.models.h.a(hVar, dVar2, null, aVar, 13);
        }
        if (iVar instanceof in.swiggy.dls.im.componentkit.models.f) {
            in.swiggy.dls.im.componentkit.models.f fVar = (in.swiggy.dls.im.componentkit.models.f) iVar;
            if (aVar == null) {
                aVar = fVar.f84221e;
            }
            return in.swiggy.dls.im.componentkit.models.f.a(fVar, dVar2, null, aVar, 14);
        }
        if (!(iVar instanceof in.swiggy.dls.im.componentkit.models.g)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        in.swiggy.dls.im.componentkit.models.g gVar = (in.swiggy.dls.im.componentkit.models.g) iVar;
        String str = gVar.f84222a;
        int i2 = gVar.b;
        in.swiggy.dls.common_component_kit.model.l lVar = gVar.f84224d;
        str.getClass();
        lVar.getClass();
        return new in.swiggy.dls.im.componentkit.models.g(str, i2, dVar2, lVar);
    }

    public static void p(com.google.android.exoplayer2.upstream.cache.l lVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setEntrySet = lVar.b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public static void s(DlsTextView dlsTextView, String str) {
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                return;
            }
            dlsTextView.setTextColor(in.swiggy.android.dish.dishviewmodels.h0.W(dlsTextView.getCurrentTextColor(), str));
        }
    }

    public static String y(f2 f2Var, String str, int i2, int i3, Segment segment, ScaleType scaleType, boolean z, ImageFormat imageFormat, boolean z2, boolean z3) {
        Pair pair;
        ImageQuality imageQuality;
        String str2;
        in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.c cVar = (in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.c) f2Var.f1071f;
        in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar = (in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b) f2Var.f1067a;
        segment.getClass();
        scaleType.getClass();
        String strE0 = e0(str, z2, z3);
        if (StringsKt.T(strE0)) {
            return "";
        }
        NetworkQuality networkQualityB = ((in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a) f2Var.f1068c).b();
        String strName = networkQualityB.name();
        String strName2 = segment.name();
        String strName3 = scaleType.name();
        String strName4 = imageFormat != null ? imageFormat.name() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(strE0);
        sb.append(CLConstants.SALT_DELIMETER);
        sb.append(i2);
        sb.append(CLConstants.SALT_DELIMETER);
        sb.append(i3);
        androidx.compose.ui.unit.a.z(sb, CLConstants.SALT_DELIMETER, strName2, CLConstants.SALT_DELIMETER, strName3);
        sb.append(CLConstants.SALT_DELIMETER);
        sb.append(z);
        sb.append(CLConstants.SALT_DELIMETER);
        sb.append(false);
        String strW = l.w(sb, CLConstants.SALT_DELIMETER, strName4, CLConstants.SALT_DELIMETER, strName);
        if (z2) {
            strW = strW.concat("|dark=true");
        }
        if (cVar != null && (str2 = (String) cVar.get(strW)) != null) {
            return str2;
        }
        if (i2 == 0 && i3 == 0) {
            com.google.firebase.crashlytics.internal.concurrency.b bVar2 = (com.google.firebase.crashlytics.internal.concurrency.b) f2Var.f1069d;
            bVar.getClass();
            bVar2.a("asset-sdk-exception", "full-resolution-asset", kotlin.collections.p0.g(new Pair("assetId", strE0), new Pair("assetType", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)));
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.b bVar3 = (in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.b) f2Var.f1070e;
        int i4 = bVar.f84735i;
        int i5 = bVar.f84736j;
        in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar4 = bVar3.f84765a;
        if (i2 <= 0 || i3 <= 0) {
            pair = new Pair(Integer.valueOf(bVar3.a(i2, networkQualityB, i4)), Integer.valueOf(bVar3.a(i3, networkQualityB, i5)));
        } else {
            int i6 = in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.a.f84762a[bVar4.f84732f.ordinal()];
            if (i6 == 1) {
                pair = new Pair(Integer.valueOf(bVar3.a(i2, networkQualityB, i4)), Integer.valueOf(bVar3.a(i3, networkQualityB, i5)));
            } else {
                if (i6 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                pair = new Pair(Integer.valueOf(bVar3.a(i2, networkQualityB, i4)), Integer.valueOf(bVar3.a(i3, networkQualityB, i5)));
            }
        }
        int iIntValue = ((Number) pair.f87263a).intValue();
        int iIntValue2 = ((Number) pair.b).intValue();
        if (bVar.f84729c) {
            imageQuality = ImageQuality.BEST;
        } else if (bVar.f84730d) {
            imageQuality = ImageQuality.ECO;
        } else {
            int i7 = in.swiggy.kmm.asseturlbuilder.v2.transformer.core.b.f84741a[networkQualityB.ordinal()];
            if (i7 == 1) {
                imageQuality = ImageQuality.LOW;
            } else if (i7 == 2 || i7 == 3) {
                imageQuality = ImageQuality.ECO;
            } else {
                if (i7 != 4 && i7 != 5) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                imageQuality = ImageQuality.AUTO;
            }
        }
        String strC = ((in.swiggy.android.searchresults.guidedsearch.d) f2Var.b).b().c(strE0, segment, new in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.c(iIntValue, iIntValue2, imageFormat == null ? bVar.f84731e : imageFormat, imageQuality, scaleType, z));
        if (cVar != null) {
        }
        return strC;
    }

    public String A(String str, int i2, int i3, Segment segment, ScaleType scaleType, boolean z, boolean z2, boolean z3) {
        segment.getClass();
        scaleType.getClass();
        String strE0 = e0(str, z2, z3);
        if (StringsKt.T(strE0)) {
            return "";
        }
        return ((in.swiggy.android.searchresults.guidedsearch.d) this.b).b().c(strE0, segment, new in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.c(i2, i3, ((in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b) this.f1067a).f84731e, ImageQuality.ECO, scaleType, z));
    }

    public void B() {
        ValueAnimator valueAnimator = (ValueAnimator) this.f1068c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) this.f1068c;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = (ValueAnimator) this.f1068c;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ((DlsTextView) this.f1067a).removeOnLayoutChangeListener((in.swiggy.android.instamart_widgets_kit.bindingadapters.j) this.f1071f);
        this.f1068c = null;
        this.f1071f = null;
    }

    public void C(RemoteViews remoteViews, com.moengage.richnotification.internal.models.d dVar) {
        String str;
        remoteViews.setChronometerCountDown(com.moengage.richnotification.b.moEChronometer, true);
        ((com.moengage.richnotification.internal.builder.k) this.f1071f).getClass();
        com.google.common.base.k kVar = dVar.f24844d;
        com.moengage.richnotification.internal.models.c cVar = !(kVar instanceof com.moengage.richnotification.internal.models.c) ? null : (com.moengage.richnotification.internal.models.c) kVar;
        if (cVar != null && (str = cVar.f24823c) != null && !StringsKt.T(str)) {
            remoteViews.setTextColor(com.moengage.richnotification.b.moEChronometer, Color.parseColor(str));
        }
        String str2 = (String) com.moengage.richnotification.internal.builder.n.f24806a.get(dVar.f24824g.f24822e);
        if (str2 != null) {
            com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f1069d).a(), 0, null, null, new com.moengage.richnotification.internal.builder.a(str2, 2, this), 7);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            androidx.camera.core.impl.utils.o oVar = ((com.moengage.richnotification.internal.models.j) this.f1070e).b;
            long jK = androidx.compose.ui.graphics.v0.k(oVar.b, oVar.f1627c) + jElapsedRealtime;
            if (jK == -1) {
                return;
            }
            remoteViews.setChronometer(com.moengage.richnotification.b.moEChronometer, jK, str2, true);
            remoteViews.setViewVisibility(com.moengage.richnotification.b.chronometerLayout, 0);
            remoteViews.setViewVisibility(com.moengage.richnotification.b.moEChronometer, 0);
        }
    }

    public void D(RemoteViews remoteViews) {
        com.moengage.richnotification.internal.models.j jVar = (com.moengage.richnotification.internal.models.j) this.f1070e;
        if (!androidx.compose.ui.graphics.v0.l((Context) this.f1067a)) {
            com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f1069d).a(), 4, null, null, new com.moengage.richnotification.internal.builder.i(this, 9), 6);
        } else {
            if (jVar.f24833e <= -1) {
                remoteViews.setViewVisibility(com.moengage.richnotification.b.moEProgressbar, 8);
                return;
            }
            remoteViews.setViewVisibility(com.moengage.richnotification.b.chronometerLayout, 0);
            remoteViews.setViewVisibility(com.moengage.richnotification.b.moEProgressbar, 0);
            remoteViews.setProgressBar(com.moengage.richnotification.b.moEProgressbar, 100, jVar.f24833e, false);
        }
    }

    public void E() {
        in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.c cVar = (in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.c) this.f1071f;
        if (cVar != null) {
            cVar.clear();
        }
    }

    public in.swiggy.android.tejas.feature.dataplatform.model.a F(String str, String str2, Map map) {
        String str3;
        String str4;
        str.getClass();
        map.getClass();
        long jA = in.swiggy.android.analytics.gtm.c.a((SharedPreferences) this.f1067a);
        String strG = androidx.compose.ui.unit.a.g();
        long jCurrentTimeMillis = System.currentTimeMillis();
        in.swiggy.android.tejas.feature.dataplatform.model.c cVar = new in.swiggy.android.tejas.feature.dataplatform.model.c(jA, strG, "swiggy_consumer", jCurrentTimeMillis, "1.0.0", "AppDebugLogs");
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f1070e;
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.b);
        String strT = fVar.t();
        if (strT.length() == 0) {
            strT = "0";
        }
        String str5 = strT;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.f1068c)).f85010f.getValue()).f84864a;
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        AppType appTypeA = dVar.a();
        int[] iArr = in.swiggy.android.services.appdebuglogs.b.f64333a;
        int i2 = iArr[appTypeA.ordinal()];
        String strC = null;
        if (i2 == 1) {
            str3 = "food";
        } else if (i2 == 2) {
            str3 = "instamart";
        } else if (i2 == 3) {
            str3 = "toing";
        } else {
            if (i2 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str3 = "dineout";
        }
        int i3 = iArr[dVar.a().ordinal()];
        if (i3 == 1) {
            str4 = "Swiggy-Consumer-Android";
        } else if (i3 == 2) {
            str4 = "Instamart-Consumer-Android";
        } else if (i3 == 3) {
            str4 = "Swiggy Toing Android";
        } else {
            if (i3 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str4 = "Dineout-Consumer-Android";
        }
        String str6 = str4;
        String strValueOf = String.valueOf(dVar.b());
        dVar.f41467a.getClass();
        ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.f1069d)).u();
        String strS = androidx.work.impl.model.z.s();
        String strJ = fVar.J();
        String str7 = Build.VERSION.RELEASE;
        String string = str7 != null ? StringsKt.u0(str7).toString() : null;
        String str8 = (String) this.f1071f;
        String strG2 = fVar.G();
        Double dValueOf = Double.valueOf(eVar.f85061a);
        Double dValueOf2 = Double.valueOf(eVar.b);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str9 = simpleDateFormat.format(new Date(jCurrentTimeMillis));
        str9.getClass();
        if (!map.isEmpty()) {
            try {
                strC = kotlin.jvm.internal.m.t().c(map);
            } catch (Exception unused) {
            }
        }
        return new in.swiggy.android.tejas.feature.dataplatform.model.a(cVar, new in.swiggy.android.services.appdebuglogs.d(str, str2, str3, str6, strValueOf, strS, strJ, string, str8, str5, strG2, dValueOf, dValueOf2, str9, strC));
    }

    public androidx.camera.core.impl.o1 G() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.f1069d;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        androidx.camera.core.impl.k1 k1VarD = androidx.camera.core.impl.k1.d((e2) this.f1068c, size);
        k1VarD.b.f1047a = 1;
        androidx.camera.core.o1 o1Var = new androidx.camera.core.o1(surface);
        this.f1067a = o1Var;
        com.google.common.util.concurrent.j jVarD = androidx.camera.core.impl.utils.futures.k.d(o1Var.f1465e);
        e eVar = new e(surface, surfaceTexture);
        jVarD.addListener(new androidx.camera.core.impl.utils.futures.j(0, jVarD, eVar), in.swiggy.android.dodineoutwidgets.di.a.m());
        k1VarD.b((androidx.camera.core.o1) this.f1067a, androidx.camera.core.w.f1945d, -1);
        androidx.camera.core.impl.l1 l1Var = (androidx.camera.core.impl.l1) this.f1071f;
        if (l1Var != null) {
            l1Var.b();
        }
        androidx.camera.core.impl.l1 l1Var2 = new androidx.camera.core.impl.l1(new androidx.camera.core.impl.m1() { // from class: androidx.camera.camera2.internal.c2
            @Override // androidx.camera.core.impl.m1
            public final void a(androidx.camera.core.impl.o1 o1Var2, SessionConfig$SessionError sessionConfig$SessionError) {
                f2 f2Var = this.f948a;
                f2Var.b = f2Var.G();
                v vVar = (v) f2Var.f1070e;
                if (vVar == null) {
                    return;
                }
                g0 g0Var = vVar.b;
                try {
                    try {
                        if (((Boolean) in.swiggy.android.network.interceptors.v.p(new v(g0Var, 2)).b.get()).booleanValue()) {
                            f2 f2Var2 = g0Var.x;
                            androidx.camera.core.impl.o1 o1Var3 = (androidx.camera.core.impl.o1) f2Var2.b;
                            e2 e2Var = (e2) f2Var2.f1068c;
                            g0Var.f1077c.execute(new t(g0Var, g0.x(f2Var2), o1Var3, e2Var, null, Collections.singletonList(UseCaseConfigFactory$CaptureType.METERING_REPEATING), 0));
                        }
                    } catch (ExecutionException e2) {
                        e = e2;
                        retrofit2.b.c("Unable to check if MeteringRepeating is attached.", e);
                    }
                } catch (InterruptedException | ExecutionException e3) {
                    e = e3;
                }
            }
        });
        this.f1071f = l1Var2;
        k1VarD.f1488f = l1Var2;
        return k1VarD.c();
    }

    public String H(String str) {
        if (StringsKt.T(str)) {
            return str;
        }
        try {
            return kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(str, "%20", " ", false), "%21", "!", false), "%22", "\"", false), "%23", ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false), "%24", "$", false), "%25", "%", false), Constants.SessionReplay.URL_ENCODED_AMPERSAND, "&", false), "%27", "'", false), "%28", "(", false), "%29", ")", false), "%2A", ComposeSessionReplayConstants.Masking.MASK_CHARACTER, false), "%2B", "+", false), "%2C", ",", false), "%2F", RemoteSettings.FORWARD_SLASH_STRING, false), "%3A", ":", false), "%3B", ";", false), Constants.SessionReplay.URL_ENCODED_EQUALS, "=", false), "%3F", "?", false), "%40", "@", false), "%5B", "[", false), "%5D", "]", false), "%2a", ComposeSessionReplayConstants.Masking.MASK_CHARACTER, false), "%2b", "+", false), "%2c", ",", false), "%2f", RemoteSettings.FORWARD_SLASH_STRING, false), "%3a", ":", false), "%3b", ";", false), "%3d", "=", false), "%3f", "?", false), "%5b", "[", false), "%5d", "]", false);
        } catch (Exception e2) {
            com.google.firebase.crashlytics.internal.concurrency.b bVar = (com.google.firebase.crashlytics.internal.concurrency.b) this.f1069d;
            ((in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b) this.f1067a).getClass();
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            bVar.a("asset-sdk-warning", "url-decode-error", kotlin.collections.p0.g(new Pair(PaymentConstants.URL, str), new Pair("error", message)));
            return str;
        }
    }

    public int I(int i2) {
        return kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.f1067a)).N(((in.swiggy.android.mvvm.services.k) this.b).n(i2)));
    }

    public com.google.android.exoplayer2.upstream.cache.h K(String str) {
        return (com.google.android.exoplayer2.upstream.cache.h) ((HashMap) this.f1067a).get(str);
    }

    public String L(String str) {
        Map mapG = kotlin.collections.p0.g(new Pair("property_type", defpackage.w.m((String) this.f1068c, "-->", (String) this.f1069d)), new Pair("collection_id", str), new Pair("journey_type", "DISH_FIRST"));
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        com.google.android.gms.common.api.internal.e0 e0Var = rVar.b;
        kotlin.reflect.m mVar = KTypeProjection.f87500c;
        kotlin.jvm.internal.a0 a0VarC = kotlin.jvm.internal.q.c(String.class);
        mVar.getClass();
        KTypeProjection kTypeProjectionA = kotlin.reflect.m.a(a0VarC);
        kotlin.jvm.internal.r rVar2 = kotlin.jvm.internal.q.f87457a;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(String.class);
        List list = Collections.EMPTY_LIST;
        rVar2.getClass();
        return rVar.d(okio.b0.f(e0Var, kotlin.jvm.internal.q.e(Map.class, kTypeProjectionA, kotlin.reflect.m.a(kotlin.jvm.internal.r.b(fVarA, list, true)))), mapG);
    }

    public ArrayList M() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList((LinkedHashSet) this.f1068c);
        }
        return arrayList;
    }

    public String N(Segment segment, String str) {
        segment.getClass();
        return z(segment, str);
    }

    public void P(ArrayList arrayList, long j2, long j3) {
        arrayList.getClass();
        synchronized (((ArrayList) this.b)) {
            arrayList.clear();
            q(j2, j3, arrayList, (ArrayList) this.f1067a);
            q(j2, j3, arrayList, (ArrayList) this.b);
        }
    }

    public com.google.android.exoplayer2.upstream.cache.h R(String str) {
        HashMap map = (HashMap) this.f1067a;
        com.google.android.exoplayer2.upstream.cache.h hVar = (com.google.android.exoplayer2.upstream.cache.h) map.get(str);
        if (hVar != null) {
            return hVar;
        }
        SparseArray sparseArray = (SparseArray) this.b;
        int size = sparseArray.size();
        int i2 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i2 < size && i2 == sparseArray.keyAt(i2)) {
                i2++;
            }
            iKeyAt = i2;
        }
        com.google.android.exoplayer2.upstream.cache.h hVar2 = new com.google.android.exoplayer2.upstream.cache.h(iKeyAt, str, com.google.android.exoplayer2.upstream.cache.l.f19538c);
        map.put(str, hVar2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.f1069d).put(iKeyAt, true);
        ((com.google.android.exoplayer2.upstream.cache.j) this.f1070e).f(hVar2);
        return hVar2;
    }

    public ArrayList S() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.b) {
            arrayList = new ArrayList();
            arrayList.addAll(M());
            synchronized (this.b) {
                arrayList2 = new ArrayList((LinkedHashSet) this.f1070e);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public androidx.metrics.performance.k T(long j2, androidx.metrics.performance.m mVar) {
        synchronized (((ArrayList) this.f1071f)) {
            if (((ArrayList) this.f1071f).isEmpty()) {
                androidx.metrics.performance.k kVar = new androidx.metrics.performance.k();
                kVar.f10937a = j2;
                kVar.b = -1L;
                kVar.f10938c = mVar;
                return kVar;
            }
            androidx.metrics.performance.k kVar2 = (androidx.metrics.performance.k) ((ArrayList) this.f1071f).remove(0);
            kVar2.f10937a = j2;
            kVar2.b = -1L;
            kVar2.f10938c = mVar;
            return kVar2;
        }
    }

    public void U(long j2) {
        com.google.android.exoplayer2.upstream.cache.j jVar;
        SparseArray sparseArray = (SparseArray) this.b;
        HashMap map = (HashMap) this.f1067a;
        com.google.android.exoplayer2.upstream.cache.j jVar2 = (com.google.android.exoplayer2.upstream.cache.j) this.f1070e;
        jVar2.d(j2);
        com.google.android.exoplayer2.upstream.cache.j jVar3 = (com.google.android.exoplayer2.upstream.cache.j) this.f1071f;
        if (jVar3 != null) {
            jVar3.d(j2);
        }
        if (jVar2.b() || (jVar = (com.google.android.exoplayer2.upstream.cache.j) this.f1071f) == null || !jVar.b()) {
            jVar2.g(map, sparseArray);
        } else {
            ((com.google.android.exoplayer2.upstream.cache.j) this.f1071f).g(map, sparseArray);
            jVar2.e(map);
        }
        com.google.android.exoplayer2.upstream.cache.j jVar4 = (com.google.android.exoplayer2.upstream.cache.j) this.f1071f;
        if (jVar4 != null) {
            jVar4.delete();
            this.f1071f = null;
        }
    }

    public void Y(LiveData liveData) {
        liveData.getClass();
        liveData.observe((LifecycleOwner) this.f1067a, new in.swiggy.android.commons.utils.m(new in.swiggy.android.dinersone.ui.scenes.a(this, 3)));
    }

    public void Z(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe((LifecycleOwner) this.f1067a, new in.swiggy.android.commons.utils.m(new in.swiggy.android.swiggylynx.webchromeclient.a(this, 16)));
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public List a() {
        return EmptyList.f87280a;
    }

    public void a0(long j2, String str, ArrayList arrayList) {
        synchronized (((ArrayList) this.b)) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.metrics.performance.k kVar = (androidx.metrics.performance.k) arrayList.get(i2);
                if (Intrinsics.e(kVar.f10938c.f10939a, str) && kVar.b < 0) {
                    kVar.b = j2;
                }
            }
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        in.swiggy.dls.im.componentkit.items.a0 a0Var2;
        Function0 function0;
        in.swiggy.android.widget_instamart_item.databinding.z zVar = (in.swiggy.android.widget_instamart_item.databinding.z) this.b;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
        a1Var = null;
        in.swiggy.dls.im.componentkit.items.a1 a1Var = null;
        in.swiggy.dls.im.componentkit.items.e eVar = (n0Var == null || (function0 = n0Var.y) == null) ? null : (in.swiggy.dls.im.componentkit.items.e) function0.invoke();
        in.swiggy.dls.im.componentkit.items.n0 n0Var2 = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
        if (n0Var2 == null || (a0Var = n0Var2.N) == null) {
            f0(n0Var2 != null ? n0Var2.W : null, n0Var2 != null ? n0Var2.h0 : null, eVar);
            l0();
            return;
        }
        ((MaxSaverPriceV2) zVar.f79270j).setDataModel(in.swiggy.dls.im.componentkit.items.a0.a(a0Var, z, false, null, 2039));
        in.swiggy.dls.im.componentkit.items.n0 n0Var3 = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
        if (n0Var3 == null || (a0Var2 = n0Var3.N) == null || !a0Var2.f83756h) {
            if (!z) {
                f0(n0Var3 != null ? n0Var3.W : null, n0Var3 != null ? n0Var3.h0 : null, eVar);
                l0();
                return;
            }
            f0(a0Var.f83758j, n0Var3 != null ? n0Var3.h0 : null, eVar);
            DlsTextView dlsTextView = zVar.f79263c;
            dlsTextView.getPaint().setStrikeThruText(true);
            in.swiggy.dls.im.componentkit.items.n0 n0Var4 = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
            if (n0Var4 != null) {
                if (!in.swiggy.android.widget.instamart.item.component.s0.l(n0Var4)) {
                    n0Var4 = null;
                }
                if (n0Var4 != null) {
                    a1Var = n0Var4.n0;
                }
            }
            in.swiggy.android.widget.instamart.item.component.s0.h(dlsTextView, a1Var, TextColor.TEXT_COLOR_LOW_EMPHASIS);
            t();
        }
    }

    public void b0(String str) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f1069d;
        HashMap map = (HashMap) this.f1067a;
        com.google.android.exoplayer2.upstream.cache.h hVar = (com.google.android.exoplayer2.upstream.cache.h) map.get(str);
        if (hVar != null && hVar.f19531c.isEmpty() && hVar.f19532d.isEmpty()) {
            map.remove(str);
            int i2 = hVar.f19530a;
            boolean z = sparseBooleanArray.get(i2);
            ((com.google.android.exoplayer2.upstream.cache.j) this.f1070e).a(hVar, z);
            SparseArray sparseArray = (SparseArray) this.b;
            if (z) {
                sparseArray.remove(i2);
                sparseBooleanArray.delete(i2);
            } else {
                sparseArray.put(i2, null);
                ((SparseBooleanArray) this.f1068c).put(i2, true);
            }
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: float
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public void c(in.swiggy.dls.im.componentkit.items.n0 r30) {
        /*
            Method dump skipped, instruction units count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.f2.c(in.swiggy.dls.im.componentkit.items.n0):void");
    }

    public void c0(String str, String str2) {
        str.getClass();
        str2.getClass();
        synchronized (((ArrayList) this.b)) {
            long jNanoTime = System.nanoTime();
            a0(jNanoTime, str, (ArrayList) this.f1067a);
            ((ArrayList) this.f1067a).add(T(jNanoTime, new androidx.metrics.performance.m(str, str2)));
        }
    }

    public void d0(String str) {
        str.getClass();
        a0(System.nanoTime(), str, (ArrayList) this.f1067a);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public void e(float f2) {
        List list;
        SwiggyFlowView swiggyFlowView = (SwiggyFlowView) ((in.swiggy.android.widget_instamart_item.databinding.z) this.b).o;
        if (swiggyFlowView.getVisibility() == 0) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
            boolean z = false;
            boolean z2 = n0Var != null && n0Var.m0;
            in.swiggy.dls.im.componentkit.models.j jVar = n0Var != null ? n0Var.f0 : null;
            if (z2 && jVar != null && (list = jVar.f84229a) != null) {
                List<in.swiggy.dls.im.componentkit.models.i> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (in.swiggy.dls.im.componentkit.models.i iVar : list2) {
                        if ((iVar instanceof in.swiggy.dls.im.componentkit.models.h) || (iVar instanceof in.swiggy.dls.im.componentkit.models.f)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            in.swiggy.android.widget.instamart.item.component.s0.c(swiggyFlowView, z, f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[PHI: r10
  0x002f: PHI (r10v12 java.lang.String) = (r10v4 java.lang.String), (r10v14 java.lang.String) binds: [B:17:0x0037, B:12:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // in.swiggy.android.widgetitem.dishfirst.analytics.a
    public AnalyticsData f(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, int i2, WidgetType widgetType, String str, HashMap map) {
        String str2;
        LinkedHashMap linkedHashMap;
        GridDishFirstSection gridDishFirstSection = (GridDishFirstSection) this.f1067a;
        Map mapQ = (Map) this.f1070e;
        String strQ = Q(aVar);
        int i3 = widgetType == null ? -1 : in.swiggy.android.widgetitem.dishfirst.analytics.c.f79433a[widgetType.ordinal()];
        if (i3 == 1) {
            str2 = "small";
            if (mapQ != null) {
                linkedHashMap = new LinkedHashMap(mapQ);
                linkedHashMap.put("item_card_type", "small");
                mapQ = linkedHashMap;
            } else {
                mapQ = androidx.compose.ui.unit.a.q("item_card_type", str2);
            }
        } else if (i3 == 2) {
            str2 = "large";
            if (mapQ != null) {
                linkedHashMap = new LinkedHashMap(mapQ);
                linkedHashMap.put("item_card_type", "large");
                mapQ = linkedHashMap;
            } else {
                mapQ = androidx.compose.ui.unit.a.q("item_card_type", str2);
            }
        }
        String str3 = (String) this.b;
        String strL = L(gridDishFirstSection.getCollectionId());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (mapQ != null) {
            linkedHashMap2.putAll(mapQ);
        }
        String str4 = (String) this.f1069d;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap2.put("tabId", str4);
        linkedHashMap2.put("collid", gridDishFirstSection.getCollectionId());
        String str5 = (String) this.f1071f;
        linkedHashMap2.put("tabName", str5 != null ? str5 : "");
        return new AnalyticsData(str3, strQ, strL, "impression-stacked-widgets-item", "click-stacked-widgets-item", Integer.valueOf(i2), "stacked_widgets", linkedHashMap2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r3 == null) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f0(List list, String str, in.swiggy.dls.im.componentkit.items.e eVar) {
        TextStyleV2 textStyleV2;
        OfferFlippingView offerFlippingView = (OfferFlippingView) ((in.swiggy.android.widget_instamart_item.databinding.z) this.b).f79269i;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            if (str != null && str.length() != 0) {
                if (eVar != null) {
                    textStyleV2 = eVar.f83815m;
                } else {
                    textStyleV2 = null;
                }
            }
            offerFlippingView.j();
            offerFlippingView.setVisibility(8);
            return;
        }
        List list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((in.swiggy.dls.im.componentkit.items.o) it.next()).f83925c == null) {
                        if (str != null) {
                            if (eVar != null) {
                                textStyleV2 = eVar.f83815m;
                            } else {
                                textStyleV2 = null;
                            }
                        }
                        offerFlippingView.j();
                        offerFlippingView.setVisibility(8);
                        return;
                    }
                }
            }
        }
        offerFlippingView.setVisibility(0);
        if (list != null && list.size() == 1) {
            in.swiggy.dls.im.componentkit.items.o oVar = (in.swiggy.dls.im.componentkit.items.o) list.get(0);
            offerFlippingView.setData(new in.swiggy.dls.im.componentkit.items.n(oVar.f83924a, oVar.b, oVar.f83926d, eVar != null ? eVar.f83812j : null, null, null, null, str, eVar != null ? eVar.f83815m : null, 240));
        } else {
            if (list == null || list.size() != 2) {
                return;
            }
            in.swiggy.dls.im.componentkit.items.o oVar2 = (in.swiggy.dls.im.componentkit.items.o) list.get(0);
            in.swiggy.dls.im.componentkit.items.o oVar3 = (in.swiggy.dls.im.componentkit.items.o) list.get(1);
            offerFlippingView.setData(new in.swiggy.dls.im.componentkit.items.n(oVar2.f83924a, oVar2.b, oVar2.f83926d, eVar != null ? eVar.f83812j : null, oVar3.f83924a, oVar3.b, oVar3.f83926d, eVar != null ? eVar.f83812j : null, false, str, eVar != null ? eVar.f83815m : null));
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int h() {
        return 0;
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.analytics.a
    public AnalyticsData i(String str, AnalyticsData analyticsData) {
        analyticsData.getClass();
        return new AnalyticsData(analyticsData.getScreenName(), analyticsData.getValue(), str, "impression_horizontal_end", "click-item", null, null, analyticsData.getExtraData(), 96, null);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public List j() {
        return (ArrayList) this.f1071f;
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.analytics.a
    public AnalyticsData k(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, int i2, Map map) {
        aVar.getClass();
        return new AnalyticsData((String) this.b, Q(aVar), L(((GridDishFirstSection) this.f1067a).getCollectionId()), null, "click-stacked-widgets-item-rx-name", Integer.valueOf(i2), null, map, 72, null);
    }

    public void k0() {
        ((com.google.android.exoplayer2.upstream.cache.j) this.f1070e).c((HashMap) this.f1067a);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f1068c;
        int size = sparseBooleanArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((SparseArray) this.b).remove(sparseBooleanArray.keyAt(i2));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.f1069d).clear();
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public void l(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
        DlsTextView dlsTextView = ((in.swiggy.android.widget_instamart_item.databinding.z) this.b).f79263c;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
        boolean z = false;
        if (n0Var != null && in.swiggy.android.widget.instamart.item.component.s0.l(n0Var)) {
            z = true;
        }
        in.swiggy.android.widget.instamart.item.component.s0.f(dlsTextView, z, a1Var, f2);
    }

    public void l0() {
        DlsTextView dlsTextView = ((in.swiggy.android.widget_instamart_item.databinding.z) this.b).f79263c;
        dlsTextView.getPaint().setStrikeThruText(false);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
        in.swiggy.dls.im.componentkit.items.a1 a1Var = null;
        if (n0Var != null) {
            if (!in.swiggy.android.widget.instamart.item.component.s0.l(n0Var)) {
                n0Var = null;
            }
            if (n0Var != null) {
                a1Var = n0Var.n0;
            }
        }
        in.swiggy.android.widget.instamart.item.component.s0.h(dlsTextView, a1Var, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        t();
    }

    public void m0() {
        ((in.swiggy.android.foodcart.partialcart.c) this.f1071f).b();
        ((Function1) this.f1069d).invoke(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n0(com.google.android.exoplayer2.c2 c2Var) {
        ImmutableList immutableList;
        com.google.common.collect.n0 n0Var = new com.google.common.collect.n0(4);
        if (((ImmutableList) this.b).isEmpty()) {
            r(n0Var, (com.google.android.exoplayer2.source.h0) this.f1070e, c2Var);
            if (!com.google.common.base.n.b((com.google.android.exoplayer2.source.h0) this.f1071f, (com.google.android.exoplayer2.source.h0) this.f1070e)) {
                r(n0Var, (com.google.android.exoplayer2.source.h0) this.f1071f, c2Var);
            }
            if (!com.google.common.base.n.b((com.google.android.exoplayer2.source.h0) this.f1069d, (com.google.android.exoplayer2.source.h0) this.f1070e) && !com.google.common.base.n.b((com.google.android.exoplayer2.source.h0) this.f1069d, (com.google.android.exoplayer2.source.h0) this.f1071f)) {
                r(n0Var, (com.google.android.exoplayer2.source.h0) this.f1069d, c2Var);
            }
        } else {
            int i2 = 0;
            while (true) {
                int size = ((ImmutableList) this.b).size();
                immutableList = (ImmutableList) this.b;
                if (i2 >= size) {
                    break;
                }
                r(n0Var, (com.google.android.exoplayer2.source.h0) immutableList.get(i2), c2Var);
                i2++;
            }
            if (!immutableList.contains((com.google.android.exoplayer2.source.h0) this.f1069d)) {
                r(n0Var, (com.google.android.exoplayer2.source.h0) this.f1069d, c2Var);
            }
        }
        this.f1068c = n0Var.a();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int o() {
        return 0;
    }

    public void q(long j2, long j3, List list, ArrayList arrayList) {
        ArrayList arrayList2;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                androidx.metrics.performance.k kVar = (androidx.metrics.performance.k) arrayList.get(size);
                long j4 = kVar.b;
                if (j4 > 0 && j4 < j2) {
                    androidx.metrics.performance.k kVar2 = (androidx.metrics.performance.k) arrayList.remove(size);
                    kVar2.getClass();
                    synchronized (((ArrayList) this.f1071f)) {
                        try {
                            ((ArrayList) this.f1071f).add(kVar2);
                        } catch (OutOfMemoryError unused) {
                            ((ArrayList) this.f1071f).clear();
                            ((ArrayList) this.f1071f).add(kVar2);
                        }
                    }
                } else if (kVar.f10937a < j3) {
                    ((ArrayList) this.f1068c).add(kVar);
                    if (arrayList.equals((ArrayList) this.b) && kVar.b == -1) {
                        kVar.b = j2;
                    }
                }
                if (i2 < 0) {
                    break;
                } else {
                    size = i2;
                }
            }
        }
        if (((ArrayList) this.f1068c).size() <= 0) {
            return;
        }
        int size2 = ((ArrayList) this.f1068c).size();
        int i3 = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            if (((ArrayList) this.f1070e).contains(Integer.valueOf(i4))) {
                ((ArrayList) this.f1069d).add(Integer.valueOf(i4));
            } else {
                androidx.metrics.performance.k kVar3 = (androidx.metrics.performance.k) ((ArrayList) this.f1068c).get(i4);
                int size3 = ((ArrayList) this.f1068c).size();
                for (int i5 = i4 + 1; i5 < size3; i5++) {
                    androidx.metrics.performance.k kVar4 = (androidx.metrics.performance.k) ((ArrayList) this.f1068c).get(i5);
                    if (Intrinsics.e(kVar3.f10938c.f10939a, kVar4.f10938c.f10939a)) {
                        if (kVar3.f10937a < kVar4.f10937a) {
                            ((ArrayList) this.f1069d).add(Integer.valueOf(i4));
                            break;
                        }
                        ((ArrayList) this.f1070e).add(Integer.valueOf(i5));
                    }
                }
            }
        }
        int size4 = ((ArrayList) this.f1069d).size();
        while (true) {
            size4--;
            arrayList2 = (ArrayList) this.f1068c;
            if (-1 >= size4) {
                break;
            } else {
                arrayList2.remove(((Number) ((ArrayList) this.f1069d).get(size4)).intValue());
            }
        }
        int size5 = arrayList2.size();
        while (true) {
            ArrayList arrayList3 = (ArrayList) this.f1068c;
            if (i3 >= size5) {
                arrayList3.clear();
                ((ArrayList) this.f1069d).clear();
                ((ArrayList) this.f1070e).clear();
                return;
            }
            list.add(((androidx.metrics.performance.k) arrayList3.get(i3)).f10938c);
            i3++;
        }
    }

    public void r(com.google.common.collect.n0 n0Var, com.google.android.exoplayer2.source.h0 h0Var, com.google.android.exoplayer2.c2 c2Var) {
        if (h0Var == null) {
            return;
        }
        if (c2Var.b(h0Var.f18409a) != -1) {
            n0Var.b(h0Var, c2Var);
            return;
        }
        com.google.android.exoplayer2.c2 c2Var2 = (com.google.android.exoplayer2.c2) ((ImmutableMap) this.f1068c).get(h0Var);
        if (c2Var2 != null) {
            n0Var.b(h0Var, c2Var2);
        }
    }

    public void t() {
        String str;
        DlsTextView dlsTextView = ((in.swiggy.android.widget_instamart_item.databinding.z) this.b).f79263c;
        in.swiggy.dls.im.componentkit.items.l lVar = (in.swiggy.dls.im.componentkit.items.l) this.f1069d;
        if (lVar == null || (str = lVar.b) == null) {
            return;
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            return;
        }
        int iW = in.swiggy.android.dish.dishviewmodels.h0.W(dlsTextView.getCurrentTextColor(), str);
        dlsTextView.setTextColor(iW);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = (in.swiggy.dls.im.componentkit.items.n0) this.f1068c;
        if (n0Var == null || !in.swiggy.android.widget.instamart.item.component.s0.l(n0Var)) {
            return;
        }
        dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_bau_text_color, Integer.valueOf(iW));
    }

    public void u() {
        ((in.swiggy.android.foodcart.partialcart.c) this.f1071f).a();
        ((in.swiggy.android.partialcart.o) this.f1067a).a((LifecycleOwner) this.b, (String) this.f1068c, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 1));
    }

    public void v(SwiggyFlowView swiggyFlowView, in.swiggy.dls.im.componentkit.models.j jVar) {
        if (jVar == null || jVar.f84229a.isEmpty()) {
            swiggyFlowView.setVisibility(8);
            return;
        }
        swiggyFlowView.setVisibility(0);
        swiggyFlowView.setSharedViewPool((in.swiggy.android.widget.instamart.item.component.h) ((Lazy) this.f1070e).getF87262a());
        swiggyFlowView.setDataModel(jVar);
    }

    public String w(String str, Segment segment, ScaleType scaleType, boolean z) {
        String str2;
        segment.getClass();
        scaleType.getClass();
        String strE0 = e0(str, false, false);
        if (StringsKt.T(strE0)) {
            return "";
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b bVarB = ((in.swiggy.android.searchresults.guidedsearch.d) this.b).b();
        if (StringsKt.T(strE0)) {
            return "";
        }
        String strD = bVarB.d(segment);
        ListBuilder listBuilderB = kotlin.collections.z.b();
        int i2 = in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.a.f84754a[scaleType.ordinal()];
        if (i2 == 1) {
            str2 = "c_fill";
        } else if (i2 == 2) {
            str2 = "c_fit";
        } else {
            if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str2 = "c_crop";
        }
        listBuilderB.add(str2);
        if (z) {
            listBuilderB.add("e_grayscale");
        }
        String strB0 = CollectionsKt.b0(kotlin.collections.z.a(listBuilderB), ",", null, null, null, 62);
        in.swiggy.android.notificationkit.utils.j jVar = new in.swiggy.android.notificationkit.utils.j();
        jVar.b = "https";
        jVar.f(strD);
        bVarB.a(jVar, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
        if (strB0.length() > 0) {
            jVar.b(strB0);
        }
        jVar.b(strE0);
        jVar.d("cache");
        return jVar.h().b();
    }

    public String x(Segment segment, String str) {
        str.getClass();
        segment.getClass();
        if (StringsKt.T(str)) {
            return "";
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b bVarB = ((in.swiggy.android.searchresults.guidedsearch.d) this.b).b();
        if (StringsKt.T(str)) {
            return "";
        }
        String strD = bVarB.d(segment);
        in.swiggy.android.notificationkit.utils.j jVar = new in.swiggy.android.notificationkit.utils.j();
        jVar.b = "https";
        jVar.f(strD);
        bVarB.a(jVar, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
        jVar.b(str);
        return jVar.h().b();
    }

    public String z(Segment segment, String str) {
        segment.getClass();
        if (StringsKt.T(str)) {
            return "";
        }
        try {
            return H(StringsKt.T(str) ? "" : ((in.swiggy.android.searchresults.guidedsearch.d) this.b).b().b(segment, "raw", str));
        } catch (Exception e2) {
            com.google.firebase.crashlytics.internal.concurrency.b bVar = (com.google.firebase.crashlytics.internal.concurrency.b) this.f1069d;
            ((in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b) this.f1067a).getClass();
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            bVar.a("asset-sdk-exception", "lottie-url-build-error", kotlin.collections.p0.g(new Pair("lottieId", str), new Pair("error", message)));
            return "";
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public void reset() {
    }

    public f2(LifecycleOwner lifecycleOwner, in.swiggy.android.track.v4.service.e0 e0Var, in.swiggy.android.track.v4.service.d0 d0Var, in.swiggy.android.track.v4.service.s sVar, in.swiggy.android.track.v4.deeplink.impl.f fVar, dagger.a aVar) {
        lifecycleOwner.getClass();
        e0Var.getClass();
        this.f1067a = lifecycleOwner;
        this.b = e0Var;
        this.f1068c = d0Var;
        this.f1069d = sVar;
        this.f1070e = fVar;
        this.f1071f = aVar;
    }

    public f2(in.swiggy.android.doeventdetail.api.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.donetwork.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.a aVar3, in.swiggy.android.dodigitalmenu.transformers.c cVar3) {
        aVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f1067a = aVar;
        this.b = aVar2;
        this.f1068c = cVar;
        this.f1069d = cVar2;
        this.f1070e = aVar3;
        this.f1071f = cVar3;
    }

    public f2(in.swiggy.android.donetwork.api.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.donetwork.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.b bVar, in.swiggy.android.dodigitalmenu.transformers.c cVar3) {
        aVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f1067a = aVar;
        this.b = aVar2;
        this.f1068c = cVar;
        this.f1069d = cVar2;
        this.f1070e = bVar;
        this.f1071f = cVar3;
    }

    public f2(in.swiggy.android.dovoucher.api.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.donetwork.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.a aVar3, in.swiggy.android.dodigitalmenu.transformers.c cVar3) {
        aVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f1067a = aVar;
        this.b = aVar2;
        this.f1068c = cVar;
        this.f1069d = cVar2;
        this.f1070e = aVar3;
        this.f1071f = cVar3;
    }

    public f2(in.swiggy.android.dovoucher.api.b bVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.donetwork.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.a aVar2, in.swiggy.android.dodigitalmenu.transformers.c cVar3) {
        bVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        this.f1067a = bVar;
        this.b = aVar;
        this.f1068c = cVar;
        this.f1069d = cVar2;
        this.f1070e = aVar2;
        this.f1071f = cVar3;
    }

    public f2(in.swiggy.android.dobookinglist.api.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.donetwork.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.a aVar3, in.swiggy.android.dodigitalmenu.transformers.c cVar3) {
        aVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f1067a = aVar;
        this.b = aVar2;
        this.f1068c = cVar;
        this.f1069d = cVar2;
        this.f1070e = aVar3;
        this.f1071f = cVar3;
    }

    public f2(LifecycleOwner lifecycleOwner, BaseFragment baseFragment, in.swiggy.android.deeplink.c cVar, in.swiggy.android.discovery.services.c cVar2, in.swiggy.android.discovery.backToTop.c cVar3, in.swiggy.android.food.fragment.a aVar, int i2) {
        cVar2 = (i2 & 16) != 0 ? null : cVar2;
        cVar3 = (i2 & 32) != 0 ? null : cVar3;
        aVar = (i2 & 64) != 0 ? null : aVar;
        lifecycleOwner.getClass();
        baseFragment.getClass();
        cVar.getClass();
        this.f1067a = lifecycleOwner;
        this.b = baseFragment;
        this.f1068c = cVar;
        this.f1069d = cVar2;
        this.f1070e = cVar3;
        this.f1071f = aVar;
    }

    public f2(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar2, String str) {
        sharedPreferences.getClass();
        aVar.getClass();
        bVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.f1067a = sharedPreferences;
        this.b = aVar;
        this.f1068c = bVar;
        this.f1069d = cVar;
        this.f1070e = aVar2;
        this.f1071f = str;
    }

    public f2(in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar, in.swiggy.android.searchresults.guidedsearch.d dVar, in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a aVar, com.google.firebase.crashlytics.internal.concurrency.b bVar2) {
        bVar.getClass();
        this.f1067a = bVar;
        this.b = dVar;
        this.f1068c = aVar;
        this.f1069d = bVar2;
        this.f1070e = new in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.b(bVar);
        this.f1071f = bVar.f84734h ? new in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.c() : null;
    }

    public f2(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.imshoppinglist.databinding.f fVar) {
        cVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        iVar.getClass();
        jVar.getClass();
        this.f1067a = cVar;
        this.b = kVar;
        this.f1068c = sharedPreferences;
        this.f1069d = iVar;
        this.f1070e = jVar;
        this.f1071f = new in.swiggy.android.commonapp.search.compose.result.filters.i(6);
    }

    public f2(Context context, com.moengage.richnotification.internal.models.m mVar, com.moengage.pushbase.internal.model.b bVar, com.moengage.core.internal.model.t tVar, com.moengage.richnotification.internal.models.j jVar) {
        context.getClass();
        mVar.getClass();
        bVar.getClass();
        tVar.getClass();
        this.f1067a = context;
        this.b = mVar;
        this.f1068c = bVar;
        this.f1069d = tVar;
        this.f1070e = jVar;
        this.f1071f = new com.moengage.richnotification.internal.builder.k(tVar);
    }
}
