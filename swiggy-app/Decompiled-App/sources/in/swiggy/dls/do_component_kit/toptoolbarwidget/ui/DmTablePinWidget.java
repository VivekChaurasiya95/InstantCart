package in.swiggy.dls.do_component_kit.toptoolbarwidget.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.databinding.y;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/do_component_kit/toptoolbarwidget/ui/DmTablePinWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/b;)V", "value", "b", "Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/b;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DmTablePinWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f83249c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f83250a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public b model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DmTablePinWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f83250a = (y) h.d(LayoutInflater.from(context), g.dls_ck_dm_table_pin, this, true, null);
    }

    private final void setModel(b bVar) {
        this.model = bVar;
        if (bVar != null) {
            String str = bVar.f83237a;
            if (str.length() == 0) {
                in.swiggy.android.nux.fragments.b.P(this, false);
                return;
            }
            in.swiggy.android.nux.fragments.b.n0(this, false);
            y yVar = this.f83250a;
            yVar.w.setText(str);
            yVar.w.setOnClickListener(new q(bVar, 18));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setModel(null);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m466getDataModel() {
        return this.model;
    }

    public void setDataModel(b model) {
        setModel(model);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DmTablePinWidget(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DmTablePinWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
