package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.f;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget_item_textbanner.c;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.databinding.i;
import in.swiggy.dls.do_component_kit.g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR(\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/BuyDealGuestCountWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/a;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/a;)V", "Lin/swiggy/dls/common_component_kit/util/a;", "a", "Lkotlin/Lazy;", "getItemOffsetDecoration", "()Lin/swiggy/dls/common_component_kit/util/a;", "itemOffsetDecoration", "value", "b", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/a;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BuyDealGuestCountWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f82597d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Lazy itemOffsetDecoration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f82599c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealGuestCountWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.itemOffsetDecoration = LazyKt.lazy(new c(this, 11));
        this.f82599c = (i) h.d(LayoutInflater.from(context), g.dls_ck_buydeal_guest_count_widget, this, true, null);
    }

    private final in.swiggy.dls.common_component_kit.util.a getItemOffsetDecoration() {
        return (in.swiggy.dls.common_component_kit.util.a) this.itemOffsetDecoration.getF87262a();
    }

    private final void setModel(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            BuyDealGuestCountWidgetV2 buyDealGuestCountWidgetV2 = (BuyDealGuestCountWidgetV2) this;
            int dimensionPixelSize = buyDealGuestCountWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_12dp);
            int dimensionPixelSize2 = buyDealGuestCountWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_0dp);
            i iVar = this.f82599c;
            CardContainer cardContainer = iVar.z;
            RecyclerView recyclerView = iVar.x;
            DlsTextView dlsTextView = iVar.y;
            AddItemButton addItemButton = iVar.w;
            cardContainer.setPadding(cardContainer.getPaddingLeft(), dimensionPixelSize, cardContainer.getPaddingRight(), dimensionPixelSize2);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                setLayoutParams(marginLayoutParams);
            }
            dlsTextView.setText(aVar.f82495a);
            dlsTextView.setTextColor(aVar.b);
            cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, f.f44052m, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.CANVAS_SECONDARY, b.DEFAULT_ASPECT_RATIO, false, 48));
            addItemButton.getClass();
            in.swiggy.android.nux.fragments.b.P(addItemButton, false);
            recyclerView.getClass();
            in.swiggy.android.nux.fragments.b.n0(recyclerView, false);
            recyclerView.setPadding(buyDealGuestCountWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_5dp), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.h(getItemOffsetDecoration());
            }
            IntRange intRange = new IntRange(aVar.f82496c, aVar.f82497d, 1);
            ArrayList arrayList = new ArrayList(b0.q(intRange, 10));
            Iterator it = intRange.iterator();
            while (((j) it).f87490c) {
                arrayList.add(Integer.valueOf(((k0) it).nextInt()));
            }
            recyclerView.setAdapter(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.i(arrayList, new in.swiggy.dls.componentkit.orderitemcard.ui.c(5, this, aVar)));
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a m424getDataModel() {
        return this.model;
    }
}
