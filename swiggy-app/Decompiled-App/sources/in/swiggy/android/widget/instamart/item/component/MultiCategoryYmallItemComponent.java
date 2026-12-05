package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/MultiCategoryYmallItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/shoppingList/h;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/imageloading/e;", "themeImageData", "", "setThemeImage", "(Lin/swiggy/android/dls/imageloading/e;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "subtitle", "setSubtitle", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/shoppingList/h;", "model", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/shoppingList/h;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryYmallItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.f0 f73817a;
    public in.swiggy.android.widget.instamart.item.component.shoppingList.h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCategoryYmallItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, MultiCategoryYmallItemComponent$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.widget_instamart_item.databinding.f0 f0Var = (in.swiggy.android.widget_instamart_item.databinding.f0) aVarO;
        this.f73817a = f0Var;
        f0Var.b.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 7));
    }

    private final void setSubtitle(String subtitle) {
        DlsTextView dlsTextView = this.f73817a.q;
        if (subtitle == null) {
            subtitle = "";
        }
        dlsTextView.setText(subtitle);
    }

    private final void setThemeImage(in.swiggy.android.dls.imageloading.e themeImageData) {
        if (themeImageData != null) {
            in.swiggy.android.widget_instamart_item.databinding.f0 f0Var = this.f73817a;
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(f0Var.s, 0, false);
            ImageCard imageCard = f0Var.s;
            String str = themeImageData.f45173a;
            in.swiggy.android.dls.imageloading.h hVar = themeImageData.b;
            in.swiggy.android.dls.imageloading.g gVar = themeImageData.f45174c;
            o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str).height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        }
    }

    private final void setTitle(String title) {
        in.swiggy.android.widget_instamart_item.databinding.f0 f0Var = this.f73817a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(f0Var.u, 0, false);
        DlsTextView dlsTextView = f0Var.t;
        if (title == null) {
            title = "";
        }
        dlsTextView.setText(title);
    }

    public void setDataModel(@NotNull in.swiggy.android.widget.instamart.item.component.shoppingList.h model) {
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        model.getClass();
        this.b = model;
        in.swiggy.android.widget_instamart_item.databinding.f0 f0Var = this.f73817a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(f0Var.u, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(f0Var.s, 8, false);
        LinearLayout linearLayout = f0Var.o;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(linearLayout, 8, false);
        LinearLayout linearLayout2 = f0Var.p;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(linearLayout2, 8, false);
        LinearLayout linearLayout3 = f0Var.r;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(linearLayout3, 8, false);
        FrameLayout frameLayout = f0Var.f79090d;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout, 4, false);
        FrameLayout frameLayout2 = f0Var.f79094h;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout2, 4, false);
        FrameLayout frameLayout3 = f0Var.f79098l;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout3, 4, false);
        int i2 = model.f74099j;
        int i3 = model.f74098i;
        CardView cardView = f0Var.b;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = i2;
        layoutParams.width = i3;
        cardView.setLayoutParams(layoutParams);
        int color = getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_ymal_card_default_background);
        in.swiggy.android.widget.instamart.item.component.shoppingList.h hVar2 = this.b;
        if (hVar2 != null && (str = hVar2.f74095f) != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                try {
                    color = Color.parseColor(str);
                } catch (Exception unused) {
                    color = com.facebook.appevents.internal.e.Q(str, color);
                }
            }
        }
        cardView.setCardBackgroundColor(ColorStateList.valueOf(color));
        setThemeImage(model.f74093d);
        setTitle(model.b);
        setSubtitle(model.f74092c);
        List list = model.f74091a;
        if (list != null) {
            Map mapG = kotlin.collections.p0.g(new Pair(0, f0Var.f79089c), new Pair(1, f0Var.f79093g), new Pair(2, f0Var.f79097k));
            Map mapG2 = kotlin.collections.p0.g(new Pair(0, f0Var.f79092f), new Pair(1, f0Var.f79096j), new Pair(2, f0Var.n));
            Map mapG3 = kotlin.collections.p0.g(new Pair(0, frameLayout), new Pair(1, frameLayout2), new Pair(2, frameLayout3));
            Map mapG4 = kotlin.collections.p0.g(new Pair(0, f0Var.v), new Pair(1, f0Var.w), new Pair(2, f0Var.x));
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(linearLayout, 0, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(linearLayout2, 0, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(linearLayout3, 0, false);
            int i4 = 0;
            for (Object obj : CollectionsKt.w0(list, 3)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.widget.instamart.item.component.shoppingList.e eVar = (in.swiggy.android.widget.instamart.item.component.shoppingList.e) obj;
                ImageCard imageCard = (ImageCard) mapG.get(Integer.valueOf(i4));
                if (imageCard != null) {
                    FrameLayout frameLayout4 = (FrameLayout) mapG3.get(Integer.valueOf(i4));
                    if (frameLayout4 != null) {
                        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout4, 0, false);
                    }
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard, 0, false);
                    in.swiggy.android.dls.imageloading.e eVar2 = eVar.b;
                    String str2 = eVar2.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar3 = eVar2.b;
                    in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
                    o6.w(imageCard, gVar, hVar3.b(j4.d(imageCard, gVar, hVar3, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) mapG2.get(Integer.valueOf(i4));
                if (appCompatImageView != null) {
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(appCompatImageView, 0, false);
                    in.swiggy.android.dls.imageloading.e eVar3 = eVar.f74077c;
                    String strB = (eVar3 == null || (hVar = eVar3.b) == null) ? null : hVar.b(appCompatImageView.getLayoutParams().height, appCompatImageView.getLayoutParams().width, eVar3.f45173a);
                    if (strB != null) {
                        eVar.b.f45174c.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.floatingwidget.view.a(19));
                    }
                }
                DlsTextView dlsTextView = (DlsTextView) mapG4.get(Integer.valueOf(i4));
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
    public in.swiggy.android.widget.instamart.item.component.shoppingList.h m327getDataModel() {
        return this.b;
    }
}
