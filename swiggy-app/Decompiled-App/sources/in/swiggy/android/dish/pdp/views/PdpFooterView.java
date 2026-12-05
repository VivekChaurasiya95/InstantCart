package in.swiggy.android.dish.pdp.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.dish.g;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/dish/pdp/views/PdpFooterView;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/android/dish/pdp/views/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dish/pdp/views/b;", "model", "", "setDataModel", "(Lin/swiggy/android/dish/pdp/views/b;)V", "", PaymentConstants.ITEM_COUNT, "setItemCount", "(I)V", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PdpFooterView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FinalPriceView f43774a;
    public final DlsStrikethroughTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AddItemButtonV2 f43775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UnavailableItemButton f43776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f43777e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setOrientation(0);
        setElevation(getResources().getDimension(h.dimen_8dp));
        setBackgroundColor(in.swiggy.android.feature.logout.a.g0(context, f.colorBackgroundPrimary));
        int dimensionPixelSize = getResources().getDimensionPixelSize(h.spacing_medium);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(h.spacing_small);
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        LayoutInflater.from(context).inflate(in.swiggy.android.dish.h.view_pdp_footer, this);
        View viewFindViewById = findViewById(g.final_price_view);
        viewFindViewById.getClass();
        this.f43774a = (FinalPriceView) viewFindViewById;
        View viewFindViewById2 = findViewById(g.original_price_text);
        viewFindViewById2.getClass();
        this.b = (DlsStrikethroughTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(g.add_item_button);
        viewFindViewById3.getClass();
        this.f43775c = (AddItemButtonV2) viewFindViewById3;
        View viewFindViewById4 = findViewById(g.unavailable_item_button);
        viewFindViewById4.getClass();
        this.f43776d = (UnavailableItemButton) viewFindViewById4;
    }

    public void setDataModel(b model) {
        if (model == null) {
            return;
        }
        String str = model.f43787g;
        String str2 = model.f43789i;
        this.f43777e = model;
        FinalPriceView finalPriceView = this.f43774a;
        finalPriceView.setFinalPrice(str);
        finalPriceView.setLabelText(model.f43788h);
        DlsStrikethroughTextView dlsStrikethroughTextView = this.b;
        dlsStrikethroughTextView.setText(str2);
        dlsStrikethroughTextView.setVisibility((str2 == null || StringsKt.T(str2) || Intrinsics.e(str2, str)) ? 4 : 0);
        boolean z = model.n;
        UnavailableItemButton unavailableItemButton = this.f43776d;
        AddItemButtonV2 addItemButtonV2 = this.f43775c;
        if (!z) {
            unavailableItemButton.setVisibility(8);
            addItemButtonV2.setVisibility(0);
            addItemButtonV2.setDataModel((in.swiggy.android.dls.addbutton.g) model.v.getF87262a());
        } else {
            String str3 = model.o;
            addItemButtonV2.setVisibility(8);
            unavailableItemButton.setVisibility(0);
            unavailableItemButton.setLabel(str3);
        }
    }

    public final void setItemCount(int itemCount) {
        b bVar = this.f43777e;
        if (bVar == null || !bVar.n) {
            this.f43775c.B(itemCount);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m281getDataModel() {
        return this.f43777e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PdpFooterView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ PdpFooterView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
