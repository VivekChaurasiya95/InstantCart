package in.swiggy.android.widget.instamart.item.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/CategoryItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/g;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", EntityTileTextContainer.TITLE, "", "setTitle", "(Ljava/lang/String;)V", "count", "setCount", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/g;", "model", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/g;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f73763c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.e f73764a;
    public g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, CategoryItemComponent$binding$1.b);
        aVarO.getClass();
        this.f73764a = (in.swiggy.android.widget_instamart_item.databinding.e) aVarO;
    }

    @SuppressLint({"SetTextI18n"})
    private final void setCount(String count) {
        in.swiggy.android.widget_instamart_item.databinding.e eVar = this.f73764a;
        eVar.f79067l.setText(String.valueOf(count));
        eVar.o.setText(String.valueOf(count));
    }

    private final void setTitle(String title) {
        in.swiggy.android.widget_instamart_item.databinding.e eVar = this.f73764a;
        eVar.p.setText(title != null ? title : "");
        DlsTextView dlsTextView = eVar.q;
        if (title == null) {
            title = "";
        }
        dlsTextView.setText(title);
    }

    public final void l() {
        in.swiggy.android.widget_instamart_item.databinding.e eVar = this.f73764a;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(eVar.f79066k, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(eVar.f79065j, 0, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(eVar.f79060e, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(eVar.f79068m, 0, false);
        ViewGroup.LayoutParams layoutParams = eVar.r.getLayoutParams();
        androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar2 != null) {
            eVar2.f9447c = 0.666f;
        }
        ViewGroup.LayoutParams layoutParams2 = eVar.b.getLayoutParams();
        androidx.constraintlayout.widget.e eVar3 = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
        if (eVar3 != null) {
            eVar3.f9446a = (int) getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp);
        }
    }

    public void setDataModel(@NotNull final g model) {
        model.getClass();
        this.b = model;
        in.swiggy.android.widget_instamart_item.databinding.e eVar = this.f73764a;
        CardContainer cardContainer = eVar.f79065j;
        Guideline guideline = eVar.b;
        Guideline guideline2 = eVar.r;
        ImageCard imageCard = eVar.f79059d;
        CardContainer cardContainer2 = eVar.f79068m;
        ImageCard imageCard2 = eVar.f79060e;
        final int i2 = 0;
        cardContainer.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.widget.instamart.item.component.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                g gVar = model;
                switch (i3) {
                    case 0:
                        int i4 = CategoryItemComponent.f73763c;
                        gVar.f73954d.invoke();
                        break;
                    default:
                        int i5 = CategoryItemComponent.f73763c;
                        gVar.f73954d.invoke();
                        break;
                }
            }
        });
        CardContainer cardContainer3 = eVar.f79066k;
        final int i3 = 1;
        cardContainer3.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.widget.instamart.item.component.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                g gVar = model;
                switch (i4) {
                    case 0:
                        int i5 = CategoryItemComponent.f73763c;
                        gVar.f73954d.invoke();
                        break;
                    default:
                        int i6 = CategoryItemComponent.f73763c;
                        gVar.f73954d.invoke();
                        break;
                }
            }
        });
        setTitle(model.b);
        setCount(model.f73953c);
        CardContainer cardContainer4 = eVar.f79065j;
        cardContainer4.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_SECONDARY, 4.0f), in.swiggy.android.dls.cardcontainer.f.f44051l, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        ArrayList arrayList = model.f73952a;
        g gVar = this.b;
        boolean z = (gVar != null ? gVar.f73955e : null) == YGTIViewTypes.VIEW_TYPE_YGTI_V5;
        boolean zE = Intrinsics.e(gVar != null ? gVar.f73953c : null, "0");
        if (z) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer4, 8, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer3, 0, false);
            CardContainer cardContainer5 = eVar.n;
            if (zE) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer5, 8, false);
            } else {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer5, 0, false);
            }
        } else if (arrayList.size() >= 3) {
            if (zE) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer3, 8, false);
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer4, 0, false);
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer2, 8, false);
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard, 0, false);
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard2, 0, false);
                ViewGroup.LayoutParams layoutParams = guideline2.getLayoutParams();
                androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                if (eVar2 != null) {
                    eVar2.f9447c = 0.666f;
                }
                ViewGroup.LayoutParams layoutParams2 = guideline.getLayoutParams();
                androidx.constraintlayout.widget.e eVar3 = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
                if (eVar3 != null) {
                    eVar3.f9446a = (int) getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp);
                }
            } else {
                l();
            }
        } else if (arrayList.size() != 2) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer3, 8, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer4, 0, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard, 8, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard2, 8, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer2, 8, false);
            ViewGroup.LayoutParams layoutParams3 = guideline2.getLayoutParams();
            androidx.constraintlayout.widget.e eVar4 = layoutParams3 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams3 : null;
            if (eVar4 != null) {
                eVar4.f9447c = 1.0f;
            }
        } else if (zE) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer3, 8, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer4, 0, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageCard2, 8, false);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cardContainer2, 8, false);
            ViewGroup.LayoutParams layoutParams4 = guideline2.getLayoutParams();
            androidx.constraintlayout.widget.e eVar5 = layoutParams4 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams4 : null;
            if (eVar5 != null) {
                eVar5.f9447c = 0.5f;
            }
            ViewGroup.LayoutParams layoutParams5 = guideline.getLayoutParams();
            androidx.constraintlayout.widget.e eVar6 = layoutParams5 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams5 : null;
            if (eVar6 != null) {
                eVar6.f9446a = (int) getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_72dp);
            }
        } else {
            l();
        }
        if (!z) {
            Map mapG = kotlin.collections.p0.g(new Pair(0, eVar.f79058c), new Pair(1, imageCard), new Pair(2, imageCard2));
            int i4 = 0;
            for (Object obj : CollectionsKt.w0(arrayList, 3)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.dls.imageloading.e eVar7 = (in.swiggy.android.dls.imageloading.e) obj;
                ImageCard imageCard3 = (ImageCard) mapG.get(Integer.valueOf(i4));
                if (imageCard3 != null) {
                    String str = eVar7.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar = eVar7.b;
                    in.swiggy.android.dls.imageloading.g gVar2 = eVar7.f45174c;
                    o6.w(imageCard3, gVar2, hVar.b(j4.d(imageCard3, gVar2, hVar, str).height, imageCard3.getLayoutParams().width, str), imageCard3.getImageView$lib_release());
                }
                i4 = i5;
            }
            return;
        }
        Map mapG2 = kotlin.collections.p0.g(new Pair(0, eVar.f79061f), new Pair(1, eVar.f79062g), new Pair(2, eVar.f79063h), new Pair(3, eVar.f79064i));
        List listW0 = CollectionsKt.w0(arrayList, 4);
        int i6 = 0;
        for (Object obj2 : listW0) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.dls.imageloading.e eVar8 = (in.swiggy.android.dls.imageloading.e) obj2;
            ShapeableImageView shapeableImageView = (ShapeableImageView) mapG2.get(Integer.valueOf(i6));
            if (shapeableImageView != null) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(shapeableImageView, 0, false);
                eVar8.f45174c.a(eVar8.b.b(shapeableImageView.getLayoutParams().height, shapeableImageView.getLayoutParams().width, eVar8.f45173a), shapeableImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(14));
            }
            i6 = i7;
        }
        for (int size = listW0.size(); size < 4; size++) {
            ShapeableImageView shapeableImageView2 = (ShapeableImageView) mapG2.get(Integer.valueOf(size));
            if (shapeableImageView2 != null) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(shapeableImageView2, 8, false);
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public g m316getDataModel() {
        return this.b;
    }
}
