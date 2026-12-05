package in.swiggy.android.widget.clustercard.di;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.collection.i;
import androidx.compose.foundation.gestures.k0;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.u;
import androidx.compose.foundation.p;
import androidx.compose.material.q1;
import androidx.compose.material.v1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.j;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.t1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.text.s;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.y0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.j0;
import com.appsflyer.attribution.RequestError;
import com.facebook.internal.x;
import com.google.android.exoplayer2.v;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzk;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.internal.MathMethodsKt;
import defpackage.e;
import in.swiggy.android.bottombar.q;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.customisationsheets.sheets.viewmodels.h;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarLottieDynamicConfig;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.compose.kit.z0;
import in.swiggy.android.widget.list.unserviceable.restaurant.di.b;
import in.swiggy.android.widget.menu.header.compose.e0;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.paybill.generation.compose.BillGenerationFloatingProgressButtonMode;
import in.swiggy.android.widget.paybill.generation.compose.BillGenerationUiState;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.do_component_kit.floatingProgressWidget.model.SecondaryButtonStyle;
import in.swiggy.klytics.transformer.c;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.pqc.crypto.xmss.XMSSNode;
import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.g;
import org.bouncycastle.pqc.crypto.xmss.k;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static zzk f69296a;

    public static a0 A(String str) {
        try {
            return new a0(i0.b(Color.parseColor(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static XMSSNode B(c cVar, XMSSNode xMSSNode, XMSSNode xMSSNode2, k kVar) {
        k eVar = kVar;
        if (xMSSNode == null) {
            com.google.gson.internal.c.s("left == null");
            return null;
        }
        int i2 = xMSSNode.f89930a;
        if (xMSSNode2 == null) {
            com.google.gson.internal.c.s("right == null");
            return null;
        }
        if (i2 != xMSSNode2.f89930a) {
            e.f("height of both nodes must be equal");
            return null;
        }
        byte[] bArr = (byte[]) cVar.f84683d;
        k0 k0Var = (k0) cVar.b;
        byte[] bArrG = n.g(bArr);
        if (eVar instanceof g) {
            g gVar = (g) eVar;
            f fVar = new f(0);
            fVar.b = gVar.f89953a;
            fVar.f89951c = gVar.b;
            fVar.f89940e = gVar.f89943e;
            fVar.f89941f = gVar.f89944f;
            fVar.f89942g = gVar.f89945g;
            fVar.f89952d = 0;
            eVar = new g(fVar);
        } else if (eVar instanceof org.bouncycastle.pqc.crypto.xmss.e) {
            org.bouncycastle.pqc.crypto.xmss.e eVar2 = (org.bouncycastle.pqc.crypto.xmss.e) eVar;
            d dVar = new d();
            dVar.b = eVar2.f89953a;
            dVar.f89951c = eVar2.b;
            dVar.f89936e = eVar2.f89938e;
            dVar.f89937f = eVar2.f89939f;
            dVar.f89952d = 0;
            eVar = new org.bouncycastle.pqc.crypto.xmss.e(dVar);
        }
        byte[] bArrC = k0Var.c(bArrG, eVar.a());
        if (eVar instanceof g) {
            g gVar2 = (g) eVar;
            f fVar2 = new f(0);
            fVar2.b = gVar2.f89953a;
            fVar2.f89951c = gVar2.b;
            fVar2.f89940e = gVar2.f89943e;
            fVar2.f89941f = gVar2.f89944f;
            fVar2.f89942g = gVar2.f89945g;
            fVar2.f89952d = 1;
            eVar = new g(fVar2);
        } else if (eVar instanceof org.bouncycastle.pqc.crypto.xmss.e) {
            org.bouncycastle.pqc.crypto.xmss.e eVar3 = (org.bouncycastle.pqc.crypto.xmss.e) eVar;
            d dVar2 = new d();
            dVar2.b = eVar3.f89953a;
            dVar2.f89951c = eVar3.b;
            dVar2.f89936e = eVar3.f89938e;
            dVar2.f89937f = eVar3.f89939f;
            dVar2.f89952d = 1;
            eVar = new org.bouncycastle.pqc.crypto.xmss.e(dVar2);
        }
        byte[] bArrC2 = k0Var.c(bArrG, eVar.a());
        if (eVar instanceof g) {
            g gVar3 = (g) eVar;
            f fVar3 = new f(0);
            fVar3.b = gVar3.f89953a;
            fVar3.f89951c = gVar3.b;
            fVar3.f89940e = gVar3.f89943e;
            fVar3.f89941f = gVar3.f89944f;
            fVar3.f89942g = gVar3.f89945g;
            fVar3.f89952d = 2;
            eVar = new g(fVar3);
        } else if (eVar instanceof org.bouncycastle.pqc.crypto.xmss.e) {
            org.bouncycastle.pqc.crypto.xmss.e eVar4 = (org.bouncycastle.pqc.crypto.xmss.e) eVar;
            d dVar3 = new d();
            dVar3.b = eVar4.f89953a;
            dVar3.f89951c = eVar4.b;
            dVar3.f89936e = eVar4.f89938e;
            dVar3.f89937f = eVar4.f89939f;
            dVar3.f89952d = 2;
            eVar = new org.bouncycastle.pqc.crypto.xmss.e(dVar3);
        }
        byte[] bArrC3 = k0Var.c(bArrG, eVar.a());
        int i3 = ((i) cVar.f84681a).b;
        int i4 = i3 * 2;
        byte[] bArr2 = new byte[i4];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr2[i5] = (byte) (o.q(xMSSNode.b)[i5] ^ bArrC2[i5]);
        }
        for (int i6 = 0; i6 < i3; i6++) {
            bArr2[i6 + i3] = (byte) (o.q(xMSSNode2.b)[i6] ^ bArrC3[i6]);
        }
        int length = bArrC.length;
        int i7 = k0Var.b;
        if (length != i7) {
            com.google.gson.internal.c.t("wrong key length");
            return null;
        }
        if (i4 == i7 * 2) {
            return new XMSSNode(i2, k0Var.g(1, bArrC, bArr2));
        }
        com.google.gson.internal.c.t("wrong in length");
        return null;
    }

    public static final void C(AppCompatImageView appCompatImageView) {
        Drawable drawable = appCompatImageView.getDrawable();
        if (drawable == null) {
            return;
        }
        Matrix imageMatrix = appCompatImageView.getImageMatrix();
        imageMatrix.getClass();
        int width = (appCompatImageView.getWidth() - appCompatImageView.getPaddingLeft()) - appCompatImageView.getPaddingRight();
        int height = (appCompatImageView.getHeight() - appCompatImageView.getPaddingTop()) - appCompatImageView.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float f2 = intrinsicWidth * height > intrinsicHeight * width ? height / intrinsicHeight : width / intrinsicWidth;
        imageMatrix.setScale(f2, f2);
        appCompatImageView.setImageMatrix(imageMatrix);
    }

    public static final z0 D(d0 d0Var, int i2, boolean z, m mVar, int i3) {
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && ((androidx.compose.runtime.i0) mVar).g(d0Var)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) > 32 && ((androidx.compose.runtime.i0) mVar).e(i2)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && ((androidx.compose.runtime.i0) mVar).h(z)) || (i3 & 384) == 256);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (z2 || objU == l.f6605a) {
            objU = new z0(d0Var, i2, z);
            i0Var.t0(objU);
        }
        return (z0) objU;
    }

    public static final void E(ComposeView composeView, Object obj, in.swiggy.android.feature.landing.viewmodel.i iVar) {
        composeView.getClass();
        if (obj != null) {
            composeView.setViewCompositionStrategy(n2.f8101a);
            composeView.setContent(new androidx.compose.runtime.internal.f(new h(14, obj, iVar), true, 1564955624));
        }
    }

    public static final void F(CroutonView croutonView) {
        croutonView.getClass();
        CardContainer cardContainer = (CardContainer) croutonView.findViewById(in.swiggy.dls.componentkit.g.crouton_card_container);
        if (cardContainer != null) {
            ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            Context context = croutonView.getContext();
            context.getClass();
            float f2 = com.facebook.appevents.c.E(context) ? 0.6f : 1.0f;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = croutonView.getContext().getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            ((ViewGroup.MarginLayoutParams) eVar).width = kotlin.math.c.b(displayMetrics.widthPixels * f2) - (croutonView.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small) * 2);
            cardContainer.setLayoutParams(eVar);
        }
    }

    public static final void G(ImageView imageView, int i2) {
        imageView.getClass();
        imageView.setImageTintList(i2 != 0 ? ColorStateList.valueOf(i2) : null);
    }

    public static final void H(final LottieAnimationView lottieAnimationView, final List list) {
        lottieAnimationView.getClass();
        Object tag = lottieAnimationView.getTag(q.bottom_bar_lottie_dynamic_listener);
        com.airbnb.lottie.a0 a0Var = tag instanceof com.airbnb.lottie.a0 ? (com.airbnb.lottie.a0) tag : null;
        if (a0Var != null) {
            lottieAnimationView.f13960l.remove(a0Var);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            lottieAnimationView.setTag(q.bottom_bar_lottie_dynamic_listener, null);
            lottieAnimationView.setTextDelegate(null);
            return;
        }
        Context context = lottieAnimationView.getContext();
        context.getClass();
        lottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
        com.airbnb.lottie.a0 a0Var2 = new com.airbnb.lottie.a0() { // from class: in.swiggy.android.bottombar.a
            @Override // com.airbnb.lottie.a0
            public final void a(com.airbnb.lottie.j jVar) {
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                j0 j0Var = new j0(lottieAnimationView2);
                List<BottomBarLottieDynamicConfig> list3 = list;
                for (BottomBarLottieDynamicConfig bottomBarLottieDynamicConfig : list3) {
                    j0Var.a(bottomBarLottieDynamicConfig.getKey(), bottomBarLottieDynamicConfig.getValue());
                }
                lottieAnimationView2.setTextDelegate(j0Var);
                for (BottomBarLottieDynamicConfig bottomBarLottieDynamicConfig2 : list3) {
                    int i2 = bottomBarLottieDynamicConfig2.getValue().length() == 0 ? 0 : 100;
                    List listC = z.c(bottomBarLottieDynamicConfig2.getKey());
                    Iterable iterable = (List) o.f30821a.get(bottomBarLottieDynamicConfig2.getKey());
                    if (iterable == null) {
                        iterable = EmptyList.f87280a;
                    }
                    Iterator it = CollectionsKt.j0(iterable, listC).iterator();
                    while (it.hasNext()) {
                        com.airbnb.lottie.model.e eVar = new com.airbnb.lottie.model.e((String) it.next());
                        PointF pointF = b0.f14127a;
                        lottieAnimationView2.e(eVar, 3, new v(i2, 1));
                    }
                }
            }
        };
        lottieAnimationView.setTag(q.bottom_bar_lottie_dynamic_listener, a0Var2);
        lottieAnimationView.d(a0Var2);
    }

    public static final boolean J(DialogActionButtonLayout dialogActionButtonLayout) {
        if (dialogActionButtonLayout == null) {
            return false;
        }
        return !(dialogActionButtonLayout.getVisibleButtons().length == 0) || b.C(dialogActionButtonLayout.getCheckBoxPrompt());
    }

    public static final Integer K(u uVar) {
        Object next;
        Object next2;
        List list = uVar.f4270k;
        if (!list.isEmpty()) {
            int i2 = uVar.f4271l;
            int i3 = i2 + (-i2);
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((androidx.compose.foundation.lazy.v) obj).o >= i3 - 1) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (((androidx.compose.foundation.lazy.v) obj2).o < i3) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        androidx.compose.foundation.lazy.v vVar = (androidx.compose.foundation.lazy.v) next;
                        int i4 = vVar.o + vVar.p;
                        do {
                            Object next3 = it.next();
                            androidx.compose.foundation.lazy.v vVar2 = (androidx.compose.foundation.lazy.v) next3;
                            int i5 = vVar2.o + vVar2.p;
                            if (i4 < i5) {
                                next = next3;
                                i4 = i5;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                androidx.compose.foundation.lazy.v vVar3 = (androidx.compose.foundation.lazy.v) next;
                if (vVar3 != null) {
                    return Integer.valueOf(vVar3.f4273a);
                }
            } else {
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        int i6 = ((androidx.compose.foundation.lazy.v) next2).o - i3;
                        do {
                            Object next4 = it2.next();
                            int i7 = ((androidx.compose.foundation.lazy.v) next4).o - i3;
                            if (i6 > i7) {
                                next2 = next4;
                                i6 = i7;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next2 = null;
                }
                androidx.compose.foundation.lazy.v vVar4 = (androidx.compose.foundation.lazy.v) next2;
                if (vVar4 != null) {
                    return Integer.valueOf(vVar4.f4273a);
                }
            }
        }
        return null;
    }

    public static final TextStyle L(DlsFont dlsFont) {
        dlsFont.getClass();
        switch (in.swiggy.android.commonsui.view.fonts.a.f32820a[dlsFont.ordinal()]) {
            case 1:
                return TextStyle.HEADER1;
            case 2:
                return TextStyle.HEADER2;
            case 3:
                return TextStyle.HEADER3;
            case 4:
                return TextStyle.HEADER4;
            case 5:
                return TextStyle.HEADER5;
            case 6:
                return TextStyle.HEADER5_BLACK;
            case 7:
                return TextStyle.BUTTON2;
            case 8:
                return TextStyle.ALL_CAPS1;
            case 9:
                return TextStyle.HEADER3_REGULAR;
            case 10:
                return TextStyle.HEADER3_MEDIUM;
            case 11:
                return TextStyle.SUBHEADER1_REGULAR;
            case 12:
                return TextStyle.BODY1_REGULAR;
            case 13:
                return TextStyle.BODY2_REGULAR;
            case 14:
                return TextStyle.BODY3_REGULAR;
            case 15:
                return TextStyle.BODY1_MEDIUM;
            case 16:
                return TextStyle.BODY2_MEDIUM;
            case 17:
                return TextStyle.BODY3_MEDIUM;
            case 18:
                return TextStyle.BODY1_BOLD;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return TextStyle.BODY2_BOLD;
            case 20:
                return TextStyle.BODY3_BOLD;
            case 21:
                return TextStyle.BUTTON2;
            case 22:
                return TextStyle.BUTTON3;
            case 23:
                return TextStyle.BUTTON4;
            case 24:
                return TextStyle.BUTTON5;
            case 25:
                return TextStyle.DISCOUNT_MAIN;
            case 26:
                return TextStyle.DISCOUNT_SUBTEXT;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return TextStyle.DISCOUNT_ONE_TITLE_LARGE;
            case 28:
                return TextStyle.DISCOUNT_ONE_TITLE_SMALL;
            case 29:
                return TextStyle.DISCOUNT_ONE_SUBTEXT_LARGE;
            case 30:
                return TextStyle.DISCOUNT_ONE_SUBTEXT_SMALL;
            case 31:
                return TextStyle.TAG_TEXT;
            case 32:
                return TextStyle.CAPTION_TEXT;
            case 33:
                return TextStyle.SUBHEADER1_BOLD;
            case 34:
                return TextStyle.DISCOUNT_INACTIVE;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return TextStyle.DISCOUNT_HEADER1;
            case 36:
                return TextStyle.DISCOUNT_HEADER2;
            case 37:
                return TextStyle.DISCOUNT_HEADER3;
            case 38:
                return TextStyle.DISCOUNT_HEADER4;
            case 39:
                return TextStyle.DISCOUNT_SUBHEADER1;
            case 40:
                return TextStyle.DISCOUNT_SUBHEADER2;
            case RequestError.NO_DEV_KEY /* 41 */:
                return TextStyle.DISCOUNT_BODY1;
            default:
                return TextStyle.HEADER5;
        }
    }

    public static final void a(final String str, final ThemeColorMode themeColorMode, final Function0 function0, m mVar, final int i2) {
        int i3;
        Function0 function1;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1842792759);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(themeColorMode.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function1 = function0;
            i3 |= i0Var.i(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            if (str == null || StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.paybill.generation.compose.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = i4;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).intValue();
                        switch (i5) {
                            case 0:
                                in.swiggy.android.widget.clustercard.di.a.a(str, themeColorMode, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                in.swiggy.android.widget.clustercard.di.a.a(str, themeColorMode, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                TextColor textColor = in.swiggy.android.widget.paybill.generation.compose.o.b[themeColorMode.ordinal()] == 1 ? TextColor.TEXT_COLOR_BUTTON_TERTIARY : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.n.b, androidx.compose.foundation.shape.g.b(24.0f));
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.l(p.k(p.d(qVarA, wVar.P0(), i0.b), false, null, null, null, function1, 15), 18.0f, 12.0f), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597488, 0, 8096);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.paybill.generation.compose.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i6) {
                        case 0:
                            in.swiggy.android.widget.clustercard.di.a.a(str, themeColorMode, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            in.swiggy.android.widget.clustercard.di.a.a(str, themeColorMode, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void b(Function0 function0, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2080583909);
        int i3 = (i0Var.i(function0) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.n2.o(nVar, 40.0f);
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarO, fVar);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = p.d(qVarA, wVar.Q1(), i0.b);
            i0Var.j0(468356887);
            w wVar2 = (w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarK = p.k(p.f(qVarD, 1.0f, wVar2.w1(), fVar), false, null, null, null, function0, 15);
            androidx.compose.ui.layout.z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp, i0Var, 0);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.n2.o(nVar, 20.0f);
            i0Var.j0(468356887);
            w wVar3 = (w) i0Var.k(z2Var);
            i0Var.s(false);
            p.a(cVarA0, null, qVarO2, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar3.B(), 5), i0Var, 440, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0247  */
    /* JADX WARN: Code duplicated, block: B:118:0x026e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5  */
    public static final void c(in.swiggy.android.widget.paybill.generation.compose.p pVar, y yVar, ThemeColorMode themeColorMode, androidx.compose.ui.q qVar, m mVar, int i2) {
        boolean z;
        String str;
        in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b bVar;
        Float f2;
        String strA;
        CornerRadius cornerRadius;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a aVar;
        float fFloatValue;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b bVar2;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.h hVar;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar;
        boolean z2;
        String strA2;
        SecondaryButtonStyle secondaryButtonStyle;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1163651526);
        int i3 = i2 | (i0Var.g(pVar) ? 4 : 2) | (i0Var.g(yVar) ? 32 : 16) | (i0Var.e(themeColorMode.ordinal()) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVar);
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
            BillGenerationUiState billGenerationUiState = pVar.f76129d;
            in.swiggy.android.widget.paybill.generation.compose.k kVar = pVar.f76136k;
            switch (in.swiggy.android.widget.paybill.generation.compose.o.f76126a[billGenerationUiState.ordinal()]) {
                case 1:
                    z = true;
                    i0Var.j0(-1788188937);
                    if (kVar == null || (str = kVar.f76104d) == null) {
                        str = pVar.f76135j;
                    }
                    boolean z3 = (i3 & 112) == 32;
                    Object objU = i0Var.U();
                    if (z3 || objU == l.f6605a) {
                        objU = new e0(yVar, 11);
                        i0Var.t0(objU);
                    }
                    a(str, themeColorMode, (Function0) objU, i0Var, (i3 >> 3) & 112);
                    i0Var.s(false);
                    i0Var.s(z);
                    break;
                case 2:
                    i0Var.j0(401045535);
                    if (kVar == null) {
                        i0Var.j0(401045534);
                        i0Var.s(false);
                        z = true;
                        z2 = false;
                    } else {
                        String str2 = kVar.o;
                        i0Var.j0(401045535);
                        Integer num = kVar.t;
                        String str3 = kVar.q;
                        if ((str2 == null || StringsKt.T(str2)) && (str3 == null || StringsKt.T(str3))) {
                            bVar = null;
                        } else {
                            int i4 = kVar.p;
                            if (str3 == null) {
                                strA2 = null;
                            } else {
                                String str4 = !StringsKt.T(str3) ? str3 : null;
                                if (str4 != null) {
                                    int i5 = kVar.f76108h;
                                    strA2 = in.swiggy.android.widget.compose.kit.r.a(i5, i5, 32, BusinessLine.Dineout, str4, true, false, kVar.f76110j, kVar.f76111k);
                                } else {
                                    strA2 = null;
                                }
                            }
                            int i6 = in.swiggy.android.widget.paybill.generation.compose.o.f76127c[kVar.r.ordinal()];
                            if (i6 == 1) {
                                secondaryButtonStyle = SecondaryButtonStyle.ICON;
                            } else {
                                if (i6 != 2) {
                                    androidx.work.impl.model.p.j();
                                    return;
                                }
                                secondaryButtonStyle = SecondaryButtonStyle.TEXT;
                            }
                            bVar = new in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b(str2, i4, strA2, secondaryButtonStyle);
                        }
                        if (bVar == null || (f2 = kVar.s) == null || f2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            f2 = null;
                        }
                        float f3 = kVar.f76102a;
                        int i7 = kVar.b;
                        int i8 = kVar.f76103c;
                        String str5 = kVar.f76104d;
                        TextStyleV2 textStyleV2 = kVar.f76105e;
                        TextColor textColor = kVar.f76106f;
                        int i9 = kVar.f76108h;
                        String str6 = kVar.f76109i;
                        if (str6 == null) {
                            strA = null;
                        } else {
                            String str7 = !StringsKt.T(str6) ? str6 : null;
                            if (str7 != null) {
                                int i10 = kVar.f76108h;
                                strA = in.swiggy.android.widget.compose.kit.r.a(i10, i10, 32, BusinessLine.Dineout, str7, true, false, kVar.f76110j, kVar.f76111k);
                            } else {
                                strA = null;
                            }
                        }
                        String str8 = kVar.f76112l;
                        String str9 = kVar.f76113m;
                        int i11 = kVar.n;
                        Float f4 = kVar.y;
                        String str10 = kVar.w;
                        String str11 = kVar.v;
                        Integer num2 = kVar.u;
                        if (num == null && num2 == null && ((str11 == null || StringsKt.T(str11)) && ((str10 == null || StringsKt.T(str10)) && f4 == null))) {
                            i9 = i9;
                            f3 = f3;
                            str5 = str5;
                            textColor = textColor;
                            gVar = null;
                        } else {
                            if (num2 != null) {
                                float fIntValue = num2.intValue();
                                cornerRadius = new CornerRadius(Float.valueOf(fIntValue), Float.valueOf(fIntValue), Float.valueOf(fIntValue), Float.valueOf(fIntValue));
                            } else {
                                cornerRadius = null;
                            }
                            if (str11 == null) {
                                aVar = null;
                            } else {
                                String str12 = !StringsKt.T(str11) ? str11 : null;
                                if (str12 != null) {
                                    aVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a((String) null, str12, (String) null, str12, 21);
                                } else {
                                    aVar = null;
                                }
                            }
                            if (str10 == null) {
                                fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                bVar2 = null;
                            } else {
                                String str13 = !StringsKt.T(str10) ? str10 : null;
                                if (str13 != null) {
                                    Float f5 = kVar.x;
                                    float fFloatValue2 = f5 != null ? f5.floatValue() : 1.0f;
                                    fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    bVar2 = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b(str13, fFloatValue2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                } else {
                                    fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    bVar2 = null;
                                }
                            }
                            if (num != null) {
                                int iIntValue = num.intValue();
                                if (f4 != null) {
                                    fFloatValue = f4.floatValue();
                                }
                                hVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.h(new in.swiggy.dls.common_component_kit.model.g((int) (fFloatValue * 100.0f), iIntValue), new in.swiggy.dls.common_component_kit.model.g(0, iIntValue), false);
                            } else {
                                hVar = null;
                            }
                            gVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g(null, null, cornerRadius, aVar, bVar2, hVar, null);
                        }
                        in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar2 = new in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a(f3, i7, i8, str5, textStyleV2, textColor, i9, strA, str8, str9, i11, bVar, f2, gVar, new e0(yVar, 8), new e0(yVar, 9), new in.swiggy.android.referral.y(27, bVar, f2, yVar));
                        androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f);
                        boolean z4 = kVar.f76107g == BillGenerationFloatingProgressButtonMode.Outside;
                        Float f6 = kVar.y;
                        i0Var.j0(468356887);
                        z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                        w wVar = (w) i0Var.k(z2Var);
                        i0Var.s(false);
                        long jB = wVar.B();
                        i0Var.j0(468356887);
                        w wVar2 = (w) i0Var.k(z2Var);
                        i0Var.s(false);
                        long jQ1 = wVar2.Q1();
                        z2 = false;
                        z = true;
                        in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.e.b(aVar2, qVarE, null, jB, jQ1, null, z4, f6, i0Var, 56, 36);
                        i0Var.s(false);
                    }
                    i0Var.s(z2);
                    i0Var.s(z);
                    break;
                case 3:
                case 4:
                    i0Var.j0(401744213);
                    in.swiggy.android.widget.paybill.generation.compose.j jVar = pVar.f76134i;
                    if (jVar == null) {
                        i0Var.j0(401744212);
                    } else {
                        i0Var.j0(401744213);
                        f(jVar, pVar, null, i0Var, (i3 << 3) & 112, 4);
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                    z = true;
                    i0Var.s(z);
                    break;
                case 5:
                    i0Var.j0(-1788150994);
                    i(pVar, yVar, themeColorMode, i0Var, i3 & 1022);
                    i0Var.s(false);
                    z = true;
                    i0Var.s(z);
                    break;
                case 6:
                    i0Var.j0(-1788145176);
                    i0Var.s(false);
                    z = true;
                    i0Var.s(z);
                    break;
                default:
                    throw defpackage.w.y(-1788189837, i0Var, false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.v(i2, 5, pVar, yVar, themeColorMode, qVar);
        }
    }

    public static final void d(in.swiggy.android.widget.paybill.generation.compose.p pVar, y yVar, androidx.compose.ui.q qVar, ThemeColorMode themeColorMode, m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        ThemeColorMode themeColorMode2;
        pVar.getClass();
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1368093918);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(pVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(yVar) ? 32 : 16;
        }
        int i5 = i4 | 384;
        int i6 = i3 & 8;
        if (i6 != 0) {
            i5 = i4 | 3456;
        } else if ((i2 & 3072) == 0) {
            i5 |= i0Var.e(themeColorMode == null ? -1 : themeColorMode.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            ThemeColorMode themeColorMode3 = i6 != 0 ? ThemeColorMode.DineoutLight : themeColorMode;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), null, false, androidx.compose.runtime.internal.g.d(1287884812, new in.swiggy.android.accounts.components.ui.screen.i(11, pVar, yVar, themeColorMode3), i0Var), i0Var, 3072, 6);
            themeColorMode2 = themeColorMode3;
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            themeColorMode2 = themeColorMode;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(pVar, yVar, qVar2, themeColorMode2, i2, i3, 9);
        }
    }

    public static final void e(final String str, final boolean z, final boolean z2, m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-12036725);
        int i3 = (i0Var2.g(str) ? 4 : 2) | i2 | (i0Var2.h(z) ? 32 : 16) | (i0Var2.h(z2) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            if (str == null || StringsKt.T(str)) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(str, i2, i4, z, z2) { // from class: in.swiggy.android.widget.paybill.generation.compose.m

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f76118a;
                    public final /* synthetic */ String b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ boolean f76119c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f76120d;

                    {
                        this.f76118a = i4;
                        this.f76119c = z;
                        this.f76120d = z2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.f76118a;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                in.swiggy.android.widget.clustercard.di.a.e(this.b, this.f76119c, this.f76120d, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                in.swiggy.android.widget.clustercard.di.a.e(this.b, this.f76119c, this.f76120d, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var = i0Var2;
                coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(16, 16, 32, BusinessLine.Dineout, str, true, false, z, z2), null, androidx.compose.foundation.layout.n2.o(androidx.compose.ui.n.b, 16.0f), null, androidx.compose.ui.b.f6879a, androidx.compose.ui.layout.o.b, null, i0Var, 1769904, 920);
            }
            y1VarW.f6839d = function2;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2(str, i2, i5, z, z2) { // from class: in.swiggy.android.widget.paybill.generation.compose.m

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f76118a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f76119c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f76120d;

                {
                    this.f76118a = i5;
                    this.f76119c = z;
                    this.f76120d = z2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f76118a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            in.swiggy.android.widget.clustercard.di.a.e(this.b, this.f76119c, this.f76120d, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            in.swiggy.android.widget.clustercard.di.a.e(this.b, this.f76119c, this.f76120d, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void f(final in.swiggy.android.widget.paybill.generation.compose.j jVar, final in.swiggy.android.widget.paybill.generation.compose.p pVar, Function1 function1, m mVar, final int i2, final int i3) {
        int i4;
        Function1 function2;
        boolean z;
        androidx.compose.runtime.i0 i0Var;
        final Function1 function3;
        y1 y1VarW;
        Function2 function4;
        Function1 function5;
        DoTextInfoV2 doTextInfoV2;
        String str;
        final Function1 function6;
        String str2;
        h1 h1VarW;
        long jE;
        boolean zG;
        Object objU;
        Function0 function0;
        TextStyleV2 textStyleV2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1937156299);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(jVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(pVar) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 == 0) {
            if ((i2 & 384) == 0) {
                function2 = function1;
                i4 |= i0Var2.i(function2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                doTextInfoV2 = jVar.b;
                str = jVar.f76101a;
                if (doTextInfoV2 != null) {
                    if (doTextInfoV2.f79603d || StringsKt.T(doTextInfoV2.f79601a)) {
                        doTextInfoV2 = null;
                    }
                    if (doTextInfoV2 == null) {
                        str2 = doTextInfoV2.f79601a;
                        h1VarW = t.w(function5, i0Var2);
                        jE = androidx.compose.ui.text.android.k.e(doTextInfoV2.b, i0Var2);
                        zG = i0Var2.g(str2) | i0Var2.f(jE);
                        objU = i0Var2.U();
                        if (zG || objU == l.f6605a) {
                            int i6 = androidx.compose.ui.text.h.f8468e;
                            objU = s.b(str2, new y0(new s0(jE, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438), null, null, null), new in.swiggy.android.tejas.payment.manager.b(h1VarW, 29));
                            i0Var2.t0(objU);
                        }
                        androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) objU;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarE = n1.e(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), IntrinsicSize.Min);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = j.d(i0Var2, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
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
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        if (str != null || StringsKt.T(str)) {
                            i0Var2.j0(99423539);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(111114786);
                            e(str, pVar.f76132g, pVar.f76133h, i0Var2, 0);
                            com.swiggy.gandalf.widgets.v2.h.v(nVar, 8.0f, i0Var2, false);
                        }
                        function3 = function5;
                        r1 r1Var = new r1(1.0f, true);
                        textStyleV2 = doTextInfoV2.f79602c;
                        if (textStyleV2 == null) {
                            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                        }
                        x.d(r1Var, hVar, textStyleV2, doTextInfoV2.b, 3, null, 2, false, null, null, false, i0Var2, 1597440, 1952);
                        i0Var = i0Var2;
                        i0Var.s(true);
                    }
                    y1VarW.f6839d = function4;
                }
                function6 = function5;
                y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    final int i7 = 0;
                    function4 = new Function2() { // from class: in.swiggy.android.widget.paybill.generation.compose.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i7) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function4;
                }
                return;
            }
            i0Var = i0Var2;
            i0Var.c0();
            function3 = function2;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final int i8 = 1;
                function4 = new Function2() { // from class: in.swiggy.android.widget.paybill.generation.compose.n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i8) {
                            case 0:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function4;
            }
        }
        i4 |= 384;
        function2 = function1;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i4 & 1, z)) {
            if (i5 != 0) {
                function5 = null;
            } else {
                function5 = function2;
            }
            doTextInfoV2 = jVar.b;
            str = jVar.f76101a;
            if (doTextInfoV2 != null) {
                if (doTextInfoV2.f79603d) {
                    doTextInfoV2 = null;
                } else {
                    doTextInfoV2 = null;
                }
                if (doTextInfoV2 == null) {
                    str2 = doTextInfoV2.f79601a;
                    h1VarW = t.w(function5, i0Var2);
                    jE = androidx.compose.ui.text.android.k.e(doTextInfoV2.b, i0Var2);
                    zG = i0Var2.g(str2) | i0Var2.f(jE);
                    objU = i0Var2.U();
                    if (zG) {
                        int i9 = androidx.compose.ui.text.h.f8468e;
                        objU = s.b(str2, new y0(new s0(jE, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438), null, null, null), new in.swiggy.android.tejas.payment.manager.b(h1VarW, 29));
                        i0Var2.t0(objU);
                    } else {
                        int i10 = androidx.compose.ui.text.h.f8468e;
                        objU = s.b(str2, new y0(new s0(jE, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438), null, null, null), new in.swiggy.android.tejas.payment.manager.b(h1VarW, 29));
                        i0Var2.t0(objU);
                    }
                    androidx.compose.ui.text.h hVar2 = (androidx.compose.ui.text.h) objU;
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE2 = n1.e(androidx.compose.foundation.layout.n2.e(nVar2, 1.0f), IntrinsicSize.Min);
                    i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = j.d(i0Var2, qVarE2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    if (str != null) {
                        i0Var2.j0(99423539);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(99423539);
                        i0Var2.s(false);
                    }
                    function3 = function5;
                    r1 r1Var2 = new r1(1.0f, true);
                    textStyleV2 = doTextInfoV2.f79602c;
                    if (textStyleV2 == null) {
                        textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                    }
                    x.d(r1Var2, hVar2, textStyleV2, doTextInfoV2.b, 3, null, 2, false, null, null, false, i0Var2, 1597440, 1952);
                    i0Var = i0Var2;
                    i0Var.s(true);
                }
                y1VarW.f6839d = function4;
            }
            function6 = function5;
            y1VarW = i0Var2.w();
            if (y1VarW != null) {
                final int i11 = 0;
                function4 = new Function2() { // from class: in.swiggy.android.widget.paybill.generation.compose.n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11) {
                            case 0:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function4;
            }
            return;
        }
        i0Var = i0Var2;
        i0Var.c0();
        function3 = function2;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i12 = 1;
            function4 = new Function2() { // from class: in.swiggy.android.widget.paybill.generation.compose.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i12) {
                        case 0:
                            ((Integer) obj2).getClass();
                            in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            in.swiggy.android.widget.clustercard.di.a.f(jVar, pVar, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function4;
        }
    }

    public static final void g(int i2, m mVar, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1) {
        androidx.compose.runtime.i0 i0Var;
        long jQ1;
        List listJ;
        List listJ2;
        androidx.compose.ui.n nVar;
        String str;
        String str2;
        int i3;
        Function0 function2 = function1;
        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
        function0.getClass();
        function2.getClass();
        bVar.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(860265612);
        int i4 = i2 | (i0Var2.i(function0) ? 4 : 2) | (i0Var2.i(function2) ? 32 : 16) | (i0Var2.g(bVar) ? 256 : 128);
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            ThemeType themeType = (ThemeType) i0Var2.k(in.swiggy.android.composer.common.s.f37745a);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(nVar2, fVarD);
            if (zF) {
                i0Var2.j0(2081550749);
                jQ1 = com.google.android.gms.dynamite.f.b0(i0Var2).Q1();
                i0Var2.s(false);
            } else {
                i0Var2.j0(2081551665);
                i0Var2.s(false);
                jQ1 = a0.f7009e;
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.z2.k(p.d(qVarA, jQ1, i0.b));
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = j.d(i0Var2, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            w0 w0Var = l.f6605a;
            if (zF) {
                i0Var2.j0(-1299496993);
                listJ2 = kotlin.collections.a0.j(new a0(com.google.android.gms.dynamite.f.b0(i0Var2).r0()), new a0(com.google.android.gms.dynamite.f.b0(i0Var2).l1()));
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1299381859);
                boolean zE = i0Var2.e(themeType.ordinal());
                Object objU = i0Var2.U();
                Object obj = objU;
                if (zE || objU == w0Var) {
                    int i5 = in.swiggy.address.v5.utils.c.f29211a[themeType.ordinal()];
                    if (i5 == 1) {
                        listJ = kotlin.collections.a0.j("#F0F5FF", "#CBDCFF");
                    } else if (i5 != 2) {
                        listJ = i5 != 3 ? kotlin.collections.a0.j("#F0F0F5", "#FFE0CB") : kotlin.collections.a0.j("#F0F0F5", "#F8FFE4");
                    } else {
                        listJ = kotlin.collections.a0.j("#F0F0F5", "#EFEFEF");
                    }
                    List list = listJ;
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new a0(i0.b(Color.parseColor((String) it.next()))));
                    }
                    i0Var2.t0(arrayList);
                    obj = arrayList;
                }
                listJ2 = (List) obj;
                i0Var2.s(false);
            }
            boolean zG = i0Var2.g(listJ2);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                List listJ3 = kotlin.collections.a0.j(new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), listJ2.get(0)), new Pair(Float.valueOf(1.0f), listJ2.get(1)));
                listJ3.getClass();
                List list2 = listJ3;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new a0(((a0) ((Pair) it2.next()).b).f7017a));
                    nVar2 = nVar2;
                }
                nVar = nVar2;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(Float.valueOf(((Number) ((Pair) it3.next()).f87263a).floatValue()));
                }
                objU2 = new in.swiggy.address.v5.ui.common.a(arrayList2, arrayList3);
                i0Var2.t0(objU2);
            } else {
                nVar = nVar2;
            }
            androidx.compose.ui.n nVar3 = nVar;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.g(p.c(androidx.compose.foundation.layout.n2.e(nVar3, 1.0f), (androidx.compose.ui.graphics.w) objU2, null, 6), 142.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.ui.layout.z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
            Integer numValueOf = Integer.valueOf(iHashCode2);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function9);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 5);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, 0);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function9);
            in.swiggy.address.v5.ui.common.c.a(in.swiggy.address.v5.utils.b.f29210a, androidx.compose.ui.draw.n.b(androidx.compose.foundation.layout.n2.e(nVar3, 1.0f)), 2200, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, i0Var2, 28080);
            List list3 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            if (bVar.equals(in.swiggy.address.ui.addAddress.c.f28863a)) {
                str = "Turn on device location";
            } else if (bVar.equals(in.swiggy.address.ui.addAddress.d.f28864a)) {
                str = "Grant location permission";
            } else {
                str = bVar.equals(in.swiggy.address.ui.addAddress.e.f28865a) ? "Turn on precise location" : "Permissions Granted";
            }
            String str3 = str;
            boolean z = (i4 & 14) == 4;
            Object objU3 = i0Var2.U();
            if (z || objU3 == w0Var) {
                objU3 = new v1(25, function0);
                i0Var2.t0(objU3);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, (String) null, hVar, (Function0) objU3, 1280), androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, null, null, i0Var2, 48, 60);
            i0Var2.s(true);
            int i6 = in.swiggy.address.v5.utils.c.f29211a[themeType.ordinal()];
            if (i6 == 1) {
                str2 = "Map%20Pin.json";
            } else if (i6 != 2) {
                str2 = i6 != 3 ? "android/static-assets/hcms/address/map_permission_new_new.lottie" : "android/static-assets/others/bluePinBouncing.lottie";
            } else {
                str2 = "Toing/Lotties/map_anim.json";
            }
            in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(in.swiggy.android.commons.utils.imageutil.g.l(BusinessLine.Food, str2)), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, i0Var2, 956);
            androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar3, 166.0f), 1.0f), androidx.compose.ui.b.f6883f);
            com.airbnb.lottie.j jVarC = lVarG.getValue();
            boolean zG2 = i0Var2.g(fVarA);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                i3 = 2;
                objU4 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 2);
                i0Var2.t0(objU4);
            } else {
                i3 = 2;
            }
            com.airbnb.lottie.compose.c.c(jVarC, (Function0) objU4, qVarA2, false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var2, 0, 0, 131064);
            i0Var2.s(true);
            function2 = function1;
            com.facebook.appevents.ml.g.b(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3, nVar3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, 5), 48.0f), function2, "Search an area or address", null, i0Var2, (i4 & 112) | 390, 8);
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.permissionCard.b(function0, function2, bVar, i2);
        }
    }

    public static final void h(in.swiggy.address.v5.actionHandler.b bVar, in.swiggy.address.v5.ui.permissionCard.d dVar, m mVar, int i2) {
        bVar.getClass();
        dVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-712868666);
        int i3 = 2;
        int i4 = (i0Var.i(bVar) ? 4 : 2) | i2 | (i0Var.g(dVar) ? 32 : 16);
        int i5 = 18;
        boolean z = false;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean z2 = (i4 & 112) == 32;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z2 || objU == w0Var) {
                objU = dVar instanceof in.swiggy.address.v5.ui.permissionCard.e ? ((in.swiggy.address.v5.ui.permissionCard.e) dVar).f29208a : in.swiggy.address.ui.addAddress.f.f28866a;
                i0Var.t0(objU);
            }
            in.swiggy.address.ui.addAddress.b bVar2 = (in.swiggy.address.ui.addAddress.b) objU;
            boolean zI = i0Var.i(bVar) | i0Var.i(context);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new com.moengage.pushbase.internal.action.b(bVar, context, z, i5);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            boolean zI2 = i0Var.i(bVar);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new in.swiggy.address.v5.ui.d(bVar, i3);
                i0Var.t0(objU3);
            }
            g(0, i0Var, bVar2, function0, (Function0) objU3);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(bVar, dVar, i2, i5);
        }
    }

    public static final void i(in.swiggy.android.widget.paybill.generation.compose.p pVar, y yVar, ThemeColorMode themeColorMode, m mVar, int i2) {
        int i3;
        String str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1140356609);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(pVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(themeColorMode.ordinal()) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.paybill.generation.compose.j jVar = pVar.f76134i;
            w0 w0Var = l.f6605a;
            if (jVar == null) {
                i0Var.j0(-827427715);
            } else {
                i0Var.j0(-827427714);
                boolean z = (i3 & 112) == 32;
                Object objU = i0Var.U();
                if (z || objU == w0Var) {
                    objU = new in.swiggy.android.widget.dish.compose.a(yVar, 15);
                    i0Var.t0(objU);
                }
                f(jVar, pVar, (Function1) objU, i0Var, (i3 << 3) & 112, 0);
            }
            i0Var.s(false);
            in.swiggy.android.widget.paybill.generation.compose.k kVar = pVar.f76136k;
            if (kVar == null || (str = kVar.f76104d) == null) {
                str = pVar.f76135j;
            }
            if (str == null || StringsKt.T(str)) {
                i0Var.j0(-836504607);
            } else {
                i0Var.j0(-826998767);
                i0Var.j0(1043118094);
                n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), androidx.compose.ui.n.b, 16.0f));
                boolean z2 = (i3 & 112) == 32;
                Object objU2 = i0Var.U();
                if (z2 || objU2 == w0Var) {
                    objU2 = new e0(yVar, 7);
                    i0Var.t0(objU2);
                }
                a(str, themeColorMode, (Function0) objU2, i0Var, (i3 >> 3) & 112);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(pVar, yVar, themeColorMode, i2, 13);
        }
    }

    public static final Integer j(u uVar, int i2) {
        Object next;
        Iterator it = uVar.f4270k.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((androidx.compose.foundation.lazy.v) next).f4273a != i2);
        androidx.compose.foundation.lazy.v vVar = (androidx.compose.foundation.lazy.v) next;
        if (vVar == null) {
            return null;
        }
        int i3 = vVar.o;
        int i4 = uVar.f4271l;
        return Integer.valueOf(i3 - (i4 + (-i4)));
    }

    public static final String k(Pair[] pairArr, Map map) {
        String strB0;
        Set setEntrySet;
        ArrayList arrayList = new ArrayList();
        int length = pairArr.length;
        int i2 = 0;
        while (true) {
            strB0 = null;
            pair = null;
            Pair pair = null;
            strB0 = null;
            if (i2 >= length) {
                break;
            }
            Pair pair2 = pairArr[i2];
            String str = (String) pair2.f87263a;
            String str2 = (String) pair2.b;
            if (str2 != null) {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    pair = new Pair(str, str2);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
            i2++;
        }
        String strB1 = CollectionsKt.b0(arrayList, "&", null, null, new in.swiggy.android.instamart.discovery.landing.compose.screen.r1(6), 30);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            strB0 = CollectionsKt.b0(setEntrySet, "&", null, null, new in.swiggy.android.instamart.discovery.landing.compose.screen.r1(7), 30);
        }
        if (strB0 == null) {
            strB0 = "";
        }
        if (strB1.length() == 0) {
            return strB0;
        }
        return strB0.length() == 0 ? strB1 : defpackage.w.m(strB1, "&", strB0);
    }

    public static final androidx.compose.foundation.lazy.v l(u uVar) {
        Object obj;
        int i2 = uVar.f4271l;
        int i3 = i2 + (-i2);
        Iterator it = uVar.f4270k.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(((androidx.compose.foundation.lazy.v) next).o - i3);
                do {
                    Object next2 = it.next();
                    int iAbs2 = Math.abs(((androidx.compose.foundation.lazy.v) next2).o - i3);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (androidx.compose.foundation.lazy.v) obj;
    }

    public static final byte[] m(CharsetEncoder charsetEncoder, CharSequence charSequence, int i2, int i3) throws CharacterCodingException {
        charsetEncoder.getClass();
        charSequence.getClass();
        if (charSequence instanceof String) {
            if (i2 == 0) {
                String str = (String) charSequence;
                if (i3 == str.length()) {
                    byte[] bytes = str.getBytes(charsetEncoder.charset());
                    bytes.getClass();
                    return bytes;
                }
            }
            byte[] bytes2 = ((String) charSequence).substring(i2, i3).getBytes(charsetEncoder.charset());
            bytes2.getClass();
            return bytes2;
        }
        ByteBuffer byteBufferEncode = charsetEncoder.encode(CharBuffer.wrap(charSequence, i2, i3));
        byte[] bArr = null;
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            byte[] bArrArray = byteBufferEncode.array();
            if (bArrArray.length == byteBufferEncode.remaining()) {
                bArr = bArrArray;
            }
        }
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr2);
        return bArr2;
    }

    public static final float n(FilterUiSize filterUiSize, FilterChipShape filterChipShape, m mVar) {
        float fJ;
        filterUiSize.getClass();
        filterChipShape.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(1812714116);
        if (filterUiSize == FilterUiSize.Compact) {
            i0Var.j0(-1738450995);
            fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_8dp);
            i0Var.s(false);
        } else if (filterChipShape == FilterChipShape.Rectangle) {
            i0Var.j0(-1738448159);
            fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_filter_rec_chip);
            i0Var.s(false);
        } else {
            i0Var.j0(-1738445795);
            fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.filter_chip_corner_radius);
            i0Var.s(false);
        }
        i0Var.s(false);
        return fJ;
    }

    public static com.google.android.gms.maps.model.b o(Bitmap bitmap) {
        c0.j(bitmap, "image must not be null");
        try {
            zzk zzkVar = f69296a;
            c0.j(zzkVar, "IBitmapDescriptorFactory is not initialized");
            return new com.google.android.gms.maps.model.b(zzkVar.zzg(bitmap));
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public static final g1 p(t1 t1Var) {
        return androidx.compose.ui.node.k.g(t1Var, 16);
    }

    public static final int q(KeyEvent keyEvent) {
        return (keyEvent.isAltPressed() ? 1 : 0) | (keyEvent.isCtrlPressed() ? 2 : 0) | (keyEvent.isMetaPressed() ? 4 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }

    public static final void s(in.swiggy.android.mndutils.interfaces.t tVar, String str, String str2, String str3) {
        tVar.getClass();
        str.getClass();
        str2.getClass();
        if (str2.equals("FOOD")) {
            in.swiggy.android.mndutils.interfaces.t.p0(tVar, str, null, null);
            return;
        }
        if (str2.equals("GIFTING")) {
            int i2 = TrackOrderActivity.N;
            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(((in.swiggy.android.mvvm.home.services.o) tVar).f57674a, str, TrackOrderType.GIFTING, 8);
        } else if (str2.equalsIgnoreCase("Instamax")) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).U(str);
        } else if (str2.equalsIgnoreCase("Insanelygood")) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).T(str);
        } else {
            ((in.swiggy.android.mvvm.home.services.o) tVar).O(str, str2, str3);
        }
    }

    public static boolean t(in.swiggy.dls.componentkit.basecrouton.models.i iVar, in.swiggy.dls.componentkit.basecrouton.models.i iVar2) {
        iVar2.getClass();
        String str = iVar.f80046l;
        if (str != null) {
            return str.equals(iVar2.f80046l);
        }
        return iVar == iVar2;
    }

    public static final boolean u(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    public static XMSSNode v(c cVar, io.github.jamsesso.jsonlogic.evaluator.b bVar, g gVar) {
        double d2;
        int i2;
        int i3;
        int i4;
        long j2;
        int i5;
        int iCeil = ((i) cVar.f84681a).f2147d;
        byte[][] bArrR = o.r((byte[][]) bVar.f85741a);
        XMSSNode[] xMSSNodeArr = new XMSSNode[bArrR.length];
        for (int i6 = 0; i6 < bArrR.length; i6++) {
            xMSSNodeArr[i6] = new XMSSNode(0, bArrR[i6]);
        }
        f fVar = new f(0);
        fVar.b = gVar.f89953a;
        fVar.f89951c = gVar.b;
        fVar.f89940e = gVar.f89943e;
        fVar.f89941f = 0;
        fVar.f89942g = gVar.f89945g;
        fVar.f89952d = gVar.f89955d;
        g gVar2 = new g(fVar);
        while (iCeil > 1) {
            int i7 = 0;
            while (true) {
                d2 = iCeil / 2;
                int iFloor = (int) Math.floor(d2);
                i2 = gVar2.f89955d;
                i3 = gVar2.f89944f;
                i4 = gVar2.f89943e;
                j2 = gVar2.b;
                i5 = gVar2.f89953a;
                if (i7 >= iFloor) {
                    break;
                }
                f fVar2 = new f(0);
                fVar2.b = i5;
                fVar2.f89951c = j2;
                fVar2.f89940e = i4;
                fVar2.f89941f = i3;
                fVar2.f89942g = i7;
                fVar2.f89952d = i2;
                g gVar3 = new g(fVar2);
                int i8 = i7 * 2;
                xMSSNodeArr[i7] = B(cVar, xMSSNodeArr[i8], xMSSNodeArr[i8 + 1], gVar3);
                i7++;
                gVar2 = gVar3;
            }
            if (iCeil % 2 == 1) {
                xMSSNodeArr[(int) Math.floor(d2)] = xMSSNodeArr[iCeil - 1];
            }
            iCeil = (int) Math.ceil(((double) iCeil) / 2.0d);
            f fVar3 = new f(0);
            fVar3.b = i5;
            fVar3.f89951c = j2;
            fVar3.f89940e = i4;
            fVar3.f89941f = i3 + 1;
            fVar3.f89942g = gVar2.f89945g;
            fVar3.f89952d = i2;
            gVar2 = new g(fVar3);
        }
        return xMSSNodeArr[0];
    }

    public static final void w(FragmentManager fragmentManager, CouponLessCroutonData couponLessCroutonData, String str, j9 j9Var) {
        fragmentManager.getClass();
        try {
            if (fragmentManager.findFragmentByTag("CouponLessOfferSuccessFragment") != null) {
                return;
            }
            CouponLessOfferSuccessFragment couponLessOfferSuccessFragment = new CouponLessOfferSuccessFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("KEY_COUPON_LESS_CROUTON_DATA", couponLessCroutonData);
            if (str != null) {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str != null) {
                    bundle.putString("KEY_SCREEN_NAME", str);
                }
            }
            couponLessOfferSuccessFragment.setArguments(bundle);
            couponLessOfferSuccessFragment.N = j9Var;
            androidx.fragment.app.q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
            q1VarBeginTransaction.g(0, couponLessOfferSuccessFragment, "CouponLessOfferSuccessFragment", 1);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.h("CouponLessOfferSuccessFragment", e2.getMessage());
        }
    }

    public static void x(Fragment fragment, CouponLessCroutonData couponLessCroutonData, String str, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        childFragmentManager.getClass();
        w(childFragmentManager, couponLessCroutonData, str, null);
    }

    public static in.swiggy.android.swiggylocation.location.f y(Location location, LocationGps locationGps, boolean z) {
        location.getClass();
        return new in.swiggy.android.swiggylocation.location.f(location.getLatitude() + "," + location.getLongitude(), String.valueOf((SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / MathMethodsKt.NANOS_PER_SECOND), z ? "on" : "off", locationGps, "no", 32706);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List z(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a0 a0VarA = A((String) it.next());
            if (a0VarA == null || a0.d(a0VarA.f7017a, a0.f7014j)) {
                a0VarA = null;
            }
            if (a0VarA != null) {
                arrayList.add(a0VarA);
            }
        }
        if (arrayList.isEmpty()) {
            return EmptyList.f87280a;
        }
        return arrayList.size() == 1 ? kotlin.collections.a0.j(arrayList.get(0), arrayList.get(0)) : arrayList;
    }

    public abstract void I(Object obj, float f2);

    public abstract float r(Object obj);
}
