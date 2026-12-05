package in.swiggy.dls.do_component_kit.dineout.edp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.h;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/do_component_kit/dineout/edp/ui/TicketPurchaseWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/dineout/edp/datamodel/h;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/dineout/edp/datamodel/h;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/dineout/edp/datamodel/h;)V", "", "padding", "setPaddingBottom", "(I)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketPurchaseWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f82749a;
    public final in.swiggy.android.blpathways.databinding.h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketPurchaseWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(g.dls_ck_ticket_purchase_widget, (ViewGroup) this, false);
        addView(viewInflate);
        if (viewInflate == null) {
            com.google.gson.internal.c.s("rootView");
            throw null;
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate;
        this.b = new in.swiggy.android.blpathways.databinding.h(recyclerView, recyclerView, 9);
    }

    public void setDataModel(@NotNull h model) {
        model.getClass();
        this.f82749a = model;
        ((RecyclerView) this.b.f30564c).setAdapter(new c(model));
    }

    public final void setPaddingBottom(int padding) {
        RecyclerView recyclerView = (RecyclerView) this.b.f30564c;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), padding);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public h m437getDataModel() {
        return this.f82749a;
    }
}
