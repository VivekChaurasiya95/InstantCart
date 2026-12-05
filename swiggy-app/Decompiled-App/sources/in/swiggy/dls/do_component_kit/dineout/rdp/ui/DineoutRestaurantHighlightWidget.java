package in.swiggy.dls.do_component_kit.dineout.rdp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dinersone.dineoutHalfCard.j;
import in.swiggy.dls.do_component_kit.databinding.w;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/do_component_kit/dineout/rdp/ui/DineoutRestaurantHighlightWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/a;)V", "value", "a", "Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/a;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutRestaurantHighlightWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82769c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.a model;
    public final w b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantHighlightWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (w) h.d(LayoutInflater.from(context), g.dls_ck_dineout_rx_highlight_widget, this, true, null);
    }

    private final void setModel(in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            w wVar = this.b;
            View view = wVar.f10142e;
            RecyclerView recyclerView = wVar.w;
            view.setBackgroundColor(aVar.f82756e);
            wVar.z.setText(aVar.f82753a);
            int i2 = aVar.f82754c;
            if (i2 == 0) {
                i2 = 1;
            }
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), i2, 0, false));
            recyclerView.setAdapter(new j(3, aVar.b));
            recyclerView.l(new in.swiggy.android.discovery.pageviewmodels.j(4, this, recyclerView));
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.a model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.a m438getDataModel() {
        return this.model;
    }
}
