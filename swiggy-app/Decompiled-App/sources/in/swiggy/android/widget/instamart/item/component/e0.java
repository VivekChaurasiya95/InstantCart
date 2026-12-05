package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.PassPrice;
import in.swiggy.dls.im.componentkit.items.Position;
import in.swiggy.dls.im.componentkit.items.VariationOfferCalloutType;
import in.swiggy.dls.im.componentkit.items.k1;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f73938a;
    public final in.swiggy.android.widget_instamart_item.databinding.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f73939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f73941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f73943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f73944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f73945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.dls.databinding.h f73946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.clusterwidget.databinding.g f73947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f73948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.blpathways.databinding.h f73949m;
    public PassPrice n;
    public float o;
    public Boolean p;

    public e0(Context context, in.swiggy.android.widget_instamart_item.databinding.s sVar) {
        context.getClass();
        this.f73938a = context;
        this.b = sVar;
        this.f73939c = new ArrayList();
        this.f73945i = LazyKt.lazy(new c0(this, 0));
        this.o = 1.0f;
    }

    public static SpannableStringBuilder f(Drawable drawable, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((char) 160);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        spannableStringBuilder.setSpan(new in.swiggy.android.commonsui.ui.view.f(drawable, 1), length, length + 1, 33);
        return spannableStringBuilder;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public final List a() {
        return this.f73939c;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00a9  */
    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public final void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        in.swiggy.dls.im.componentkit.items.n0 n0Var;
        String str;
        in.swiggy.dls.im.componentkit.items.w wVar;
        Function0 function0;
        in.swiggy.dls.im.componentkit.items.a0 a0Var2;
        Function0 function1;
        in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73940d;
        b1Var = null;
        in.swiggy.dls.im.componentkit.items.b1 b1Var = null;
        in.swiggy.dls.im.componentkit.items.e eVar = (n0Var2 == null || (function1 = n0Var2.y) == null) ? null : (in.swiggy.dls.im.componentkit.items.e) function1.invoke();
        in.swiggy.dls.im.componentkit.items.n0 n0Var3 = this.f73940d;
        if (n0Var3 == null || (a0Var = n0Var3.N) == null) {
            i(n0Var3 != null ? n0Var3.W : null, n0Var3 != null ? n0Var3.h0 : null, eVar);
            m();
            return;
        }
        this.b.f79206g.setDataModel(in.swiggy.dls.im.componentkit.items.a0.a(a0Var, z, false, null, 2039));
        in.swiggy.dls.im.componentkit.items.n0 n0Var4 = this.f73940d;
        if (n0Var4 == null || (a0Var2 = n0Var4.N) == null || !a0Var2.f83756h) {
            in.swiggy.dls.im.componentkit.items.e eVar2 = (n0Var4 == null || (function0 = n0Var4.y) == null) ? null : (in.swiggy.dls.im.componentkit.items.e) function0.invoke();
            in.swiggy.dls.im.componentkit.items.n0 n0Var5 = this.f73940d;
            String str2 = (n0Var5 == null || (wVar = n0Var5.j0) == null) ? null : wVar.f84187g;
            if (z) {
                i(a0Var.f83758j, n0Var5 != null ? n0Var5.h0 : null, eVar);
                k();
                if (str2 == null) {
                    str = a0Var.f83759k;
                } else {
                    str = !StringsKt.T(str2) ? str2 : null;
                    if (str == null) {
                        str = a0Var.f83759k;
                    }
                }
                if (str2 == null || StringsKt.T(str2)) {
                    if (eVar2 != null) {
                        b1Var = eVar2.f83814l;
                    }
                } else if (eVar2 != null) {
                    b1Var = eVar2.f83813k;
                }
                j(str, b1Var);
                return;
            }
            i(n0Var5 != null ? n0Var5.W : null, n0Var5 != null ? n0Var5.h0 : null, eVar);
            m();
            if (str2 == null) {
                n0Var = this.f73940d;
                if (n0Var != null) {
                    str2 = n0Var.a0;
                } else {
                    str2 = null;
                }
            } else {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    n0Var = this.f73940d;
                    if (n0Var != null) {
                        str2 = n0Var.a0;
                    } else {
                        str2 = null;
                    }
                }
            }
            j(str2, eVar2 != null ? eVar2.f83813k : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:272:0x046f  */
    /* JADX WARN: Code duplicated, block: B:341:0x0557  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:364:0x0583  */
    /* JADX WARN: Code duplicated, block: B:468:0x0690  */
    /* JADX WARN: Code duplicated, block: B:472:0x0699  */
    /* JADX WARN: Code duplicated, block: B:474:0x069c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:475:0x069e  */
    /* JADX WARN: Code duplicated, block: B:476:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:478:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:479:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:481:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:483:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:484:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:509:0x0709  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v24, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v25, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v34, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v72, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r6v99, types: [android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v37, types: [android.text.SpannableStringBuilder] */
    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public final void c(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        ConstraintLayout constraintLayout;
        in.swiggy.dls.im.componentkit.items.b1 b1VarA;
        boolean z;
        boolean z2;
        boolean z3;
        in.swiggy.dls.im.componentkit.items.b1 b1Var;
        boolean z4;
        String str;
        in.swiggy.dls.im.componentkit.items.b1 b1Var2;
        boolean z5;
        String str2;
        List list;
        in.swiggy.dls.im.componentkit.items.b1 b1Var3;
        Drawable drawableMutate;
        View viewFindViewById;
        Uri uri;
        String queryParameter;
        in.swiggy.android.dls.imageloading.h hVar;
        Drawable drawableMutate2;
        String str3;
        ConstraintLayout constraintLayout2;
        boolean z6;
        PassPrice passPrice;
        this.f73940d = n0Var;
        Function0 function0 = n0Var.y;
        in.swiggy.dls.im.componentkit.items.e eVar = function0 != null ? (in.swiggy.dls.im.componentkit.items.e) function0.invoke() : null;
        in.swiggy.dls.im.componentkit.items.w wVar = n0Var.j0;
        boolean z7 = false;
        if (!((wVar != null ? wVar.f84182a.intValue() : 0) > 0) || wVar == null) {
            PassPrice passPrice2 = this.n;
            if (passPrice2 != null) {
                if (passPrice2.getVisibility() == 0) {
                    passPrice2.setVisibility(8);
                }
            }
            m();
        } else {
            if (this.n == null) {
                View viewH = h(this.b.f79210k, in.swiggy.android.widget_instamart_item.e.pass_price_tag, true);
                this.n = viewH instanceof PassPrice ? (PassPrice) viewH : null;
            }
            PassPrice passPrice3 = this.n;
            if (passPrice3 == null) {
                z6 = false;
            } else if (!(passPrice3.getVisibility() == 0)) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6 && (passPrice = this.n) != null) {
                passPrice.setVisibility(0);
            }
            PassPrice passPrice4 = this.n;
            if (passPrice4 != null) {
                passPrice4.setDataModel(in.swiggy.android.widget.multisizemxn.item.n.P(wVar));
            }
            k();
        }
        k1 k1Var = n0Var.l0;
        if (k1Var == null || StringsKt.T(k1Var.f83877a)) {
            in.swiggy.android.blpathways.databinding.h hVar2 = this.f73949m;
            if (hVar2 != null) {
                DlsTextView dlsTextView = (DlsTextView) hVar2.b;
                if (dlsTextView.getVisibility() == 0) {
                    dlsTextView.setVisibility(8);
                }
            }
        } else {
            in.swiggy.android.blpathways.databinding.h hVar3 = this.f73949m;
            if (hVar3 == null) {
                DlsTextView dlsTextView2 = (DlsTextView) h(this.b.A, in.swiggy.android.widget_instamart_item.e.view_similar_container, false);
                in.swiggy.android.blpathways.databinding.h hVar4 = new in.swiggy.android.blpathways.databinding.h(dlsTextView2, dlsTextView2, 2);
                this.f73949m = hVar4;
                hVar3 = hVar4;
            }
            s0.i(hVar3, k1Var);
        }
        in.swiggy.dls.im.componentkit.items.g0 g0Var = n0Var.X;
        int i2 = 13;
        int i3 = 5;
        if (g0Var != null) {
            VariationOfferCalloutType variationOfferCalloutType = g0Var.n;
            if ((variationOfferCalloutType == null ? -1 : d0.f73936a[variationOfferCalloutType.ordinal()]) == 1) {
                in.swiggy.android.dls.databinding.h hVar5 = this.f73946j;
                if (hVar5 != null && (constraintLayout2 = (ConstraintLayout) hVar5.f44995d) != null && constraintLayout2.getVisibility() == 0) {
                    constraintLayout2.setVisibility(8);
                }
                in.swiggy.android.widget_instamart_item.databinding.s sVar = this.b;
                ?? F = g0Var.f83828a;
                in.swiggy.android.clusterwidget.databinding.g gVar = this.f73947k;
                if (gVar == null) {
                    View viewH2 = h(sVar.f79209j, in.swiggy.android.widget_instamart_item.e.offer_tag, true);
                    FrameLayout frameLayout = (FrameLayout) viewH2;
                    int i4 = in.swiggy.android.widget_instamart_item.e.offer_tag_image;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewH2, i4);
                    if (appCompatImageView != null) {
                        i4 = in.swiggy.android.widget_instamart_item.e.offer_tag_text;
                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewH2, i4);
                        if (dlsTextView3 != null) {
                            gVar = new in.swiggy.android.clusterwidget.databinding.g(frameLayout, appCompatImageView, dlsTextView3, i3);
                            this.f73947k = gVar;
                        }
                    }
                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewH2.getResources().getResourceName(i4)));
                    return;
                }
                FrameLayout frameLayout2 = (FrameLayout) gVar.b;
                if (F == 0 || StringsKt.T(F)) {
                    i2 = 13;
                    g();
                } else {
                    if (frameLayout2.getVisibility() != 0) {
                        frameLayout2.setVisibility(0);
                    }
                    String str4 = g0Var.f83833g;
                    j jVar = (str4 == null || StringsKt.T(str4)) ? null : new j(g0Var, 3);
                    frameLayout2.setOnClickListener(jVar != null ? new in.swiggy.android.track.v4.fragment.a(jVar, i2) : null);
                    ?? r6 = (DlsTextView) gVar.f31142d;
                    Integer num = g0Var.o;
                    if (num != null) {
                        r6.setTextColor(num.intValue());
                    } else {
                        TextColor textColor = g0Var.f83829c;
                        if (textColor == null) {
                            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        }
                        r6.setTextColor(textColor);
                    }
                    in.swiggy.android.clusterwidget.databinding.g gVar2 = this.f73947k;
                    if (gVar2 == null) {
                        drawableMutate2 = null;
                        i2 = 13;
                    } else {
                        int currentTextColor = ((DlsTextView) gVar2.f31142d).getCurrentTextColor();
                        drawableMutate2 = this.f73943g;
                        if (drawableMutate2 == null) {
                            Drawable drawable = this.f73938a.getDrawable(in.swiggy.dls.componentkit.f.dls_ck_chevron_right_8dp);
                            if (drawable == null || (drawableMutate2 = drawable.mutate()) == null) {
                                drawableMutate2 = null;
                            } else {
                                drawableMutate2.setBounds(0, 0, sVar.f79201a.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), sVar.f79201a.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                                this.f73943g = drawableMutate2;
                            }
                            if (drawableMutate2 == null) {
                                drawableMutate2 = null;
                            }
                        } else {
                            i2 = 13;
                        }
                        Integer num2 = this.f73944h;
                        if (num2 == null || num2.intValue() != currentTextColor) {
                            drawableMutate2.setTint(currentTextColor);
                            this.f73944h = Integer.valueOf(currentTextColor);
                        }
                    }
                    if (drawableMutate2 != null) {
                        F = f(drawableMutate2, F);
                    }
                    r6.setText(F);
                    in.swiggy.android.dls.imageloading.e eVar2 = g0Var.f83837k;
                    in.swiggy.android.clusterwidget.databinding.g gVar3 = this.f73947k;
                    if (gVar3 != null) {
                        FrameLayout frameLayout3 = (FrameLayout) gVar3.b;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) gVar3.f31141c;
                        String string = (eVar2 == null || (str3 = eVar2.f45173a) == null) ? null : StringsKt.u0(str3).toString();
                        if (eVar2 == null || string == null || StringsKt.T(string)) {
                            g();
                        } else {
                            if (!Intrinsics.e(this.f73948l, string)) {
                                appCompatImageView2.setImageDrawable(null);
                                this.f73948l = string;
                            }
                            String strB = eVar2.b.b(sVar.f79201a.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp), -1, string);
                            if (!StringsKt.T(strB)) {
                                eVar2.f45174c.a(strB, appCompatImageView2, new in.swiggy.android.mndutils.n(this, gVar3, z7, 23));
                            } else if (frameLayout3.getVisibility() == 0) {
                                frameLayout3.setVisibility(8);
                            }
                        }
                    }
                }
            } else {
                i2 = 13;
                g();
                String str5 = g0Var.f83833g;
                if (str5 != null && (uri = Uri.parse(str5)) != null && (queryParameter = uri.getQueryParameter("imageId")) != null && (hVar = g0Var.f83838l) != null) {
                    String strB2 = hVar.b(-2, -1, StringsKt.u0(queryParameter).toString());
                    in.swiggy.android.widget.instamart.item.utils.b bVar = in.swiggy.android.widget.instamart.item.utils.b.f74447a;
                    Context context = this.f73938a;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                    synchronized (bVar) {
                        context.getClass();
                        strB2.getClass();
                        bucketKey$BucketKeyValue.getClass();
                        if (!StringsKt.T(strB2)) {
                            String str6 = strB2 + CLConstants.SALT_DELIMETER + bucketKey$BucketKeyValue;
                            LinkedHashSet linkedHashSet = in.swiggy.android.widget.instamart.item.utils.b.b;
                            if (!linkedHashSet.contains(str6)) {
                                linkedHashSet.add(str6);
                                ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.b(context).f(context).t(strB2).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).g(com.bumptech.glide.load.engine.o.b)).K(new in.swiggy.android.widget.instamart.item.utils.a(str6)).Z();
                            }
                        }
                    }
                }
                in.swiggy.android.widget_instamart_item.databinding.s sVar2 = this.b;
                in.swiggy.android.dls.databinding.h hVar6 = this.f73946j;
                if (hVar6 == null) {
                    if (sVar2.f79208i.getParent() != null) {
                        viewFindViewById = sVar2.f79208i.inflate();
                    } else {
                        viewFindViewById = sVar2.f79201a.findViewById(in.swiggy.android.widget_instamart_item.e.offer_callout_container);
                        if (viewFindViewById == null) {
                            com.google.gson.internal.c.t("Required value was null.");
                            return;
                        }
                    }
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) viewFindViewById;
                    int i5 = in.swiggy.android.widget_instamart_item.e.offer_callout_sub_text;
                    DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewFindViewById, i5);
                    if (dlsTextView4 != null) {
                        i5 = in.swiggy.android.widget_instamart_item.e.offer_callout_text;
                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewFindViewById, i5);
                        if (dlsTextView5 != null) {
                            i5 = in.swiggy.android.widget_instamart_item.e.offer_leading_icon;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewFindViewById, i5);
                            if (appCompatImageView3 != null) {
                                hVar6 = new in.swiggy.android.dls.databinding.h((ViewGroup) constraintLayout3, (View) dlsTextView4, (View) dlsTextView5, (View) appCompatImageView3, 2);
                                constraintLayout3.setAlpha(this.o);
                                this.f73946j = hVar6;
                            }
                        }
                    }
                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i5)));
                    return;
                }
                ConstraintLayout constraintLayout4 = (ConstraintLayout) hVar6.f44995d;
                constraintLayout4.getClass();
                if (!(constraintLayout4.getVisibility() == 0)) {
                    ConstraintLayout constraintLayout5 = (ConstraintLayout) hVar6.f44995d;
                    constraintLayout5.getClass();
                    constraintLayout5.setVisibility(0);
                }
                in.swiggy.android.dls.imageloading.e eVar3 = g0Var.f83836j;
                String str7 = g0Var.f83835i;
                if (str7 == null || StringsKt.T(str7) || eVar3 == null) {
                    ((AppCompatImageView) hVar6.f44996e).setVisibility(8);
                } else {
                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) hVar6.f44996e;
                    String str8 = g0Var.f83833g;
                    j jVar2 = (str8 == null || StringsKt.T(str8)) ? null : new j(g0Var, 2);
                    appCompatImageView4.setOnClickListener(jVar2 != null ? new in.swiggy.android.track.v4.fragment.a(jVar2, 12) : null);
                    in.swiggy.android.dls.imageloading.h hVar7 = eVar3.b;
                    in.swiggy.android.dls.imageloading.g gVar4 = eVar3.f45174c;
                    AppCompatImageView appCompatImageView5 = (AppCompatImageView) hVar6.f44996e;
                    int dimensionPixelSize = this.b.f79201a.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
                    String strB3 = hVar7.b(dimensionPixelSize, dimensionPixelSize, StringsKt.u0(str7).toString());
                    if (StringsKt.T(strB3)) {
                        appCompatImageView5.setVisibility(8);
                    } else {
                        gVar4.a(strB3, appCompatImageView5, new in.swiggy.android.dls.titleBar.delegate.f(appCompatImageView5, 23));
                    }
                }
                ?? r7 = (DlsTextView) hVar6.f44994c;
                ?? F2 = g0Var.f83828a;
                if (!(F2 == 0 || StringsKt.T(F2))) {
                    if (!(r7.getVisibility() == 0)) {
                        r7.setVisibility(0);
                    }
                    TextStyleV2 textStyleV2 = g0Var.f83830d;
                    if (textStyleV2 != null) {
                        r7.setTextStyleV2(textStyleV2);
                    }
                    TextColor textColor2 = g0Var.f83829c;
                    if (textColor2 != null) {
                        r7.setTextColor(textColor2);
                    }
                    in.swiggy.android.widget_instamart_item.databinding.s sVar3 = this.b;
                    in.swiggy.android.dls.databinding.h hVar8 = this.f73946j;
                    if (hVar8 != null) {
                        int currentTextColor2 = ((DlsTextView) hVar8.f44994c).getCurrentTextColor();
                        drawableMutate = this.f73941e;
                        if (drawableMutate == null) {
                            Drawable drawable2 = this.f73938a.getDrawable(in.swiggy.dls.componentkit.f.dls_ck_chevron_right_8dp);
                            if (drawable2 == null || (drawableMutate = drawable2.mutate()) == null) {
                                drawableMutate = null;
                            } else {
                                drawableMutate.setBounds(0, 0, sVar3.f79201a.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), sVar3.f79201a.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                                this.f73941e = drawableMutate;
                            }
                            if (drawableMutate == null) {
                                drawableMutate = null;
                            }
                        }
                        if (this.f73942f != currentTextColor2) {
                            drawableMutate.setTint(currentTextColor2);
                            this.f73942f = currentTextColor2;
                        }
                    } else {
                        drawableMutate = null;
                    }
                    if (drawableMutate != null) {
                        F2 = f(drawableMutate, F2);
                    }
                    r7.setText(F2);
                    String str9 = g0Var.f83833g;
                    j jVar3 = str9 == null || StringsKt.T(str9) ? null : new j(g0Var, 1);
                    r7.setOnClickListener(jVar3 != null ? new in.swiggy.android.track.v4.fragment.a(jVar3, 11) : null);
                } else if (r7.getVisibility() == 0) {
                    r7.setVisibility(8);
                }
                DlsTextView dlsTextView6 = (DlsTextView) hVar6.b;
                String str10 = g0Var.b;
                TextStyleV2 textStyleV3 = g0Var.f83832f;
                TextColor textColor3 = g0Var.f83831e;
                if (str10 != null && str10.length() != 0 && textStyleV3 != null) {
                    if (dlsTextView6.getVisibility() != 0) {
                        dlsTextView6.setVisibility(0);
                    }
                    CharSequence text = dlsTextView6.getText();
                    if (!Intrinsics.e(text != null ? text.toString() : null, str10)) {
                        dlsTextView6.setText(str10);
                    }
                    dlsTextView6.setTextStyleV2(textStyleV3);
                    if (textColor3 != null) {
                        dlsTextView6.setTextColor(textColor3);
                    }
                } else if (dlsTextView6.getVisibility() == 0) {
                    dlsTextView6.setVisibility(8);
                }
            }
        } else {
            i2 = 13;
            in.swiggy.android.dls.databinding.h hVar9 = this.f73946j;
            if (hVar9 != null && (constraintLayout = (ConstraintLayout) hVar9.f44995d) != null && constraintLayout.getVisibility() == 0) {
                constraintLayout.setVisibility(8);
            }
            g();
        }
        in.swiggy.android.instamart.utils.b.h(this.b.f79205f, n0Var.f83918h, eVar != null ? eVar.f83804a : null, null);
        i(n0Var.W, n0Var.h0, eVar);
        in.swiggy.android.widget_instamart_item.databinding.s sVar4 = this.b;
        in.swiggy.dls.im.componentkit.items.w wVar2 = n0Var.j0;
        if (wVar2 == null || wVar2.f84182a.intValue() <= 0) {
            if (eVar != null) {
                b1VarA = eVar.f83805c;
            } else {
                b1VarA = null;
            }
        } else if (eVar == null || (b1Var3 = eVar.f83805c) == null) {
            b1VarA = null;
        } else {
            b1VarA = in.swiggy.dls.im.componentkit.items.b1.a(b1Var3, Position.BOTTOM);
        }
        String str11 = n0Var.f83921k;
        boolean z8 = (b1VarA != null ? b1VarA.f83765c : null) == Position.RIGHT;
        if ((b1VarA != null ? b1VarA.f83765c : null) == Position.LEFT) {
            z = true;
        } else if ((b1VarA != null ? b1VarA.f83765c : null) == Position.BOTTOM) {
            z = true;
        } else {
            z = false;
        }
        DlsStrikethroughTextView dlsStrikethroughTextView = sVar4.b;
        DlsStrikethroughTextView dlsStrikethroughTextView2 = sVar4.f79202c;
        if ((dlsStrikethroughTextView.getVisibility() == 0) != z8) {
            dlsStrikethroughTextView.setVisibility(z8 ? 0 : 8);
        }
        if ((dlsStrikethroughTextView2.getVisibility() == 0) != z) {
            dlsStrikethroughTextView2.setVisibility(z ? 0 : 8);
        }
        if (z8 || z) {
            if (z8) {
                TextStyleV2 textStyleV4 = b1VarA.f83764a;
                TextColor textColor4 = b1VarA.b;
                if (str11 != null && str11.length() != 0 && textStyleV4 != null) {
                    if (dlsStrikethroughTextView.getVisibility() != 0) {
                        dlsStrikethroughTextView.setVisibility(0);
                    }
                    CharSequence text2 = dlsStrikethroughTextView.getText();
                    if (!Intrinsics.e(text2 != null ? text2.toString() : null, str11)) {
                        dlsStrikethroughTextView.setText(str11);
                    }
                    dlsStrikethroughTextView.setTextStyleV2(textStyleV4);
                    if (textColor4 != null) {
                        dlsStrikethroughTextView.setTextColor(textColor4);
                    }
                } else if (dlsStrikethroughTextView.getVisibility() == 0) {
                    dlsStrikethroughTextView.setVisibility(8);
                }
            } else {
                TextStyleV2 textStyleV5 = b1VarA.f83764a;
                TextColor textColor5 = b1VarA.b;
                if (str11 != null && str11.length() != 0 && textStyleV5 != null) {
                    if (dlsStrikethroughTextView2.getVisibility() != 0) {
                        dlsStrikethroughTextView2.setVisibility(0);
                    }
                    CharSequence text3 = dlsStrikethroughTextView2.getText();
                    if (!Intrinsics.e(text3 != null ? text3.toString() : null, str11)) {
                        dlsStrikethroughTextView2.setText(str11);
                    }
                    dlsStrikethroughTextView2.setTextStyleV2(textStyleV5);
                    if (textColor5 != null) {
                        dlsStrikethroughTextView2.setTextColor(textColor5);
                    }
                } else if (dlsStrikethroughTextView2.getVisibility() == 0) {
                    dlsStrikethroughTextView2.setVisibility(8);
                }
            }
        }
        DlsTextView dlsTextView7 = sVar4.t;
        boolean zL = s0.l(n0Var);
        if (!zL) {
            s0.n(dlsTextView7);
        }
        in.swiggy.android.instamart.utils.b.h(dlsTextView7, n0Var.f83922l, eVar != null ? eVar.b : null, null);
        if (zL) {
            s0.g(dlsTextView7, true, n0Var.n0, 0);
        }
        in.swiggy.dls.im.componentkit.items.w wVar3 = n0Var.j0;
        String str12 = wVar3 != null ? wVar3.f84187g : null;
        if (str12 == null || StringsKt.T(str12)) {
            in.swiggy.dls.im.componentkit.items.a0 a0Var = n0Var.N;
            if (a0Var != null) {
                z2 = true;
                z3 = a0Var.f83752d;
                if (z3) {
                    if (a0Var == null && (a0Var.f83756h ^ z2) == z2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        if (a0Var != null) {
                            str = a0Var.f83759k;
                        } else {
                            str = null;
                        }
                        if (eVar != null) {
                            b1Var2 = eVar.f83814l;
                        } else {
                            b1Var2 = null;
                        }
                        j(str, b1Var2);
                    } else {
                        String str13 = n0Var.a0;
                        if (eVar != null) {
                            b1Var = eVar.f83813k;
                        } else {
                            b1Var = null;
                        }
                        j(str13, b1Var);
                    }
                } else {
                    String str14 = n0Var.a0;
                    if (eVar != null) {
                        b1Var = eVar.f83813k;
                    } else {
                        b1Var = null;
                    }
                    j(str14, b1Var);
                }
            } else {
                z2 = true;
            }
            if (z3) {
                String str15 = n0Var.a0;
                if (eVar != null) {
                    b1Var = eVar.f83813k;
                } else {
                    b1Var = null;
                }
                j(str15, b1Var);
            } else {
                if (a0Var == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (z4) {
                    if (a0Var != null) {
                        str = a0Var.f83759k;
                    } else {
                        str = null;
                    }
                    if (eVar != null) {
                        b1Var2 = eVar.f83814l;
                    } else {
                        b1Var2 = null;
                    }
                    j(str, b1Var2);
                } else {
                    String str16 = n0Var.a0;
                    if (eVar != null) {
                        b1Var = eVar.f83813k;
                    } else {
                        b1Var = null;
                    }
                    j(str16, b1Var);
                }
            }
        } else {
            j(str12, eVar != null ? eVar.f83813k : null);
        }
        d(this.b.y, n0Var.e0);
        in.swiggy.dls.im.componentkit.models.j jVar4 = n0Var.f0;
        in.swiggy.android.widget_instamart_item.databinding.s sVar5 = this.b;
        d(sVar5.z, jVar4);
        SwiggyFlowView swiggyFlowView = sVar5.z;
        in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73940d;
        if (!(n0Var2 != null && n0Var2.m0) || jVar4 == null || (list = jVar4.f84229a) == null) {
            z5 = false;
        } else {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z5 = false;
            } else {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        in.swiggy.dls.im.componentkit.models.i iVar = (in.swiggy.dls.im.componentkit.models.i) it.next();
                        if ((iVar instanceof in.swiggy.dls.im.componentkit.models.h) || (iVar instanceof in.swiggy.dls.im.componentkit.models.f)) {
                            z5 = true;
                        }
                    } else {
                        z5 = false;
                    }
                }
            }
        }
        s0.d(swiggyFlowView, z5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        in.swiggy.dls.im.componentkit.items.a0 a0Var2 = n0Var.N;
        in.swiggy.android.widget_instamart_item.databinding.s sVar6 = this.b;
        if (a0Var2 != null) {
            sVar6.f79206g.setVisibility(0);
            sVar6.f79206g.setDataModel(a0Var2);
            b(a0Var2.f83752d);
        } else {
            m();
            sVar6.f79206g.setVisibility(8);
        }
        if (a0Var2 != null) {
            this.f73939c.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(a0Var2.f83756h ? CKToolTipType.INSTARUSH : CKToolTipType.MAXSAVERR, new c0(this, 1)));
        }
        in.swiggy.dls.im.componentkit.items.y0 y0Var = n0Var.w;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar2 = n0Var.S;
        in.swiggy.android.widget_instamart_item.databinding.s sVar7 = this.b;
        if (y0Var == null || (str2 = y0Var.f84200a) == null) {
            sVar7.v.setVisibility(8);
        } else {
            Locale locale = Locale.ROOT;
            in.swiggy.android.instamart.utils.b.h(sVar7.v, o6.q(locale, str2, locale), eVar != null ? eVar.f83810h : null, null);
        }
        LinearLayout linearLayout = sVar7.r;
        if (bVar2 != null) {
            if (linearLayout.getVisibility() != 0) {
                sVar7.r.setVisibility(0);
            }
            in.swiggy.android.instamart.utils.b.h(sVar7.s, String.valueOf(bVar2.f83962a), bVar2.f83969i, bVar2.f83965e);
            in.swiggy.android.instamart.utils.b.h(sVar7.q, bVar2.f83963c, bVar2.f83970j, bVar2.f83966f);
        } else if (linearLayout.getVisibility() == 0) {
            sVar7.r.setVisibility(8);
        }
        boolean z9 = (y0Var == null || bVar2 == null) ? false : true;
        if ((sVar7.u.getVisibility() == 0) != z9) {
            sVar7.u.setVisibility(z9 ? 0 : 8);
        }
        boolean z10 = n0Var.f83923m;
        String str17 = n0Var.I;
        in.swiggy.android.widget_instamart_item.databinding.s sVar8 = this.b;
        if (!Intrinsics.e(this.p, Boolean.valueOf(z10))) {
            this.p = Boolean.valueOf(z10);
            float f2 = z10 ? 1.0f : 0.5f;
            this.o = f2;
            Space space = sVar8.f79203d;
            DlsTextView dlsTextView8 = sVar8.w;
            SwiggyFlowView swiggyFlowView2 = sVar8.y;
            Barrier barrier = sVar8.x;
            DlsTextView dlsTextView9 = sVar8.t;
            DlsStrikethroughTextView dlsStrikethroughTextView3 = sVar8.b;
            DlsStrikethroughTextView dlsStrikethroughTextView4 = sVar8.f79202c;
            Barrier barrier2 = sVar8.o;
            MaxSaverPriceV2 maxSaverPriceV2 = sVar8.f79206g;
            Space space2 = sVar8.f79207h;
            PassPrice passPrice5 = this.n;
            Space space3 = sVar8.f79211l;
            Barrier barrier3 = sVar8.n;
            DlsTextView dlsTextView10 = sVar8.f79212m;
            OfferFlippingView offerFlippingView = sVar8.f79204e;
            DlsTextView dlsTextView11 = sVar8.f79205f;
            LinearLayout linearLayout2 = sVar8.r;
            View view = sVar8.u;
            DlsTextView dlsTextView12 = sVar8.v;
            Barrier barrier4 = sVar8.p;
            SwiggyFlowView swiggyFlowView3 = sVar8.z;
            in.swiggy.android.dls.databinding.h hVar10 = this.f73946j;
            ConstraintLayout constraintLayout6 = hVar10 != null ? (ConstraintLayout) hVar10.f44995d : null;
            in.swiggy.android.clusterwidget.databinding.g gVar5 = this.f73947k;
            FrameLayout frameLayout4 = gVar5 != null ? (FrameLayout) gVar5.b : null;
            View[] viewArr = new View[23];
            viewArr[0] = space;
            viewArr[1] = dlsTextView8;
            viewArr[2] = swiggyFlowView2;
            viewArr[3] = barrier;
            viewArr[4] = dlsTextView9;
            viewArr[5] = dlsStrikethroughTextView3;
            viewArr[6] = dlsStrikethroughTextView4;
            viewArr[7] = barrier2;
            viewArr[8] = maxSaverPriceV2;
            viewArr[9] = space2;
            viewArr[10] = passPrice5;
            viewArr[11] = space3;
            viewArr[12] = barrier3;
            viewArr[i2] = dlsTextView10;
            viewArr[14] = offerFlippingView;
            viewArr[15] = dlsTextView11;
            viewArr[16] = linearLayout2;
            viewArr[17] = view;
            viewArr[18] = dlsTextView12;
            viewArr[19] = barrier4;
            viewArr[20] = swiggyFlowView3;
            viewArr[21] = constraintLayout6;
            viewArr[22] = frameLayout4;
            for (View view2 : kotlin.collections.x.r(viewArr)) {
                if (view2 != null) {
                    view2.setAlpha(f2);
                }
            }
        }
        in.swiggy.android.instamart.utils.b.h(sVar8.w, str17, eVar != null ? eVar.f83806d : null, null);
    }

    public final void d(SwiggyFlowView swiggyFlowView, in.swiggy.dls.im.componentkit.models.j jVar) {
        if (jVar == null || jVar.f84229a.isEmpty()) {
            if (swiggyFlowView.getVisibility() == 0) {
                swiggyFlowView.setVisibility(8);
                swiggyFlowView.setDataModel(null);
                return;
            }
            return;
        }
        if (swiggyFlowView.getVisibility() != 0) {
            swiggyFlowView.setVisibility(0);
        }
        swiggyFlowView.setSharedViewPool((h) this.f73945i.getF87262a());
        swiggyFlowView.setDataModel(jVar);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public final void e(float f2) {
        List list;
        SwiggyFlowView swiggyFlowView = this.b.z;
        if (swiggyFlowView.getVisibility() == 0) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73940d;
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
            s0.c(swiggyFlowView, z, f2);
        }
    }

    public final void g() {
        this.f73948l = null;
        in.swiggy.android.clusterwidget.databinding.g gVar = this.f73947k;
        if (gVar != null) {
            FrameLayout frameLayout = (FrameLayout) gVar.b;
            if (frameLayout.getVisibility() == 0) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public final View h(ViewStub viewStub, int i2, boolean z) {
        View viewFindViewById;
        if (viewStub.getParent() != null) {
            viewFindViewById = viewStub.inflate();
        } else {
            viewFindViewById = this.b.f79201a.findViewById(i2);
            if (viewFindViewById == null) {
                com.google.gson.internal.c.t("Required value was null.");
                return null;
            }
        }
        if (z) {
            viewFindViewById.setAlpha(this.o);
        }
        viewFindViewById.getClass();
        return viewFindViewById;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r3 == null) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(List list, String str, in.swiggy.dls.im.componentkit.items.e eVar) {
        TextStyleV2 textStyleV2;
        OfferFlippingView offerFlippingView = this.b.f79204e;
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
            offerFlippingView.setData(new in.swiggy.dls.im.componentkit.items.n(oVar.f83924a, oVar.b, null, eVar != null ? eVar.f83812j : null, null, null, null, str, eVar != null ? eVar.f83815m : null, 244));
        } else {
            if (list == null || list.size() != 2) {
                return;
            }
            in.swiggy.dls.im.componentkit.items.o oVar2 = (in.swiggy.dls.im.componentkit.items.o) list.get(0);
            in.swiggy.dls.im.componentkit.items.o oVar3 = (in.swiggy.dls.im.componentkit.items.o) list.get(1);
            offerFlippingView.setData(new in.swiggy.dls.im.componentkit.items.n(oVar2.f83924a, oVar2.b, null, eVar != null ? eVar.f83812j : null, oVar3.f83924a, oVar3.b, eVar != null ? eVar.f83812j : null, str, eVar != null ? eVar.f83815m : null, 68));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(String str, in.swiggy.dls.im.componentkit.items.b1 b1Var) {
        in.swiggy.android.widget_instamart_item.databinding.s sVar = this.b;
        DlsTextView dlsTextView = sVar.f79212m;
        String string = sVar.f79201a.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, str);
        TextStyleV2 textStyleV2 = b1Var != null ? b1Var.f83764a : null;
        TextColor textColor = b1Var != null ? b1Var.b : null;
        if (string != null && string.length() != 0 && textStyleV2 != null) {
            if (dlsTextView.getVisibility() != 0) {
                dlsTextView.setVisibility(0);
            }
            CharSequence text = dlsTextView.getText();
            if (!Intrinsics.e(text != null ? text.toString() : null, string)) {
                dlsTextView.setText(string);
            }
            dlsTextView.setTextStyleV2(textStyleV2);
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
        } else if (dlsTextView.getVisibility() == 0) {
            dlsTextView.setVisibility(8);
        }
        if (b1Var != null) {
            dlsTextView.setAlpha(b1Var.f83766d);
        }
    }

    public final void k() {
        DlsTextView dlsTextView = this.b.t;
        dlsTextView.getPaint().setStrikeThruText(true);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73940d;
        in.swiggy.dls.im.componentkit.items.a1 a1Var = null;
        if (n0Var != null) {
            if (!s0.l(n0Var)) {
                n0Var = null;
            }
            if (n0Var != null) {
                a1Var = n0Var.n0;
            }
        }
        s0.h(dlsTextView, a1Var, TextColor.TEXT_COLOR_LOW_EMPHASIS);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public final void l(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
        DlsTextView dlsTextView = this.b.t;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73940d;
        boolean z = false;
        if (n0Var != null && s0.l(n0Var)) {
            z = true;
        }
        s0.f(dlsTextView, z, a1Var, f2);
    }

    public final void m() {
        in.swiggy.dls.im.componentkit.items.w wVar;
        DlsTextView dlsTextView = this.b.t;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73940d;
        if (((n0Var == null || (wVar = n0Var.j0) == null) ? 0 : wVar.f84182a.intValue()) <= 0) {
            dlsTextView.getPaint().setStrikeThruText(false);
            in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73940d;
            in.swiggy.dls.im.componentkit.items.a1 a1Var = null;
            if (n0Var2 != null) {
                if (!s0.l(n0Var2)) {
                    n0Var2 = null;
                }
                if (n0Var2 != null) {
                    a1Var = n0Var2.n0;
                }
            }
            s0.h(dlsTextView, a1Var, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.k0
    public final void reset() {
        this.f73939c.clear();
    }
}
