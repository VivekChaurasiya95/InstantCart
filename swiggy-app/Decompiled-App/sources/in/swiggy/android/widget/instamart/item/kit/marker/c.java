package in.swiggy.android.widget.instamart.item.kit.marker;

import android.R;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.g;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.core.view.x0;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.phonepe.intent.sdk.api.PhonePe;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.view.Transition;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.h0;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.viewmodels.k;
import in.swiggy.android.payment.utility.PaymentUtils$LogType;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.widget.compose.kit.r;
import in.swiggy.android.widget.dish.compose.kit.DishBadgeSlotPosition;
import in.swiggy.android.widget.dish.compose.v;
import in.swiggy.android.widget.quick.item.compose.kit.j;
import in.swiggy.android.widget_instamart_item.e;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.k0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f74436a;

    public static final String A(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return w.m(str, "_", str2);
    }

    public static void B(View view, String str, String str2, String str3, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            str3 = null;
        }
        view.getClass();
        x0.o(view, new com.swiggy.android.dw.renderer.view.ui.extensions.a(str, str2, str3, 1));
    }

    public static final SpannableString C(k kVar, String str, String str2) {
        kVar.A0.f(((Boolean) kVar.o2.getF87262a()).booleanValue());
        SpannableString spannableString = new SpannableString(str2);
        kVar.A.f(str);
        return spannableString;
    }

    public static final void D(DlsTextView dlsTextView, boolean z, String str, TextColor textColor) {
        String string;
        dlsTextView.getClass();
        Context context = dlsTextView.getContext();
        context.getClass();
        if (textColor == null) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        int iP0 = in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, textColor);
        if (!z) {
            try {
                Drawable background = dlsTextView.getBackground();
                in.swiggy.dls.im.componentkit.items.switchstyle.c cVar = background instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c ? (in.swiggy.dls.im.componentkit.items.switchstyle.c) background : null;
                if (cVar != null) {
                    cVar.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    dlsTextView.setBackground(null);
                }
            } catch (Exception unused) {
            }
            z(iP0, dlsTextView);
            return;
        }
        try {
            Drawable background2 = dlsTextView.getBackground();
            in.swiggy.dls.im.componentkit.items.switchstyle.c cVar2 = background2 instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c ? (in.swiggy.dls.im.componentkit.items.switchstyle.c) background2 : null;
            if (cVar2 == null) {
                cVar2 = new in.swiggy.dls.im.componentkit.items.switchstyle.c(dlsTextView.getResources().getDisplayMetrics().density);
                dlsTextView.setBackground(cVar2);
            }
            int dimensionPixelSize = dlsTextView.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
            int dimensionPixelSize2 = dlsTextView.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
            if (dlsTextView.getTag(e.switch_price_original_padding) == null) {
                dlsTextView.setTag(e.switch_price_original_padding, new int[]{dlsTextView.getPaddingLeft(), dlsTextView.getPaddingTop(), dlsTextView.getPaddingRight(), dlsTextView.getPaddingBottom()});
            }
            if (dlsTextView.getPaddingLeft() != dimensionPixelSize || dlsTextView.getPaddingTop() != 0 || dlsTextView.getPaddingRight() != dimensionPixelSize2 || dlsTextView.getPaddingBottom() != 0) {
                dlsTextView.setPadding(dimensionPixelSize, 0, dimensionPixelSize2, 0);
            }
            if (dlsTextView.getTag(e.switch_price_original_gravity) == null) {
                dlsTextView.setTag(e.switch_price_original_gravity, Integer.valueOf(dlsTextView.getGravity()));
            }
            int gravity = (dlsTextView.getGravity() & (-113)) | 16;
            if (dlsTextView.getGravity() != gravity) {
                dlsTextView.setGravity(gravity);
            }
            try {
                cVar2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (str != null && (string = StringsKt.u0(str).toString()) != null) {
                    String strConcat = string.length() > 0 ? string : null;
                    if (strConcat != null) {
                        if (!StringsKt.h0(strConcat, '#')) {
                            strConcat = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strConcat);
                        }
                        try {
                            iP0 = Color.parseColor(strConcat);
                        } catch (Exception unused2) {
                        }
                    }
                }
                dlsTextView.setTag(e.switch_price_bau_text_color, Integer.valueOf(iP0));
                if (dlsTextView.getCurrentTextColor() != iP0) {
                    dlsTextView.setTextColor(iP0);
                }
            } catch (Exception unused3) {
                z(iP0, dlsTextView);
            }
        } catch (Exception unused4) {
            z(iP0, dlsTextView);
        }
    }

    public static final void E(View view, boolean z) {
        view.getClass();
        if (view.getVisibility() != (z ? 0 : 8)) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static int F(Context context, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i2});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final void G(View view, boolean z) {
        view.getClass();
        int i2 = 0;
        if (!z) {
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(600L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view, i2));
        } else {
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(600L);
        }
    }

    public static final void H(View view, boolean z) {
        view.getClass();
        if (!z) {
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 1));
        } else {
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(400L);
        }
    }

    public static List I(CustomizeItemWidget customizeItemWidget, String str) {
        Object next;
        customizeItemWidget.getClass();
        str.getClass();
        ArrayList arrayList = customizeItemWidget.f33905g;
        if (StringsKt.T(str)) {
            str = customizeItemWidget.b.f34611c;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((ThemeMap) next).f34605a, str));
        ThemeMap themeMap = (ThemeMap) next;
        if (themeMap == null) {
            themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
        }
        return themeMap == null ? EmptyList.f87280a : themeMap.f34608e;
    }

    public static final void a(DishBadgeSlotPosition dishBadgeSlotPosition, q qVar, g gVar, m mVar, int i2, int i3) {
        int i4;
        g gVar2;
        q qVar2;
        dishBadgeSlotPosition.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-962257117);
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 = i2 | 48;
        } else {
            i4 = (i0Var.g(qVar) ? 32 : 16) | i2;
        }
        int i6 = i4 | 384;
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            if (i5 != 0) {
                qVar = n.b;
            }
            q qVar3 = qVar;
            f fVar = androidx.compose.foundation.layout.k.f3586a;
            in.swiggy.android.widget.dynamic.widget.compose.e.c((in.swiggy.android.widget.dynamic.widget.compose.kit.c) ((Map) i0Var.k(in.swiggy.android.widget.dish.compose.kit.a.f70839a)).get(dishBadgeSlotPosition), qVar3, fVar, i0Var, i6 & 1008, 0);
            qVar2 = qVar3;
            gVar2 = fVar;
        } else {
            i0Var.c0();
            gVar2 = gVar;
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(dishBadgeSlotPosition, qVar2, gVar2, i2, i3);
        }
    }

    public static float b(float f2) {
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static void c(int i2, byte[] bArr, int i3) {
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) (i2 >>> 16);
        bArr[i3 + 3] = (byte) (i2 >>> 24);
    }

    public static float d(float f2) {
        return f2 <= 0.0031308f ? f2 * 12.92f : (float) ((Math.pow(f2, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int e(int i2, byte[] bArr) {
        int i3 = ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
        return ((bArr[i2 + 3] & 255) << 24) | i3 | ((bArr[i2 + 2] & 255) << 16);
    }

    public static final void f(String str, j jVar, q qVar, Function0 function0, m mVar, int i2) {
        String str2;
        q qVar2;
        jVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(539988553);
        int i3 = i2 | 6 | (i0Var.g(jVar) ? 32 : 16) | 384 | (i0Var.i(function0) ? 2048 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            int iS = dVar.S(252.0f);
            int iS2 = dVar.S(144.0f);
            boolean zG = i0Var.g(jVar.f76543d) | i0Var.e(iS) | i0Var.e(iS2);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = r.a(iS, iS2, 248, null, jVar.f76543d, false, false, false, false);
                i0Var.t0(objU);
            }
            String str3 = (String) objU;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(jVar.f76544e, i0Var, 0);
            boolean zG2 = ((i3 & 7168) == 2048) | i0Var.g(jVar.f76542c);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                in.swiggy.android.dls.compose.superbutton.m mVar2 = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                String str4 = jVar.f76542c;
                y yVar = new y(in.swiggy.android.dls.compose.superbutton.n.f44511e, mVar2, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str4, str4, (i) null, function0, 1536);
                i0Var.t0(yVar);
                objU2 = yVar;
            }
            y yVar2 = (y) objU2;
            n nVar = n.b;
            q qVarJ = h.j(i0Var, p.d(in.swiggy.android.widget.compose.kit.e.j(nVar, "quicks_empty_state_root_layout").then(n2.f3607c), com.google.android.gms.dynamite.f.b0(i0Var).r0(), androidx.compose.ui.graphics.i0.b), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            coil.compose.l.b(str3, null, n2.p(in.swiggy.android.widget.compose.kit.e.j(nVar, "quicks_empty_state_image"), 252.0f, 144.0f), cVarA0, cVarA0, null, null, null, null, o.b, null, i0Var, 36912, 6, 15328);
            String str5 = jVar.f76541a;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            x.g(str5, textStyleV2, textColor, n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "quicks_empty_state_title"), 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 4.0f));
            x.g(jVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor, n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "quicks_empty_state_subtitle"), 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            i0Var = i0Var;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 16.0f));
            q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar, "normal_small_button_3");
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            in.swiggy.android.instamart_widgets.di.b.i(yVar2, null, null, null, null, null, i0Var, 0, 62);
            i0Var.s(true);
            i0Var.s(true);
            qVar2 = nVar;
            str2 = "quicks_empty_state_root_layout";
        } else {
            i0Var.c0();
            str2 = str;
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(str2, jVar, qVar2, function0, i2);
        }
    }

    public static final void g(LambdaSubscriber lambdaSubscriber, io.reactivex.internal.disposables.a aVar) {
        aVar.getClass();
        aVar.b(lambdaSubscriber);
    }

    public static final void h(View view, Context context, boolean z) {
        view.getClass();
        context.getClass();
        int color = context.getColor(in.swiggy.android.dls.g.slateAlpha60);
        int color2 = context.getColor(com.swiggy.android.dw.renderer.view.c.transparent);
        ValueAnimator valueAnimatorOfObject = z ? ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color2), Integer.valueOf(color)) : ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(color2));
        valueAnimatorOfObject.setDuration(400L);
        valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfObject.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 0));
        valueAnimatorOfObject.start();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    public static Intent i(Context context, IFeatureFlags iFeatureFlags, in.swiggy.android.commoninterfaces.a aVar, String str, List list, String str2) {
        context.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        str.getClass();
        list.getClass();
        if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_im_rating_compose_migration"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            h.A("", "rating");
            return null;
        }
        in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
        h.A("", "compose-rating");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (str2 == null) {
            str2 = "PROFILE_HISTORY";
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "PROFILE_HISTORY";
            }
        }
        RatingRoute ratingRoute = new RatingRoute(str, str2, null, arrayList, androidx.compose.ui.unit.a.g());
        Intent intent = new Intent(context, (Class<?>) ComposeHostActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("compose_host_initial_route", ratingRoute);
        intent.putExtras(bundle);
        return intent;
    }

    public static final BoringLayout j(CharSequence charSequence, TextPaint textPaint, int i2, Layout.Alignment alignment, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i3) {
        return new BoringLayout(charSequence, textPaint, i2, alignment, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, metrics, z, truncateAt, i3);
    }

    public static final void k(io.reactivex.disposables.b bVar) {
        if (!com.facebook.appevents.j.C(bVar != null ? Boolean.valueOf(bVar.isDisposed()) : null) || bVar == null) {
            return;
        }
        bVar.dispose();
    }

    public static int l(float f2, int i2, int i3) {
        if (i2 == i3 || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return i2;
        }
        if (f2 >= 1.0f) {
            return i3;
        }
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float f4 = ((i3 >> 24) & 255) / 255.0f;
        float fB = b(((i2 >> 16) & 255) / 255.0f);
        float fB2 = b(((i2 >> 8) & 255) / 255.0f);
        float fB3 = b((i2 & 255) / 255.0f);
        float fB4 = b(((i3 >> 16) & 255) / 255.0f);
        float fB5 = b(((i3 >> 8) & 255) / 255.0f);
        float fB6 = b((i3 & 255) / 255.0f);
        float fA = a1.a(f4, f3, f2, f3);
        float fA2 = a1.a(fB4, fB, f2, fB);
        float fA3 = a1.a(fB5, fB2, f2, fB2);
        float fA4 = a1.a(fB6, fB3, f2, fB3);
        float fD = d(fA2) * 255.0f;
        float fD2 = d(fA3) * 255.0f;
        return Math.round(d(fA4) * 255.0f) | (Math.round(fD) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fD2) << 8);
    }

    public static Intent m(Application application, String str) {
        application.getClass();
        Intent intent = new Intent(application, (Class<?>) DashActivity.class);
        intent.putExtra("LAUNCH_TYPE", 3);
        intent.putExtra("ORDER_ID", str);
        return intent;
    }

    public static String n(String str, String str2) {
        String str3 = null;
        try {
            Matcher matcher = Pattern.compile("\"" + str + "\"\\s*:\\s*(\".*?\"|true|false|\\d+\\.?\\d*|null)").matcher(str2);
            while (true) {
                String strT = null;
                while (matcher.find()) {
                    try {
                        String strGroup = matcher.group(1);
                        if (strGroup != null) {
                            strT = kotlin.text.x.t(strGroup, "\"", "", false);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str3 = strT;
                        in.swiggy.android.commons.utils.w.l("PaymentUtils", e);
                        return str3;
                    }
                }
                return strT;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009e A[PHI: r6
  0x009e: PHI (r6v10 java.lang.String) = (r6v8 java.lang.String), (r6v18 java.lang.String) binds: [B:45:0x00b0, B:36:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    public static final JSONObject o(JSONObject jSONObject, JSONArray jSONArray, String str, PaymentUtils$LogType paymentUtils$LogType) throws JSONException {
        String strN;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        jSONArray.getClass();
        paymentUtils$LogType.getClass();
        JSONObject jSONObject2 = new JSONObject();
        int i2 = in.swiggy.android.payment.utility.c.f61774a[paymentUtils$LogType.ordinal()];
        if (i2 == 1) {
            jSONObject2.put("type", "request");
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            jSONObject2.put("type", "response");
        }
        jSONObject2.put("source_class", str);
        try {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
            if (paymentUtils$LogType == PaymentUtils$LogType.REQUEST) {
                jSONObjectOptJSONObject2 = jSONObject;
            }
            Iterator it = kotlin.ranges.r.k(0, jSONArray.length()).iterator();
            while (((kotlin.ranges.j) it).f87490c) {
                Object obj = jSONArray.get(((k0) it).nextInt());
                obj.getClass();
                String str2 = (String) obj;
                if (jSONObjectOptJSONObject2 != null) {
                    String string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject2);
                    string.getClass();
                    strN = n(str2, string);
                } else {
                    strN = null;
                }
                if (str2.equals("action") && Intrinsics.e(strN, "onboardingAndPay")) {
                    String str3 = "";
                    if (paymentUtils$LogType == PaymentUtils$LogType.RESPONSE) {
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                        strOptString = (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject.optString("orderId");
                        if (strOptString != null) {
                            str3 = strOptString;
                        }
                    } else if (paymentUtils$LogType == PaymentUtils$LogType.REQUEST) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                        strOptString = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("orderId") : null;
                        if (strOptString != null) {
                            str3 = strOptString;
                        }
                    }
                    if (StringsKt.T(str3) || str3.equals("null")) {
                        jSONObject2.putOpt("onboardingAndPayType", "onlyOnboarding");
                    } else {
                        jSONObject2.putOpt("onboardingAndPayType", "onlyPay");
                    }
                }
                if (strN != null) {
                    jSONObject2.putOpt(str2, strN);
                }
            }
            return jSONObject2;
        } catch (Exception e2) {
            JSONObject jSONObjectPut = jSONObject2.put(LogLevel.EXCEPTION, e2.getMessage());
            jSONObjectPut.getClass();
            return jSONObjectPut;
        }
    }

    public static final boolean p(m7 m7Var, boolean z) {
        m7Var.getClass();
        if (m7Var.f26224a) {
            return true;
        }
        return m7Var.b && z;
    }

    public static final String q(String str) {
        switch (str.hashCode()) {
            case -1142728744:
                return !str.equals("PayLater_Simpl") ? "PAYMENTS" : "Simpl";
            case -1040489500:
                return !str.equals("AmazonPay") ? "PAYMENTS" : "Amazon Pay";
            case -785006023:
                return !str.equals("PayLater_Lazypay") ? "PAYMENTS" : "Lazypay";
            case -284113991:
                return !str.equals("Mobikwik-SSO") ? "PAYMENTS" : "Mobikwik";
            case 108244:
                return !str.equals("mmt") ? "PAYMENTS" : "Bill to Company";
            case 594150698:
                return !str.equals("PayTM_PostPaid") ? "PAYMENTS" : "Paytm Postpaid";
            case 1069169635:
                return !str.equals(PhonePe.TAG) ? "PAYMENTS" : "Phonepe";
            case 1177587491:
                return !str.equals("PayTM-SSO") ? "PAYMENTS" : "Paytm";
            default:
                return "PAYMENTS";
        }
    }

    public static final BoringLayout.Metrics r(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic.isRtl(charSequence, 0, charSequence.length())) {
            return null;
        }
        return BoringLayout.isBoring(charSequence, textPaint, null);
    }

    public static final boolean s(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("wp_enable_meal_ids_in_child_cart");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return value.equals("true");
    }

    public static final boolean t(KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }

    public static final boolean u(String str) {
        Object failure;
        if (str == null || StringsKt.T(str)) {
            return false;
        }
        try {
            kotlin.k kVar = Result.b;
            new JSONObject(str);
            failure = Boolean.TRUE;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = Boolean.FALSE;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static void v(Context context, int i2, String str) {
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) DashActivity.class);
        intent.putExtra("LAUNCH_TYPE", i2);
        intent.putExtra("ORDER_ID", str);
        context.startActivity(intent);
    }

    public static void w(AppCompatActivity appCompatActivity, FeedbackLaunchItem feedbackLaunchItem, Integer num) {
        appCompatActivity.getClass();
        feedbackLaunchItem.getClass();
        Intent intent = new Intent(appCompatActivity, (Class<?>) DashActivity.class);
        intent.putExtra("LAUNCH_TYPE", 5);
        intent.putExtra("FEEDBACK_LAUNCH_ITEM", feedbackLaunchItem);
        intent.putExtra("RATING", num);
        intent.putExtra("ENTER_ANIMATION", new Transition(in.swiggy.android.commonsui.ui.b.activity_slide_up, in.swiggy.android.commonsui.ui.b.activity_stay));
        intent.putExtra("EXIT_ANIMATION", new Transition(in.swiggy.android.commonsui.ui.b.activity_stay, in.swiggy.android.commonsui.ui.b.activity_slide_down));
        appCompatActivity.startActivity(intent);
    }

    public static final Object x(in.swiggy.android.swiggylynx.plugin.cart.k kVar, String str, Function0 function0) {
        if (kVar == null) {
            return function0.invoke();
        }
        LinkedHashMap linkedHashMap = kVar.f65084c;
        Function0 function1 = kVar.b;
        long jLongValue = ((Number) function1.invoke()).longValue();
        long j2 = 0;
        try {
            return function0.invoke();
        } finally {
            long jLongValue2 = ((Number) function1.invoke()).longValue() - jLongValue;
            linkedHashMap.put(str, Long.valueOf(jLongValue2 >= 0 ? jLongValue2 : 0L));
        }
    }

    public static final void z(int i2, DlsTextView dlsTextView) {
        if (dlsTextView.getBackground() instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c) {
            dlsTextView.setBackground(null);
        }
        if (dlsTextView.getCurrentTextColor() != i2) {
            dlsTextView.setTextColor(i2);
        }
        dlsTextView.setTag(e.switch_price_bau_text_color, null);
        Object tag = dlsTextView.getTag(e.switch_price_original_padding);
        int[] iArr = tag instanceof int[] ? (int[]) tag : null;
        if (iArr == null || iArr.length < 4) {
            dlsTextView.setTag(e.switch_price_original_padding, null);
        } else {
            dlsTextView.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
            dlsTextView.setTag(e.switch_price_original_padding, null);
        }
        Object tag2 = dlsTextView.getTag(e.switch_price_original_gravity);
        Integer num = tag2 instanceof Integer ? (Integer) tag2 : null;
        if (num != null) {
            dlsTextView.setGravity(num.intValue());
            dlsTextView.setTag(e.switch_price_original_gravity, null);
        }
    }

    public abstract void y(String str);
}
