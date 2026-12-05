package in.swiggy.android.widget.instamart.item.component.ymal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.a;
import com.facebook.appevents.internal.e;
import com.google.gson.internal.c;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.instamart.item.component.s0;
import in.swiggy.android.widget.instamart.item.component.shoppingList.h;
import in.swiggy.dls.im.componentkit.b;
import in.swiggy.dls.im.componentkit.databinding.p;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/ymal/MultiCategoryYmallDynamicItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/shoppingList/h;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/widget/instamart/item/component/p;", "borderGradient", "", "setGradientBorderViaImage", "(Lin/swiggy/android/widget/instamart/item/component/p;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/shoppingList/h;", "model", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/shoppingList/h;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryYmallDynamicItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f74122a;
    public h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCategoryYmallDynamicItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        a aVarO = androidx.work.impl.utils.a.o(this, MultiCategoryYmallDynamicItemComponent$binding$1.b);
        aVarO.getClass();
        p pVar = (p) aVarO;
        this.f74122a = pVar;
        pVar.f83697c.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 19));
    }

    private final void setGradientBorderViaImage(in.swiggy.android.widget.instamart.item.component.p borderGradient) {
        if (borderGradient == null) {
            return;
        }
        GradientDrawable gradientDrawableD = x0.d(0);
        gradientDrawableD.setCornerRadius(getResources().getDimensionPixelSize(b.im_ck_dimen_12dp));
        gradientDrawableD.setColors(s0.k(borderGradient));
        gradientDrawableD.setGradientType(0);
        GradientDrawable.Orientation orientation = borderGradient.f73990d;
        if (orientation == null) {
            orientation = GradientDrawable.Orientation.TL_BR;
        }
        gradientDrawableD.setOrientation(orientation);
        p pVar = this.f74122a;
        pVar.f83704j.setBackground(gradientDrawableD);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(pVar.f83704j, 0, false);
    }

    private final void setTitle(String title) {
        p pVar = this.f74122a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(pVar.n, 0, false);
        DlsTextView dlsTextView = pVar.f83707m;
        if (title == null) {
            title = "";
        }
        dlsTextView.setText(title);
    }

    public void setDataModel(@NotNull h model) {
        String str;
        model.getClass();
        this.b = model;
        p pVar = this.f74122a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(pVar.f83704j, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(pVar.b, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(pVar.n, 8, false);
        ConstraintLayout constraintLayout = pVar.f83705k;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(constraintLayout, 8, false);
        ConstraintLayout constraintLayout2 = pVar.f83706l;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(constraintLayout2, 8, false);
        FrameLayout frameLayout = pVar.f83699e;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout, 4, false);
        FrameLayout frameLayout2 = pVar.f83702h;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout2, 4, false);
        int i2 = model.f74099j;
        int i3 = model.f74098i;
        CardView cardView = pVar.f83697c;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams == null) {
            c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = i2;
        layoutParams.width = i3;
        cardView.setLayoutParams(layoutParams);
        int color = getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_ymal_card_default_background);
        h hVar = this.b;
        if (hVar != null && (str = hVar.f74095f) != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                try {
                    color = Color.parseColor(str);
                } catch (Exception unused) {
                    color = e.Q(str, color);
                }
            }
        }
        cardView.setCardBackgroundColor(ColorStateList.valueOf(color));
        setGradientBorderViaImage(model.f74097h);
        setTitle(model.b);
        List list = model.f74091a;
        if (list != null) {
            Map mapG = p0.g(new Pair(0, pVar.f83698d), new Pair(1, pVar.f83701g));
            Map mapG2 = p0.g(new Pair(0, frameLayout), new Pair(1, frameLayout2));
            Map mapG3 = p0.g(new Pair(0, pVar.o), new Pair(1, pVar.p));
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(constraintLayout, 0, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(constraintLayout2, 0, false);
            int i4 = 0;
            for (Object obj : CollectionsKt.w0(list, 2)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.widget.instamart.item.component.shoppingList.e eVar = (in.swiggy.android.widget.instamart.item.component.shoppingList.e) obj;
                ImageCard imageCard = (ImageCard) mapG.get(Integer.valueOf(i4));
                if (imageCard != null) {
                    FrameLayout frameLayout3 = (FrameLayout) mapG2.get(Integer.valueOf(i4));
                    if (frameLayout3 != null) {
                        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout3, 0, false);
                    }
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard, 0, false);
                    in.swiggy.android.dls.imageloading.e eVar2 = eVar.b;
                    String str2 = eVar2.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar2 = eVar2.b;
                    g gVar = eVar2.f45174c;
                    o6.w(imageCard, gVar, hVar2.b(j4.d(imageCard, gVar, hVar2, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
                }
                DlsTextView dlsTextView = (DlsTextView) mapG3.get(Integer.valueOf(i4));
                if (dlsTextView != null) {
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(dlsTextView, 0, false);
                    dlsTextView.setText(eVar.f74076a);
                    dlsTextView.setHyphenationFrequency(2);
                }
                i4 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public h m342getDataModel() {
        return this.b;
    }
}
