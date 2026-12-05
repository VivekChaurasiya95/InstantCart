package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.PassPrice;
import in.swiggy.dls.im.componentkit.items.Position;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\u0012J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u0019\u0010$\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u0012J\u0019\u0010,\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b,\u0010)R\u001d\u00102\u001a\u0004\u0018\u00010-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00105\u001a\u0004\u0018\u00010-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101¨\u00066"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenItemV4LiteComponent;", "Lin/swiggy/android/widget/instamart/item/component/BaseItemV4Component;", "Lin/swiggy/android/widget_instamart_item/databinding/t;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "quantity", "", "setQuantity", "(I)V", "", "isSuperSaver", "setBestValueTag", "(Z)V", "", "Lin/swiggy/dls/im/componentkit/items/o;", "flipTextData", "setDiscount", "(Ljava/util/List;)V", "Lin/swiggy/dls/im/componentkit/items/n0;", "model", "setUpdatedDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setAddButton", "(Lin/swiggy/android/dls/addbutton/g;)V", "accessibilityEnabled", "setAccessibilityGoToCartView", "setCustomiseCta", "Lin/swiggy/dls/im/componentkit/items/w;", "setPassPrice", "(Lin/swiggy/dls/im/componentkit/items/w;)V", "Lin/swiggy/dls/im/componentkit/items/a0;", "maxSaverPriceDataModel", "setPriceOffers", "(Lin/swiggy/dls/im/componentkit/items/a0;)V", "inStock", "setAvailable", "setMaxSaverTag", "Landroid/graphics/drawable/Drawable;", "w", "Lkotlin/Lazy;", "getInStockTileBg", "()Landroid/graphics/drawable/Drawable;", "inStockTileBg", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "getOosTileBg", "oosTileBg", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenItemV4LiteComponent extends BaseItemV4Component<in.swiggy.android.widget_instamart_item.databinding.t> implements in.swiggy.dls.im.componentkit.items.b0 {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy inStockTileBg;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy oosTileBg;
    public boolean y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4LiteComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.inStockTileBg = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 14));
        this.oosTileBg = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 15));
    }

    private final void setAccessibilityGoToCartView(boolean accessibilityEnabled) {
        if (accessibilityEnabled) {
            AddItemButtonV2 addItemButtonV2 = getBinding().f79215d;
            in.swiggy.android.widget.instamart.item.kit.marker.c.B(addItemButtonV2, addItemButtonV2.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_goto_cart_cta_text), addItemButtonV2.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_button), addItemButtonV2.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_cart), 92);
        }
    }

    private final void setAddButton(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        if (n0VarM315getDataModel == null || !n0VarM315getDataModel.f83923m) {
            getBinding().f79215d.setVisibility(8);
            return;
        }
        AddItemButtonV2 addItemButtonV2 = getBinding().f79215d;
        addItemButtonV2.setVisibility(0);
        addItemButtonV2.setDataModel(addButtonDataModel);
    }

    private final void setAvailable(boolean inStock) {
        in.swiggy.android.widget_instamart_item.databinding.t binding = getBinding();
        if (inStock) {
            binding.f79223l.setAlpha(1.0f);
            binding.f79221j.setAlpha(1.0f);
            binding.s.setAlpha(1.0f);
            binding.b.setAlpha(1.0f);
            binding.f79214c.setAlpha(1.0f);
            binding.p.setAlpha(1.0f);
            binding.q.setAlpha(1.0f);
            binding.r.setAlpha(1.0f);
            binding.o.setAlpha(1.0f);
            binding.f79219h.setAlpha(1.0f);
            binding.n.setBackground(getInStockTileBg());
            return;
        }
        binding.f79223l.setAlpha(0.5f);
        binding.f79221j.setAlpha(0.5f);
        binding.s.setAlpha(0.5f);
        binding.b.setAlpha(0.5f);
        binding.f79214c.setAlpha(0.5f);
        binding.p.setAlpha(0.5f);
        binding.q.setAlpha(0.5f);
        binding.r.setAlpha(0.5f);
        binding.o.setAlpha(0.5f);
        binding.f79219h.setAlpha(0.5f);
        binding.n.setBackground(getOosTileBg());
    }

    private final void setCustomiseCta(in.swiggy.dls.im.componentkit.items.n0 model) {
        String str = model.C;
        boolean z = (str == null || StringsKt.T(str) || model.D == null) ? false : true;
        this.y = z;
        if (z) {
            getBinding().f79218g.setText(model.C);
            getBinding().f79219h.setOnClickListener(new e(model, 1));
        } else {
            getBinding().f79219h.setOnClickListener(null);
        }
        K();
    }

    private final void setMaxSaverTag(in.swiggy.dls.im.componentkit.items.a0 model) {
        if (model == null) {
            getBinding().p.setVisibility(8);
            return;
        }
        MaxSaverPriceV2 maxSaverPriceV2 = getBinding().p;
        maxSaverPriceV2.setVisibility(0);
        maxSaverPriceV2.setDataModel(model);
        b(model.f83752d);
    }

    private final void setPassPrice(in.swiggy.dls.im.componentkit.items.w model) {
        boolean z = (model != null ? model.f84182a.intValue() : 0) > 0;
        getBinding().q.setVisibility(z ? 0 : 8);
        if (!z || model == null) {
            I();
            return;
        }
        getBinding().q.setDataModel(in.swiggy.android.widget.multisizemxn.item.n.P(model));
        DlsTextView dlsTextView = getBinding().s;
        dlsTextView.getPaint().setStrikeThruText(true);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
    }

    private final void setPriceOffers(in.swiggy.dls.im.componentkit.items.a0 maxSaverPriceDataModel) {
        setMaxSaverTag(maxSaverPriceDataModel);
        if (maxSaverPriceDataModel != null) {
            if (maxSaverPriceDataModel.f83756h) {
                final int i2 = 0;
                getToolTipTargets().add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.INSTARUSH, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.a0
                    public final /* synthetic */ OpenItemV4LiteComponent b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = i2;
                        OpenItemV4LiteComponent openItemV4LiteComponent = this.b;
                        switch (i3) {
                            case 0:
                                int i4 = OpenItemV4LiteComponent.A;
                                break;
                            default:
                                int i5 = OpenItemV4LiteComponent.A;
                                break;
                        }
                        return openItemV4LiteComponent.getBinding().p;
                    }
                }));
            } else {
                final int i3 = 1;
                getToolTipTargets().add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MAXSAVERR, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.a0
                    public final /* synthetic */ OpenItemV4LiteComponent b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        OpenItemV4LiteComponent openItemV4LiteComponent = this.b;
                        switch (i4) {
                            case 0:
                                int i5 = OpenItemV4LiteComponent.A;
                                break;
                            default:
                                int i6 = OpenItemV4LiteComponent.A;
                                break;
                        }
                        return openItemV4LiteComponent.getBinding().p;
                    }
                }));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:126:0x0256  */
    /* JADX WARN: Code duplicated, block: B:128:0x025c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0267  */
    /* JADX WARN: Code duplicated, block: B:135:0x0270  */
    /* JADX WARN: Code duplicated, block: B:136:0x0275  */
    /* JADX WARN: Code duplicated, block: B:139:0x027c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0284  */
    /* JADX WARN: Code duplicated, block: B:145:0x02af  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:14:0x005a  */
    /* JADX WARN: Code duplicated, block: B:150:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:157:0x0322  */
    /* JADX WARN: Code duplicated, block: B:158:0x0334  */
    /* JADX WARN: Code duplicated, block: B:164:0x0354  */
    /* JADX WARN: Code duplicated, block: B:167:0x035f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0362  */
    /* JADX WARN: Code duplicated, block: B:171:0x0370  */
    /* JADX WARN: Code duplicated, block: B:88:0x0195  */
    /* JADX WARN: Code duplicated, block: B:89:0x0198  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a4  */
    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void G(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        in.swiggy.dls.im.componentkit.items.b1 b1VarA;
        TextStyleV2 textStyleV2;
        String str;
        in.swiggy.dls.im.componentkit.items.b1 b1Var;
        in.swiggy.dls.im.componentkit.items.a aVar;
        in.swiggy.android.dls.imageloading.e eVar;
        TextStyleV2 textStyleV3;
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel;
        Function1 function1;
        String strB0;
        LinearLayout linearLayout;
        DlsTextView dlsTextView;
        TextStyleV2 textStyleV4;
        TextColor textColor;
        String str2;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.dls.imageloading.g gVar;
        AppCompatImageView appCompatImageView;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i2;
        String strB;
        CharSequence text;
        String string;
        in.swiggy.dls.im.componentkit.items.b1 b1Var2;
        in.swiggy.android.widget_instamart_item.databinding.t binding = getBinding();
        binding.t.o();
        binding.f79215d.setVisibility(8);
        getToolTipTargets().clear();
        Function0 function0 = n0Var.y;
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n0Var.N;
        in.swiggy.dls.im.componentkit.items.w wVar = n0Var.j0;
        in.swiggy.dls.im.componentkit.items.e eVar2 = function0 != null ? (in.swiggy.dls.im.componentkit.items.e) function0.invoke() : null;
        getBinding().t.setDataModel(n0Var);
        setAddButton(n0Var.r);
        setDiscount(n0Var.W);
        if (wVar == null || wVar.f84182a.intValue() <= 0) {
            if (eVar2 != null) {
                b1VarA = eVar2.f83805c;
            } else {
                b1VarA = null;
            }
        } else if (eVar2 == null || (b1Var2 = eVar2.f83805c) == null) {
            b1VarA = null;
        } else {
            b1VarA = in.swiggy.dls.im.componentkit.items.b1.a(b1Var2, Position.BOTTOM);
        }
        String str3 = n0Var.f83921k;
        Position position = b1VarA != null ? b1VarA.f83765c : null;
        int i3 = position == null ? -1 : b0.f73891a[position.ordinal()];
        if (i3 == 1) {
            getBinding().b.setVisibility(8);
            getBinding().f79214c.setVisibility(0);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    getBinding().b.setVisibility(8);
                    getBinding().f79214c.setVisibility(8);
                } else {
                    getBinding().b.setVisibility(8);
                    getBinding().f79214c.setVisibility(0);
                }
                DlsTextView dlsTextView2 = getBinding().s;
                String str4 = n0Var.f83922l;
                if (eVar2 != null) {
                    textStyleV2 = eVar2.b;
                } else {
                    textStyleV2 = null;
                }
                in.swiggy.android.instamart.utils.b.h(dlsTextView2, str4, textStyleV2, null);
                setCustomiseCta(n0Var);
                if (wVar != null) {
                    str = wVar.f84187g;
                } else {
                    str = null;
                }
                if (str == null && !StringsKt.T(str)) {
                    H(str, eVar2 != null ? eVar2.f83813k : null);
                } else if (a0Var == null && a0Var.f83752d && a0Var != null && (!a0Var.f83756h)) {
                    H(a0Var != null ? a0Var.f83759k : null, eVar2 != null ? eVar2.f83814l : null);
                } else {
                    String str5 = n0Var.a0;
                    if (eVar2 != null) {
                        b1Var = eVar2.f83813k;
                    } else {
                        b1Var = null;
                    }
                    H(str5, b1Var);
                }
                setPassPrice(wVar);
                setPriceOffers(a0Var);
                aVar = n0Var.L;
                eVar = n0Var.f83912a;
                if (aVar != null) {
                    List list = aVar.f83743a;
                    String string2 = getBinding().f79213a.getContext().getResources().getString(in.swiggy.android.widget_instamart_item.g.leading_and_trailing_space, getBinding().f79213a.getContext().getResources().getString(in.swiggy.dls.componentkit.l.dot_text));
                    string2.getClass();
                    strB0 = CollectionsKt.b0(list, string2, null, null, null, 62);
                    linearLayout = getBinding().f79223l;
                    getBinding().f79224m.setVisibility(0);
                    dlsTextView = getBinding().f79222k;
                    textStyleV4 = aVar.f83745d;
                    textColor = aVar.b;
                    if (strB0.length() != 0 && textStyleV4 != null) {
                        if (dlsTextView.getVisibility() != 0) {
                            dlsTextView.setVisibility(0);
                        }
                        text = dlsTextView.getText();
                        if (text != null) {
                            string = text.toString();
                        } else {
                            string = null;
                        }
                        if (!Intrinsics.e(string, strB0)) {
                            dlsTextView.setText(strB0);
                        }
                        dlsTextView.setTextStyleV2(textStyleV4);
                        if (textColor != null) {
                            dlsTextView.setTextColor(textColor);
                        }
                    } else if (dlsTextView.getVisibility() == 0) {
                        dlsTextView.setVisibility(8);
                    }
                    str2 = aVar.f83749h;
                    hVar = eVar.b;
                    gVar = eVar.f45174c;
                    appCompatImageView = getBinding().f79216e;
                    dimensionPixelSize = linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
                    dimensionPixelSize2 = linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
                    if (StringsKt.T(str2)) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    appCompatImageView.setVisibility(i2);
                    if (!StringsKt.T(str2)) {
                        strB = hVar.b(dimensionPixelSize, dimensionPixelSize2, StringsKt.u0(str2).toString());
                        if (StringsKt.T(strB)) {
                            appCompatImageView.setVisibility(8);
                        } else {
                            gVar.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(21));
                        }
                    }
                    if (aVar.f83747f) {
                        linearLayout.setBackgroundResource(aVar.f83746e);
                        linearLayout.setBackgroundTintList(ColorStateList.valueOf(aVar.f83748g));
                        int dimensionPixelSize3 = linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
                        linearLayout.setPadding(dimensionPixelSize3, linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp), dimensionPixelSize3, linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp));
                        linearLayout.setMinimumHeight(linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp));
                        linearLayout.setGravity(16);
                    } else {
                        linearLayout.setBackground(null);
                        linearLayout.setPadding(0, linearLayout.getPaddingTop(), 0, linearLayout.getPaddingBottom());
                        linearLayout.setMinimumHeight(0);
                    }
                } else {
                    getBinding().f79224m.setVisibility(8);
                }
                setAvailable(n0Var.f83923m);
                setBestValueTag(n0Var.Z);
                String str6 = n0Var.h0;
                in.swiggy.dls.im.componentkit.items.x0 x0Var = n0Var.f83917g;
                boolean z2 = x0Var == null && x0Var.f84198e;
                DlsTextView dlsTextView3 = getBinding().o;
                if (eVar2 != null) {
                    textStyleV3 = eVar2.f83815m;
                } else {
                    textStyleV3 = null;
                }
                in.swiggy.android.instamart.utils.b.h(dlsTextView3, str6, textStyleV3, null);
                getBinding().f79220i.setVisibility(z2 ? 0 : 8);
                getToolTipTargets().addAll(getBinding().t.getTooltipTargets());
                n0VarM315getDataModel = m315getDataModel();
                if (n0VarM315getDataModel != null && (function1 = n0VarM315getDataModel.u) != null) {
                    function1.invoke(getToolTipTargets());
                }
                setAccessibilityGoToCartView(n0Var.R);
            }
            getBinding().b.setVisibility(0);
            getBinding().f79214c.setVisibility(8);
        }
        if (getBinding().b.getVisibility() == 0) {
            DlsStrikethroughTextView dlsStrikethroughTextView = getBinding().b;
            TextStyleV2 textStyleV5 = b1VarA.f83764a;
            TextColor textColor2 = b1VarA.b;
            if (str3 != null && str3.length() != 0 && textStyleV5 != null) {
                if (dlsStrikethroughTextView.getVisibility() != 0) {
                    dlsStrikethroughTextView.setVisibility(0);
                }
                CharSequence text2 = dlsStrikethroughTextView.getText();
                if (!Intrinsics.e(text2 != null ? text2.toString() : null, str3)) {
                    dlsStrikethroughTextView.setText(str3);
                }
                dlsStrikethroughTextView.setTextStyleV2(textStyleV5);
                if (textColor2 != null) {
                    dlsStrikethroughTextView.setTextColor(textColor2);
                }
            } else if (dlsStrikethroughTextView.getVisibility() == 0) {
                dlsStrikethroughTextView.setVisibility(8);
            }
        } else if (getBinding().f79214c.getVisibility() == 0) {
            DlsStrikethroughTextView dlsStrikethroughTextView2 = getBinding().f79214c;
            TextStyleV2 textStyleV6 = b1VarA.f83764a;
            TextColor textColor3 = b1VarA.b;
            if (str3 != null && str3.length() != 0 && textStyleV6 != null) {
                if (dlsStrikethroughTextView2.getVisibility() != 0) {
                    dlsStrikethroughTextView2.setVisibility(0);
                }
                CharSequence text3 = dlsStrikethroughTextView2.getText();
                if (!Intrinsics.e(text3 != null ? text3.toString() : null, str3)) {
                    dlsStrikethroughTextView2.setText(str3);
                }
                dlsStrikethroughTextView2.setTextStyleV2(textStyleV6);
                if (textColor3 != null) {
                    dlsStrikethroughTextView2.setTextColor(textColor3);
                }
            } else if (dlsStrikethroughTextView2.getVisibility() == 0) {
                dlsStrikethroughTextView2.setVisibility(8);
            }
        }
        DlsTextView dlsTextView4 = getBinding().s;
        String str7 = n0Var.f83922l;
        if (eVar2 != null) {
            textStyleV2 = eVar2.b;
        } else {
            textStyleV2 = null;
        }
        in.swiggy.android.instamart.utils.b.h(dlsTextView4, str7, textStyleV2, null);
        setCustomiseCta(n0Var);
        if (wVar != null) {
            str = wVar.f84187g;
        } else {
            str = null;
        }
        if (str == null) {
            if (a0Var == null) {
                String str8 = n0Var.a0;
                if (eVar2 != null) {
                    b1Var = eVar2.f83813k;
                } else {
                    b1Var = null;
                }
                H(str8, b1Var);
            } else {
                String str9 = n0Var.a0;
                if (eVar2 != null) {
                    b1Var = eVar2.f83813k;
                } else {
                    b1Var = null;
                }
                H(str9, b1Var);
            }
        } else if (a0Var == null) {
            String str10 = n0Var.a0;
            if (eVar2 != null) {
                b1Var = eVar2.f83813k;
            } else {
                b1Var = null;
            }
            H(str10, b1Var);
        } else {
            String str11 = n0Var.a0;
            if (eVar2 != null) {
                b1Var = eVar2.f83813k;
            } else {
                b1Var = null;
            }
            H(str11, b1Var);
        }
        setPassPrice(wVar);
        setPriceOffers(a0Var);
        aVar = n0Var.L;
        eVar = n0Var.f83912a;
        if (aVar != null) {
            List list2 = aVar.f83743a;
            String string3 = getBinding().f79213a.getContext().getResources().getString(in.swiggy.android.widget_instamart_item.g.leading_and_trailing_space, getBinding().f79213a.getContext().getResources().getString(in.swiggy.dls.componentkit.l.dot_text));
            string3.getClass();
            strB0 = CollectionsKt.b0(list2, string3, null, null, null, 62);
            linearLayout = getBinding().f79223l;
            getBinding().f79224m.setVisibility(0);
            dlsTextView = getBinding().f79222k;
            textStyleV4 = aVar.f83745d;
            textColor = aVar.b;
            if (strB0.length() != 0) {
                if (dlsTextView.getVisibility() != 0) {
                    dlsTextView.setVisibility(0);
                }
                text = dlsTextView.getText();
                if (text != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.e(string, strB0)) {
                    dlsTextView.setText(strB0);
                }
                dlsTextView.setTextStyleV2(textStyleV4);
                if (textColor != null) {
                    dlsTextView.setTextColor(textColor);
                }
            } else if (dlsTextView.getVisibility() == 0) {
                dlsTextView.setVisibility(8);
            }
            str2 = aVar.f83749h;
            hVar = eVar.b;
            gVar = eVar.f45174c;
            appCompatImageView = getBinding().f79216e;
            dimensionPixelSize = linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
            dimensionPixelSize2 = linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
            if (StringsKt.T(str2)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            appCompatImageView.setVisibility(i2);
            if (!StringsKt.T(str2)) {
                strB = hVar.b(dimensionPixelSize, dimensionPixelSize2, StringsKt.u0(str2).toString());
                if (StringsKt.T(strB)) {
                    appCompatImageView.setVisibility(8);
                } else {
                    gVar.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(21));
                }
            }
            if (aVar.f83747f) {
                linearLayout.setBackgroundResource(aVar.f83746e);
                linearLayout.setBackgroundTintList(ColorStateList.valueOf(aVar.f83748g));
                int dimensionPixelSize4 = linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
                linearLayout.setPadding(dimensionPixelSize4, linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp), dimensionPixelSize4, linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp));
                linearLayout.setMinimumHeight(linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp));
                linearLayout.setGravity(16);
            } else {
                linearLayout.setBackground(null);
                linearLayout.setPadding(0, linearLayout.getPaddingTop(), 0, linearLayout.getPaddingBottom());
                linearLayout.setMinimumHeight(0);
            }
        } else {
            getBinding().f79224m.setVisibility(8);
        }
        setAvailable(n0Var.f83923m);
        setBestValueTag(n0Var.Z);
        String str12 = n0Var.h0;
        in.swiggy.dls.im.componentkit.items.x0 x0Var2 = n0Var.f83917g;
        if (x0Var2 == null) {
        }
        DlsTextView dlsTextView5 = getBinding().o;
        if (eVar2 != null) {
            textStyleV3 = eVar2.f83815m;
        } else {
            textStyleV3 = null;
        }
        in.swiggy.android.instamart.utils.b.h(dlsTextView5, str12, textStyleV3, null);
        getBinding().f79220i.setVisibility(z2 ? 0 : 8);
        getToolTipTargets().addAll(getBinding().t.getTooltipTargets());
        n0VarM315getDataModel = m315getDataModel();
        if (n0VarM315getDataModel != null) {
            function1.invoke(getToolTipTargets());
        }
        setAccessibilityGoToCartView(n0Var.R);
    }

    public final void H(String str, in.swiggy.dls.im.componentkit.items.b1 b1Var) {
        DlsTextView dlsTextView = getBinding().r;
        String string = getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, str);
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
            getBinding().r.setAlpha(b1Var.f83766d);
        }
    }

    public final void I() {
        in.swiggy.dls.im.componentkit.items.w wVar;
        DlsTextView dlsTextView = getBinding().s;
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        if (((n0VarM315getDataModel == null || (wVar = n0VarM315getDataModel.j0) == null) ? 0 : wVar.f84182a.intValue()) <= 0) {
            dlsTextView.getPaint().setStrikeThruText(false);
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
    }

    public final void K() {
        getBinding().f79219h.setVisibility((!this.y || this.z <= 0) ? 8 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:43:0x008b  */
    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        String str;
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        b1Var = null;
        in.swiggy.dls.im.componentkit.items.b1 b1Var = null;
        if (n0VarM315getDataModel == null || (a0Var = n0VarM315getDataModel.N) == null) {
            setDiscount(n0VarM315getDataModel != null ? n0VarM315getDataModel.W : null);
            I();
            return;
        }
        getBinding().p.setDataModel(in.swiggy.dls.im.componentkit.items.a0.a(a0Var, z, false, null, 2039));
        if (a0Var.f83756h) {
            return;
        }
        Function0 function0 = n0VarM315getDataModel.y;
        in.swiggy.dls.im.componentkit.items.e eVar = function0 != null ? (in.swiggy.dls.im.componentkit.items.e) function0.invoke() : null;
        in.swiggy.dls.im.componentkit.items.w wVar = n0VarM315getDataModel.j0;
        String str2 = wVar != null ? wVar.f84187g : null;
        if (!z) {
            setDiscount(n0VarM315getDataModel.W);
            I();
            if (str2 == null) {
                str2 = n0VarM315getDataModel.a0;
            } else {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = n0VarM315getDataModel.a0;
                }
            }
            H(str2, eVar != null ? eVar.f83813k : null);
            return;
        }
        setDiscount(a0Var.f83758j);
        DlsTextView dlsTextView = getBinding().s;
        dlsTextView.getPaint().setStrikeThruText(true);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        if (str2 == null) {
            str = a0Var.f83759k;
        } else {
            str = !StringsKt.T(str2) ? str2 : null;
            if (str == null) {
                str = a0Var.f83759k;
            }
        }
        if (str2 == null || StringsKt.T(str2)) {
            if (eVar != null) {
                b1Var = eVar.f83814l;
            }
        } else if (eVar != null) {
            b1Var = eVar.f83813k;
        }
        H(str, b1Var);
    }

    public final Drawable getInStockTileBg() {
        return (Drawable) this.inStockTileBg.getF87262a();
    }

    public final Drawable getOosTileBg() {
        return (Drawable) this.oosTileBg.getF87262a();
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final androidx.viewbinding.a r() {
        View viewU;
        View.inflate(getContext(), in.swiggy.android.widget_instamart_item.f.im_ck_open_item_v4_lite, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.actual_price_v2;
            DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsStrikethroughTextView2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
                if (addItemButtonV2 != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.attrTagIcon;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                    if (appCompatImageView != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.best_value_tag;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                        if (dlsTextView != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.customise_cta;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                            if (dlsTextView2 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.customise_cta_chevron;
                                if (((DlsIcon) com.facebook.appevents.c.u(this, i2)) != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.customise_cta_container;
                                    LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                    if (linearLayout != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.extra_bottom_outer_spacing;
                                        Space space = (Space) com.facebook.appevents.c.u(this, i2);
                                        if (space != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.flip_container;
                                            OfferFlippingView offerFlippingView = (OfferFlippingView) com.facebook.appevents.c.u(this, i2);
                                            if (offerFlippingView != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.item_attribute_text;
                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                if (dlsTextView3 != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.item_attributes;
                                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                                    if (linearLayout2 != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.item_attributes_container;
                                                        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i2);
                                                        if (frameLayout != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.item_bg))) != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.left_in_stock_text;
                                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                            if (dlsTextView4 != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag;
                                                                MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) com.facebook.appevents.c.u(this, i2);
                                                                if (maxSaverPriceV2 != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag_bottom_spacer;
                                                                    if (((Space) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.pass_price_tag;
                                                                        PassPrice passPrice = (PassPrice) com.facebook.appevents.c.u(this, i2);
                                                                        if (passPrice != null) {
                                                                            i2 = in.swiggy.android.widget_instamart_item.e.pass_price_tag_bottom_spacer;
                                                                            if (((Space) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                i2 = in.swiggy.android.widget_instamart_item.e.ppu;
                                                                                DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                if (dlsTextView5 != null) {
                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.price_details_spacing;
                                                                                    if (((Space) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.prices_bottom_barrier;
                                                                                        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.prices_end_barrier;
                                                                                            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.prices_top_barrier;
                                                                                                if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.selling_price;
                                                                                                    DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                    if (dlsTextView6 != null) {
                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.top_item_container;
                                                                                                        ImageContainerV4View imageContainerV4View = (ImageContainerV4View) com.facebook.appevents.c.u(this, i2);
                                                                                                        if (imageContainerV4View != null) {
                                                                                                            return new in.swiggy.android.widget_instamart_item.databinding.t(this, dlsStrikethroughTextView, dlsStrikethroughTextView2, addItemButtonV2, appCompatImageView, dlsTextView, dlsTextView2, linearLayout, space, offerFlippingView, dlsTextView3, linearLayout2, frameLayout, viewU, dlsTextView4, maxSaverPriceV2, passPrice, dlsTextView5, dlsTextView6, imageContainerV4View);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        return null;
    }

    public final void setBestValueTag(boolean isSuperSaver) {
        getBinding().f79217f.setVisibility(isSuperSaver ? 0 : 8);
    }

    public final void setDiscount(List<in.swiggy.dls.im.componentkit.items.o> flipTextData) {
        List<in.swiggy.dls.im.componentkit.items.o> list = flipTextData;
        if (list != null && !list.isEmpty()) {
            List<in.swiggy.dls.im.componentkit.items.o> list2 = flipTextData;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((in.swiggy.dls.im.componentkit.items.o) it.next()).f83925c == null) {
                    }
                }
            }
            getBinding().f79221j.setVisibility(0);
            if (flipTextData.size() == 1) {
                in.swiggy.dls.im.componentkit.items.o oVar = flipTextData.get(0);
                getBinding().f79221j.setData(new in.swiggy.dls.im.componentkit.items.n(oVar.f83924a, oVar.b, null, oVar.f83925c, null, null, null, null, null, 1780));
                return;
            } else {
                if (flipTextData.size() == 2) {
                    in.swiggy.dls.im.componentkit.items.o oVar2 = flipTextData.get(0);
                    in.swiggy.dls.im.componentkit.items.o oVar3 = flipTextData.get(1);
                    getBinding().f79221j.setData(new in.swiggy.dls.im.componentkit.items.n(oVar2.f83924a, oVar2.b, null, null, oVar3.f83924a, oVar3.b, oVar3.f83925c, null, null, 1612));
                    return;
                }
                return;
            }
        }
        getBinding().f79221j.setVisibility(8);
    }

    public final void setQuantity(int quantity) {
        this.z = quantity;
        getBinding().f79215d.B(quantity);
        K();
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            setDataModel(model);
        }
    }
}
