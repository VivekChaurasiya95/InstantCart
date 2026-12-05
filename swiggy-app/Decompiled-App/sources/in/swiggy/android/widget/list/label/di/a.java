package in.swiggy.android.widget.list.label.di;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.core.imagecapture.k;
import androidx.compose.animation.core.u;
import androidx.compose.animation.w1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.foundation.o1;
import androidx.compose.material.j0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.font.t;
import androidx.dynamicanimation.animation.f;
import androidx.dynamicanimation.animation.g;
import androidx.dynamicanimation.animation.h;
import androidx.dynamicanimation.animation.i;
import androidx.work.impl.model.p;
import app.rive.runtime.kotlin.core.Loop;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.facebook.internal.x;
import com.google.firebase.messaging.Constants;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.model.v1.a1;
import com.swiggy.android.dw.schema.model.v1.c;
import com.swiggy.android.dw.schema.model.v1.d1;
import com.swiggy.android.dw.schema.model.v1.e0;
import com.swiggy.android.dw.schema.model.v1.f1;
import com.swiggy.android.dw.schema.model.v1.h0;
import com.swiggy.android.dw.schema.model.v1.k0;
import com.swiggy.android.dw.schema.model.v1.l;
import com.swiggy.android.dw.schema.model.v1.n0;
import com.swiggy.android.dw.schema.model.v1.q0;
import com.swiggy.android.dw.schema.model.v1.r;
import com.swiggy.android.dw.schema.model.v1.u0;
import com.swiggy.android.dw.schema.model.v1.v;
import com.swiggy.android.dw.schema.model.v1.x0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.o;
import com.swiggy.android.dw.schema.model.v2.properties.d;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.b6;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.f2;
import com.swiggy.android.dw.schema.properties.g3;
import com.swiggy.android.dw.schema.properties.l0;
import com.swiggy.android.dw.schema.properties.m0;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
import com.swiggy.android.dw.schema.properties.w5;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.x7;
import com.swiggy.android.dw.schema.properties.y0;
import com.swiggy.android.dw.schema.properties.z7;
import in.swiggy.android.clusterwidget.ClusterWidget;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.rv.ItemThemeType;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.e;
import in.swiggy.android.dls.compose.superbutton.s;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.icon.compose.b;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mxn.databinding.b2;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.dls.im.componentkit.stackedWidget.ThemedImageWithTextBelowTabStrip;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f74606a;
    public static b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b f74607c;

    public static final boolean A(String str) {
        String upperCase;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        } else {
            upperCase = null;
        }
        return Intrinsics.e(upperCase, "PRINT");
    }

    public static final k B() {
        m mVar = in.swiggy.android.composer.theme.a.f38994a;
        t tVar = t.f8453g;
        b1 b1Var = new b1(0L, 0L, tVar, null, mVar, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777179);
        t tVar2 = t.f8454h;
        b1 b1Var2 = new b1(0L, 0L, tVar2, null, mVar, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777179);
        b1 b1Var3 = new b1(0L, 0L, tVar2, null, mVar, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777179);
        t tVar3 = t.f8456j;
        return new k(b1Var, b1Var2, b1Var3, new b1(0L, 0L, tVar3, null, mVar, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777179), new b1(0L, 0L, t.f8458l, null, mVar, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777179), new b1(0L, 0L, tVar3, null, mVar, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777179), new b1(0L, 0L, tVar, null, in.swiggy.android.composer.theme.a.b, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777179));
    }

    public static void C(Path path, float f2, float f3, float f4, float f5, float f6) {
        path.getClass();
        path.arcTo(new RectF(f2 - f4, f3 - f4, f2 + f4, f3 + f4), f5, f6, false);
    }

    public static Integer D(Context context, int i2) {
        context.getClass();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.resourceId;
        return i3 != 0 ? Integer.valueOf(context.getColor(i3)) : Integer.valueOf(typedValue.data);
    }

    public static void E(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        path.getClass();
        path.moveTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5);
        float f9 = f5 - f8;
        C(path, f2 - f8, f9, f8, 90.0f, -90.0f);
        float f10 = f6 + f7;
        C(path, f2 + f7, f10, f7, 180.0f, 90.0f);
        float f11 = f2 + f3;
        C(path, f11 - f7, f10, f7, 270.0f, 90.0f);
        C(path, f11 + f8, f9, f8, 180.0f, -90.0f);
        path.lineTo(f4, f5);
    }

    public static final void F(TextView textView, Integer num) {
        textView.getClass();
        if (num != null) {
            textView.setTextColor(num.intValue());
        }
    }

    public static void G() {
        f74606a = true;
    }

    public static h H(float f2, float f3, float f4, float f5, final Function1 function1) {
        h hVar = new h(new g(f2));
        i iVar = new i(f3);
        iVar.c(f4);
        iVar.a(f5);
        hVar.f10512l = iVar;
        hVar.a(new f() { // from class: in.swiggy.dls.im.componentkit.stackedWidget.h
            @Override // androidx.dynamicanimation.animation.f
            public final void a(float f6) {
                function1.invoke(Float.valueOf(f6));
            }
        });
        hVar.h();
        return hVar;
    }

    public static h I(ImageView imageView, h hVar, float f2, boolean z) {
        imageView.getClass();
        if (hVar != null) {
            hVar.c();
        }
        return H(z ? imageView.getScaleX() : imageView.getScaleY(), f2, ThemedImageWithTextBelowTabStrip.y, ThemedImageWithTextBelowTabStrip.z, new androidx.activity.compose.h(z, imageView, 8));
    }

    public static final a0 J(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = new a0(i0.b(Color.parseColor(str)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        return (a0) failure;
    }

    public static final ItemThemeType K(ThemeType themeType) {
        themeType.getClass();
        int i2 = in.swiggy.android.mxn_common.utils.a.f60172a[themeType.ordinal()];
        if (i2 == 1) {
            return ItemThemeType.THEME_TYPE_LIGHT;
        }
        if (i2 == 2) {
            return ItemThemeType.THEME_TYPE_DARK;
        }
        p.j();
        return null;
    }

    public static final m1 L(f1 f1Var) {
        f1Var.getClass();
        if (f1Var instanceof com.swiggy.android.dw.schema.model.v1.i) {
            com.swiggy.android.dw.schema.model.v1.i iVar = (com.swiggy.android.dw.schema.model.v1.i) f1Var;
            String str = iVar.f25895c;
            k1 k1VarM = M(f1Var);
            List<c> list = iVar.u;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (c cVar : list) {
                m1 m1VarL = L(cVar.b);
                com.swiggy.android.dw.schema.model.v1.f fVar = cVar.f25856c;
                fVar.getClass();
                arrayList.add(new com.swiggy.android.dw.schema.model.v2.c(m1VarL, new com.swiggy.android.dw.schema.model.v2.f(fVar.b)));
            }
            return new com.swiggy.android.dw.schema.model.v2.i(str, k1VarM, arrayList);
        }
        if (f1Var instanceof l) {
            l lVar = (l) f1Var;
            k1 k1VarM2 = M(lVar);
            float f2 = lVar.f25923g;
            String str2 = lVar.f25919c;
            Float fValueOf = f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(f2) : null;
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() * 0.36f : 10.0f;
            List<c> list2 = lVar.u;
            ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
            for (c cVar2 : list2) {
                m1 m1VarL2 = L(cVar2.b);
                com.swiggy.android.dw.schema.model.v1.f fVar2 = cVar2.f25856c;
                fVar2.getClass();
                arrayList2.add(new com.swiggy.android.dw.schema.model.v2.c(m1VarL2, new com.swiggy.android.dw.schema.model.v2.f(fVar2.b)));
            }
            e5 e5Var = k1VarM2.f26058i;
            float f3 = e5Var.f26155a;
            float f4 = e5Var.f26156c;
            float f5 = fFloatValue / 2.0f;
            b3 b3Var = null;
            int i2 = 28;
            r5 r5Var = null;
            w0 w0Var = new w0(androidx.camera.camera2.internal.l.o(str2, "-left-cutout"), o(fFloatValue, (-f3) - f5), r5Var, b3Var, i2);
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            return new com.swiggy.android.dw.schema.model.v2.i(str2, k1VarM2, CollectionsKt.j0(kotlin.collections.a0.j(new com.swiggy.android.dw.schema.model.v2.c(w0Var, new com.swiggy.android.dw.schema.model.v2.f(4)), new com.swiggy.android.dw.schema.model.v2.c(new w0(androidx.camera.camera2.internal.l.o(str2, "-right-cutout"), o(fFloatValue, f4 + f5), r5Var, b3Var, i2), new com.swiggy.android.dw.schema.model.v2.f(6))), arrayList2));
        }
        if (f1Var instanceof r) {
            r rVar = (r) f1Var;
            return new o(rVar.b, M(f1Var), rVar.v, new f2(rVar.w));
        }
        if (f1Var instanceof v) {
            v vVar = (v) f1Var;
            String str3 = vVar.b;
            k1 k1VarM3 = M(f1Var);
            x2 x2Var = vVar.v;
            int i3 = vVar.w;
            s4 s4Var = vVar.x;
            String str4 = vVar.y;
            return new com.swiggy.android.dw.schema.model.v2.r(str3, k1VarM3, x2Var, i3, s4Var, str4 != null ? new b3(str4) : null);
        }
        if (f1Var instanceof e0) {
            e0 e0Var = (e0) f1Var;
            return new com.swiggy.android.dw.schema.model.v2.b0(e0Var.b, M(f1Var), e0Var.v, e0Var.w, new g3(e0Var.x));
        }
        if (f1Var instanceof h0) {
            h0 h0Var = (h0) f1Var;
            return new com.swiggy.android.dw.schema.model.v2.e0(h0Var.b, M(f1Var), h0Var.v, h0Var.w, h0Var.x, h0Var.y, h0Var.z, h0Var.A, h0Var.B);
        }
        if (f1Var instanceof k0) {
            k0 k0Var = (k0) f1Var;
            return new com.swiggy.android.dw.schema.model.v2.h0(k0Var.b, M(f1Var), k0Var.v, k0Var.w, k0Var.x);
        }
        if (f1Var instanceof u0) {
            u0 u0Var = (u0) f1Var;
            String str5 = u0Var.f25954c;
            k1 k1VarM4 = M(f1Var);
            List<n0> list3 = u0Var.u;
            ArrayList arrayList3 = new ArrayList(b0.q(list3, 10));
            for (n0 n0Var : list3) {
                m1 m1VarL3 = L(n0Var.b);
                q0 q0Var = n0Var.f25933c;
                q0Var.getClass();
                arrayList3.add(new com.swiggy.android.dw.schema.model.v2.n0(m1VarL3, new com.swiggy.android.dw.schema.model.v2.q0(q0Var.b)));
            }
            return new t0(str5, k1VarM4, arrayList3, u0Var.x, u0Var.y);
        }
        if (f1Var instanceof x0) {
            x0 x0Var = (x0) f1Var;
            String str6 = x0Var.b;
            k1 k1VarM5 = M(f1Var);
            s5 s5Var = x0Var.v;
            s4 s4Var2 = x0Var.w;
            String str7 = x0Var.x;
            return new w0(str6, k1VarM5, s5Var, s4Var2, str7 != null ? new b3(str7) : null);
        }
        if (f1Var instanceof a1) {
            a1 a1Var = (a1) f1Var;
            String str8 = a1Var.b;
            k1 k1VarM6 = M(f1Var);
            String str9 = a1Var.v;
            return new com.swiggy.android.dw.schema.model.v2.a1(str8, k1VarM6, str9 != null ? new b6(str9) : null, new w5(a1Var.w), a1Var.x, a1Var.y, a1Var.z, a1Var.A, a1Var.B, a1Var.C, a1Var.D, a1Var.E, a1Var.F, 16448);
        }
        if (f1Var instanceof d1) {
            d1 d1Var = (d1) f1Var;
            return new g1(d1Var.b, M(f1Var), d1Var.v, d1Var.w, d1Var.x, d1Var.y, d1Var.z, d1Var.A, d1Var.B, d1Var.C, d1Var.D, d1Var.E, d1Var.F, d1Var.G);
        }
        p.j();
        return null;
    }

    public static final k1 M(f1 f1Var) {
        c8 x7Var;
        c8 x7Var2;
        com.swiggy.android.dw.schema.properties.u0 u0Var;
        com.swiggy.android.dw.schema.model.v2.properties.h hVar;
        com.swiggy.android.dw.schema.properties.u0 u0Var2;
        com.swiggy.android.dw.schema.properties.u0 u0Var3;
        com.swiggy.android.dw.schema.model.v2.properties.h dVar;
        float fO = f1Var.o();
        float fP = f1Var.p();
        float fR = f1Var.r();
        if (fR == -1.0f) {
            x7Var = z7.INSTANCE;
        } else {
            x7Var = fR == -2.0f ? b8.INSTANCE : new x7(fR);
        }
        float fK = f1Var.k();
        if (fK == -1.0f) {
            x7Var2 = z7.INSTANCE;
        } else {
            x7Var2 = fK == -2.0f ? b8.INSTANCE : new x7(fK);
        }
        c8 c8Var = x7Var2;
        float fN = f1Var.n();
        float fM = f1Var.m();
        boolean zS = f1Var.s();
        e5 e5VarQ = f1Var.q();
        e5 e5VarL = f1Var.l();
        com.swiggy.android.dw.schema.properties.b1 b1VarH = f1Var.h();
        int iJ = f1Var.j();
        float fB = f1Var.b();
        com.swiggy.android.dw.schema.properties.b0 b0VarD = f1Var.d();
        m0 m0VarF = f1Var.f();
        if (m0VarF != null) {
            if (m0VarF instanceof l0) {
                l0 l0Var = (l0) m0VarF;
                u0Var = null;
                dVar = new com.swiggy.android.dw.schema.model.v2.properties.g(l0Var.f26211a, l0Var.b);
            } else {
                u0Var = null;
                if (!(m0VarF instanceof com.swiggy.android.dw.schema.properties.i0)) {
                    p.j();
                    return null;
                }
                com.swiggy.android.dw.schema.properties.i0 i0Var = (com.swiggy.android.dw.schema.properties.i0) m0VarF;
                dVar = new d(i0Var.f26180a, i0Var.f26181c, i0Var.b);
            }
            hVar = dVar;
        } else {
            x7Var = x7Var;
            u0Var = null;
            hVar = null;
        }
        y0 y0VarG = f1Var.g();
        if (y0VarG != null) {
            u0Var3 = new com.swiggy.android.dw.schema.properties.u0(y0VarG.f26291a);
            u0Var2 = u0Var;
        } else {
            u0Var2 = u0Var;
            u0Var3 = u0Var2;
        }
        k1 k1Var = new k1(fO, fP, x7Var, c8Var, fN, fM, zS, e5VarQ, e5VarL, b1VarH, iJ, fB, b0VarD, hVar, u0Var3, f1Var.a(), f1Var.e(), f1Var.c(), f1Var.i(), 1048640);
        k1Var.v = null;
        return k1Var;
    }

    public static final void a(in.swiggy.android.accounts.components.data.activeOrder.b bVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1911554328);
        int i3 = (i0Var.g(bVar) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.transition.h.i((i3 << 3) & 896, i0Var, null, bVar.f29276a, z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.activeOrder.a(i2, z, bVar, i4);
        }
    }

    public static androidx.compose.ui.graphics.painter.a b(androidx.compose.ui.graphics.i iVar, int i2) {
        Bitmap bitmap = iVar.f7116a;
        androidx.compose.ui.graphics.painter.a aVar = new androidx.compose.ui.graphics.painter.a(iVar, (((long) bitmap.getWidth()) << 32) | (((long) bitmap.getHeight()) & 4294967295L));
        aVar.f7203h = i2;
        return aVar;
    }

    public static final void c(Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1747716626);
        int i4 = i2 | (i0Var.i(function0) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            boolean z = (i4 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                i3 = 1;
                y yVar = new y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, e.f44492a, w.f44519a, new s(new in.swiggy.android.dls.compose.superbutton.t(new b(in.swiggy.android.dls.i.dls_generic_refresh_20dp), IconColor.TEXT_COLOR_BUTTON_PRIMARY, null)), ButtonElevationConfig.OFF, "Try again", "Try again", (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1536);
                i0Var.t0(yVar);
                objU = yVar;
            } else {
                i3 = 1;
            }
            y yVar2 = (y) objU;
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 36.0f, i3, n2.e(nVar, 1.0f));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarM);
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
            x.g("Sorry, something went wrong", TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 438, 0, 8152);
            x.g("Please try again.", TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 438, 0, 8152);
            i0Var = i0Var;
            q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 131.0f), 38.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarG);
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
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 13);
        }
    }

    public static final void d(androidx.compose.foundation.lazy.staggeredgrid.x xVar, q qVar, androidx.compose.foundation.lazy.staggeredgrid.w wVar, c2 c2Var, androidx.compose.foundation.layout.j jVar, float f2, c0 c0Var, boolean z, androidx.compose.foundation.e eVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.foundation.lazy.staggeredgrid.w wVar2;
        c0 c0Var2;
        androidx.compose.foundation.e eVarA;
        androidx.compose.foundation.lazy.staggeredgrid.w wVar3;
        int i3;
        c2 c2Var2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-670735644);
        int i4 = 2;
        int i5 = i2 | (i0Var.g(xVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16) | 373317760;
        int i6 = i0Var.i(function1) ? 4 : 2;
        boolean z2 = true;
        if (i0Var.Z(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            i0Var.e0();
            int i7 = i2 & 1;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (i7 == 0 || i0Var.F()) {
                Object[] objArr = new Object[0];
                androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.staggeredgrid.w.x;
                boolean zE = i0Var.e(0) | i0Var.e(0);
                Object objU = i0Var.U();
                if (zE || objU == w0Var) {
                    objU = new androidx.activity.compose.b(11);
                    i0Var.t0(objU);
                }
                wVar3 = (androidx.compose.foundation.lazy.staggeredgrid.w) androidx.compose.runtime.saveable.k.b(objArr, eVar2, (Function0) objU, i0Var, 0);
                u uVarA = w1.a(i0Var);
                boolean zG = i0Var.g(uVarA);
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    objU2 = new androidx.compose.foundation.gestures.j(uVarA);
                    i0Var.t0(objU2);
                }
                i3 = i5 & (-1908409217);
                eVarA = androidx.compose.foundation.w1.a(i0Var);
                c0Var2 = (androidx.compose.foundation.gestures.j) objU2;
            } else {
                i0Var.c0();
                i3 = i5 & (-1908409217);
                wVar3 = wVar;
                c0Var2 = c0Var;
                z2 = z;
                eVarA = eVar;
            }
            i0Var.t();
            Orientation orientation = Orientation.Horizontal;
            float fE = jVar.e();
            int i8 = (i3 & 14) | 432;
            boolean z3 = (((i8 & 14) ^ 6) > 4 && i0Var.g(xVar)) || (i8 & 6) == 4;
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                c2Var2 = c2Var;
                objU3 = new androidx.compose.foundation.lazy.staggeredgrid.v(new androidx.compose.foundation.j(i4, c2Var2, xVar, jVar));
                i0Var.t0(objU3);
            } else {
                c2Var2 = c2Var;
            }
            androidx.compose.foundation.lazy.staggeredgrid.w wVar4 = wVar3;
            androidx.compose.foundation.lazy.staggeredgrid.h.a(wVar4, orientation, (androidx.compose.foundation.lazy.staggeredgrid.v) objU3, qVar, c2Var2, c0Var2, z2, eVarA, f2, fE, function1, i0Var, ((i3 << 6) & 7168) | 818110512, (i6 << 3) & 112);
            wVar2 = wVar4;
        } else {
            i0Var.c0();
            wVar2 = wVar;
            c0Var2 = c0Var;
            z2 = z;
            eVarA = eVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.staggeredgrid.b(xVar, qVar, wVar2, c2Var, jVar, f2, c0Var2, z2, eVarA, function1, i2);
        }
    }

    public static final void e(androidx.navigationevent.compose.f fVar, boolean z, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        Function0 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1220469155);
        int i3 = i2 | (i0Var.g(fVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | 384 | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new androidx.activity.compose.b(28);
                i0Var.t0(objU);
            }
            Function0 function3 = (Function0) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new androidx.activity.compose.b(29);
                i0Var.t0(objU2);
            }
            Function0 function4 = (Function0) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new androidx.navigationevent.compose.c(i4);
                i0Var.t0(objU3);
            }
            int i5 = (i3 & 14) | 3504;
            int i6 = i3 << 9;
            f(fVar, false, function4, (Function0) objU3, z, function3, function1, i0Var, i5 | (57344 & i6) | 196608 | (i6 & 3670016));
            function2 = function3;
        } else {
            i0Var.c0();
            function2 = function0;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(fVar, z, function2, function1, i2, 2);
        }
    }

    public static final void f(final androidx.navigationevent.compose.f fVar, final boolean z, Function0 function0, Function0 function1, boolean z2, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        final Function0 function4;
        Function0 function5;
        boolean z3;
        Function0 function6;
        Function0 function7;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(898330592);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function4 = function0;
            i3 |= i0Var.i(function4) ? 256 : 128;
        } else {
            function4 = function0;
        }
        if ((i2 & 3072) == 0) {
            function5 = function1;
            i3 |= i0Var.i(function5) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function5 = function1;
        }
        if ((i2 & 24576) == 0) {
            z3 = z2;
            i3 |= i0Var.h(z3) ? 16384 : 8192;
        } else {
            z3 = z2;
        }
        if ((196608 & i2) == 0) {
            function6 = function2;
            i3 |= i0Var.i(function6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            function6 = function2;
        }
        if ((1572864 & i2) == 0) {
            function7 = function3;
            i3 |= i0Var.i(function7) ? 1048576 : 524288;
        } else {
            function7 = function3;
        }
        if (i0Var.Z(i3 & 1, (i3 & 599187) != 599186)) {
            androidx.navigationevent.d dVar = (androidx.navigationevent.d) i0Var.k(androidx.navigationevent.compose.b.f11228a);
            if (dVar == null) {
                defpackage.e.f("No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner");
                return;
            }
            androidx.navigationevent.c navigationEventDispatcher = dVar.getF33883i();
            int i4 = i3 & 14;
            boolean z4 = i4 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z4 || objU == w0Var) {
                objU = new androidx.navigationevent.compose.a((androidx.navigationevent.g) ((w2) fVar.f11246c).getValue(), new o1(fVar, 29));
                i0Var.t0(objU);
            }
            final androidx.navigationevent.compose.a aVar = (androidx.navigationevent.compose.a) objU;
            boolean zI = ((i3 & 3670016) == 1048576) | i0Var.i(aVar) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384) | ((458752 & i3) == 131072) | (i4 == 4);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                final Function0 function8 = function5;
                final boolean z5 = z3;
                final Function0 function9 = function6;
                final Function0 function10 = function7;
                Function0 function11 = new Function0() { // from class: androidx.navigationevent.compose.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        androidx.navigationevent.j jVar;
                        androidx.navigationevent.j jVar2;
                        a aVar2 = aVar;
                        boolean z6 = aVar2.f11253f;
                        boolean z7 = z;
                        if (z6 != z7) {
                            aVar2.f11253f = z7;
                            androidx.navigationevent.c cVar = aVar2.f11254g;
                            if (cVar != null && (jVar2 = cVar.f11219c) != null) {
                                jVar2.b();
                            }
                        }
                        aVar2.f11224i = function4;
                        aVar2.f11225j = function8;
                        aVar2.g(z5);
                        aVar2.f11226k = function9;
                        aVar2.f11227l = function10;
                        f fVar2 = fVar;
                        androidx.navigationevent.g gVar = (androidx.navigationevent.g) ((w2) fVar2.f11246c).getValue();
                        List list = (List) ((w2) fVar2.b).getValue();
                        List list2 = (List) ((w2) fVar2.f11247d).getValue();
                        gVar.getClass();
                        list.getClass();
                        list2.getClass();
                        aVar2.f11249a = gVar;
                        aVar2.b = list;
                        aVar2.f11250c = list2;
                        androidx.navigationevent.c cVar2 = aVar2.f11254g;
                        if (cVar2 != null && (jVar = cVar2.f11219c) != null) {
                            jVar.d(aVar2);
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function11);
                objU2 = function11;
            }
            androidx.compose.runtime.j.k((Function0) objU2, i0Var);
            boolean zI2 = (i4 == 4) | i0Var.i(aVar) | i0Var.i(navigationEventDispatcher);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new androidx.compose.foundation.i(13, fVar, aVar, navigationEventDispatcher);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.e(fVar, (Function1) objU3, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigationevent.compose.e(fVar, z, function0, function1, z2, function2, function3, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    public static final void g(in.swiggy.dls.componentkit.orderitemcard.models.k kVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        float f2;
        String str = kVar.f81389e;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-829744294);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.i(kVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            List list = kVar.f81387c;
            Integer num = kVar.f81393i;
            String str2 = kVar.f81391g;
            boolean z = (list.isEmpty() || ((Collection) CollectionsKt.c0(list)).isEmpty() || !(CollectionsKt.c0((List) CollectionsKt.c0(list)) instanceof in.swiggy.dls.componentkit.orderitemcard.models.b)) ? false : true;
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.order_time_and_amount, new Object[]{str2, str}, i0Var);
            boolean z2 = kVar.f81390f;
            n nVar = n.b;
            if (z2) {
                i0Var.j0(-1374973236);
                if (!kVar.f81396l || list.isEmpty()) {
                    f2 = 12.0f;
                } else {
                    List list2 = (List) CollectionsKt.firstOrNull(list);
                    if ((list2 != null ? (in.swiggy.dls.componentkit.orderitemcard.models.g) CollectionsKt.firstOrNull(list2) : null) instanceof in.swiggy.dls.componentkit.orderitemcard.models.b) {
                        f2 = 4.0f;
                    } else {
                        f2 = 12.0f;
                    }
                }
                androidx.camera.core.impl.utils.executor.i.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 2, i0Var, androidx.compose.foundation.layout.k.n(nVar, 10.0f, f2, 10.0f, 12.0f));
            } else {
                i0Var.j0(-1376873784);
            }
            i0Var.s(false);
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, z ? 14.0f : 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            boolean zG = i0Var.g(strZ);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.p(strZ, 11);
                i0Var.t0(objU);
            }
            q qVarA = androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarA);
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
            if (kVar.f81392h) {
                i0Var.j0(-1632216218);
                str2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.ordered_on_text) + " " + str2;
            } else {
                i0Var.j0(-1632213182);
            }
            i0Var.s(false);
            String str3 = str2;
            q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.ml.g.x(3.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            i4 = 0;
            x.g(str3, textStyleV2, textColor, qVarO2, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            n1.a(i0Var2, n2.s(nVar, 4.0f));
            if (num != null) {
                i0Var2.j0(941359938);
                x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.componentkit.l.dot_text), textStyleV2, TextColor.TEXT_COLOR_DISABLED, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.ml.g.x(4.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8160);
                n1.a(i0Var2, n2.s(nVar, 4.0f));
                String quantityString = context.getResources().getQuantityString(in.swiggy.dls.componentkit.j.guest_text, num.intValue(), num);
                quantityString.getClass();
                x.g(quantityString, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.ml.g.x(4.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8160);
                i0Var2 = i0Var2;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 4.0f, i0Var2, false);
            } else {
                i0Var2.j0(938513828);
                i0Var2.s(false);
            }
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.componentkit.l.dot_text), textStyleV2, TextColor.TEXT_COLOR_DISABLED, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.ml.g.x(4.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var3, 25008, 0, 8160);
            n1.a(i0Var3, n2.s(nVar, 4.0f));
            x.g(androidx.camera.camera2.internal.l.o(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.dls.componentkit.l.bill_total_text), " "), textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.ml.g.x(4.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var3, 25008, 0, 8160);
            i0Var = i0Var3;
            n1.a(i0Var, n2.s(nVar, 2.0f));
            x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.ml.g.x(4.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            com.swiggy.assure.v1.x0.u(i0Var, true, nVar, 12.0f, i0Var);
        } else {
            i4 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.dls.componentkit.orderitemcard.ui.d(kVar, i2, i4);
        }
    }

    public static final void h(in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b bVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        boolean z2;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(336270681);
        int i3 = (i2 & 6) == 0 ? i2 | (i0Var.g(bVar) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            long jS0 = com.google.android.gms.dynamite.f.b0(i0Var).S0();
            n nVar = n.b;
            androidx.compose.ui.graphics.u0 u0Var = i0.b;
            q qVarD = androidx.compose.foundation.p.d(nVar, jS0, u0Var);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarD);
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
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            q qVarD3 = androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), com.google.android.gms.dynamite.f.b0(i0Var).S0(), u0Var);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            q qVarN = androidx.compose.foundation.layout.k.n(qVarD3, 32.0f, 32.0f, 32.0f, 32.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iJ2 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD4 = j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                defpackage.w.A(iJ2, i0Var, iJ2, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            q qVarD5 = androidx.compose.foundation.p.d(n2.o(nVar, 48.0f), a0.f7009e, androidx.compose.foundation.shape.g.f4514a);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ3 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD6 = j.d(i0Var, qVarD5);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ3))) {
                defpackage.w.A(iJ3, i0Var, iJ3, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD6, function5);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.dodigitalmenu.b.ic_key, i0Var, 0);
            q qVarO = n2.o(nVar, 24.0f);
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.material.k1.b(cVarA0, "Key Icon", qVarO, androidx.compose.ui.text.android.k.e(textColor, i0Var), i0Var, 440, 0);
            com.swiggy.assure.v1.x0.u(i0Var, true, nVar, 20.0f, i0Var);
            String str = bVar.b;
            if (str == null) {
                str = "";
            }
            x.g(str, TextStyleV2.HEADER2_NEUTRAL_BOLD, textColor, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
            n1.a(i0Var, n2.g(nVar, 8.0f));
            String str2 = bVar.f46112c;
            if (str2 == null) {
                str2 = "";
            }
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            float f2 = 16.0f;
            x.g(str2, textStyleV2, textColor2, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            i0Var = i0Var;
            q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 32.0f, i0Var, nVar, 1.0f);
            int i4 = 6;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.c.f3546c, fVar, i0Var, 6);
            int iJ4 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD7 = j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ4))) {
                defpackage.w.A(iJ4, i0Var, iJ4, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD7, function5);
            i0Var.j0(-295610781);
            int i5 = 0;
            for (String str3 = bVar.f46111a; i5 < str3.length(); str3 = str3) {
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                x.g(String.valueOf(str3.charAt(i5)), TextStyleV2.HERO_NEUTRAL_BLACK, TextColor.COLOR_PRIMARY, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8184);
                i0Var = i0Var2;
                i5++;
                i4 = i4;
                f2 = f2;
            }
            float f3 = f2;
            int i6 = i4;
            i0Var.s(false);
            i0Var.s(true);
            n1.a(i0Var, n2.g(nVar, 55.0f));
            Function0 function1 = bVar.f46115f;
            q qVarG = n2.g(n2.e(nVar, 1.0f), 48.0f);
            c2 c2Var = androidx.compose.material.t.f5979a;
            j0 j0VarA = androidx.compose.material.t.a(androidx.compose.ui.text.android.k.e(TextColor.COLOR_PRIMARY, i0Var), 0L, 0L, 0L, i0Var, 0, 14);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.material.l.a(function1, qVarG, false, null, androidx.compose.foundation.shape.g.b(f3), j0VarA, null, androidx.compose.runtime.internal.g.d(-1091120403, new androidx.compose.foundation.gestures.v(bVar, 24), i0Var), i0Var, 805306416, 348);
            i0Var.s(true);
            if (z) {
                z2 = false;
                i0Var.j0(86839919);
            } else {
                i0Var.j0(91688660);
                q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.b, fVar, i0Var, i6);
                int iJ5 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                q qVarD8 = j.d(i0Var, qVarO2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM5, androidx.compose.ui.node.f.f7796f);
                Function2 function7 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ5))) {
                    defpackage.w.A(iJ5, i0Var, iJ5, function7);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD8, androidx.compose.ui.node.f.f7794d);
                z2 = false;
                com.facebook.appevents.ml.g.a(0, i0Var, null, bVar.f46115f);
                i0Var.s(true);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.a0(i2, z, bVar, 3);
        }
    }

    public static final View i(androidx.compose.ui.p pVar) {
        androidx.compose.ui.viewinterop.c cVar = androidx.compose.ui.node.k.j(pVar.f7911a).p;
        View interopView = cVar != null ? cVar.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        defpackage.e.f("Could not fetch interop view");
        return null;
    }

    public static final boolean j(Dimension dimension) {
        if (dimension.getValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || dimension.getType() == DimensionType.TYPE_INVALID || dimension.getType() == DimensionType.UNRECOGNIZED) {
            return false;
        }
        if (dimension.getType() == DimensionType.TYPE_RELATIVE) {
            return (dimension.getReference() == DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID || dimension.getReference() == DimensionReference.UNRECOGNIZED) ? false : true;
        }
        return true;
    }

    public static final Loop k(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1321248128) {
                if (iHashCode != -428309366) {
                    if (iHashCode == 3327652 && str.equals("loop")) {
                        return Loop.LOOP;
                    }
                } else if (str.equals("pingPong")) {
                    return Loop.PINGPONG;
                }
            } else if (str.equals("oneShot")) {
                return Loop.ONESHOT;
            }
        }
        return Loop.AUTO;
    }

    public static final boolean l(JSONObject jSONObject) {
        return jSONObject.optBoolean("isAndroidIdTrackingEnabled", false);
    }

    public static final JSONObject m() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isAndroidIdTrackingEnabled", false);
        return jSONObject;
    }

    public static in.swiggy.android.feature.landing.croutonbanner.a n(String str, Function0 function0) {
        Map mapC = p0.c();
        str.getClass();
        return new in.swiggy.android.feature.landing.croutonbanner.a(str, function0, mapC);
    }

    public static final k1 o(float f2, float f3) {
        float f4 = f2 / 2.0f;
        return new k1(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new x7(f2), new x7(f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, new com.swiggy.android.dw.schema.properties.b1(f4, f4, f4, f4), 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new com.swiggy.android.dw.schema.properties.a0(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR), null, null, null, null, null, null, 2087922);
    }

    public static final LinearLayout p(FrameLayout frameLayout, in.swiggy.android.clusterwidget.datamodel.j jVar, int i2, BusinessLine businessLine, boolean z, ClusterWidget clusterWidget, Integer num, Integer num2) {
        LinearLayout linearLayout;
        int iIntValue;
        LayoutInflater layoutInflaterFrom;
        frameLayout.getClass();
        jVar.getClass();
        businessLine.getClass();
        ArrayList<View> arrayList = new ArrayList();
        HashMap map = z ? new HashMap() : null;
        for (in.swiggy.android.clusterwidget.datamodel.f fVar : jVar.f31170a) {
            ThemeType themeType = fVar.f31153c;
            int i3 = fVar.b;
            in.swiggy.android.mvvm.base.a aVar = fVar.f31152a;
            if (themeType == ThemeType.THEME_TYPE_DARK) {
                if (businessLine != BusinessLine.Dineout || num2 == null) {
                    int i4 = in.swiggy.android.commonsui.utils.y.f32693a[businessLine.ordinal()];
                    iIntValue = i4 != 1 ? i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Dark;
                } else {
                    iIntValue = num2.intValue();
                }
            } else if (businessLine != BusinessLine.Dineout || num == null) {
                int i5 = in.swiggy.android.commonsui.utils.y.f32693a[businessLine.ordinal()];
                if (i5 == 1) {
                    iIntValue = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                } else if (i5 == 2) {
                    iIntValue = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_GiftingLight;
                } else if (i5 != 3) {
                    iIntValue = i5 != 4 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                } else {
                    iIntValue = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
            } else {
                iIntValue = num.intValue();
            }
            if (map == null) {
                layoutInflaterFrom = LayoutInflater.from(new ContextThemeWrapper(frameLayout.getContext(), iIntValue));
                layoutInflaterFrom.getClass();
            } else {
                Integer numValueOf = Integer.valueOf(iIntValue);
                Object objFrom = map.get(numValueOf);
                if (objFrom == null) {
                    objFrom = LayoutInflater.from(new ContextThemeWrapper(frameLayout.getContext(), iIntValue));
                    objFrom.getClass();
                    map.put(numValueOf, objFrom);
                }
                layoutInflaterFrom = (LayoutInflater) objFrom;
            }
            if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.w) {
                    in.swiggy.android.mxn.databinding.c0 c0Var = (in.swiggy.android.mxn.databinding.c0) androidx.databinding.h.d(layoutInflaterFrom, i3, frameLayout, false, null);
                    in.swiggy.android.mxn.grid.nativemxn.w wVar = (in.swiggy.android.mxn.grid.nativemxn.w) aVar;
                    c0Var.Z(wVar);
                    wVar.init();
                    c0Var.j();
                    View view = c0Var.f10142e;
                    view.getClass();
                    arrayList.add(view);
                } else if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.v) {
                    in.swiggy.android.mxn.databinding.b0 b0Var = (in.swiggy.android.mxn.databinding.b0) androidx.databinding.h.d(layoutInflaterFrom, i3, frameLayout, false, null);
                    in.swiggy.android.mxn.grid.nativemxn.v vVar = (in.swiggy.android.mxn.grid.nativemxn.v) aVar;
                    b0Var.Z(vVar);
                    vVar.init();
                    b0Var.j();
                    View view2 = b0Var.f10142e;
                    view2.getClass();
                    arrayList.add(view2);
                } else {
                    in.swiggy.android.mxn.databinding.x xVar = (in.swiggy.android.mxn.databinding.x) androidx.databinding.h.d(layoutInflaterFrom, i3, frameLayout, false, null);
                    in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) aVar;
                    xVar.Z(uVar);
                    uVar.init();
                    xVar.j();
                    View view3 = xVar.f10142e;
                    view3.getClass();
                    arrayList.add(view3);
                }
            } else if (aVar instanceof in.swiggy.android.widget.multisizemxn.d) {
                in.swiggy.android.widgets.multisizemxn.databinding.d dVar = (in.swiggy.android.widgets.multisizemxn.databinding.d) androidx.databinding.h.d(layoutInflaterFrom, i3, frameLayout, false, null);
                in.swiggy.android.widget.multisizemxn.d dVar2 = (in.swiggy.android.widget.multisizemxn.d) aVar;
                dVar.Z(dVar2);
                dVar2.init();
                dVar.j();
                View view4 = dVar.f10142e;
                view4.getClass();
                arrayList.add(view4);
            } else if (aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.f) {
                in.swiggy.android.dodineoutwidgets.databinding.z zVar = (in.swiggy.android.dodineoutwidgets.databinding.z) androidx.databinding.h.d(layoutInflaterFrom, i3, frameLayout, false, null);
                in.swiggy.android.dodineoutwidgets.viewmodels.f fVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.f) aVar;
                zVar.Z(fVar2);
                fVar2.n();
                zVar.j();
                View view5 = zVar.f10142e;
                view5.getClass();
                arrayList.add(view5);
            } else if (aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.a) {
                in.swiggy.android.dodineoutwidgets.databinding.a aVar2 = (in.swiggy.android.dodineoutwidgets.databinding.a) androidx.databinding.h.d(layoutInflaterFrom, i3, frameLayout, false, null);
                in.swiggy.android.dodineoutwidgets.viewmodels.a aVar3 = (in.swiggy.android.dodineoutwidgets.viewmodels.a) aVar;
                aVar2.Z(aVar3);
                aVar3.f46685l = new in.swiggy.android.clusterwidget.d(clusterWidget, 1);
                aVar3.n();
                aVar2.j();
                View view6 = aVar2.f10142e;
                view6.getClass();
                arrayList.add(view6);
            } else if (aVar instanceof in.swiggy.android.mxn.instamart.pathways.g) {
                b2 b2Var = (b2) androidx.databinding.h.d(layoutInflaterFrom, i3, frameLayout, false, null);
                in.swiggy.android.mxn.instamart.pathways.g gVar = (in.swiggy.android.mxn.instamart.pathways.g) aVar;
                b2Var.Z(gVar);
                gVar.init();
                b2Var.j();
                View view7 = b2Var.f10142e;
                view7.getClass();
                arrayList.add(view7);
            } else {
                in.swiggy.android.commons.utils.w.l(ClusterWidget.class.getName(), new Throwable("Dropped Invalid Child from layout: " + fVar));
            }
        }
        if (arrayList.isEmpty()) {
            linearLayout = null;
        } else {
            linearLayout = new LinearLayout(frameLayout.getContext());
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            linearLayout.setOrientation(1);
            linearLayout.setGravity(i2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        for (View view8 : arrayList) {
            if (linearLayout != null) {
                linearLayout.addView(view8);
            }
        }
        return linearLayout;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [byte[], java.io.Serializable] */
    public static AsymmetricKeyParameter q(org.bouncycastle.asn1.pkcs.c cVar) throws IOException {
        int i2;
        org.bouncycastle.asn1.x509.a aVar = cVar.b;
        org.bouncycastle.asn1.k kVar = aVar.f89453a;
        org.bouncycastle.asn1.k kVar2 = org.bouncycastle.asn1.bc.a.f89268d;
        String str = kVar.f89322a;
        String str2 = kVar2.f89322a;
        if (str.length() > str2.length() && str.charAt(str2.length()) == '.' && str.startsWith(str2)) {
            org.bouncycastle.asn1.l lVarP = org.bouncycastle.asn1.l.p(cVar.i());
            int iIntValue = ((Integer) org.bouncycastle.pqc.crypto.util.c.f89913i.get(aVar.f89453a)).intValue();
            byte[] bArr = lVarP.f89324a;
            org.bouncycastle.pqc.crypto.qtesla.a aVar2 = new org.bouncycastle.pqc.crypto.qtesla.a(true);
            int length = bArr.length;
            if (iIntValue == 5) {
                i2 = 5224;
            } else {
                if (iIntValue != 6) {
                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(iIntValue, "unknown security category: "));
                    return null;
                }
                i2 = 12392;
            }
            if (length != i2) {
                com.google.gson.internal.c.t("invalid key size for security category");
                return null;
            }
            aVar2.f89896a = iIntValue;
            aVar2.b = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
            return aVar2;
        }
        if (kVar.k(org.bouncycastle.asn1.bc.a.f89266a)) {
            return new org.bouncycastle.pqc.crypto.sphincs.a(org.bouncycastle.pqc.crypto.util.c.d(org.bouncycastle.pqc.asn1.h.h(aVar.b)), org.bouncycastle.asn1.l.p(cVar.i()).f89324a);
        }
        if (kVar.k(org.bouncycastle.asn1.bc.a.f89271g)) {
            byte[] bArr2 = org.bouncycastle.asn1.l.p(cVar.i()).f89324a;
            int length2 = bArr2.length / 2;
            short[] sArr = new short[length2];
            for (int i3 = 0; i3 != length2; i3++) {
                int i4 = i3 * 2;
                sArr[i3] = (short) (((bArr2[i4 + 1] & 255) << 8) | (bArr2[i4] & 255));
            }
            return new org.bouncycastle.pqc.crypto.newhope.a(sArr);
        }
        if (kVar.k(org.bouncycastle.asn1.pkcs.b.p)) {
            byte[] bArr3 = org.bouncycastle.asn1.l.p(cVar.i()).f89324a;
            org.bouncycastle.asn1.h0 h0Var = cVar.f89370e;
            if (kotlin.jvm.internal.u.n(bArr3, 0) != 1) {
                if (h0Var == null) {
                    return org.bouncycastle.pqc.crypto.lms.b.a(in.swiggy.android.widget.multisizemxn.item.n.p(4, bArr3, bArr3.length));
                }
                byte[] bArrQ = h0Var.q();
                org.bouncycastle.pqc.crypto.lms.b bVarA = org.bouncycastle.pqc.crypto.lms.b.a(in.swiggy.android.widget.multisizemxn.item.n.p(4, bArr3, bArr3.length));
                org.bouncycastle.pqc.crypto.lms.c.a(bArrQ);
                bVarA.getClass();
                return bVarA;
            }
            if (h0Var == null) {
                return org.bouncycastle.pqc.crypto.lms.h.c(in.swiggy.android.widget.multisizemxn.item.n.p(4, bArr3, bArr3.length));
            }
            byte[] bArrQ2 = h0Var.q();
            byte[] bArrP = in.swiggy.android.widget.multisizemxn.item.n.p(4, bArr3, bArr3.length);
            byte[] bArrP2 = in.swiggy.android.widget.multisizemxn.item.n.p(4, bArrQ2, bArrQ2.length);
            org.bouncycastle.pqc.crypto.lms.h hVarC = org.bouncycastle.pqc.crypto.lms.h.c(bArrP);
            hVarC.r = org.bouncycastle.pqc.crypto.lms.i.a(bArrP2);
            return hVarC;
        }
        if (kVar.k(org.bouncycastle.asn1.bc.a.b)) {
            org.bouncycastle.pqc.asn1.i iVarH = org.bouncycastle.pqc.asn1.i.h(aVar.b);
            org.bouncycastle.asn1.k kVar3 = iVarH.f89829c.f89453a;
            org.bouncycastle.asn1.n nVarI = cVar.i();
            org.bouncycastle.pqc.asn1.m mVar = nVarI != null ? new org.bouncycastle.pqc.asn1.m(org.bouncycastle.asn1.p.p(nVarI)) : null;
            try {
                androidx.compose.animation.n1 n1Var = new androidx.compose.animation.n1(new org.bouncycastle.pqc.crypto.xmss.q(org.bouncycastle.pqc.crypto.util.c.a(kVar3), iVarH.b));
                int i5 = mVar.b;
                byte[] bArr4 = mVar.f89847h;
                n1Var.f2814a = i5;
                n1Var.f2816d = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(mVar.f89842c));
                n1Var.f2817e = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(mVar.f89843d));
                n1Var.f2818f = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(mVar.f89844e));
                n1Var.f2819g = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(mVar.f89845f));
                if (mVar.f89841a != 0) {
                    n1Var.b = mVar.f89846g;
                }
                if (in.swiggy.android.widget.multisizemxn.item.n.g(bArr4) != null) {
                    BDS bds = (BDS) in.swiggy.android.widget.rxcards.viewmodels.rig.o.v(in.swiggy.android.widget.multisizemxn.item.n.g(bArr4), BDS.class);
                    bds.getClass();
                    n1Var.f2820h = new BDS(bds, kVar3);
                }
                return new org.bouncycastle.pqc.crypto.xmss.r(n1Var);
            } catch (ClassNotFoundException e2) {
                kotlinx.io.a.r(e2.getMessage(), "ClassNotFoundException processing BDS state: ");
                return null;
            }
        }
        if (!kVar.k(org.bouncycastle.pqc.asn1.e.f89812g)) {
            kotlinx.io.a.s("algorithm identifier in private key not recognised");
            return null;
        }
        org.bouncycastle.pqc.asn1.j jVarH = org.bouncycastle.pqc.asn1.j.h(aVar.b);
        org.bouncycastle.asn1.k kVar4 = jVarH.f89832d.f89453a;
        try {
            org.bouncycastle.asn1.n nVarI2 = cVar.i();
            org.bouncycastle.pqc.asn1.k kVar5 = nVarI2 != null ? new org.bouncycastle.pqc.asn1.k(org.bouncycastle.asn1.p.p(nVarI2)) : null;
            int i6 = jVarH.b;
            org.bouncycastle.pqc.crypto.xmss.n nVar = new org.bouncycastle.pqc.crypto.xmss.n(new org.bouncycastle.pqc.crypto.xmss.m(i6, jVarH.f89831c, org.bouncycastle.pqc.crypto.util.c.a(kVar4)));
            long j2 = kVar5.b;
            byte[] bArr5 = kVar5.f89839h;
            nVar.b = j2;
            nVar.f89963d = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(kVar5.f89835d));
            nVar.f89964e = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(kVar5.f89836e));
            nVar.f89965f = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(kVar5.f89837f));
            nVar.f89966g = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.multisizemxn.item.n.g(kVar5.f89838g));
            if (kVar5.f89833a != 0) {
                nVar.f89962c = kVar5.f89834c;
            }
            if (in.swiggy.android.widget.multisizemxn.item.n.g(bArr5) != null) {
                BDSStateMap bDSStateMapA = ((BDSStateMap) in.swiggy.android.widget.rxcards.viewmodels.rig.o.v(in.swiggy.android.widget.multisizemxn.item.n.g(bArr5), BDSStateMap.class)).a(kVar4);
                if (bDSStateMapA.b == 0) {
                    nVar.f89967h = new BDSStateMap(bDSStateMapA, (1 << i6) - 1);
                } else {
                    nVar.f89967h = bDSStateMapA;
                }
            }
            return new org.bouncycastle.pqc.crypto.xmss.o(nVar);
        } catch (ClassNotFoundException e3) {
            kotlinx.io.a.r(e3.getMessage(), "ClassNotFoundException processing BDS state: ");
            return null;
        }
    }

    public static boolean r(File file, String str) {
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

    public static final float s(DialogLayout dialogLayout, int i2) {
        Resources resources = dialogLayout.getResources();
        resources.getClass();
        return TypedValue.applyDimension(1, i2, resources.getDisplayMetrics());
    }

    public static final Activity t(Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return t(baseContext);
    }

    public static final g0 u(r1 r1Var) {
        r1Var.getClass();
        Stack stack = (Stack) r1Var.f4070d;
        Stack stack2 = (Stack) r1Var.f4070d;
        if (stack.size() <= 0 || !(stack2.peek() instanceof g0)) {
            return null;
        }
        Object objPeek = stack2.peek();
        objPeek.getClass();
        return (g0) objPeek;
    }

    public static com.google.android.gms.common.internal.service.b v(Context context) {
        return new com.google.android.gms.common.internal.service.b(context, null, com.google.android.gms.common.internal.service.b.f20792a, com.google.android.gms.common.internal.s.b, com.google.android.gms.common.api.j.f20687c);
    }

    public static boolean w() {
        return f74606a;
    }

    public static final in.swiggy.android.searchlanding.y x(r1 r1Var) {
        r1Var.getClass();
        Stack stack = (Stack) r1Var.f4070d;
        Stack stack2 = (Stack) r1Var.f4070d;
        if (stack.size() <= 0 || !(stack2.get(0) instanceof in.swiggy.android.searchlanding.y)) {
            return null;
        }
        Object obj = stack2.get(0);
        obj.getClass();
        return (in.swiggy.android.searchlanding.y) obj;
    }

    public static final o0 y(r1 r1Var) {
        r1Var.getClass();
        Stack stack = (Stack) r1Var.f4070d;
        Stack stack2 = (Stack) r1Var.f4070d;
        if (stack.size() <= 0 || !(stack2.peek() instanceof o0)) {
            return null;
        }
        Object objPeek = stack2.peek();
        objPeek.getClass();
        return (o0) objPeek;
    }

    public static final StackTraceElement z(BaseContinuationImpl baseContinuationImpl) {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        kotlin.coroutines.jvm.internal.c cVar = (kotlin.coroutines.jvm.internal.c) baseContinuationImpl.getClass().getAnnotation(kotlin.coroutines.jvm.internal.c.class);
        String str = null;
        if (cVar == null || cVar.v() < 1) {
            return null;
        }
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField(Constants.ScionAnalytics.PARAM_LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i2 = iIntValue >= 0 ? cVar.l()[iIntValue] : -1;
        kotlin.coroutines.jvm.internal.d.f87377a.getClass();
        in.swiggy.android.searchresults.guidedsearch.d dVar = kotlin.coroutines.jvm.internal.d.f87378c;
        in.swiggy.android.searchresults.guidedsearch.d dVar2 = kotlin.coroutines.jvm.internal.d.b;
        if (dVar == null) {
            try {
                in.swiggy.android.searchresults.guidedsearch.d dVar3 = new in.swiggy.android.searchresults.guidedsearch.d(Class.class.getDeclaredMethod("getModule", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                kotlin.coroutines.jvm.internal.d.f87378c = dVar3;
                dVar = dVar3;
            } catch (Exception unused2) {
                kotlin.coroutines.jvm.internal.d.f87378c = dVar2;
                dVar = dVar2;
            }
        }
        if (dVar != dVar2 && (method = (Method) dVar.f64029a) != null && (objInvoke = method.invoke(baseContinuationImpl.getClass(), null)) != null && (method2 = (Method) dVar.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) dVar.f64030c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = cVar.c();
        } else {
            strC = str + IOUtils.DIR_SEPARATOR_UNIX + cVar.c();
        }
        return new StackTraceElement(strC, cVar.m(), cVar.f(), i2);
    }
}
