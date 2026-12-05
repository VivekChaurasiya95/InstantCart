package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/MultiCategoryYGTIItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/r;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/widget/instamart/item/component/p;", "borderGradient", "", "setGradientBorderViaImage", "(Lin/swiggy/android/widget/instamart/item/component/p;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "subtitle", "setSubtitle", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/r;", "model", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/r;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryYGTIItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.d0 f73816a;
    public r b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCategoryYGTIItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, MultiCategoryYGTIItemComponent$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.widget_instamart_item.databinding.d0 d0Var = (in.swiggy.android.widget_instamart_item.databinding.d0) aVarO;
        this.f73816a = d0Var;
        d0Var.f79048c.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 6));
    }

    private final void setGradientBorderViaImage(p borderGradient) {
        if (borderGradient == null) {
            return;
        }
        GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
        gradientDrawableD.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
        gradientDrawableD.setColors(s0.k(borderGradient));
        gradientDrawableD.setGradientType(0);
        GradientDrawable.Orientation orientation = borderGradient.f73990d;
        if (orientation == null) {
            orientation = GradientDrawable.Orientation.TL_BR;
        }
        gradientDrawableD.setOrientation(orientation);
        in.swiggy.android.widget_instamart_item.databinding.d0 d0Var = this.f73816a;
        d0Var.f79053h.setBackground(gradientDrawableD);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(d0Var.f79053h, 0, false);
    }

    private final void setSubtitle(String subtitle) {
        in.swiggy.android.widget_instamart_item.databinding.d0 d0Var = this.f73816a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(d0Var.f79055j, 0, false);
        DlsTextView dlsTextView = d0Var.f79054i;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(dlsTextView, 0, false);
        if (subtitle == null) {
            subtitle = "";
        }
        dlsTextView.setText(subtitle);
    }

    private final void setTitle(String title) {
        in.swiggy.android.widget_instamart_item.databinding.d0 d0Var = this.f73816a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(d0Var.f79056k, 0, false);
        DlsTextView dlsTextView = d0Var.f79056k;
        if (title == null) {
            title = "";
        }
        dlsTextView.setText(title);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    public void setDataModel(@NotNull r model) {
        Integer numValueOf;
        String str;
        model.getClass();
        this.b = model;
        in.swiggy.android.widget_instamart_item.databinding.d0 d0Var = this.f73816a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(d0Var.f79056k, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(d0Var.f79054i, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(d0Var.f79055j, 8, false);
        ImageCard imageCard = d0Var.f79049d;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard, 8, false);
        ImageCard imageCard2 = d0Var.f79050e;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard2, 8, false);
        ImageCard imageCard3 = d0Var.f79051f;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard3, 8, false);
        ImageCard imageCard4 = d0Var.f79052g;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard4, 8, false);
        AppCompatImageView appCompatImageView = d0Var.b;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(appCompatImageView, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(d0Var.f79053h, 8, false);
        ConstraintLayout constraintLayout = d0Var.f79048c;
        constraintLayout.setBackground(null);
        int i2 = model.f74007h;
        String str2 = model.f74002c;
        int i3 = model.f74006g;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = i2;
        layoutParams.width = i3;
        constraintLayout.setLayoutParams(layoutParams);
        try {
            r rVar = this.b;
            if (rVar == null || (str = rVar.f74008i) == null) {
                numValueOf = null;
            } else {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str != null) {
                    numValueOf = Integer.valueOf(Color.parseColor(str));
                } else {
                    numValueOf = null;
                }
            }
        } catch (Exception unused) {
        }
        r rVar2 = this.b;
        p pVar = rVar2 != null ? rVar2.f74009j : null;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(appCompatImageView, 8, false);
        if (numValueOf != null) {
            GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
            gradientDrawableD.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            gradientDrawableD.setColor(numValueOf.intValue());
            constraintLayout.setBackground(gradientDrawableD);
        } else if (pVar != null) {
            GradientDrawable gradientDrawableD2 = com.swiggy.assure.v1.x0.d(0);
            gradientDrawableD2.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            gradientDrawableD2.setColors(s0.k(pVar));
            gradientDrawableD2.setGradientType(0);
            gradientDrawableD2.setOrientation(pVar.f73990d);
            constraintLayout.setBackground(gradientDrawableD2);
        } else {
            r rVar3 = this.b;
            if (rVar3 != null) {
                in.swiggy.android.dls.imageloading.e eVar = rVar3.f74004e;
                String strB = eVar.b.b(constraintLayout.getHeight(), constraintLayout.getWidth(), eVar.f45173a);
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(appCompatImageView, 0, false);
                eVar.f45174c.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(19));
            }
            r rVar4 = this.b;
            setGradientBorderViaImage(rVar4 != null ? rVar4.f74005f : null);
        }
        setTitle(model.b);
        List list = model.f74001a;
        if (list != null) {
            if (list.size() > 3 && str2 != null && !StringsKt.T(str2)) {
                setSubtitle(str2);
            }
            List listJ = kotlin.collections.a0.j(imageCard, imageCard2, imageCard3, imageCard4);
            int i4 = 0;
            for (Object obj : CollectionsKt.w0(list, 4)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                ImageCard imageCard5 = (ImageCard) listJ.get(i4);
                imageCard5.getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard5, 0, false);
                in.swiggy.android.dls.imageloading.e eVar2 = ((in.swiggy.android.widget.instamart.item.component.shoppingList.e) obj).b;
                String str3 = eVar2.f45173a;
                in.swiggy.android.dls.imageloading.h hVar = eVar2.b;
                in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
                o6.w(imageCard5, gVar, hVar.b(j4.d(imageCard5, gVar, hVar, str3).height, imageCard5.getLayoutParams().width, str3), imageCard5.getImageView$lib_release());
                i4 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public r m326getDataModel() {
        return this.b;
    }
}
