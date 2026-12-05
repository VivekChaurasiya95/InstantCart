package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.x0;
import androidx.core.widget.f;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u00020\u0005B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R4\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/BuyDealSlotsWidget;", "Landroidx/recyclerview/widget/RecyclerView;", "", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/c;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Ljava/util/List;", "model", "", "setDataModel", "(Ljava/util/List;)V", "value", "q2", "Ljava/util/List;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BuyDealSlotsWidget extends RecyclerView implements e {
    public boolean p2;

    /* JADX INFO: renamed from: q2, reason: from kotlin metadata */
    public List model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealSlotsWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.add(this);
        x0.o(this, new f(7));
    }

    private final void setModel(List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> list) {
        this.model = list;
        if (list != null) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.c cVar = new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.c(list);
            if (!this.p2) {
                setLayoutManager(new GridLayoutManager(getContext(), 4, 1, false));
                this.p2 = true;
            }
            setAdapter(cVar);
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void g(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar, Integer num) {
        v0 adapter = getAdapter();
        if (adapter != null) {
            adapter.h();
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void i() {
        v0 adapter = getAdapter();
        if (adapter != null) {
            adapter.h();
        }
    }

    public void setDataModel(@NotNull List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> model) {
        model.getClass();
        setModel(model);
    }

    public List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> getDataModel() {
        return this.model;
    }
}
