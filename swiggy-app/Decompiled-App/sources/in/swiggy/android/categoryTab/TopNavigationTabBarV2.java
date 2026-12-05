package in.swiggy.android.categoryTab;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PointF;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.l;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.j0;
import com.airbnb.lottie.n;
import com.airbnb.lottie.z;
import com.google.android.gms.measurement.internal.v;
import com.google.android.gms.measurement.internal.x;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.bottombar.j;
import in.swiggy.android.bottombar.o;
import in.swiggy.android.bottombar.p;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commonsui.view.FadedTrapeziumView$GradientCenter;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.r;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemsOrientation;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarLottieDynamicConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.IconOpacity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.k;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class TopNavigationTabBarV2 extends HorizontalScrollView {
    public static int B = -1;
    public final ArgbEvaluator A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f31049a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f31050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f31051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BottomBarItemThemeConfig f31053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f31056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f31057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f31058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f31059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f31060m;
    public int n;
    public int o;
    public BottomBarItemsOrientation p;
    public h q;
    public in.swiggy.android.commonsui.bindingadapters.h r;
    public final ArrayList s;
    public final ArrayList t;
    public final ArrayList u;
    public final ArrayList v;
    public int w;
    public int x;
    public int y;
    public ValueAnimator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopNavigationTabBarV2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        this.f31049a = linearLayout;
        r rVar = new r(context);
        this.b = rVar;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        this.f31050c = linearLayout2;
        this.f31051d = EmptyList.f87280a;
        this.f31052e = -1;
        this.f31057j = new ArrayList();
        this.f31058k = new ArrayList();
        this.f31059l = new ArrayList();
        this.o = -1;
        this.p = d();
        com.facebook.appevents.c.E(context);
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = -1;
        setHorizontalScrollBarEnabled(false);
        setClipChildren(false);
        setClipToPadding(false);
        int i3 = (int) (8.0f * getResources().getDisplayMetrics().density);
        int i4 = (int) (4.0f * getResources().getDisplayMetrics().density);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(i3, 0, i4, 0);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        addView(frameLayout);
        frameLayout.addView(linearLayout);
        frameLayout.addView(rVar);
        frameLayout.addView(linearLayout2);
        rVar.setFilled(true);
        rVar.setShowPlateau(true);
        this.A = new ArgbEvaluator();
    }

    public static void b(AppCompatImageView appCompatImageView, String str, j jVar) {
        jVar.f30810h.a(jVar.f30809g.a(str, 0, 0, p0.e(new Pair("id", null))), appCompatImageView, new v(29));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:102:0x01dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01de  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x019c  */
    /* JADX WARN: Code duplicated, block: B:80:0x019f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d5  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(TopNavigationTabBarV2 topNavigationTabBarV2, List list, int i2) throws Throwable {
        Object[] objArr;
        float f2;
        Object[] objArr2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        View childAt;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        int i8;
        int i9;
        in.swiggy.android.commonsui.view.e eVar;
        ViewGroup.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        int i10;
        int i11;
        topNavigationTabBarV2.getClass();
        if (list == null) {
            return;
        }
        ArrayList arrayList = topNavigationTabBarV2.f31057j;
        ArrayList arrayList2 = topNavigationTabBarV2.f31059l;
        if (list.isEmpty()) {
            return;
        }
        int i12 = 1;
        int i13 = 0;
        if (list.size() != topNavigationTabBarV2.f31051d.size()) {
            objArr = true;
        } else {
            IntRange intRangeH = a0.h(list);
            if (!(intRangeH instanceof Collection) || !((Collection) intRangeH).isEmpty()) {
                Iterator it = intRangeH.iterator();
                while (true) {
                    if (((kotlin.ranges.j) it).f87490c) {
                        int iNextInt = ((k0) it).nextInt();
                        if (list.get(iNextInt) != topNavigationTabBarV2.f31051d.get(iNextInt)) {
                            objArr = true;
                        }
                    }
                }
            }
            objArr = false;
        }
        int iD = kotlin.ranges.r.d(i2, 0, list.size() - 1);
        if (objArr == true) {
            topNavigationTabBarV2.f31051d = list;
            topNavigationTabBarV2.w = -1;
            topNavigationTabBarV2.f31052e = iD;
            topNavigationTabBarV2.a();
            return;
        }
        int i14 = topNavigationTabBarV2.f31052e;
        if (iD == i14 || i14 < 0) {
            return;
        }
        topNavigationTabBarV2.f31052e = iD;
        float f3 = -8.0f;
        if (!arrayList.isEmpty()) {
            int i15 = (int) (topNavigationTabBarV2.getContext().getResources().getDisplayMetrics().density * (-8.0f));
            int i16 = (int) (topNavigationTabBarV2.getContext().getResources().getDisplayMetrics().density * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            int i17 = (int) (topNavigationTabBarV2.getContext().getResources().getDisplayMetrics().density * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            arrayList2.clear();
            int i18 = 0;
            int iIntValue = 0;
            for (Object obj : topNavigationTabBarV2.f31051d) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    a0.p();
                    throw null;
                }
                int i20 = topNavigationTabBarV2.f31052e;
                Object[] objArr3 = i18 == i20;
                if (i18 > 0) {
                    f2 = f3;
                    objArr2 = i18 - 1 == i20;
                    if (i18 == 0) {
                        i3 = i17;
                    } else if (objArr3 == true) {
                        i3 = i16;
                    } else if (objArr2 == true) {
                        i3 = 0;
                    } else {
                        i3 = i15;
                    }
                    if (objArr3 == true) {
                        i4 = i16;
                    } else {
                        i4 = 0;
                    }
                    int i21 = iIntValue + i3;
                    arrayList2.add(Integer.valueOf(i21));
                    iIntValue = i21 + ((Number) arrayList.get(i18)).intValue() + i4;
                    f3 = f2;
                    i18 = i19;
                } else {
                    f2 = f3;
                }
                if (i18 == 0) {
                    i3 = i17;
                } else if (objArr3 == true) {
                    i3 = i16;
                } else if (objArr2 == true) {
                    i3 = 0;
                } else {
                    i3 = i15;
                }
                if (objArr3 == true) {
                    i4 = i16;
                } else {
                    i4 = 0;
                }
                int i22 = iIntValue + i3;
                arrayList2.add(Integer.valueOf(i22));
                iIntValue = i22 + ((Number) arrayList.get(i18)).intValue() + i4;
                f3 = f2;
                i18 = i19;
            }
        }
        float f4 = f3;
        LinearLayout linearLayout = topNavigationTabBarV2.f31050c;
        ArrayList arrayList3 = topNavigationTabBarV2.s;
        int i23 = (int) (topNavigationTabBarV2.getContext().getResources().getDisplayMetrics().density * f4);
        int i24 = (int) (topNavigationTabBarV2.getContext().getResources().getDisplayMetrics().density * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int i25 = (int) (topNavigationTabBarV2.getContext().getResources().getDisplayMetrics().density * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int i26 = 0;
        for (Object obj2 : topNavigationTabBarV2.f31051d) {
            int i27 = i26 + 1;
            if (i26 < 0) {
                a0.p();
                throw null;
            }
            int i28 = topNavigationTabBarV2.f31052e;
            int i29 = i26 == i28 ? i12 : i13;
            if (i26 > 0) {
                i5 = i12;
                if (i26 - 1 == i28) {
                    i6 = i5;
                }
                if (i26 < arrayList3.size()) {
                    eVar = (in.swiggy.android.commonsui.view.e) arrayList3.get(i26);
                    i7 = i13;
                    layoutParams3 = eVar.getLayoutParams();
                    if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                        layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    } else {
                        layoutParams4 = null;
                    }
                    if (layoutParams4 != null) {
                        if (i26 == 0) {
                            i10 = i25;
                        } else if (i29 != 0) {
                            i10 = i24;
                        } else if (i6 != 0) {
                            i10 = i7;
                        } else {
                            i10 = i23;
                        }
                        layoutParams4.setMarginStart(i10);
                        if (i29 != 0) {
                            i11 = i24;
                        } else {
                            i11 = i7;
                        }
                        layoutParams4.setMarginEnd(i11);
                        eVar.setLayoutParams(layoutParams4);
                    }
                } else {
                    i7 = i13;
                }
                if (i26 < linearLayout.getChildCount()) {
                    childAt = linearLayout.getChildAt(i26);
                    layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = null;
                    }
                    if (layoutParams2 == null) {
                        if (i26 == 0) {
                            i8 = i25;
                        } else if (i29 != 0) {
                            i8 = i24;
                        } else if (i6 != 0) {
                            i8 = i7;
                        } else {
                            i8 = i23;
                        }
                        layoutParams2.setMarginStart(i8);
                        if (i29 != 0) {
                            i9 = i24;
                        } else {
                            i9 = i7;
                        }
                        layoutParams2.setMarginEnd(i9);
                        childAt.setLayoutParams(layoutParams2);
                    }
                }
                i26 = i27;
                i12 = i5;
                i13 = i7;
            } else {
                i5 = i12;
            }
            i6 = i13;
            if (i26 < arrayList3.size()) {
                eVar = (in.swiggy.android.commonsui.view.e) arrayList3.get(i26);
                i7 = i13;
                layoutParams3 = eVar.getLayoutParams();
                if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                    layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                } else {
                    layoutParams4 = null;
                }
                if (layoutParams4 != null) {
                    if (i26 == 0) {
                        i10 = i25;
                    } else if (i29 != 0) {
                        i10 = i24;
                    } else if (i6 != 0) {
                        i10 = i7;
                    } else {
                        i10 = i23;
                    }
                    layoutParams4.setMarginStart(i10);
                    if (i29 != 0) {
                        i11 = i24;
                    } else {
                        i11 = i7;
                    }
                    layoutParams4.setMarginEnd(i11);
                    eVar.setLayoutParams(layoutParams4);
                }
            } else {
                i7 = i13;
            }
            if (i26 < linearLayout.getChildCount()) {
                childAt = linearLayout.getChildAt(i26);
                layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 == null) {
                    if (i26 == 0) {
                        i8 = i25;
                    } else if (i29 != 0) {
                        i8 = i24;
                    } else if (i6 != 0) {
                        i8 = i7;
                    } else {
                        i8 = i23;
                    }
                    layoutParams2.setMarginStart(i8);
                    if (i29 != 0) {
                        i9 = i24;
                    } else {
                        i9 = i7;
                    }
                    layoutParams2.setMarginEnd(i9);
                    childAt.setLayoutParams(layoutParams2);
                }
            }
            i26 = i27;
            i12 = i5;
            i13 = i7;
        }
        boolean z = i12;
        boolean z2 = i13;
        ValueAnimator valueAnimator = topNavigationTabBarV2.f31060m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = (Integer) CollectionsKt.W(i14, arrayList2);
        float fIntValue = (num != null ? num.intValue() : z2 ? 1 : 0) + topNavigationTabBarV2.n;
        Integer num2 = (Integer) CollectionsKt.W(iD, arrayList2);
        float fIntValue2 = (num2 != null ? num2.intValue() : z2 ? 1 : 0) + topNavigationTabBarV2.n;
        Integer num3 = (Integer) CollectionsKt.W(iD, arrayList);
        topNavigationTabBarV2.b.setPlateauWidthPx(num3 != null ? num3.intValue() : z2 ? 1 : 0);
        float[] fArr = new float[2];
        fArr[z2 ? 1 : 0] = fIntValue;
        fArr[z ? 1 : 0] = fIntValue2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new l(topNavigationTabBarV2, 3));
        valueAnimatorOfFloat.start();
        topNavigationTabBarV2.f31060m = valueAnimatorOfFloat;
        topNavigationTabBarV2.j(iD);
        topNavigationTabBarV2.h();
        topNavigationTabBarV2.k(z2);
        topNavigationTabBarV2.e(iD, z);
    }

    public static final void g(TopNavigationTabBarV2 topNavigationTabBarV2, BottomBarItemThemeConfig bottomBarItemThemeConfig, Boolean bool, Boolean bool2, Boolean bool3) {
        topNavigationTabBarV2.getClass();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        boolean zBooleanValue3 = bool3.booleanValue();
        if (Intrinsics.e(bottomBarItemThemeConfig, topNavigationTabBarV2.f31053f) && zBooleanValue3 == topNavigationTabBarV2.f31055h) {
            return;
        }
        topNavigationTabBarV2.f31053f = bottomBarItemThemeConfig;
        topNavigationTabBarV2.f31054g = zBooleanValue2;
        topNavigationTabBarV2.f31055h = zBooleanValue3;
        if (topNavigationTabBarV2.f31051d.isEmpty()) {
            return;
        }
        int i2 = topNavigationTabBarV2.w;
        if (i2 == -1) {
            i2 = topNavigationTabBarV2.f31052e;
        }
        topNavigationTabBarV2.j(i2);
        topNavigationTabBarV2.k(zBooleanValue);
        topNavigationTabBarV2.h();
    }

    private final int getHorizontalIconEndOffsetPx() {
        return (int) (getContext().getResources().getDisplayMetrics().density * 4.0f);
    }

    private final int getHorizontalIconTextOverlapPx() {
        return (int) (getContext().getResources().getDisplayMetrics().density * 8.0f);
    }

    private final int getHorizontalIconTopMarginPx() {
        return (int) (getContext().getResources().getDisplayMetrics().density * 8.0f);
    }

    private final void setupSelectionIndicator(int i2) {
        Integer num;
        int size = this.f31051d.size();
        int i3 = this.f31052e;
        if (i3 < 0 || i3 >= size || (num = (Integer) CollectionsKt.W(i3, this.f31059l)) == null) {
            return;
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) CollectionsKt.W(this.f31052e, this.f31057j);
        if (num2 != null) {
            float fIntValue = num2.intValue();
            r rVar = this.b;
            rVar.setPlateauWidthPx(fIntValue);
            rVar.setUpdateXPosition(iIntValue + i2);
            k(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:112:0x0203  */
    /* JADX WARN: Code duplicated, block: B:116:0x020d  */
    /* JADX WARN: Code duplicated, block: B:117:0x020f  */
    /* JADX WARN: Code duplicated, block: B:129:0x022f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0231  */
    /* JADX WARN: Code duplicated, block: B:133:0x023c  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0193  */
    /* JADX WARN: Code duplicated, block: B:74:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /* JADX WARN: Code duplicated, block: B:76:0x0199  */
    /* JADX WARN: Code duplicated, block: B:79:0x019f  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [int] */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v50, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r26v0, types: [android.view.View, in.swiggy.android.categoryTab.TopNavigationTabBarV2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.String] */
    public final void a() throws Throwable {
        ?? r10;
        int iIntValue;
        FrameLayout.LayoutParams layoutParams;
        Throwable th;
        boolean z;
        int i2;
        int i3;
        int i4;
        FadedTrapeziumView$GradientCenter fadedTrapeziumView$GradientCenter;
        j jVar;
        BottomBarItemThemeConfig bottomBarItemThemeConfigC;
        BottomBarItemThemeConfig bottomBarItemThemeConfig;
        ?? color;
        int iQ;
        BottomBarBackgroundDetails unselectedBackgroundDetails;
        BottomBarBackgroundDetails unselectedBackgroundDetails2;
        String color2;
        BottomBarItemThemeConfig bottomBarItemThemeConfig2;
        ?? hexColor;
        int iQ2;
        StrokeDetails unselectedStrokeDetails;
        StrokeDetails unselectedStrokeDetails2;
        String hexColor2;
        int iD;
        int iD2;
        int i5;
        Dimension height;
        Dimension width;
        this.p = d();
        Context context = getContext();
        context.getClass();
        com.facebook.appevents.c.E(context);
        int i6 = B;
        if (i6 >= 0) {
            this.o = i6;
            B = -1;
        }
        this.f31049a.removeAllViews();
        this.f31050c.removeAllViews();
        this.s.clear();
        this.t.clear();
        this.u.clear();
        this.v.clear();
        this.f31057j.clear();
        this.f31058k.clear();
        this.f31059l.clear();
        int i7 = (int) (getContext().getResources().getDisplayMetrics().density * (-8.0f));
        int i8 = (int) (getContext().getResources().getDisplayMetrics().density * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int i9 = (int) (getContext().getResources().getDisplayMetrics().density * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Iterator it = this.f31051d.iterator();
        boolean z2 = false;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Throwable th2 = null;
            if (!it.hasNext()) {
                Integer num = (Integer) CollectionsKt.e0(this.f31058k);
                int iIntValue2 = num != null ? num.intValue() : 0;
                int i12 = 0;
                for (Object obj : this.f31051d) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        Throwable th3 = th2;
                        a0.p();
                        throw th3;
                    }
                    j jVar2 = (j) obj;
                    Context context2 = getContext();
                    context2.getClass();
                    in.swiggy.android.commonsui.view.e eVar = new in.swiggy.android.commonsui.view.e(context2);
                    int i14 = this.f31052e;
                    boolean z3 = i12 == i14;
                    if (i12 > 0) {
                        th = th2;
                        z = i12 - 1 == i14;
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(((Number) this.f31057j.get(i12)).intValue(), ((Number) this.f31058k.get(i12)).intValue());
                        if (i12 == 0) {
                            i2 = i9;
                        } else if (z3) {
                            i2 = i8;
                        } else if (z) {
                            i2 = 0;
                        } else {
                            i2 = i7;
                        }
                        layoutParams2.setMarginStart(i2);
                        if (z3) {
                            i3 = i8;
                        } else {
                            i3 = 0;
                        }
                        layoutParams2.setMarginEnd(i3);
                        eVar.setLayoutParams(layoutParams2);
                        if (i12 == this.f31052e) {
                            i4 = 4;
                        } else {
                            i4 = 0;
                        }
                        eVar.setVisibility(i4);
                        if (i12 < this.f31052e) {
                            fadedTrapeziumView$GradientCenter = FadedTrapeziumView$GradientCenter.TOP_LEADING;
                        } else {
                            fadedTrapeziumView$GradientCenter = FadedTrapeziumView$GradientCenter.TOP_TRAILING;
                        }
                        eVar.setGradientCenter(fadedTrapeziumView$GradientCenter);
                        jVar = (j) CollectionsKt.W(this.f31052e, this.f31051d);
                        if (jVar != null) {
                            jVar2 = jVar;
                        }
                        bottomBarItemThemeConfigC = c(jVar2);
                        if (this.f31056i) {
                            iQ = -1;
                        } else {
                            bottomBarItemThemeConfig = this.f31053f;
                            if (bottomBarItemThemeConfig != null || (unselectedBackgroundDetails2 = bottomBarItemThemeConfig.getUnselectedBackgroundDetails()) == null || (color2 = unselectedBackgroundDetails2.getColor()) == null) {
                                if (bottomBarItemThemeConfigC != null || (unselectedBackgroundDetails = bottomBarItemThemeConfigC.getUnselectedBackgroundDetails()) == null) {
                                    color = th;
                                } else {
                                    color = unselectedBackgroundDetails.getColor();
                                }
                                iQ = com.facebook.appevents.internal.e.Q(color, 0);
                            } else {
                                boolean zM = x.m(color2);
                                ?? r9 = color2;
                                if (!zM) {
                                    r9 = th;
                                }
                                if (r9 != 0) {
                                    iQ = com.facebook.appevents.internal.e.Q(r9, 0);
                                } else {
                                    if (bottomBarItemThemeConfigC != null) {
                                        color = th;
                                    } else {
                                        color = th;
                                    }
                                    iQ = com.facebook.appevents.internal.e.Q(color, 0);
                                }
                            }
                        }
                        if (this.f31056i) {
                            iQ2 = -1;
                        } else {
                            bottomBarItemThemeConfig2 = this.f31053f;
                            if (bottomBarItemThemeConfig2 != null || (unselectedStrokeDetails2 = bottomBarItemThemeConfig2.getUnselectedStrokeDetails()) == null || (hexColor2 = unselectedStrokeDetails2.getHexColor()) == null) {
                                if (bottomBarItemThemeConfigC != null || (unselectedStrokeDetails = bottomBarItemThemeConfigC.getUnselectedStrokeDetails()) == null) {
                                    hexColor = th;
                                } else {
                                    hexColor = unselectedStrokeDetails.getHexColor();
                                }
                                iQ2 = com.facebook.appevents.internal.e.Q(hexColor, 0);
                            } else {
                                boolean zM2 = x.m(hexColor2);
                                ?? r11 = hexColor2;
                                if (!zM2) {
                                    r11 = th;
                                }
                                if (r11 != 0) {
                                    iQ2 = com.facebook.appevents.internal.e.Q(r11, 0);
                                } else {
                                    if (bottomBarItemThemeConfigC != null) {
                                        hexColor = th;
                                    } else {
                                        hexColor = th;
                                    }
                                    iQ2 = com.facebook.appevents.internal.e.Q(hexColor, 0);
                                }
                            }
                        }
                        i(eVar, iQ, iQ2);
                        this.s.add(eVar);
                        this.f31049a.addView(eVar);
                        i12 = i13;
                        th2 = th;
                    } else {
                        th = th2;
                    }
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(((Number) this.f31057j.get(i12)).intValue(), ((Number) this.f31058k.get(i12)).intValue());
                    if (i12 == 0) {
                        i2 = i9;
                    } else if (z3) {
                        i2 = i8;
                    } else if (z) {
                        i2 = 0;
                    } else {
                        i2 = i7;
                    }
                    layoutParams3.setMarginStart(i2);
                    if (z3) {
                        i3 = i8;
                    } else {
                        i3 = 0;
                    }
                    layoutParams3.setMarginEnd(i3);
                    eVar.setLayoutParams(layoutParams3);
                    if (i12 == this.f31052e) {
                        i4 = 4;
                    } else {
                        i4 = 0;
                    }
                    eVar.setVisibility(i4);
                    if (i12 < this.f31052e) {
                        fadedTrapeziumView$GradientCenter = FadedTrapeziumView$GradientCenter.TOP_LEADING;
                    } else {
                        fadedTrapeziumView$GradientCenter = FadedTrapeziumView$GradientCenter.TOP_TRAILING;
                    }
                    eVar.setGradientCenter(fadedTrapeziumView$GradientCenter);
                    jVar = (j) CollectionsKt.W(this.f31052e, this.f31051d);
                    if (jVar != null) {
                        jVar2 = jVar;
                    }
                    bottomBarItemThemeConfigC = c(jVar2);
                    if (this.f31056i) {
                        iQ = -1;
                    } else {
                        bottomBarItemThemeConfig = this.f31053f;
                        if (bottomBarItemThemeConfig != null) {
                            if (bottomBarItemThemeConfigC != null) {
                                color = th;
                            } else {
                                color = th;
                            }
                            iQ = com.facebook.appevents.internal.e.Q(color, 0);
                        } else {
                            if (bottomBarItemThemeConfigC != null) {
                                color = th;
                            } else {
                                color = th;
                            }
                            iQ = com.facebook.appevents.internal.e.Q(color, 0);
                        }
                    }
                    if (this.f31056i) {
                        iQ2 = -1;
                    } else {
                        bottomBarItemThemeConfig2 = this.f31053f;
                        if (bottomBarItemThemeConfig2 != null) {
                            if (bottomBarItemThemeConfigC != null) {
                                hexColor = th;
                            } else {
                                hexColor = th;
                            }
                            iQ2 = com.facebook.appevents.internal.e.Q(hexColor, 0);
                        } else {
                            if (bottomBarItemThemeConfigC != null) {
                                hexColor = th;
                            } else {
                                hexColor = th;
                            }
                            iQ2 = com.facebook.appevents.internal.e.Q(hexColor, 0);
                        }
                    }
                    i(eVar, iQ, iQ2);
                    this.s.add(eVar);
                    this.f31049a.addView(eVar);
                    i12 = i13;
                    th2 = th;
                }
                Throwable th4 = th2;
                int i15 = (int) (30.0f * getContext().getResources().getDisplayMetrics().density);
                this.n = i15;
                r rVar = this.b;
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(i10 + i15, (int) (((double) iIntValue2) * 1.14d));
                layoutParams4.leftMargin = -i15;
                rVar.setLayoutParams(layoutParams4);
                setupSelectionIndicator(i15);
                Iterator it2 = this.f31051d.iterator();
                int i16 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        a0.p();
                        throw th4;
                    }
                    j jVar3 = (j) next;
                    ?? frameLayout = new FrameLayout(getContext());
                    frameLayout.setClipChildren(z2);
                    frameLayout.setClipToPadding(z2);
                    int i18 = this.f31052e;
                    boolean z4 = i16 == i18 ? true : z2;
                    boolean z5 = (i16 <= 0 || i16 + (-1) != i18) ? z2 : true;
                    ?? layoutParams5 = new LinearLayout.LayoutParams(((Number) this.f31057j.get(i16)).intValue(), ((Number) this.f31058k.get(i16)).intValue());
                    if (i16 == 0) {
                        r10 = i9;
                    } else if (z4) {
                        r10 = i8;
                    } else {
                        r10 = z5 ? z2 : i7;
                    }
                    layoutParams5.setMarginStart(r10);
                    layoutParams5.setMarginEnd(z4 ? i8 : z2);
                    frameLayout.setLayoutParams(layoutParams5);
                    BottomBarItemsOrientation bottomBarItemsOrientation = this.p;
                    BottomBarItemsOrientation bottomBarItemsOrientation2 = BottomBarItemsOrientation.HORIZONTAL;
                    if (bottomBarItemsOrientation == bottomBarItemsOrientation2) {
                        iIntValue = ((Number) this.f31057j.get(i16)).intValue();
                        Context context3 = getContext();
                        context3.getClass();
                        boolean zE = com.facebook.appevents.c.E(context3);
                        if (com.facebook.appevents.c.f15950a && zE) {
                            iIntValue /= 2;
                        }
                    } else {
                        iIntValue = -1;
                    }
                    int iIntValue3 = this.p == bottomBarItemsOrientation2 ? ((Number) this.f31058k.get(i16)).intValue() : -1;
                    ?? r13 = this.p == bottomBarItemsOrientation2 ? 8388627 : z2;
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iIntValue, iIntValue3);
                    layoutParams6.gravity = r13;
                    if (this.p == bottomBarItemsOrientation2) {
                        layoutParams6.topMargin = getHorizontalIconTopMarginPx();
                        layoutParams6.setMarginStart(getHorizontalIconEndOffsetPx());
                    }
                    appCompatImageView.setLayoutParams(layoutParams6);
                    appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    this.t.add(appCompatImageView);
                    LottieAnimationView lottieAnimationView = new LottieAnimationView(getContext());
                    FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(iIntValue, iIntValue3);
                    layoutParams7.gravity = r13;
                    if (this.p == bottomBarItemsOrientation2) {
                        layoutParams7.topMargin = getHorizontalIconTopMarginPx();
                        layoutParams7.setMarginStart(getHorizontalIconEndOffsetPx());
                    }
                    lottieAnimationView.setLayoutParams(layoutParams7);
                    lottieAnimationView.setVisibility(8);
                    MaterialTextView materialTextView = new MaterialTextView(getContext());
                    if (this.p == bottomBarItemsOrientation2) {
                        int iIntValue4 = ((Number) this.f31057j.get(i16)).intValue() - iIntValue;
                        if (iIntValue4 < 0) {
                            iIntValue4 = 0;
                        }
                        layoutParams = new FrameLayout.LayoutParams(iIntValue4, -2);
                        layoutParams.gravity = 8388629;
                    } else {
                        layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 81;
                        layoutParams.bottomMargin = (int) (materialTextView.getContext().getResources().getDisplayMetrics().density * 6.0f);
                    }
                    materialTextView.setLayoutParams(layoutParams);
                    materialTextView.setGravity(this.p == bottomBarItemsOrientation2 ? 8388627 : 17);
                    if (this.p == bottomBarItemsOrientation2) {
                        materialTextView.setTranslationX(-getHorizontalIconTextOverlapPx());
                    }
                    materialTextView.setMaxLines(1);
                    materialTextView.setText(jVar3.f30804a);
                    this.u.add(materialTextView);
                    AppCompatImageView appCompatImageView2 = new AppCompatImageView(getContext());
                    int i19 = (int) (appCompatImageView2.getContext().getResources().getDisplayMetrics().density * 26.0f);
                    int i20 = (int) (appCompatImageView2.getContext().getResources().getDisplayMetrics().density * 36.0f);
                    Iterator it3 = it2;
                    BottomBarItemsOrientation bottomBarItemsOrientation3 = this.p;
                    if (bottomBarItemsOrientation3 == bottomBarItemsOrientation2) {
                        i19 /= 2;
                    }
                    if (bottomBarItemsOrientation3 == bottomBarItemsOrientation2) {
                        i20 /= 2;
                    }
                    FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(i20, i19);
                    if (this.p == bottomBarItemsOrientation2) {
                        layoutParams8.gravity = 8388627;
                        int i21 = (iIntValue - i20) / 2;
                        if (i21 < 0) {
                            i21 = 0;
                        }
                        layoutParams8.setMarginStart(i21);
                    } else {
                        layoutParams8.gravity = 81;
                        layoutParams8.bottomMargin = (int) (16.0f * appCompatImageView2.getContext().getResources().getDisplayMetrics().density);
                    }
                    appCompatImageView2.setLayoutParams(layoutParams8);
                    appCompatImageView2.setElevation(-1.0f);
                    appCompatImageView2.setImageResource(p.home_revamp_icon_shadow);
                    AppCompatImageView appCompatImageView3 = new AppCompatImageView(getContext());
                    int i22 = (int) (appCompatImageView3.getContext().getResources().getDisplayMetrics().density * 60.0f);
                    int i23 = (int) (appCompatImageView3.getContext().getResources().getDisplayMetrics().density * 60.0f);
                    BottomBarItemsOrientation bottomBarItemsOrientation4 = this.p;
                    if (bottomBarItemsOrientation4 == bottomBarItemsOrientation2) {
                        i22 /= 2;
                    }
                    if (bottomBarItemsOrientation4 == bottomBarItemsOrientation2) {
                        i23 /= 2;
                    }
                    FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(i22, i23);
                    if (this.p == bottomBarItemsOrientation2) {
                        layoutParams9.gravity = 8388627;
                        int i24 = (iIntValue - i22) / 2;
                        if (i24 < 0) {
                            i24 = 0;
                        }
                        layoutParams9.setMarginStart(i24);
                    } else {
                        layoutParams9.gravity = 49;
                    }
                    appCompatImageView3.setLayoutParams(layoutParams9);
                    int i25 = (int) (5.0f * appCompatImageView3.getContext().getResources().getDisplayMetrics().density);
                    appCompatImageView3.setPadding(i25, 0, i25, 0);
                    appCompatImageView3.setScaleType(ImageView.ScaleType.FIT_XY);
                    appCompatImageView3.setImageResource(p.home_revamp_icon_spotlight);
                    this.v.add(new g(materialTextView, appCompatImageView, lottieAnimationView, appCompatImageView2, appCompatImageView3));
                    frameLayout.addView(appCompatImageView2);
                    frameLayout.addView(appCompatImageView3);
                    frameLayout.addView(appCompatImageView);
                    frameLayout.addView(lottieAnimationView);
                    frameLayout.addView(materialTextView);
                    frameLayout.setOnClickListener(new e((Object) this, i16, jVar3, 0));
                    this.f31050c.addView(frameLayout);
                    i16 = i17;
                    it2 = it3;
                    i7 = i7;
                    z2 = false;
                }
                h();
                if (this.o < 0) {
                    int i26 = this.f31052e;
                    if (i26 == 0) {
                        post(new f(this, 0));
                    } else {
                        e(i26, false);
                    }
                }
                post(new f(this, 1));
                return;
            }
            Object next2 = it.next();
            int i27 = i11 + 1;
            if (i11 < 0) {
                a0.p();
                throw null;
            }
            j jVar4 = (j) next2;
            ItemStyle itemStyle = jVar4.w;
            if (itemStyle == null || (width = itemStyle.getWidth()) == null) {
                iD = 0;
            } else {
                Context context4 = getContext();
                context4.getClass();
                iD = in.swiggy.android.widget.list.expandable.cta.di.a.D(width, context4);
            }
            ItemStyle itemStyle2 = jVar4.w;
            if (itemStyle2 == null || (height = itemStyle2.getHeight()) == null) {
                iD2 = 0;
            } else {
                Context context5 = getContext();
                context5.getClass();
                iD2 = in.swiggy.android.widget.list.expandable.cta.di.a.D(height, context5);
            }
            if (this.p == BottomBarItemsOrientation.HORIZONTAL) {
                Context context6 = getContext();
                context6.getClass();
                boolean zE2 = com.facebook.appevents.c.E(context6);
                if (com.facebook.appevents.c.f15950a && zE2) {
                    iD2 /= 2;
                }
            }
            this.f31057j.add(Integer.valueOf(iD));
            this.f31058k.add(Integer.valueOf(iD2));
            int i28 = this.f31052e;
            boolean z6 = i11 == i28;
            boolean z7 = i11 > 0 && i11 + (-1) == i28;
            if (i11 == 0) {
                i5 = i9;
            } else if (z6) {
                i5 = i8;
            } else {
                i5 = z7 ? 0 : i7;
            }
            int i29 = z6 ? i8 : 0;
            int i30 = i10 + i5;
            this.f31059l.add(Integer.valueOf(i30));
            i10 = i30 + iD + i29;
            i11 = i27;
        }
    }

    public final BottomBarItemThemeConfig c(j jVar) {
        if (this.f31055h) {
            if (jVar != null) {
                return jVar.u;
            }
            return null;
        }
        if (jVar != null) {
            return jVar.v;
        }
        return null;
    }

    public final BottomBarItemsOrientation d() {
        Context context = getContext();
        context.getClass();
        return com.facebook.appevents.c.E(context) ? BottomBarItemsOrientation.HORIZONTAL : BottomBarItemsOrientation.VERTICAL;
    }

    public final void e(int i2, boolean z) {
        if ((z || i2 >= 3) && i2 >= 0) {
            ArrayList arrayList = this.f31059l;
            if (i2 < arrayList.size()) {
                post(new in.swiggy.android.blpathways.view.j(((Number) arrayList.get(i2)).intValue() - ((getWidth() - ((Number) this.f31057j.get(i2)).intValue()) / 2), z, this, 1));
            }
        }
    }

    public final in.swiggy.android.commonsui.bindingadapters.h getImpressionDelegate() {
        return this.r;
    }

    public final h getOnTabClickListener() {
        return this.q;
    }

    public final int getPrimarySelectionColor() {
        return this.x;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    public final void h() {
        String unselectedTextColor;
        int iQ;
        String unselectedTextColor2;
        float fFloatValue;
        IconOpacity iconOpacity;
        IconOpacity iconOpacity2;
        IconOpacity iconOpacity3;
        IconOpacity iconOpacity4;
        Float shadow;
        String selectedTextColor;
        String selectedTextColor2;
        int i2 = 0;
        for (Object obj : this.f31051d) {
            int i3 = i2 + 1;
            Float shadow2 = null;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            final j jVar = (j) obj;
            ArrayList arrayList = this.v;
            if (i2 < arrayList.size()) {
                int i4 = this.f31052e;
                final boolean z = i2 == i4;
                BottomBarItemThemeConfig bottomBarItemThemeConfigC = c((j) CollectionsKt.W(i4, this.f31051d));
                g gVar = (g) arrayList.get(i2);
                CreativeType creativeType = jVar.f30814l;
                String str = jVar.f30806d;
                String str2 = jVar.f30807e;
                if (i.f31079a[creativeType.ordinal()] == 1) {
                    AppCompatImageView appCompatImageView = gVar.b;
                    final LottieAnimationView lottieAnimationView = gVar.f31076c;
                    appCompatImageView.setVisibility(8);
                    lottieAnimationView.setVisibility(0);
                    if (!z ? str == null : str2 != null) {
                        str = str2;
                    }
                    if (str != null && str.length() != 0) {
                        Context context = lottieAnimationView.getContext();
                        context.getClass();
                        lottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
                        d0 d0VarK = n.k(getContext().getApplicationContext(), str);
                        d0VarK.b(new z(jVar, this, z) { // from class: in.swiggy.android.categoryTab.b
                            public final /* synthetic */ boolean b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ j f31063c;

                            {
                                this.b = z;
                            }

                            /* JADX WARN: Code duplicated, block: B:6:0x001d  */
                            @Override // com.airbnb.lottie.z
                            public final void onResult(Object obj2) {
                                int repeatCount;
                                j jVar2 = this.f31063c;
                                LottieStyle lottieStyle = jVar2.q;
                                LottieStyle lottieStyle2 = jVar2.p;
                                com.airbnb.lottie.j jVar3 = (com.airbnb.lottie.j) obj2;
                                int i5 = TopNavigationTabBarV2.B;
                                LottieAnimationView lottieAnimationView2 = this.f31062a;
                                lottieAnimationView2.setImageAssetsFolder("remote_lottie_images/");
                                boolean z2 = this.b;
                                if (z2) {
                                    if (lottieStyle2 != null) {
                                        repeatCount = lottieStyle2.getRepeatCount();
                                    } else {
                                        repeatCount = 0;
                                    }
                                } else if (lottieStyle != null) {
                                    repeatCount = lottieStyle.getRepeatCount();
                                } else {
                                    repeatCount = 0;
                                }
                                lottieAnimationView2.setRepeatCount(repeatCount);
                                LottieRepeatMode repeatMode = null;
                                if (z2) {
                                    if (lottieStyle2 != null) {
                                        repeatMode = lottieStyle2.getRepeatMode();
                                    }
                                } else if (lottieStyle != null) {
                                    repeatMode = lottieStyle.getRepeatMode();
                                }
                                int i6 = 2;
                                lottieAnimationView2.setRepeatMode((repeatMode == null ? -1 : i.b[repeatMode.ordinal()]) == 1 ? 2 : 1);
                                lottieAnimationView2.setComposition(jVar3);
                                try {
                                    List<BottomBarLottieDynamicConfig> list = jVar2.A;
                                    if (list != null) {
                                        j0 j0Var = new j0(lottieAnimationView2);
                                        for (BottomBarLottieDynamicConfig bottomBarLottieDynamicConfig : list) {
                                            j0Var.a(bottomBarLottieDynamicConfig.getKey(), bottomBarLottieDynamicConfig.getValue());
                                        }
                                        lottieAnimationView2.setTextDelegate(j0Var);
                                        for (BottomBarLottieDynamicConfig bottomBarLottieDynamicConfig2 : list) {
                                            int i7 = bottomBarLottieDynamicConfig2.getValue().length() == 0 ? 0 : 100;
                                            List listC = kotlin.collections.z.c(bottomBarLottieDynamicConfig2.getKey());
                                            List list2 = (List) o.f30821a.get(bottomBarLottieDynamicConfig2.getKey());
                                            Iterator it = CollectionsKt.j0(list2 != null ? list2 : EmptyList.f87280a, listC).iterator();
                                            while (it.hasNext()) {
                                                com.airbnb.lottie.model.e eVar = new com.airbnb.lottie.model.e((String) it.next());
                                                PointF pointF = b0.f14127a;
                                                lottieAnimationView2.e(eVar, 3, new com.google.android.exoplayer2.v(i7, i6));
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                lottieAnimationView2.j();
                            }
                        });
                        d0VarK.a(new z() { // from class: in.swiggy.android.categoryTab.c
                            @Override // com.airbnb.lottie.z
                            public final void onResult(Object obj2) {
                                int i5 = TopNavigationTabBarV2.B;
                                lottieAnimationView.setVisibility(8);
                                TopNavigationTabBarV2 topNavigationTabBarV2 = this;
                                List list = topNavigationTabBarV2.f31051d;
                                ArrayList arrayList2 = topNavigationTabBarV2.v;
                                j jVar2 = jVar;
                                int iIndexOf = list.indexOf(jVar2);
                                if (iIndexOf < 0 || iIndexOf >= arrayList2.size()) {
                                    return;
                                }
                                AppCompatImageView appCompatImageView2 = ((g) arrayList2.get(iIndexOf)).b;
                                appCompatImageView2.setVisibility(0);
                                String str3 = z ? jVar2.f30815m : jVar2.n;
                                if (str3.length() > 0) {
                                    TopNavigationTabBarV2.b(appCompatImageView2, str3, jVar2);
                                }
                            }
                        });
                    }
                } else {
                    LottieAnimationView lottieAnimationView2 = gVar.f31076c;
                    AppCompatImageView appCompatImageView2 = gVar.b;
                    lottieAnimationView2.setVisibility(8);
                    appCompatImageView2.setVisibility(0);
                    if (z) {
                        str = str2;
                    }
                    if (str != null && str.length() != 0) {
                        b(appCompatImageView2, str, jVar);
                    }
                }
                if (z) {
                    BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f31053f;
                    if (bottomBarItemThemeConfig == null || (selectedTextColor2 = bottomBarItemThemeConfig.getSelectedTextColor()) == null) {
                        if (bottomBarItemThemeConfigC != null) {
                            selectedTextColor = bottomBarItemThemeConfigC.getSelectedTextColor();
                        } else {
                            selectedTextColor = null;
                        }
                        iQ = com.facebook.appevents.internal.e.Q(selectedTextColor, 0);
                    } else {
                        if (!x.m(selectedTextColor2)) {
                            selectedTextColor2 = null;
                        }
                        if (selectedTextColor2 != null) {
                            iQ = com.facebook.appevents.internal.e.Q(selectedTextColor2, 0);
                        } else {
                            if (bottomBarItemThemeConfigC != null) {
                                selectedTextColor = bottomBarItemThemeConfigC.getSelectedTextColor();
                            } else {
                                selectedTextColor = null;
                            }
                            iQ = com.facebook.appevents.internal.e.Q(selectedTextColor, 0);
                        }
                    }
                } else if (this.f31056i) {
                    iQ = com.facebook.appevents.internal.e.Q("#A6FFFFFF", 0);
                } else {
                    BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.f31053f;
                    if (bottomBarItemThemeConfig2 == null || (unselectedTextColor2 = bottomBarItemThemeConfig2.getUnselectedTextColor()) == null) {
                        if (bottomBarItemThemeConfigC != null) {
                            unselectedTextColor = bottomBarItemThemeConfigC.getUnselectedTextColor();
                        } else {
                            unselectedTextColor = null;
                        }
                        iQ = com.facebook.appevents.internal.e.Q(unselectedTextColor, 0);
                    } else {
                        if (!x.m(unselectedTextColor2)) {
                            unselectedTextColor2 = null;
                        }
                        if (unselectedTextColor2 != null) {
                            iQ = com.facebook.appevents.internal.e.Q(unselectedTextColor2, 0);
                        } else {
                            if (bottomBarItemThemeConfigC != null) {
                                unselectedTextColor = bottomBarItemThemeConfigC.getUnselectedTextColor();
                            } else {
                                unselectedTextColor = null;
                            }
                            iQ = com.facebook.appevents.internal.e.Q(unselectedTextColor, 0);
                        }
                    }
                }
                ArrayList arrayList2 = this.u;
                ((MaterialTextView) arrayList2.get(i2)).setTextColor(iQ);
                LabelFont labelFont = z ? jVar.x : jVar.y;
                if (labelFont == null) {
                    labelFont = LabelFont.V2Body3NeutralRegular;
                }
                try {
                    androidx.work.impl.utils.a.m((TextView) arrayList2.get(i2), this.p == BottomBarItemsOrientation.HORIZONTAL ? z ? androidx.camera.core.impl.utils.executor.i.l0(DlsFontV2.V2Subheading1NeutralBlack) : androidx.camera.core.impl.utils.executor.i.l0(DlsFontV2.V2Subheading1NeutralMedium) : androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)));
                } catch (Exception unused) {
                }
                BottomBarItemThemeConfig bottomBarItemThemeConfig3 = this.f31053f;
                if (bottomBarItemThemeConfig3 == null || (iconOpacity4 = bottomBarItemThemeConfig3.getIconOpacity()) == null || (shadow = iconOpacity4.getShadow()) == null) {
                    if (bottomBarItemThemeConfigC != null && (iconOpacity = bottomBarItemThemeConfigC.getIconOpacity()) != null) {
                        shadow2 = iconOpacity.getShadow();
                    }
                    fFloatValue = shadow2 != null ? shadow2.floatValue() : 0.5f;
                } else {
                    fFloatValue = shadow.floatValue();
                }
                BottomBarItemThemeConfig bottomBarItemThemeConfig4 = this.f31053f;
                if ((bottomBarItemThemeConfig4 == null || (iconOpacity3 = bottomBarItemThemeConfig4.getIconOpacity()) == null || iconOpacity3.getOverlay() == null) && bottomBarItemThemeConfigC != null && (iconOpacity2 = bottomBarItemThemeConfigC.getIconOpacity()) != null) {
                    iconOpacity2.getOverlay();
                }
                if (z) {
                    AppCompatImageView appCompatImageView3 = gVar.f31077d;
                    AppCompatImageView appCompatImageView4 = gVar.f31078e;
                    appCompatImageView3.setAlpha(fFloatValue);
                    appCompatImageView4.setAlpha(1.0f);
                    gVar.f31077d.setVisibility(0);
                    appCompatImageView4.setVisibility(0);
                } else {
                    gVar.f31077d.setVisibility(8);
                    gVar.f31078e.setVisibility(8);
                }
            }
            i2 = i3;
        }
    }

    public final void i(in.swiggy.android.commonsui.view.e eVar, int i2, int i3) {
        String midColor;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f31053f;
        BottomBarBackgroundDetails unselectedBackgroundDetails = bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getUnselectedBackgroundDetails() : null;
        boolean z = ((unselectedBackgroundDetails != null ? unselectedBackgroundDetails.getStartColor() : null) == null || unselectedBackgroundDetails.getEndColor() == null) ? false : true;
        if (z) {
            int iQ = com.facebook.appevents.internal.e.Q(unselectedBackgroundDetails != null ? unselectedBackgroundDetails.getStartColor() : null, 0);
            eVar.setFillGradientColors(a0.j(Integer.valueOf(iQ), Integer.valueOf((unselectedBackgroundDetails == null || (midColor = unselectedBackgroundDetails.getMidColor()) == null) ? iQ : com.facebook.appevents.internal.e.Q(midColor, 0)), Integer.valueOf(com.facebook.appevents.internal.e.Q(unselectedBackgroundDetails != null ? unselectedBackgroundDetails.getEndColor() : null, 0))));
        } else {
            eVar.setFillGradientColors(a0.j(Integer.valueOf(x.j(0.1f, i2)), Integer.valueOf(x.j(0.05f, i2)), Integer.valueOf(x.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2))));
        }
        if (z) {
            eVar.setStrokeGradientColors(a0.j(Integer.valueOf(x.j(0.62f, i3)), Integer.valueOf(x.j(0.08f, i3)), Integer.valueOf(x.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3))));
        } else {
            eVar.setStrokeGradientColors(a0.j(Integer.valueOf(x.j(0.5f, i3)), Integer.valueOf(x.j(0.1f, i3)), Integer.valueOf(x.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3))));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    public final void j(int i2) {
        String color;
        int iQ;
        BottomBarBackgroundDetails unselectedBackgroundDetails;
        BottomBarBackgroundDetails unselectedBackgroundDetails2;
        String color2;
        String hexColor;
        StrokeDetails unselectedStrokeDetails;
        StrokeDetails unselectedStrokeDetails2;
        String hexColor2;
        BottomBarItemThemeConfig bottomBarItemThemeConfigC = c((j) CollectionsKt.W(i2, this.f31051d));
        int iQ2 = -1;
        if (this.f31056i) {
            iQ = -1;
        } else {
            BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f31053f;
            if (bottomBarItemThemeConfig == null || (unselectedBackgroundDetails2 = bottomBarItemThemeConfig.getUnselectedBackgroundDetails()) == null || (color2 = unselectedBackgroundDetails2.getColor()) == null) {
                if (bottomBarItemThemeConfigC != null || (unselectedBackgroundDetails = bottomBarItemThemeConfigC.getUnselectedBackgroundDetails()) == null) {
                    color = null;
                } else {
                    color = unselectedBackgroundDetails.getColor();
                }
                iQ = com.facebook.appevents.internal.e.Q(color, 0);
            } else {
                if (!x.m(color2)) {
                    color2 = null;
                }
                if (color2 != null) {
                    iQ = com.facebook.appevents.internal.e.Q(color2, 0);
                } else {
                    if (bottomBarItemThemeConfigC != null) {
                        color = null;
                    } else {
                        color = null;
                    }
                    iQ = com.facebook.appevents.internal.e.Q(color, 0);
                }
            }
        }
        if (!this.f31056i) {
            BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.f31053f;
            if (bottomBarItemThemeConfig2 == null || (unselectedStrokeDetails2 = bottomBarItemThemeConfig2.getUnselectedStrokeDetails()) == null || (hexColor2 = unselectedStrokeDetails2.getHexColor()) == null) {
                if (bottomBarItemThemeConfigC != null || (unselectedStrokeDetails = bottomBarItemThemeConfigC.getUnselectedStrokeDetails()) == null) {
                    hexColor = null;
                } else {
                    hexColor = unselectedStrokeDetails.getHexColor();
                }
                iQ2 = com.facebook.appevents.internal.e.Q(hexColor, 0);
            } else {
                if (!x.m(hexColor2)) {
                    hexColor2 = null;
                }
                if (hexColor2 != null) {
                    iQ2 = com.facebook.appevents.internal.e.Q(hexColor2, 0);
                } else {
                    if (bottomBarItemThemeConfigC != null) {
                        hexColor = null;
                    } else {
                        hexColor = null;
                    }
                    iQ2 = com.facebook.appevents.internal.e.Q(hexColor, 0);
                }
            }
        }
        int i3 = 0;
        for (Object obj : this.s) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.commonsui.view.e eVar = (in.swiggy.android.commonsui.view.e) obj;
            eVar.setVisibility(i3 == i2 ? 4 : 0);
            eVar.setGradientCenter(i3 < i2 ? FadedTrapeziumView$GradientCenter.TOP_LEADING : FadedTrapeziumView$GradientCenter.TOP_TRAILING);
            i(eVar, iQ, iQ2);
            eVar.invalidate();
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0102  */
    /* JADX WARN: Code duplicated, block: B:87:0x0125  */
    public final void k(boolean z) {
        String color;
        int iQ;
        BottomBarBackgroundDetails selectedBackgroundDetails;
        int iQ2;
        StrokeDetails selectedStrokeDetails;
        final TopNavigationTabBarV2 topNavigationTabBarV2;
        final int i2;
        StrokeDetails selectedStrokeDetails2;
        String hexColor;
        int i3;
        String str;
        Object failure;
        BottomBarBackgroundDetails selectedBackgroundDetails2;
        String color2;
        j jVar = (j) CollectionsKt.W(this.f31052e, this.f31051d);
        if (jVar == null) {
            return;
        }
        BottomBarItemThemeConfig bottomBarItemThemeConfigC = c(jVar);
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f31053f;
        String hexColor2 = null;
        if (bottomBarItemThemeConfig == null || (selectedBackgroundDetails2 = bottomBarItemThemeConfig.getSelectedBackgroundDetails()) == null || (color2 = selectedBackgroundDetails2.getColor()) == null) {
            if (bottomBarItemThemeConfigC != null || (selectedBackgroundDetails = bottomBarItemThemeConfigC.getSelectedBackgroundDetails()) == null) {
                color = null;
            } else {
                color = selectedBackgroundDetails.getColor();
            }
            iQ = com.facebook.appevents.internal.e.Q(color, 0);
        } else {
            if (!x.m(color2)) {
                color2 = null;
            }
            if (color2 != null) {
                iQ = com.facebook.appevents.internal.e.Q(color2, 0);
            } else {
                if (bottomBarItemThemeConfigC != null) {
                    color = null;
                } else {
                    color = null;
                }
                iQ = com.facebook.appevents.internal.e.Q(color, 0);
            }
        }
        ref$IntRef.f87427a = iQ;
        if (this.f31054g) {
            ref$IntRef.f87427a = x.j(0.15f, iQ);
        }
        if (this.f31056i) {
            j jVar2 = (j) CollectionsKt.W(this.f31052e, this.f31051d);
            if (jVar2 == null || (str = jVar2.t) == null) {
                i3 = ref$IntRef.f87427a;
                if (i3 != 0 || Color.alpha(i3) == 0) {
                    ref$IntRef.f87427a = -1;
                }
            } else {
                try {
                    k kVar = Result.b;
                    Uri uri = Uri.parse(str);
                    String queryParameter = uri.getQueryParameter("layout_type");
                    failure = Boolean.valueOf((Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue()) && Intrinsics.e(queryParameter, LayoutType.EVENTS.getValue())) || (Intrinsics.e(uri.getHost(), "discovery") && Intrinsics.e(queryParameter, LayoutType.EVENTS.getValue())) || (Intrinsics.e(uri.getAuthority(), "events_home") || Intrinsics.e(uri.getHost(), "events_home")));
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Object obj = Boolean.FALSE;
                if (failure instanceof Result.Failure) {
                    failure = obj;
                }
                if (!((Boolean) failure).booleanValue()) {
                    i3 = ref$IntRef.f87427a;
                    if (i3 != 0) {
                        ref$IntRef.f87427a = -1;
                    } else {
                        ref$IntRef.f87427a = -1;
                    }
                }
            }
        }
        BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.f31053f;
        if (bottomBarItemThemeConfig2 == null || (selectedStrokeDetails2 = bottomBarItemThemeConfig2.getSelectedStrokeDetails()) == null || (hexColor = selectedStrokeDetails2.getHexColor()) == null) {
            if (bottomBarItemThemeConfigC != null && (selectedStrokeDetails = bottomBarItemThemeConfigC.getSelectedStrokeDetails()) != null) {
                hexColor2 = selectedStrokeDetails.getHexColor();
            }
            iQ2 = com.facebook.appevents.internal.e.Q(hexColor2, 0);
        } else {
            if (!x.m(hexColor)) {
                hexColor = null;
            }
            if (hexColor != null) {
                iQ2 = com.facebook.appevents.internal.e.Q(hexColor, 0);
            } else {
                if (bottomBarItemThemeConfigC != null) {
                    hexColor2 = selectedStrokeDetails.getHexColor();
                }
                iQ2 = com.facebook.appevents.internal.e.Q(hexColor2, 0);
            }
        }
        final int i4 = iQ2;
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z || (i2 = this.x) == 0) {
            topNavigationTabBarV2 = this;
            int i5 = ref$IntRef.f87427a;
            r rVar = topNavigationTabBarV2.b;
            rVar.setPlateauBackgroundColor(i5);
            rVar.setIndicatorColor(i4);
            rVar.invalidate();
            rVar.requestLayout();
        } else {
            final int i6 = this.y;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            topNavigationTabBarV2 = this;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.categoryTab.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i7 = TopNavigationTabBarV2.B;
                    valueAnimator2.getClass();
                    float animatedFraction = valueAnimator2.getAnimatedFraction();
                    TopNavigationTabBarV2 topNavigationTabBarV3 = this.f31067a;
                    ArgbEvaluator argbEvaluator = topNavigationTabBarV3.A;
                    Object objEvaluate = argbEvaluator.evaluate(animatedFraction, Integer.valueOf(i2), Integer.valueOf(ref$IntRef.f87427a));
                    objEvaluate.getClass();
                    int iIntValue = ((Integer) objEvaluate).intValue();
                    Object objEvaluate2 = argbEvaluator.evaluate(animatedFraction, Integer.valueOf(i6), Integer.valueOf(i4));
                    objEvaluate2.getClass();
                    int iIntValue2 = ((Integer) objEvaluate2).intValue();
                    r rVar2 = topNavigationTabBarV3.b;
                    rVar2.setPlateauBackgroundColor(iIntValue);
                    rVar2.setIndicatorColor(iIntValue2);
                    rVar2.invalidate();
                }
            });
            valueAnimatorOfFloat.start();
            topNavigationTabBarV2.z = valueAnimatorOfFloat;
        }
        topNavigationTabBarV2.x = ref$IntRef.f87427a;
        topNavigationTabBarV2.y = i4;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Throwable {
        super.onConfigurationChanged(configuration);
        BottomBarItemsOrientation bottomBarItemsOrientationD = d();
        if (bottomBarItemsOrientationD == this.p || this.f31051d.isEmpty()) {
            return;
        }
        this.p = bottomBarItemsOrientationD;
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f31060m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f31060m = null;
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.z = null;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (getScrollX() < 0) {
            post(new f(this, 2));
        }
        int i6 = this.o;
        if (i6 >= 0) {
            this.o = -1;
            scrollTo(i6, 0);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        if (getScrollX() < 0) {
            scrollTo(0, 0);
        }
        B = getScrollX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void scrollTo(int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        super.scrollTo(i2, i3);
    }

    public final void setImpressionDelegate(in.swiggy.android.commonsui.bindingadapters.h hVar) {
        this.r = hVar;
    }

    public final void setOnTabClickListener(h hVar) {
        this.q = hVar;
    }

    public final void setPrimarySelectionColor(int i2) {
        this.x = i2;
    }

    public final void setStoryMode(boolean z) {
        if (this.f31056i == z) {
            return;
        }
        this.f31056i = z;
        if (this.f31051d.isEmpty()) {
            return;
        }
        int i2 = this.w;
        if (i2 == -1) {
            i2 = this.f31052e;
        }
        j(i2);
        k(true);
        h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopNavigationTabBarV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopNavigationTabBarV2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ TopNavigationTabBarV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
