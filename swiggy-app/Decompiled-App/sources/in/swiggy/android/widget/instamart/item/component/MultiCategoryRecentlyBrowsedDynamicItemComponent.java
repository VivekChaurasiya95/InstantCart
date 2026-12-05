package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/MultiCategoryRecentlyBrowsedDynamicItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/q;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", EntityTileTextContainer.TITLE, "", "setTitle", "(Ljava/lang/String;)V", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/q;", "model", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/q;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryRecentlyBrowsedDynamicItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.w f73814a;
    public q b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCategoryRecentlyBrowsedDynamicItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, MultiCategoryRecentlyBrowsedDynamicItemComponent$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.widget_instamart_item.databinding.w wVar = (in.swiggy.android.widget_instamart_item.databinding.w) aVarO;
        this.f73814a = wVar;
        wVar.f79239c.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 4));
    }

    private final void setTitle(String title) {
        in.swiggy.android.widget_instamart_item.databinding.w wVar = this.f73814a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(wVar.f79241e, 0, false);
        DlsTextView dlsTextView = wVar.f79241e;
        if (title == null) {
            title = "";
        }
        dlsTextView.setText(title);
    }

    public void setDataModel(@NotNull q model) {
        p pVar;
        model.getClass();
        this.b = model;
        in.swiggy.android.widget_instamart_item.databinding.w wVar = this.f73814a;
        ConstraintLayout constraintLayout = wVar.f79239c;
        Integer numValueOf = null;
        constraintLayout.setBackground(null);
        ImageCard imageCard = wVar.f79240d;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(wVar.f79241e, 8, false);
        ShapeableImageView shapeableImageView = wVar.b;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(shapeableImageView, 8, false);
        ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar != null) {
            ((ViewGroup.MarginLayoutParams) eVar).width = 0;
            ((ViewGroup.MarginLayoutParams) eVar).height = 0;
            eVar.G = "1";
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = 0;
            imageCard.setLayoutParams(eVar);
        }
        q qVar = this.b;
        in.swiggy.android.dls.imageloading.e eVar2 = qVar != null ? qVar.f73999i : null;
        if (eVar2 != null) {
            int i2 = qVar != null ? qVar.f73996f : 0;
            int i3 = qVar != null ? qVar.f73997g : 0;
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(shapeableImageView, 0, false);
            eVar2.f45174c.a(eVar2.b.b(i3, i2, eVar2.f45173a), shapeableImageView, new in.swiggy.android.mxn.feature.floatingwidget.view.a(18));
            int i4 = (int) (70.0f * getResources().getDisplayMetrics().density);
            ViewGroup.LayoutParams layoutParams2 = imageCard.getLayoutParams();
            androidx.constraintlayout.widget.e eVar3 = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
            if (eVar3 != null) {
                ((ViewGroup.MarginLayoutParams) eVar3).width = i4;
                ((ViewGroup.MarginLayoutParams) eVar3).height = i4;
                eVar3.G = null;
                ((ViewGroup.MarginLayoutParams) eVar3).topMargin = (int) (38.0f * getResources().getDisplayMetrics().density);
                imageCard.setLayoutParams(eVar3);
            }
        } else {
            if (qVar != null) {
                try {
                    String str = qVar.f73998h;
                    if (str != null) {
                        if (StringsKt.T(str)) {
                            str = null;
                        }
                        if (str != null) {
                            numValueOf = Integer.valueOf(Color.parseColor(str));
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (numValueOf == null) {
                q qVar2 = this.b;
                if (qVar2 != null && (pVar = qVar2.f73995e) != null) {
                    GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
                    gradientDrawableD.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
                    gradientDrawableD.setColors(s0.k(pVar));
                    gradientDrawableD.setGradientType(0);
                    gradientDrawableD.setOrientation(pVar.f73990d);
                    constraintLayout.setBackground(gradientDrawableD);
                }
            } else {
                GradientDrawable gradientDrawableD2 = com.swiggy.assure.v1.x0.d(0);
                gradientDrawableD2.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
                gradientDrawableD2.setColor(numValueOf.intValue());
                constraintLayout.setBackground(gradientDrawableD2);
            }
        }
        int i5 = model.f73997g;
        int i6 = model.f73996f;
        ViewGroup.LayoutParams layoutParams3 = constraintLayout.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams3.height = i5;
        layoutParams3.width = i6;
        constraintLayout.setLayoutParams(layoutParams3);
        setTitle(model.b);
        in.swiggy.android.dls.imageloading.e eVar4 = model.f73992a;
        if (eVar4 != null) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard, 0, false);
            String str2 = eVar4.f45173a;
            in.swiggy.android.dls.imageloading.h hVar = eVar4.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar4.f45174c;
            o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public q m324getDataModel() {
        return this.b;
    }
}
