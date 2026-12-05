package in.swiggy.dls.componentkit.ticket;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.x2;
import in.swiggy.dls.componentkit.ticket.datamodels.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/componentkit/ticket/TicketInfoCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/ticket/datamodels/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/ticket/datamodels/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/ticket/datamodels/b;)V", "b", "Lin/swiggy/dls/componentkit/ticket/datamodels/b;", "getModel", "setModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketInfoCard extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82190c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2 f82191a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public in.swiggy.dls.componentkit.ticket.datamodels.b model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketInfoCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, TicketInfoCard$binding$1.b);
        aVarO.getClass();
        this.f82191a = (x2) aVarO;
        l();
    }

    public final in.swiggy.dls.componentkit.ticket.datamodels.b getModel() {
        return this.model;
    }

    public final void l() {
        final in.swiggy.dls.componentkit.ticket.datamodels.b bVar = this.model;
        if (bVar == null) {
            return;
        }
        c cVar = bVar.b;
        String str = cVar.b;
        in.swiggy.dls.componentkit.ticket.datamodels.a aVar = bVar.f82200a;
        x2 x2Var = this.f82191a;
        DlsTextView dlsTextView = x2Var.f80802m;
        View view = x2Var.f80801l;
        DlsTextView dlsTextView2 = x2Var.f80796g;
        dlsTextView.setText(aVar.f82193a);
        x2Var.f80800k.setText(aVar.b.toString());
        x2Var.f80798i.setText(aVar.f82194c);
        x2Var.f80799j.setText(aVar.f82195d);
        x2Var.f80792c.setText(aVar.f82196e);
        x2Var.f80797h.setText(cVar.f82201a);
        dlsTextView2.setText(str);
        final int i2 = 0;
        dlsTextView2.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.ticket.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                in.swiggy.dls.componentkit.ticket.datamodels.b bVar2 = bVar;
                switch (i3) {
                    case 0:
                        int i4 = TicketInfoCard.f82190c;
                        bVar2.b.f82202c.invoke();
                        break;
                    default:
                        int i5 = TicketInfoCard.f82190c;
                        bVar2.f82200a.f82199h.invoke();
                        break;
                }
            }
        });
        final int i3 = 1;
        view.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.ticket.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                in.swiggy.dls.componentkit.ticket.datamodels.b bVar2 = bVar;
                switch (i4) {
                    case 0:
                        int i5 = TicketInfoCard.f82190c;
                        bVar2.b.f82202c.invoke();
                        break;
                    default:
                        int i6 = TicketInfoCard.f82190c;
                        bVar2.f82200a.f82199h.invoke();
                        break;
                }
            }
        });
        dlsTextView2.setTextColor(cVar.f82206g);
        dlsTextView2.setText(str);
        View view2 = x2Var.n;
        Context context = getContext();
        context.getClass();
        view2.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, cVar.f82205f.getColorAttr())));
        x2Var.o.setAdapter(new in.swiggy.android.feature.digitalmenu.ui.c(cVar.f82203d, cVar.f82204e));
        view.setContentDescription(aVar.f82198g);
        x2Var.b.setVisibility(aVar.f82197f ? 0 : 8);
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.ticket.datamodels.b model) {
        model.getClass();
        this.model = model;
        l();
    }

    public final void setModel(in.swiggy.dls.componentkit.ticket.datamodels.b bVar) {
        this.model = bVar;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.ticket.datamodels.b m417getDataModel() {
        return this.model;
    }
}
