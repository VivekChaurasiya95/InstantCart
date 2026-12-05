package androidx.camera.core.impl.utils.executor;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.c2;
import androidx.compose.material.j0;
import androidx.compose.material.l0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.text.s0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.q;
import androidx.viewpager.widget.ViewPager;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.MapsInitializer$Renderer;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.jwk.KeyType;
import com.nimbusds.jose.jwk.KeyUse;
import defpackage.o;
import defpackage.p;
import defpackage.s;
import defpackage.v;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dls.bottomhalfcards.TopRoundedCardView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.doeventdetail.ui.EventsDetailFragment;
import in.swiggy.android.feature.rating.ui.RatingBottomSheetDialogFragment;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.services.FetchUserAddressesWorker;
import in.swiggy.android.services.FetchUserProfileWorker;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.listing.grid.model.MealCollectionType;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.widget.didyoumean.v3.compose.kit.b;
import in.swiggy.android.widget.menu.header.compose.d0;
import in.swiggy.android.widget.rig.compose.f1;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile d f1564a;
    public static Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.google.android.gms.maps.internal.c f1565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f1566d;

    public static String A(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = aVar.B().iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        return arrayList.toString();
    }

    public static void B() {
        int i2 = SearchActivity.L;
    }

    public static int C(String str, float f2, int i2, Typeface typeface, float f3) {
        typeface.getClass();
        if (i2 <= 0) {
            return 1;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(f2);
        textPaint.setTypeface(typeface);
        textPaint.setLetterSpacing(f3);
        return new StaticLayout(str, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
    }

    public static int D(String str, float f2, int i2, Typeface typeface, float f3, float f4) {
        typeface.getClass();
        if (i2 <= 0 || str == null) {
            return 1;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(f2);
        textPaint.setTypeface(typeface);
        textPaint.setLetterSpacing(f3);
        textPaint.density = f4;
        textPaint.setFlags(textPaint.getFlags() | 64);
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i2).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setIncludePad(false).build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild.getLineCount();
    }

    public static int E(Object obj) {
        return ((androidx.core.provider.h) obj).f9829c;
    }

    public static void F(ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    public static boolean G(Object obj) {
        return ((androidx.core.provider.h) obj).f9830d;
    }

    public static final void H(ImageView imageView, String str) {
        imageView.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
        eVar.getClass();
        eVar.B(str).f0(new in.swiggy.android.commonsui.glide.b()).P(imageView);
    }

    public static final void I(Drawable drawable, ImageView imageView, String str) {
        imageView.getClass();
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
        eVar.getClass();
        if (TextUtils.isEmpty(str)) {
            eVar.B("").f0(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().w(drawable)).c()).P(imageView);
        } else {
            eVar.B(str).f0(new in.swiggy.android.commonsui.glide.b().k(drawable)).P(imageView);
        }
    }

    public static GiftCardCustomizationHybridFragment J(GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams) {
        GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = new GiftCardCustomizationHybridFragment();
        Bundle bundle = new Bundle();
        bundle.putString("arg_spin_id", giftCardCustomizationLaunchParams.f33176a);
        bundle.putBoolean("arg_launched_from_pdp", giftCardCustomizationLaunchParams.b);
        bundle.putParcelable("arg_customize_item_widget", giftCardCustomizationLaunchParams.f33177c);
        ArrayList arrayList = giftCardCustomizationLaunchParams.f33178d;
        if (arrayList != null) {
            bundle.putSerializable("arg_parent_data", arrayList);
        }
        giftCardCustomizationHybridFragment.setArguments(bundle);
        return giftCardCustomizationHybridFragment;
    }

    public static Algorithm K(Map map) {
        String strF = androidx.transition.h.F("alg", map);
        if (strF != null) {
            return new Algorithm(strF);
        }
        Algorithm algorithm = Algorithm.b;
        return null;
    }

    public static KeyType L(Map map) throws ParseException {
        try {
            return KeyType.a(androidx.transition.h.F("kty", map));
        } catch (IllegalArgumentException e2) {
            throw new ParseException(e2.getMessage(), 0);
        }
    }

    public static KeyUse M(Map map) throws ParseException {
        String strF = androidx.transition.h.F("use", map);
        if (strF == null) {
            return null;
        }
        KeyUse keyUse = KeyUse.b;
        if (strF.equals(keyUse.f25022a)) {
            return keyUse;
        }
        KeyUse keyUse2 = KeyUse.f25021c;
        if (strF.equals(keyUse2.f25022a)) {
            return keyUse2;
        }
        if (strF.trim().isEmpty()) {
            throw new ParseException("JWK use value must not be empty or blank", 0);
        }
        return new KeyUse(strF);
    }

    public static LinkedList N(Map map) throws ParseException {
        LinkedList linkedListF = com.google.common.util.concurrent.c.F((List) androidx.transition.h.B(map, "x5c", List.class));
        if (linkedListF == null || !linkedListF.isEmpty()) {
            return linkedListF;
        }
        return null;
    }

    public static final androidx.compose.ui.text.h O(ArrayList arrayList, TextStyleV2 textStyleV2, TextColor textColor, m mVar) {
        i0 i0Var = (i0) mVar;
        float fS0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).s0();
        i0Var.j0(-103223586);
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.widget.didyoumean.v3.compose.kit.a aVar = (in.swiggy.android.widget.didyoumean.v3.compose.kit.a) it.next();
            TextStyleV2 textStyleV3 = aVar.b;
            if (textStyleV3 == null) {
                textStyleV3 = textStyleV2;
            }
            s0 s0Var = androidx.compose.ui.text.android.k.f(textStyleV3, i0Var).f8379a;
            TextColor textColor2 = aVar.f70258c;
            if (textColor2 == null) {
                textColor2 = textColor;
            }
            long jE = androidx.compose.ui.text.android.k.e(textColor2, i0Var);
            long j2 = s0Var.b;
            com.google.android.gms.dynamite.f.M(j2);
            long jB = com.google.android.gms.internal.ads.a.b(fS0, j2, j2 & 1095216660480L);
            long j3 = s0Var.f8639h;
            com.google.android.gms.dynamite.f.M(j3);
            arrayList2.add(s0.a(s0Var, jE, jB, null, null, com.google.android.gms.internal.ads.a.b(fS0, j3, 1095216660480L & j3), aVar.f70259d ? androidx.compose.ui.text.style.k.f8660c : androidx.compose.ui.text.style.k.b, 61308));
        }
        int i2 = 0;
        i0Var.s(false);
        boolean zG = i0Var.g(arrayList) | i0Var.g(arrayList2);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            for (Object obj : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.widget.didyoumean.v3.compose.kit.a aVar2 = (in.swiggy.android.widget.didyoumean.v3.compose.kit.a) obj;
                int i4 = dVar.i((s0) arrayList2.get(i2));
                try {
                    dVar.c(aVar2.f70257a);
                    dVar.f(i4);
                    i2 = i3;
                } catch (Throwable th) {
                    dVar.f(i4);
                    throw th;
                }
            }
            objU = dVar.j();
            i0Var.t0(objU);
        }
        return (androidx.compose.ui.text.h) objU;
    }

    public static final BusinessLine P(TrackOrderType trackOrderType, AppType appType) {
        trackOrderType.getClass();
        if (appType == null || !com.bumptech.glide.d.h0(appType)) {
            return (trackOrderType == TrackOrderType.INSTAMART || (appType != null && com.bumptech.glide.d.c0(appType))) ? BusinessLine.Instamart : BusinessLine.Food;
        }
        return null;
    }

    public static final long Q(String str, long j2, m mVar) {
        long jE;
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1828774131);
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                if (x.x(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
                    i0Var.j0(650175767);
                    i0Var.s(false);
                    jE = androidx.compose.ui.graphics.i0.b(DoCkViewUtilsKt.safeParseColor(str, androidx.compose.ui.graphics.i0.o(j2)));
                } else {
                    i0Var.j0(650244091);
                    jE = androidx.compose.ui.text.android.k.e(in.swiggy.android.instamart_widgets.di.a.P(str, TextColor.COLOR_BACKGROUND_SECONDARY), i0Var);
                    i0Var.s(false);
                }
                i0Var.s(false);
                return jE;
            }
        }
        i0Var.s(false);
        return j2;
    }

    public static final int R(Context context, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static ThemeColorMode S(TrackOrderType trackOrderType) {
        trackOrderType.getClass();
        return trackOrderType == TrackOrderType.INSTAMART ? ThemeColorMode.InstamartLight : ThemeColorMode.Light;
    }

    public static final int T(TrackOrderType trackOrderType, AppType appType) {
        trackOrderType.getClass();
        if (trackOrderType == TrackOrderType.INSTAMART) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        }
        if (appType != null) {
            return com.bumptech.glide.d.h0(appType) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
    }

    public static final void V(ViewPager viewPager, HashMap map, ObservableArrayList observableArrayList) {
        viewPager.getClass();
        map.getClass();
        observableArrayList.getClass();
        Context context = viewPager.getContext();
        context.getClass();
        viewPager.setAdapter(new in.swiggy.android.commonsui.ui.binding.c(context, map, observableArrayList));
    }

    public static final void W(RecyclerView recyclerView, HashMap map) {
        recyclerView.getClass();
        map.getClass();
        try {
            if (recyclerView.getTag(-201) == null) {
                recyclerView.setAdapter(new in.swiggy.android.commonsui.ui.binding.a(map, null, 12));
                return;
            }
            Object tag = recyclerView.getTag(-201);
            tag.getClass();
            recyclerView.setAdapter(new in.swiggy.android.commonsui.ui.binding.a(map, (Collection) tag, 12));
        } catch (Exception e2) {
            w.l("BindingAdapters", e2);
        }
    }

    public static final void X(View view, boolean z) {
        view.getClass();
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getTranslationY(), -view.getHeight());
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
        } else {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getTranslationY(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat2.setDuration(200L);
            objectAnimatorOfFloat2.start();
        }
    }

    public static final void Y(View view, int i2, int i3) {
        view.getClass();
        try {
            Drawable drawableQ = com.bumptech.glide.e.q(view.getContext(), i2);
            if (drawableQ == null) {
                view.setBackgroundResource(i2);
                return;
            }
            if (i3 == 0) {
                i3 = -1;
            }
            drawableQ.setTint(i3);
            view.setBackground(drawableQ);
        } catch (Exception unused) {
            view.setBackgroundResource(i2);
        }
    }

    public static final void Z(View view, int i2) {
        view.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), i2, view.getPaddingBottom());
    }

    public static final void a0(View view, boolean z) {
        view.getClass();
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, view.getRotation(), 360.0f);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(30000L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.start();
            view.setTag(in.swiggy.android.dash.l.rotatorKey, objectAnimatorOfFloat);
            return;
        }
        try {
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(in.swiggy.android.dash.l.rotatorKey);
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
        } catch (Exception e2) {
            w.l("BindingAdapters", e2);
        }
    }

    public static final void b0(RecyclerView recyclerView, ObservableArrayList observableArrayList) {
        recyclerView.getClass();
        observableArrayList.getClass();
        try {
            in.swiggy.android.commonsui.ui.binding.a aVar = (in.swiggy.android.commonsui.ui.binding.a) recyclerView.getAdapter();
            if (aVar != null) {
                aVar.x(observableArrayList);
            }
            recyclerView.setTag(-201, observableArrayList);
        } catch (Exception e2) {
            w.l("BindingAdapters", e2);
        }
    }

    public static final void c(Function0 function0, androidx.compose.ui.q qVar, androidx.compose.foundation.interaction.l lVar, l0 l0Var, z0 z0Var, j0 j0Var, boolean z, a2 a2Var, androidx.compose.runtime.internal.f fVar, m mVar, int i2) {
        Function0 function1;
        int i3;
        androidx.compose.ui.q qVar2;
        z0 z0Var2;
        androidx.compose.animation.core.j jVarA;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1459593952);
        if ((i2 & 6) == 0) {
            function1 = function0;
            i3 = (i0Var.i(function1) ? 4 : 2) | i2;
        } else {
            function1 = function0;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? 32 : 16;
        } else {
            qVar2 = qVar;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(true) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(lVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(l0Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            z0Var2 = z0Var;
            i3 |= i0Var.g(z0Var2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            z0Var2 = z0Var;
        }
        int i4 = i3 | 1572864;
        if ((12582912 & i2) == 0) {
            i4 |= i0Var.g(j0Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= i0Var.h(z) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var.g(a2Var) ? 536870912 : 268435456;
        }
        if (i0Var.Z(i4 & 1, (306783379 & i4) != 306783378)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            int i5 = i4 >> 6;
            i0Var.j0(-2133647540);
            h1 h1VarW = t.w(new androidx.compose.ui.graphics.a0(j0Var.b), i0Var);
            i0Var.s(false);
            i0Var.j0(-655254499);
            h1 h1VarW2 = t.w(new androidx.compose.ui.graphics.a0(j0Var.f5669a), i0Var);
            i0Var.s(false);
            long j2 = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
            long jC = androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a, 14);
            if (l0Var == null) {
                i0Var.j0(515394428);
                i0Var.s(false);
                jVarA = null;
            } else {
                i0Var.j0(-1784489691);
                jVarA = l0Var.a(true, lVar, i0Var, i5 & 1022);
                i0Var.s(false);
            }
            u.c(function1, qVar2, true, z0Var2, j2, jC, null, jVarA != null ? ((androidx.compose.ui.unit.g) ((w2) jVarA.b).getValue()).f8729a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lVar, androidx.compose.runtime.internal.g.d(1767136569, new o(h1VarW, a2Var, z, fVar, 0), i0Var), i0Var, (i4 & 14) | 805306368 | (i4 & 112) | (i4 & 896) | (i5 & 7168) | (3670016 & i4) | ((i4 << 15) & 234881024));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(function0, qVar, lVar, l0Var, z0Var, j0Var, z, a2Var, fVar, i2);
        }
    }

    public static final void c0(RecyclerView recyclerView, ArrayList arrayList) {
        recyclerView.getClass();
        arrayList.getClass();
        try {
            in.swiggy.android.commonsui.ui.binding.a aVar = (in.swiggy.android.commonsui.ui.binding.a) recyclerView.getAdapter();
            if (aVar != null) {
                aVar.x(arrayList);
            }
            WeakHashMap weakHashMap = x0.f10008a;
            o0.l(recyclerView, false);
            recyclerView.setTag(-201, arrayList);
        } catch (Exception e2) {
            w.l("BindingAdapters", e2);
        }
    }

    public static final void d(CalendarData calendarData, int i2, List list, int i3, Function2 function2, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, m mVar, int i4) {
        androidx.compose.ui.q qVar2;
        list.getClass();
        function2.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(832017186);
        int i5 = i4 | (i0Var.i(calendarData) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.i(list) ? 256 : 128) | (i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function1) ? 1048576 : 524288) | 12582912;
        if (i0Var.Z(i5 & 1, (4793491 & i5) != 4793490)) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            n nVar = n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(nVar, fVarD);
            androidx.compose.ui.layout.z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.p.d(nVar, jN, u0Var), 1.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 16.0f, 24.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD3, function8, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function5);
            androidx.activity.a.u(iHashCode4, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
            com.facebook.internal.x.f(calendarData.getTitle(), TextStyle.HEADER4, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, i0Var, 432, 1016);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            String subTitle = calendarData.getSubTitle();
            if (subTitle == null) {
                subTitle = "";
            }
            com.facebook.internal.x.f(subTitle, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVarO2, 0, null, 0, false, null, false, i0Var, 3504, 1008);
            i0Var.s(true);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(n2.o(nVar, 34.0f), 5.0f);
            boolean z = (i5 & 458752) == 131072;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(25, function0);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_popup_close, i0Var, 0), null, androidx.compose.foundation.p.k(qVarK, false, null, null, null, (Function0) objU, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var.s(true);
            androidx.transition.h.d(i2, list, i3, function2, null, i0Var, (i5 >> 3) & 8190);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.foundation.layout.k.n(nVar, 16.0f, 24.0f, 16.0f, 20.0f), 1.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(qVarE2, androidx.compose.foundation.shape.g.b(12.0f));
            boolean z2 = (i5 & 3670016) == 1048576;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.accounts.components.ui.screen.d(26, function1);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(androidx.compose.foundation.p.k(qVarA2, false, null, null, null, (Function0) objU2, 15), com.google.android.gms.dynamite.f.b0(i0Var).g(), u0Var);
            androidx.compose.ui.layout.z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarD5);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function5);
            androidx.activity.a.u(iHashCode5, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function8);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            String buttonText = calendarData.getButtonText();
            com.facebook.internal.x.f(buttonText == null ? "" : buttonText, TextStyle.BUTTON2, TextColor.TEXT_COLOR_BUTTON_PRIMARY, qVarO3, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
            i0Var = i0Var;
            a1.x(i0Var, true, true, true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.common.b(calendarData, i2, list, i3, function2, function0, function1, qVar2, i4);
        }
    }

    public static final void d0(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), z ? 1 : 0, false));
    }

    public static final void e(final in.swiggy.android.widget.didyoumean.v3.compose.kit.b bVar, androidx.compose.ui.q qVar, Function0 function0, m mVar, int i2) {
        int i3;
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        final int i4;
        boolean z;
        bVar.getClass();
        int i5 = bVar.f70269l;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1532798154);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i6 = i3 | 48;
        if ((i2 & 384) == 0) {
            i6 |= i0Var2.i(function0) ? 256 : 128;
        }
        int i7 = 1;
        if (i0Var2.Z(i6 & 1, (i6 & 147) != 146)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            int i8 = bVar.f70270m;
            boolean zE = i0Var2.e(i5) | i0Var2.g(dVar);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zE || objU == w0Var) {
                objU = new androidx.compose.ui.unit.g(dVar.n0(i5));
                i0Var2.t0(objU);
            }
            float f2 = ((androidx.compose.ui.unit.g) objU).f8729a;
            boolean zE2 = i0Var2.e(i8) | i0Var2.g(dVar);
            Object objU2 = i0Var2.U();
            if (zE2 || objU2 == w0Var) {
                objU2 = new androidx.compose.ui.unit.g(dVar.n0(i8));
                i0Var2.t0(objU2);
            }
            float f3 = ((androidx.compose.ui.unit.g) objU2).f8729a;
            n nVar = n.b;
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "did_you_mean_layout"), 1.0f);
            String str = bVar.f70260c;
            boolean z2 = (i6 & 896) == 256;
            Object objU3 = i0Var2.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new c2(i7, function0);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(f0.b(qVarE, str, function0, (PointerInputEventHandler) objU3), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.spacing_medium), f2, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.spacing_medium), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.spacing_medium));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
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
            androidx.compose.ui.text.h hVarO = O(bVar.f70261d, bVar.f70265h, bVar.f70266i, i0Var2);
            TextStyleV2 textStyleV2 = bVar.f70265h;
            TextColor textColor = bVar.f70266i;
            int i9 = i6 & 14;
            boolean z3 = i9 == 4;
            Object objU4 = i0Var2.U();
            if (z3 || objU4 == w0Var) {
                i4 = 0;
                objU4 = new Function1() { // from class: in.swiggy.android.widget.didyoumean.v3.compose.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i10 = i4;
                        b bVar2 = bVar;
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        switch (i10) {
                            case 0:
                                b0Var.getClass();
                                y.h(b0Var, bVar2.f70263f);
                                break;
                            default:
                                b0Var.getClass();
                                y.h(b0Var, bVar2.f70264g);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU4);
            } else {
                i4 = 0;
            }
            n nVar2 = nVar;
            com.facebook.internal.x.d(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU4), "dym_title"), hVarO, textStyleV2, textColor, 0, null, 0, false, null, null, false, i0Var2, 0, 2032);
            i0Var = i0Var2;
            if (bVar.n) {
                i0Var.j0(-528190317);
                androidx.compose.ui.text.h hVarO2 = O(bVar.f70262e, bVar.f70267j, bVar.f70268k, i0Var);
                TextStyleV2 textStyleV3 = bVar.f70267j;
                TextColor textColor2 = bVar.f70268k;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                nVar2 = nVar2;
                boolean z4 = i9 == 4;
                Object objU5 = i0Var.U();
                if (z4 || objU5 == w0Var) {
                    final int i10 = 1;
                    objU5 = new Function1() { // from class: in.swiggy.android.widget.didyoumean.v3.compose.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i11 = i10;
                            b bVar2 = bVar;
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                            switch (i11) {
                                case 0:
                                    b0Var.getClass();
                                    y.h(b0Var, bVar2.f70263f);
                                    break;
                                default:
                                    b0Var.getClass();
                                    y.h(b0Var, bVar2.f70264g);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU5);
                }
                com.facebook.internal.x.d(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU5), "dym_subtitle"), hVarO2, textStyleV3, textColor2, 0, null, 0, false, null, null, false, i0Var, 0, 2032);
                i0Var = i0Var;
                z = false;
            } else {
                z = false;
                i0Var.j0(-531696510);
            }
            i0Var.s(z);
            i0Var.s(true);
            qVar2 = nVar2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) bVar, (Object) qVar2, (kotlin.f) function0, i2, 16);
        }
    }

    public static final void e0(View view, int i2) {
        view.getClass();
        view.setPadding(i2, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    public static final void f(float f2, int i2, int i3, m mVar, androidx.compose.ui.q qVar) {
        androidx.compose.ui.q qVar2;
        int i4;
        float f3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1125640906);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            qVar2 = qVar;
        } else if ((i2 & 6) == 0) {
            qVar2 = qVar;
            i4 = (i0Var.g(qVar2) ? 4 : 2) | i2;
        } else {
            qVar2 = qVar;
            i4 = i2;
        }
        int i6 = i4 | 48;
        if (i0Var.Z(i6 & 1, (i6 & 19) != 18)) {
            n nVar = n.b;
            if (i5 != 0) {
                qVar2 = nVar;
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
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
            androidx.compose.ui.q qVarG = n2.g(n2.e(qVar2, 1.0f), 1.0f);
            Object objU = i0Var.U();
            float f4 = 4.0f;
            if (objU == l.f6605a) {
                objU = new com.swiggy.android.dw.renderer.compose.view.u(f4, 17);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
            i0Var.s(true);
            f3 = 4.0f;
        } else {
            i0Var.c0();
            f3 = f2;
        }
        androidx.compose.ui.q qVar3 = qVar2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(qVar3, f3, i2, i3, 1);
        }
    }

    public static final void f0(View view) {
        view.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.4f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.start();
    }

    public static final void g(ButtonType buttonType, String str, androidx.compose.ui.q qVar, NormalButtonSize normalButtonSize, boolean z, Haptic haptic, Function0 function0, m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        boolean z2;
        Haptic haptic2;
        long jG;
        buttonType.getClass();
        str.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-485556864);
        int i3 = i2 | (i0Var.g(str) ? 32 : 16) | 1794432 | (i0Var.i(function0) ? 8388608 : 4194304);
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            Haptic haptic3 = Haptic.Weak;
            float fJ = kotlin.jvm.internal.m.j(i0Var, normalButtonSize.getSizeDimen());
            long jE = androidx.compose.ui.text.android.k.e(buttonType.getTextColor(), i0Var);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.9f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), null, null, i0Var, 48, 28);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            n nVar = n.b;
            androidx.compose.ui.q qVarB = n2.b(96.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(nVar, fJ));
            boolean zG = i0Var.g(y2VarB);
            Object objU2 = i0Var.U();
            int i4 = 0;
            if (zG || objU2 == w0Var) {
                objU2 = new defpackage.r(y2VarB, i4);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarB, (Function1) objU2);
            androidx.compose.foundation.layout.c2 c2Var = androidx.compose.material.t.f5979a;
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jT = wVar.t();
            int i5 = defpackage.x.f91173a[buttonType.ordinal()];
            if (i5 == 1) {
                i0Var.j0(-770230945);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                jG = wVar2.g();
                i0Var.s(false);
            } else if (i5 == 2) {
                i0Var.j0(-770228543);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                jG = wVar3.S0();
                i0Var.s(false);
            } else if (i5 == 3) {
                i0Var.j0(-770226112);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                jG = wVar4.P0();
                i0Var.s(false);
            } else {
                if (i5 != 4) {
                    throw defpackage.w.y(-770232619, i0Var, false);
                }
                i0Var.j0(-770223728);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                jG = wVar5.k();
                i0Var.s(false);
            }
            j0 j0VarA = androidx.compose.material.t.a(jG, 0L, jT, 0L, i0Var, 0, 10);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
            androidx.compose.foundation.layout.c2 c2VarA = androidx.compose.foundation.layout.k.a();
            int i6 = 0;
            l0 l0VarB = androidx.compose.material.t.b(28086, i0Var, 0);
            boolean zI = ((i3 & 29360128) == 8388608) | i0Var.i(view);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new s(view, haptic3, function0, i6);
                i0Var.t0(objU3);
            }
            c((Function0) objU3, qVarH, lVar, l0VarB, fVarB, j0VarA, false, c2VarA, androidx.compose.runtime.internal.g.d(1643455086, new defpackage.t(jE, str, i6), i0Var), i0Var, 805309824);
            i0Var = i0Var;
            haptic2 = haptic3;
            qVar2 = nVar;
            z2 = true;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            z2 = z;
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(buttonType, str, qVar2, normalButtonSize, z2, haptic2, function0, i2);
        }
    }

    public static final void g0(TextView textView, boolean z) {
        textView.getClass();
        if (z) {
            textView.setPaintFlags(textView.getPaintFlags() | 16);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (-17));
        }
    }

    public static final void h(com.google.android.gms.ads.y yVar, String str, androidx.compose.ui.q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        yVar.getClass();
        str.getClass();
        qVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-340660813);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var2.g(yVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i3 | (i0Var2.g(str) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128);
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            Object objU = i0Var2.U();
            if (objU == l.f6605a) {
                byte[] bArrDecode = Base64.decode(str, 0);
                bArrDecode.getClass();
                objU = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                i0Var2.t0(objU);
            }
            Bitmap bitmap = (Bitmap) objU;
            if (bitmap != null) {
                i0Var2.j0(381806074);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                androidx.compose.ui.layout.z0 z0VarD = r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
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
                androidx.compose.ui.graphics.i iVar = new androidx.compose.ui.graphics.i(bitmap);
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                androidx.compose.foundation.p.b(iVar, "QR Code", wVar.a(qVar, gVar2), androidx.compose.ui.layout.o.f7684g, null, i0Var2, 24624, 232);
                n nVar = n.b;
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(wVar.a(nVar, gVar2), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.foundation.shape.g.f4514a);
                androidx.compose.ui.layout.z0 z0VarD2 = r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarD2);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.grouporder.c.qr_component_central_logo, i0Var2, 0), "", n2.s(n2.g(androidx.compose.foundation.layout.k.k(nVar, yVar.y()), yVar.x()), yVar.z()), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
                i0Var = i0Var2;
                a1.x(i0Var, true, true, false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(380283695);
                i0Var.s(false);
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f1(yVar, str, qVar, i2, 6);
        }
    }

    public static void h0(Context context, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.tejas.commons.api.models.a aVar2, in.swiggy.android.commons.ozone.a aVar3, boolean z, dagger.a aVar4) {
        context.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        ((in.swiggy.android.dataencryption.userdetails.g) aVar4.get()).b();
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        fVar.k0(aVar2);
        ((in.swiggy.android.dataencryption.userdetails.g) aVar4.get()).j((m0) aVar2.getData());
        if (FirebaseApp.initializeApp(context) != null) {
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            m0 m0Var = (m0) aVar2.getData();
            firebaseCrashlytics.setUserId(String.valueOf(m0Var != null ? m0Var.mCustomerId : null));
        }
        if (!Intrinsics.e(fVar.N(), in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG)) {
            in.swiggy.android.feature.logout.a.F(context).edit().putInt("listing_small_card_shown_count", 0).apply();
        }
        if (z) {
            in.swiggy.android.feature.ozone.c cVar = (in.swiggy.android.feature.ozone.c) aVar3;
            in.swiggy.android.feature.ozone.a aVar5 = cVar.f49683a;
            if (aVar5.e()) {
                aVar5.a();
                String strT = fVar.t();
                if (strT == null || strT.length() == 0) {
                    return;
                }
                cVar.a("FetchUserProfileWorker");
            }
        }
    }

    public static final boolean i(View view) {
        return view.isAttachedToWindow();
    }

    public static final void i0(FragmentActivity fragmentActivity, String str, String[] strArr, String str2) {
        str.getClass();
        str2.getClass();
        try {
            if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || fragmentActivity.getSupportFragmentManager().isDestroyed() || fragmentActivity.getSupportFragmentManager().isStateSaved()) {
                return;
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            if (supportFragmentManager.findFragmentByTag("RatingBottomSheetDialogFragment") != null) {
                return;
            }
            RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = new RatingBottomSheetDialogFragment();
            Bundle bundleB = com.airbnb.lottie.compose.a.b("order_id", str);
            bundleB.putStringArray("rating_type", strArr);
            bundleB.putString("rate_source", str2);
            ratingBottomSheetDialogFragment.setArguments(bundleB);
            q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
            q1VarBeginTransaction.g(0, ratingBottomSheetDialogFragment, "RatingBottomSheetDialogFragment", 1);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        } catch (Exception unused) {
        }
    }

    public static String j(String str, MenuItem menuItem) {
        str.getClass();
        menuItem.getClass();
        return k(str, "Badges", t(menuItem).toString());
    }

    public static void j0(Context context, boolean z, boolean z2, String str, String str2) {
        AppType appType;
        androidx.work.impl.utils.k kVarE;
        NetworkType networkType;
        context.getClass();
        str.getClass();
        str2.getClass();
        Context applicationContext = context.getApplicationContext();
        if ((applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
            appType = AppType.Swiggy;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("FetchUserProfileWorker.isSilentSession", Boolean.valueOf(z));
        linkedHashMap.put(AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE, str);
        linkedHashMap.put("deviceModelName", str2);
        androidx.work.g gVar = new androidx.work.g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        androidx.work.impl.utils.k kVar = new androidx.work.impl.utils.k(null);
        NetworkType networkType2 = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (appType == AppType.Swiggy) {
            networkType = NetworkType.CONNECTED;
            kVarE = com.airbnb.lottie.compose.a.e(networkType, null);
            new androidx.work.e(kVarE, networkType, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        } else {
            kVarE = kVar;
            networkType = networkType2;
        }
        androidx.work.t tVar = new androidx.work.t(FetchUserProfileWorker.class);
        tVar.f12388c.f12657e = gVar;
        tVar.f12388c.f12662j = new androidx.work.e(kVarE, networkType, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        androidx.work.u uVar = (androidx.work.u) tVar.b();
        FetchUserProfileWorker.f64270l = uVar.f12391a;
        w.e("FetchUserProfileWorker", "userIdPresent " + z2);
        androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
        qVarE.getClass();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        NetworkType networkType3 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType3, null), networkType3, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet2));
        androidx.work.t tVar2 = new androidx.work.t(FetchUserAddressesWorker.class);
        tVar2.f12388c.f12662j = eVar;
        androidx.work.u uVar2 = (androidx.work.u) tVar2.b();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        existingWorkPolicy.getClass();
        List listC = kotlin.collections.z.c(uVar);
        if (listC.isEmpty()) {
            com.google.gson.internal.c.t("beginUniqueWork needs at least one OneTimeWorkRequest.");
            return;
        }
        androidx.work.impl.n nVar = new androidx.work.impl.n(qVarE, "FetchUserProfileWorker", existingWorkPolicy, listC, null);
        List listSingletonList = Collections.singletonList(uVar2);
        if (!listSingletonList.isEmpty()) {
            nVar = new androidx.work.impl.n(qVarE, "FetchUserProfileWorker", ExistingWorkPolicy.KEEP, listSingletonList, Collections.singletonList(nVar));
        }
        nVar.a();
    }

    public static String k(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(str2, str3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("DishUtils", e2);
            return str;
        }
    }

    public static long k0(String str) {
        long j2 = androidx.compose.ui.graphics.a0.f7014j;
        if (str == null) {
            return j2;
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        return str != null ? androidx.compose.ui.graphics.i0.b(DoCkViewUtilsKt.safeParseColor$default(str, 0, 1, null)) : j2;
    }

    public static String l(int i2, String str, String str2) {
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(str2, i2);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("DishUtils", e2);
            return str;
        }
    }

    public static final TextStyleV2 l0(DlsFontV2 dlsFontV2) {
        dlsFontV2.getClass();
        switch (in.swiggy.android.commonsui.view.fonts.b.f32821a[dlsFontV2.ordinal()]) {
            case 1:
                return TextStyleV2.HERO_NEUTRAL_BLACK;
            case 2:
                return TextStyleV2.HERO_NEUTRAL_BOLD;
            case 3:
                return TextStyleV2.HEADER1_NEUTRAL_BLACK;
            case 4:
                return TextStyleV2.HEADER1_NEUTRAL_BOLD;
            case 5:
                return TextStyleV2.HEADER2_NEUTRAL_BLACK;
            case 6:
                return TextStyleV2.HEADER2_NEUTRAL_BOLD;
            case 7:
                return TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            case 8:
                return TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
            case 9:
                return TextStyleV2.SUBHEADING2_NEUTRAL_BLACK;
            case 10:
                return TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM;
            case 11:
                return TextStyleV2.SUBHEADING2_NEUTRAL_BOLD;
            case 12:
                return TextStyleV2.BODY1_NEUTRAL_BLACK;
            case 13:
                return TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            case 14:
                return TextStyleV2.BODY1_NEUTRAL_REGULAR;
            case 15:
                return TextStyleV2.BODY2_NEUTRAL_BOLD;
            case 16:
                return TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            case 17:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 18:
                return TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return TextStyleV2.BODY3_NEUTRAL_REGULAR;
            case 20:
                return TextStyleV2.BODY3_NEUTRAL_BOLD;
            case 21:
                return TextStyleV2.OVERLINE_NEUTRAL_BLACK;
            case 22:
                return TextStyleV2.CAPTION_NEUTRAL_BLACK;
            case 23:
                return TextStyleV2.CAPTION_NEUTRAL_BOLD;
            case 24:
                return TextStyleV2.BODY1_NEUTRAL_BOLD;
            case 25:
                return TextStyleV2.BODY3_NEUTRAL_BOLD;
            case 26:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            case 28:
                return TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            case 29:
                return TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
            case 30:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            case 31:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_BLACK;
            case 32:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM;
            case 33:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD_SPACED;
            case 34:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_REGULAR;
            case 36:
                return TextStyleV2.HEADER_H2_BIGGER;
            case 37:
                return TextStyleV2.HEADER_H3_BIGGER;
            case 38:
                return TextStyleV2.HEADER_H4_BIGGER;
            case 39:
                return TextStyleV2.OVERLINE_TIGHT_NEUTRAL_BOLD;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static String m(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        return k(str, str2, str3);
    }

    public static com.google.android.gms.maps.internal.c m0(Context context) throws GooglePlayServicesNotAvailableException {
        c0.i(context);
        LogInstrumentation.d("i", "preferredRenderer: ".concat("null"));
        com.google.android.gms.maps.internal.c cVar = f1565c;
        if (cVar != null) {
            return cVar;
        }
        int i2 = com.google.android.gms.common.e.f20708e;
        int iB = com.google.android.gms.common.e.b(context, 13400000);
        if (iB != 0) {
            throw new GooglePlayServicesNotAvailableException(iB);
        }
        com.google.android.gms.maps.internal.c cVarO0 = o0(context, null);
        f1565c = cVarO0;
        try {
            Parcel parcelZzJ = cVarO0.zzJ(9, cVarO0.zza());
            int i3 = parcelZzJ.readInt();
            parcelZzJ.recycle();
            String packageName = context.getPackageName();
            if (i3 != 2 || packageName.equals("com.google.android.apps.photos")) {
                LogInstrumentation.d("i", "not early loading native code");
            } else {
                LogInstrumentation.d("i", "early loading native code");
                try {
                    com.google.android.gms.maps.internal.c cVar2 = f1565c;
                    com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(n0(context, null));
                    Parcel parcelZza = cVar2.zza();
                    zzc.zzg(parcelZza, bVar);
                    cVar2.zzc(11, parcelZza);
                } catch (RemoteException e2) {
                    com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                    return null;
                } catch (UnsatisfiedLinkError unused) {
                    LogInstrumentation.w("i", "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                    b = null;
                    f1565c = o0(context, MapsInitializer$Renderer.LEGACY);
                }
            }
            try {
                com.google.android.gms.maps.internal.c cVar3 = f1565c;
                com.google.android.gms.dynamic.b bVar2 = new com.google.android.gms.dynamic.b(n0(context, null).getResources());
                Parcel parcelZza2 = cVar3.zza();
                zzc.zzg(parcelZza2, bVar2);
                parcelZza2.writeInt(19020000);
                cVar3.zzc(6, parcelZza2);
                return f1565c;
            } catch (RemoteException e3) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e3);
                return null;
            }
        } catch (RemoteException e4) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e4);
            return null;
        }
    }

    public static String n(String str, List list) {
        str.getClass();
        list.getClass();
        try {
            return kotlin.text.b0.E(1, str) + ", \"soft_cart_items\": " + list + "}";
        } catch (JSONException e2) {
            w.l("DishUtils", e2);
            return str;
        }
    }

    public static Context n0(Context context, MapsInitializer$Renderer mapsInitializer$Renderer) {
        Context contextCreatePackageContext;
        Context context2 = b;
        if (context2 == null) {
            String str = mapsInitializer$Renderer == MapsInitializer$Renderer.LEGACY ? "com.google.android.gms.maps_legacy_dynamite" : "com.google.android.gms.maps_core_dynamite";
            context2 = null;
            try {
                contextCreatePackageContext = com.google.android.gms.dynamite.e.c(context, com.google.android.gms.dynamite.e.b, str).f20935a;
            } catch (Exception e2) {
                try {
                    if (str.equals("com.google.android.gms.maps_dynamite")) {
                        LogInstrumentation.e("i", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = com.google.android.gms.common.e.f20708e;
                        contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                    } else {
                        try {
                            LogInstrumentation.d("i", "Attempting to load maps_dynamite again.");
                            contextCreatePackageContext = com.google.android.gms.dynamite.e.c(context, com.google.android.gms.dynamite.e.b, "com.google.android.gms.maps_dynamite").f20935a;
                        } catch (Exception e3) {
                            LogInstrumentation.e("i", "Failed to load maps module, use pre-Chimera", e3);
                            int i3 = com.google.android.gms.common.e.f20708e;
                            contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    contextCreatePackageContext = null;
                }
            }
            b = contextCreatePackageContext;
            if (contextCreatePackageContext != null) {
                return contextCreatePackageContext;
            }
            kotlinx.io.a.s("Unable to load maps module, maps container context is null");
        }
        return context2;
    }

    public static String o(String str, String str2) {
        str.getClass();
        str2.getClass();
        return k(str, "clickTilePosition", str2);
    }

    public static com.google.android.gms.maps.internal.c o0(Context context, MapsInitializer$Renderer mapsInitializer$Renderer) {
        LogInstrumentation.i("i", "Making Creator dynamically");
        ClassLoader classLoader = n0(context, mapsInitializer$Renderer).getClassLoader();
        try {
            c0.i(classLoader);
            Class<?> clsLoadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                IBinder iBinder = (IBinder) clsLoadClass.newInstance();
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                    return iInterfaceQueryLocalInterface instanceof com.google.android.gms.maps.internal.c ? (com.google.android.gms.maps.internal.c) iInterfaceQueryLocalInterface : new com.google.android.gms.maps.internal.c(iBinder, "com.google.android.gms.maps.internal.ICreator");
                }
                kotlinx.io.a.s("Unable to load maps module, IBinder for com.google.android.gms.maps.internal.CreatorImpl is null");
                return null;
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(clsLoadClass.getName()), e2);
            } catch (InstantiationException e3) {
                throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(clsLoadClass.getName()), e3);
            }
        } catch (ClassNotFoundException e4) {
            kotlinx.io.a.l("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e4);
            return null;
        }
    }

    public static final String p(MealCollectionType mealCollectionType) {
        mealCollectionType.getClass();
        switch (in.swiggy.android.widget.item.meals.e.f74529a[mealCollectionType.ordinal()]) {
            case 1:
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD;
            case 2:
            case 3:
                return "inline_cat";
            case 4:
                return "immersive";
            case 5:
                return "vert_col";
            case 6:
                return null;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final String q(in.swiggy.android.dls.imageloading.e eVar, in.swiggy.dls.common_component_kit.model.g gVar, boolean z) {
        String str;
        gVar.getClass();
        if (eVar != null && (str = eVar.f45173a) != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                return eVar.b.b(z ? -1 : gVar.b, z ? -1 : gVar.f79647a, str);
            }
        }
        return null;
    }

    public static in.swiggy.android.dls.bottomhalfcards.k r(in.swiggy.android.dls.databinding.c cVar) {
        cVar.getClass();
        View view = cVar.f10142e;
        view.getClass();
        LinearLayout linearLayout = cVar.A;
        linearLayout.getClass();
        ImageView imageView = cVar.y;
        imageView.getClass();
        TopRoundedCardView topRoundedCardView = cVar.x;
        topRoundedCardView.getClass();
        NestedScrollView nestedScrollView = cVar.z;
        nestedScrollView.getClass();
        FrameLayout frameLayout = cVar.w;
        frameLayout.getClass();
        return new in.swiggy.android.dls.bottomhalfcards.k((ViewGroup) view, linearLayout, imageView, topRoundedCardView, nestedScrollView, frameLayout);
    }

    public static in.swiggy.android.dls.bottomhalfcards.k s(in.swiggy.android.dls.databinding.e eVar) {
        LinearLayout linearLayout = (LinearLayout) eVar.b;
        linearLayout.getClass();
        LinearLayout linearLayout2 = (LinearLayout) eVar.f44984c;
        return new in.swiggy.android.dls.bottomhalfcards.k(linearLayout, linearLayout2, (ImageView) eVar.f44986e, linearLayout2, (NestedScrollView) eVar.f44987f, (FrameLayout) eVar.f44985d);
    }

    public static ArrayList t(MenuItem menuItem) {
        menuItem.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = menuItem.itemLevelDiscount;
        boolean z = true;
        if (i2 != 1 && i2 != 3) {
            z = false;
        }
        Boolean bool = menuItem.isBolt;
        if (bool != null && bool.booleanValue()) {
            arrayList.add("Bolt");
        }
        Boolean bool2 = menuItem.isBestSeller;
        if (bool2 != null && bool2.booleanValue()) {
            arrayList.add("Bestseller");
        }
        if (z) {
            arrayList.add("BXGY");
        }
        return arrayList;
    }

    public static ArrayList u(String str, HashMap map) {
        map.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : map.entrySet()) {
            obj.getClass();
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            key.getClass();
            if (x.x((String) key, str, false)) {
                Object key2 = entry.getKey();
                key2.getClass();
                String str2 = (String) key2;
                int length = str.length() + StringsKt.R(str2, str, 0, false, 6) + 1;
                if (length < str2.length()) {
                    String strSubstring = str2.substring(length);
                    int iR = StringsKt.R(strSubstring, "-", 0, false, 6);
                    if (iR > 0 && iR < strSubstring.length()) {
                        strSubstring = strSubstring.substring(0, iR);
                    }
                    if (!arrayList.contains(strSubstring)) {
                        arrayList.add(strSubstring);
                    }
                }
            }
        }
        return arrayList;
    }

    public static in.swiggy.dls.componentkit.menuitem.n v(List list) {
        Boolean boolValueOf;
        String strA;
        list.getClass();
        if (!list.isEmpty()) {
            DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
            if (dishImageBadge == null || (strA = dishImageBadge.getImageId()) == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(strA.length() == 0);
            }
            if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                DishImageBadge dishImageBadge2 = (DishImageBadge) list.get(0);
                Padding paddingC = dishImageBadge2.getPadding();
                return new in.swiggy.dls.componentkit.menuitem.n(dishImageBadge2.getImageId(), dishImageBadge2.getSize().getWidth(), dishImageBadge2.getSize().getHeight(), paddingC != null ? new in.swiggy.dls.common_component_kit.model.l(paddingC.getLeft(), paddingC.getTop(), paddingC.getRight(), paddingC.getBottom()) : null);
            }
        }
        return null;
    }

    public static androidx.compose.ui.platform.d w() {
        if (androidx.compose.ui.platform.d.f8013d == null) {
            androidx.compose.ui.platform.d.f8013d = new androidx.compose.ui.platform.d();
        }
        androidx.compose.ui.platform.d dVar = androidx.compose.ui.platform.d.f8013d;
        dVar.getClass();
        return dVar;
    }

    public static EventsDetailFragment x() {
        return new EventsDetailFragment();
    }

    public static UUID y() {
        return FetchUserProfileWorker.f64270l;
    }

    public static final int z(RemoteLottieRepeatMode remoteLottieRepeatMode) {
        remoteLottieRepeatMode.getClass();
        int i2 = in.swiggy.android.track.utils.c.f66414a[remoteLottieRepeatMode.ordinal()];
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 1;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    @Override // androidx.transition.q
    public float b(ViewGroup viewGroup, View view) {
        return view.getTranslationX();
    }
}
