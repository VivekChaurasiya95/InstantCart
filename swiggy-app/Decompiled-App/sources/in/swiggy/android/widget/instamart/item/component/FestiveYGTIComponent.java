package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u000fJ\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010&\u001a\u00020\r2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u001a\u00101\u001a\u00020,8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/FestiveYGTIComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/m;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/m;)V", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/m;", "quantity", "setQuantity", "(I)V", "setUpdatedDataModel", "itemWidth", "setItemWidth", "(Ljava/lang/Integer;)V", "Lin/swiggy/android/dls/imageloading/e;", "backgroundImageData", "setTextContainerPadding", "(Lin/swiggy/android/dls/imageloading/e;)V", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setAddButton", "(Lin/swiggy/android/dls/addbutton/g;)V", "Lkotlin/Function1;", "onItemClick", "setClickListener", "(Lkotlin/jvm/functions/Function1;)V", "", "inStock", "setAvailable", "(Z)V", "Lin/swiggy/android/widget_instamart_item/databinding/f;", "a", "Lin/swiggy/android/widget_instamart_item/databinding/f;", "getBinding", "()Lin/swiggy/android/widget_instamart_item/databinding/f;", CLConstants.CRED_TYPE_BINDING, "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FestiveYGTIComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f73771c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final in.swiggy.android.widget_instamart_item.databinding.f binding;
    public in.swiggy.dls.im.componentkit.items.m b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FestiveYGTIComponent(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, FestiveYGTIComponent$binding$1.b);
        aVarO.getClass();
        this.binding = (in.swiggy.android.widget_instamart_item.databinding.f) aVarO;
    }

    public static int l(int i2, String str) {
        if (str == null || StringsKt.T(str)) {
            return i2;
        }
        if (str.length() <= 7) {
            try {
                return Color.parseColor(str);
            } catch (Exception unused) {
                return i2;
            }
        }
        try {
            return Color.parseColor(defpackage.w.D(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, str.substring(7), kotlin.text.b0.E(2, kotlin.text.b0.D(1, str))));
        } catch (Exception unused2) {
            return i2;
        }
    }

    private final void setAddButton(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        in.swiggy.dls.im.componentkit.items.m mVar = this.b;
        in.swiggy.dls.im.componentkit.items.l lVar = mVar != null ? mVar.b : null;
        in.swiggy.android.widget_instamart_item.databinding.f fVar = this.binding;
        if (lVar != null) {
            fVar.f79078c.E(addButtonDataModel, lVar.f83885e, lVar.f83886f, lVar.f83887g, lVar.f83888h, lVar.f83889i, lVar.f83891k, lVar.f83892l);
        } else {
            fVar.f79078c.setDataModel(addButtonDataModel);
        }
    }

    private final void setAvailable(boolean inStock) {
        in.swiggy.android.widget_instamart_item.databinding.f fVar = this.binding;
        if (inStock) {
            fVar.f79078c.setVisibility(0);
            fVar.f79086k.setAlpha(1.0f);
            fVar.f79085j.setVisibility(8);
        } else {
            fVar.f79078c.setVisibility(8);
            fVar.f79086k.setAlpha(0.5f);
            fVar.f79085j.setVisibility(0);
        }
    }

    private final void setClickListener(Function1<? super FestiveYGTIComponent, Unit> onItemClick) {
        if (onItemClick != null) {
            setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(19, onItemClick, this));
        }
    }

    private final void setItemWidth(Integer itemWidth) {
        ViewGroup.LayoutParams layoutParams;
        if (itemWidth == null || (layoutParams = getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = itemWidth.intValue();
        setLayoutParams(layoutParams);
    }

    private final void setTextContainerPadding(in.swiggy.android.dls.imageloading.e backgroundImageData) {
        int dimensionPixelSize = (backgroundImageData == null || StringsKt.T(backgroundImageData.f45173a)) ? 0 : getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        in.swiggy.android.widget_instamart_item.databinding.f fVar = this.binding;
        LinearLayout linearLayout = fVar.f79086k;
        linearLayout.setPadding(dimensionPixelSize, linearLayout.getPaddingTop(), dimensionPixelSize, fVar.f79086k.getPaddingBottom());
    }

    @NotNull
    public final in.swiggy.android.widget_instamart_item.databinding.f getBinding() {
        return this.binding;
    }

    @NotNull
    public final View getEntryView() {
        View view = this.binding.f79077a;
        view.getClass();
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0251  */
    /* JADX WARN: Code duplicated, block: B:106:0x0268  */
    /* JADX WARN: Code duplicated, block: B:91:0x0230  */
    /* JADX WARN: Code duplicated, block: B:92:0x0233  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:99:0x0249  */
    public final void m(in.swiggy.dls.im.componentkit.items.m mVar, boolean z) {
        int width;
        in.swiggy.dls.im.componentkit.items.l lVar;
        float dimensionPixelSize;
        int width2;
        boolean z2;
        int i2;
        String str;
        String str2;
        String str3;
        Float f2;
        setOnClickListener(null);
        in.swiggy.android.widget_instamart_item.databinding.f fVar = this.binding;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(fVar.f79079d, 8, false);
        SwiggyImageView swiggyImageView = fVar.f79079d;
        swiggyImageView.setImageDrawable(null);
        ImageCard imageCard = fVar.f79081f;
        imageCard.setAlpha(1.0f);
        MaterialCardView materialCardView = fVar.f79083h;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(materialCardView, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(fVar.f79078c, 0, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(fVar.f79085j, 8, false);
        in.swiggy.dls.im.componentkit.items.l lVar2 = mVar.b;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = mVar.f83896a;
        boolean z3 = n0Var.f83923m;
        HashMap map = n0Var.b;
        setItemWidth(lVar2 != null ? lVar2.s : null);
        in.swiggy.android.dls.imageloading.e eVar = lVar2 != null ? lVar2.f83890j : null;
        if (eVar == null) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(swiggyImageView, 8, false);
        } else {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(swiggyImageView, 0, false);
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            String str4 = eVar.f45173a;
            in.swiggy.dls.im.componentkit.items.m mVar2 = this.b;
            if (mVar2 == null || (lVar = mVar2.b) == null) {
                width = mVar2 != null ? mVar2.f83896a.o : swiggyImageView.getWidth();
            } else {
                width = lVar.s.intValue();
            }
            eVar.f45174c.a(hVar.a(str4, -1, width, map), swiggyImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(15));
        }
        setTextContainerPadding(lVar2 != null ? lVar2.f83890j : null);
        in.swiggy.android.dls.imageloading.e eVar2 = n0Var.f83912a;
        if (lVar2 != null) {
            Float f3 = lVar2.n;
            dimensionPixelSize = f3 != null ? f3.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_small);
        }
        CornerRadius cornerRadius = new CornerRadius(Float.valueOf(dimensionPixelSize), Float.valueOf(dimensionPixelSize), Float.valueOf(dimensionPixelSize), Float.valueOf(dimensionPixelSize));
        in.swiggy.android.listingkit.e.L(fVar.f79082g, cornerRadius, 0);
        if (lVar2 != null) {
            in.swiggy.android.listingkit.e.L(imageCard, cornerRadius, l(0, lVar2.f83893m));
        }
        if (lVar2 != null) {
            width2 = lVar2.s.intValue();
        } else {
            in.swiggy.dls.im.componentkit.items.m mVar3 = this.b;
            width2 = mVar3 != null ? mVar3.f83896a.o : imageCard.getWidth();
        }
        eVar2.f45174c.a(eVar2.b.a(eVar2.f45173a, width2, width2, map), imageCard.getImageView(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(15));
        imageCard.setAlpha(z3 ? 1.0f : 0.5f);
        String str5 = n0Var.f83916f;
        String str6 = lVar2 != null ? lVar2.f83882a : null;
        MaterialTextView materialTextView = fVar.f79087l;
        if (str5 == null) {
            str5 = "";
        }
        materialTextView.setText(str5);
        materialTextView.setIncludeFontPadding(true);
        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        androidx.work.impl.utils.a.m(materialTextView, textStyleV2);
        if (materialTextView.getTextSize() / getContext().getResources().getDisplayMetrics().density < 16.0f) {
            materialTextView.getPaint().setSubpixelText(false);
            materialTextView.getPaint().setAntiAlias(true);
            materialTextView.getPaint().setLinearText(true);
        }
        Context context = materialTextView.getContext();
        context.getClass();
        Resources resources = materialTextView.getResources();
        resources.getClass();
        float fD = androidx.work.impl.utils.a.d(textStyleV2, context, resources) - (materialTextView.getPaint().getFontMetricsInt().descent - materialTextView.getPaint().getFontMetricsInt().ascent);
        if (fD < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fD = 0.0f;
        }
        materialTextView.setLineSpacing(fD, 1.0f);
        materialTextView.setTextColor(l(-1, str6));
        String str7 = n0Var.f83920j;
        if (str7 != null) {
            if (StringsKt.T(str7)) {
                i2 = 8;
                z2 = false;
            } else {
                MaterialTextView materialTextView2 = fVar.f79084i;
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(materialCardView, 0, false);
                materialTextView2.setText(str7);
                float fFloatValue = (lVar2 == null || (f2 = lVar2.r) == null) ? 0.0f : f2.floatValue();
                int iL = l(0, lVar2 != null ? lVar2.p : null);
                int iL2 = l(-1, lVar2 != null ? lVar2.f83882a : null);
                int iL3 = l(iL2, lVar2 != null ? lVar2.o : null);
                int iL4 = l(iL2, lVar2 != null ? lVar2.q : null);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp);
                float f4 = fFloatValue * materialCardView.getResources().getDisplayMetrics().density;
                float[] fArr = {f4, f4, f4, f4, f4, f4, f4, f4};
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setColor(iL);
                gradientDrawable.setStroke(dimensionPixelSize2, iL4);
                materialCardView.setBackground(gradientDrawable);
                materialCardView.setClipToOutline(true);
                materialTextView2.setTextColor(iL3);
            }
            str = n0Var.f83922l;
            if (lVar2 != null) {
                str2 = lVar2.b;
            } else {
                str2 = null;
            }
            MaterialTextView materialTextView3 = fVar.f79080e;
            if (str == null) {
                str = "";
            }
            materialTextView3.setText(str);
            materialTextView3.setTextColor(l(-1, str2));
            String str8 = n0Var.f83921k;
            if (lVar2 != null) {
                str3 = lVar2.f83883c;
            } else {
                str3 = null;
            }
            MaterialTextView materialTextView4 = fVar.b;
            materialTextView4.setText(str8 != null ? str8 : "");
            materialTextView4.setPaintFlags(materialTextView4.getPaintFlags() | 16);
            materialTextView4.setTextColor(l(-1, str3));
            if (!z) {
                setAddButton(n0Var.r);
            }
            setClickListener(n0Var.s);
            setAvailable(z3);
        }
        z2 = false;
        i2 = 8;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(materialCardView, i2, z2);
        str = n0Var.f83922l;
        if (lVar2 != null) {
            str2 = lVar2.b;
        } else {
            str2 = null;
        }
        MaterialTextView materialTextView5 = fVar.f79080e;
        if (str == null) {
            str = "";
        }
        materialTextView5.setText(str);
        materialTextView5.setTextColor(l(-1, str2));
        String str9 = n0Var.f83921k;
        if (lVar2 != null) {
            str3 = lVar2.f83883c;
        } else {
            str3 = null;
        }
        MaterialTextView materialTextView6 = fVar.b;
        materialTextView6.setText(str9 != null ? str9 : "");
        materialTextView6.setPaintFlags(materialTextView6.getPaintFlags() | 16);
        materialTextView6.setTextColor(l(-1, str3));
        if (!z) {
            setAddButton(n0Var.r);
        }
        setClickListener(n0Var.s);
        setAvailable(z3);
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.m model) {
        model.getClass();
        this.b = model;
        m(model, false);
    }

    public final void setQuantity(int quantity) {
        this.binding.f79078c.B(quantity);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.m model) {
        if (model != null) {
            this.b = model;
            m(model, true);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.m m318getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FestiveYGTIComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FestiveYGTIComponent(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FestiveYGTIComponent(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
