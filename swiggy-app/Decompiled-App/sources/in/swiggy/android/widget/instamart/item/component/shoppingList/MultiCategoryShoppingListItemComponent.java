package in.swiggy.android.widget.instamart.item.component.shoppingList;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.f2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.e1;
import com.google.android.material.imageview.ShapeableImageView;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_widgets_kit.bindingadapters.j;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.instamart.item.component.p;
import in.swiggy.android.widget.instamart.item.component.s0;
import in.swiggy.android.widget_instamart_item.databinding.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/shoppingList/MultiCategoryShoppingListItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/shoppingList/g;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/widget/instamart/item/component/shoppingList/b;", "animationConfig", "", "setEndAnimatedState", "(Lin/swiggy/android/widget/instamart/item/component/shoppingList/b;)V", "setBorderAnimation", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "subtitle", "setSubtitle", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/shoppingList/g;", "model", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/shoppingList/g;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryShoppingListItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f74054f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f74055a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f74056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f74057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f2 f74058e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCategoryShoppingListItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, MultiCategoryShoppingListItemComponent$binding$1.b);
        aVarO.getClass();
        x xVar = (x) aVarO;
        this.f74055a = xVar;
        DlsTextView dlsTextView = xVar.b;
        DlsIcon dlsIcon = xVar.f79245e;
        f2 f2Var = new f2();
        f2Var.f1067a = dlsTextView;
        f2Var.b = dlsIcon;
        this.f74058e = f2Var;
    }

    public static void n(MultiCategoryShoppingListItemComponent multiCategoryShoppingListItemComponent, p pVar) {
        x xVar = multiCategoryShoppingListItemComponent.f74055a;
        float dimensionPixelSize = multiCategoryShoppingListItemComponent.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        int[] iArrK = s0.k(pVar);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimensionPixelSize);
        gradientDrawable.setColors(iArrK);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(pVar.f73990d);
        xVar.f79247g.setBackground(gradientDrawable);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(xVar.f79247g, 0, false);
    }

    private final void setBorderAnimation(b animationConfig) {
        m();
        if (animationConfig.f74068a.size() < 3) {
            return;
        }
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        float dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1_5dp);
        List list = animationConfig.f74068a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        a aVar = new a(CollectionsKt.D0(arrayList), dimensionPixelSize, dimensionPixelSize2);
        x xVar = this.f74055a;
        xVar.f79247g.setBackground(aVar);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(xVar.f79247g, 0, false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(2500L);
        valueAnimatorOfFloat.setRepeatCount(0);
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(aVar, 1));
        valueAnimatorOfFloat.addListener(new e1(11, this, animationConfig));
        valueAnimatorOfFloat.start();
        this.f74057d = valueAnimatorOfFloat;
    }

    private final void setEndAnimatedState(b animationConfig) {
        String str;
        this.f74055a.f79243c.setAlpha(1.0f);
        List list = animationConfig.f74068a;
        if (list.size() >= 3) {
            n(this, new p((String) list.get(0), (String) list.get(1), (String) list.get(2), GradientDrawable.Orientation.LEFT_RIGHT));
        }
        f2 f2Var = this.f74058e;
        String str2 = (String) f2Var.f1069d;
        if (str2 == null || (str = (String) f2Var.f1070e) == null) {
            return;
        }
        s0.o((DlsTextView) f2Var.f1067a, str2, str);
        ((DlsIcon) f2Var.b).setImageTintList(ColorStateList.valueOf(Color.parseColor(str)));
    }

    private final void setSubtitle(String subtitle) {
        DlsTextView dlsTextView = this.f74055a.f79248h;
        if (subtitle == null) {
            subtitle = "";
        }
        dlsTextView.setText(subtitle);
    }

    private final void setTitle(String title) {
        DlsTextView dlsTextView = this.f74055a.f79249i;
        if (title == null) {
            title = "";
        }
        dlsTextView.setText(title);
    }

    public final void l() {
        ValueAnimator valueAnimator = this.f74056c;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f74056c;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f74056c;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.f74056c = null;
    }

    public final void m() {
        ValueAnimator valueAnimator = this.f74057d;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f74057d;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f74057d;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.f74057d = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b bVar;
        super.onDetachedFromWindow();
        l();
        m();
        this.f74058e.B();
        g gVar = this.b;
        if (gVar == null || (bVar = gVar.f74087j) == null) {
            return;
        }
        setEndAnimatedState(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0149  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150  */
    /* JADX WARN: Code duplicated, block: B:59:0x0152  */
    /* JADX WARN: Code duplicated, block: B:62:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x0164  */
    /* JADX WARN: Code duplicated, block: B:66:0x0176  */
    /* JADX WARN: Code duplicated, block: B:67:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0186  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ea  */
    public void setDataModel(@NotNull g model) {
        String str;
        boolean z;
        int i2;
        String str2;
        int i3;
        String str3;
        List list;
        String str4;
        String str5;
        g gVar;
        Boolean boolValueOf;
        String str6;
        String str7;
        model.getClass();
        this.b = model;
        l();
        m();
        f2 f2Var = this.f74058e;
        f2Var.B();
        DlsTextView dlsTextView = (DlsTextView) f2Var.f1067a;
        x xVar = this.f74055a;
        xVar.f79244d.setBackground(null);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(xVar.f79247g, 8, false);
        ShapeableImageView shapeableImageView = xVar.f79243c;
        shapeableImageView.setBackground(null);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(shapeableImageView, 8, false);
        shapeableImageView.setAlpha(1.0f);
        DlsTextView dlsTextView2 = xVar.b;
        dlsTextView2.getPaint().setShader(null);
        DlsIcon dlsIcon = xVar.f79245e;
        dlsIcon.setImageTintList(null);
        View view = xVar.f79242a;
        view.setOnClickListener(null);
        MultiCategoryShoppingListCardImagesComponent multiCategoryShoppingListCardImagesComponent = xVar.f79246f;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(multiCategoryShoppingListCardImagesComponent, 4, false);
        int i4 = model.f74086i;
        b bVar = model.f74087j;
        int i5 = model.f74085h;
        ConstraintLayout constraintLayout = xVar.f79244d;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = i4;
        layoutParams.width = i5;
        constraintLayout.setLayoutParams(layoutParams);
        g gVar2 = this.b;
        b bVar2 = gVar2 != null ? gVar2.f74087j : null;
        if (gVar2 == null || (str = gVar2.f74088k) == null || StringsKt.T(str)) {
            str = null;
        }
        if (bVar2 != null || str == null) {
            g gVar3 = this.b;
            p pVar = gVar3 != null ? gVar3.f74089l : null;
            if (bVar2 != null || pVar == null) {
                in.swiggy.android.dls.imageloading.e eVar = gVar3 != null ? gVar3.f74083f : null;
                if (eVar == null) {
                    shapeableImageView.setBackground(null);
                } else {
                    String strB = eVar.b.b(constraintLayout.getHeight(), constraintLayout.getWidth(), eVar.f45173a);
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(shapeableImageView, 0, false);
                    eVar.f45174c.a(strB, shapeableImageView, new in.swiggy.android.web.intentChooser.a(23, bVar2, this));
                }
            } else {
                GradientDrawable gradientDrawableD = x0.d(0);
                gradientDrawableD.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
                gradientDrawableD.setColors(s0.k(pVar));
                gradientDrawableD.setGradientType(0);
                gradientDrawableD.setOrientation(pVar.f73990d);
                constraintLayout.setBackground(gradientDrawableD);
            }
        } else {
            GradientDrawable gradientDrawableD2 = x0.d(0);
            gradientDrawableD2.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            try {
                k kVar = Result.b;
                gradientDrawableD2.setColor(Color.parseColor(str));
            } catch (Throwable th) {
                k kVar2 = Result.b;
                new Result.Failure(th);
            }
            constraintLayout.setBackground(gradientDrawableD2);
        }
        if (bVar != null) {
            if (model.f74090m) {
                setEndAnimatedState(bVar);
            } else {
                setBorderAnimation(bVar);
            }
        }
        setTitle(model.b);
        setSubtitle(model.f74080c);
        List<d> list2 = model.f74079a;
        List<d> list3 = list2;
        if (list3 != null) {
            if (list3.isEmpty()) {
                i2 = 4;
                z = false;
            } else {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(multiCategoryShoppingListCardImagesComponent, 0, false);
                multiCategoryShoppingListCardImagesComponent.setDataModel(list2);
            }
            str2 = model.f74081d;
            if (str2 != null || StringsKt.T(str2)) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            dlsTextView2.setVisibility(i3);
            if (str2 != null) {
                str3 = str2;
            } else {
                str3 = "";
            }
            dlsTextView2.setText(str3);
            if (bVar != null) {
                list = bVar.b;
                if (list.isEmpty()) {
                    dlsTextView2.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_MEDIUM);
                    dlsTextView2.getPaint().setShader(null);
                    dlsTextView2.invalidate();
                    dlsIcon.setIconTint(IconColor.COLOR_PRIMARY);
                } else {
                    str4 = (String) list.get(0);
                    str5 = (String) list.get(1);
                    gVar = this.b;
                    if (gVar != null) {
                        boolValueOf = Boolean.valueOf(gVar.f74090m);
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                        str4.getClass();
                        str5.getClass();
                        f2Var.f1069d = str4;
                        f2Var.f1070e = str5;
                        s0.o(dlsTextView, str4, str5);
                        ((DlsIcon) f2Var.b).setImageTintList(ColorStateList.valueOf(Color.parseColor(str5)));
                    } else {
                        str4.getClass();
                        str5.getClass();
                        f2Var.B();
                        if (list.size() >= 2) {
                            f2Var.f1069d = str4;
                            f2Var.f1070e = str5;
                            str6 = (String) list.get(0);
                            str7 = (String) list.get(1);
                            if (dlsTextView.getWidth() == 0) {
                                j jVar = new j(f2Var, str6, str7, bVar, 1);
                                f2Var.f1071f = jVar;
                                dlsTextView.addOnLayoutChangeListener(jVar);
                            } else {
                                f2.i0(f2Var, str6, str7);
                                dlsTextView.post(new androidx.camera.camera2.internal.compat.c(f2Var, bVar, str6, str7, 19));
                            }
                        }
                    }
                }
            } else {
                dlsTextView2.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_MEDIUM);
                dlsTextView2.getPaint().setShader(null);
                dlsTextView2.invalidate();
                dlsIcon.setIconTint(IconColor.COLOR_PRIMARY);
            }
            if (str2 != null || StringsKt.T(str2)) {
                view.setOnClickListener(null);
            } else {
                view.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 18));
                return;
            }
        }
        z = false;
        i2 = 4;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(multiCategoryShoppingListCardImagesComponent, i2, z);
        multiCategoryShoppingListCardImagesComponent.setDataModel((List<d>) EmptyList.f87280a);
        str2 = model.f74081d;
        if (str2 != null) {
            i3 = 8;
        } else {
            i3 = 8;
        }
        dlsTextView2.setVisibility(i3);
        if (str2 != null) {
            str3 = str2;
        } else {
            str3 = "";
        }
        dlsTextView2.setText(str3);
        if (bVar != null) {
            list = bVar.b;
            if (list.isEmpty()) {
                str4 = (String) list.get(0);
                str5 = (String) list.get(1);
                gVar = this.b;
                if (gVar != null) {
                    boolValueOf = Boolean.valueOf(gVar.f74090m);
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                    str4.getClass();
                    str5.getClass();
                    f2Var.f1069d = str4;
                    f2Var.f1070e = str5;
                    s0.o(dlsTextView, str4, str5);
                    ((DlsIcon) f2Var.b).setImageTintList(ColorStateList.valueOf(Color.parseColor(str5)));
                } else {
                    str4.getClass();
                    str5.getClass();
                    f2Var.B();
                    if (list.size() >= 2) {
                        f2Var.f1069d = str4;
                        f2Var.f1070e = str5;
                        str6 = (String) list.get(0);
                        str7 = (String) list.get(1);
                        if (dlsTextView.getWidth() == 0) {
                            j jVar2 = new j(f2Var, str6, str7, bVar, 1);
                            f2Var.f1071f = jVar2;
                            dlsTextView.addOnLayoutChangeListener(jVar2);
                        } else {
                            f2.i0(f2Var, str6, str7);
                            dlsTextView.post(new androidx.camera.camera2.internal.compat.c(f2Var, bVar, str6, str7, 19));
                        }
                    }
                }
            } else {
                dlsTextView2.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_MEDIUM);
                dlsTextView2.getPaint().setShader(null);
                dlsTextView2.invalidate();
                dlsIcon.setIconTint(IconColor.COLOR_PRIMARY);
            }
        } else {
            dlsTextView2.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_MEDIUM);
            dlsTextView2.getPaint().setShader(null);
            dlsTextView2.invalidate();
            dlsIcon.setIconTint(IconColor.COLOR_PRIMARY);
        }
        if (str2 != null) {
        }
        view.setOnClickListener(null);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public g m341getDataModel() {
        return this.b;
    }
}
