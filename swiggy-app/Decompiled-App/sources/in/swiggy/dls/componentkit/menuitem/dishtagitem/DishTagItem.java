package in.swiggy.dls.componentkit.menuitem.dishtagitem;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.i0;
import in.swiggy.dls.componentkit.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/dishtagitem/DishTagItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishTagItem extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f81032a;
    public d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DishTagItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DishTagItem$binding$1.b);
        aVarO.getClass();
        this.f81032a = (i0) aVarO;
    }

    public void setDataModel(@NotNull d model) {
        model.getClass();
        this.b = model;
        List list = model.f81047a;
        boolean zIsEmpty = list.isEmpty();
        i0 i0Var = this.f81032a;
        if (zIsEmpty) {
            i0Var.b.setText("");
            i0Var.f80522c.setText("");
            return;
        }
        e eVar = (e) CollectionsKt.U(list);
        DlsTextView dlsTextView = i0Var.b;
        DlsTextView dlsTextView2 = i0Var.f80522c;
        dlsTextView.setText(eVar.f81048a);
        dlsTextView.setTextColor(eVar.b);
        dlsTextView.setTextStyleV2(eVar.f81049c);
        dlsTextView2.setVisibility(list.size() > 1 ? 0 : 8);
        if (list.size() > 1) {
            dlsTextView2.setText(dlsTextView2.getContext().getString(l.dls_ck_text_with_dot, ((e) list.get(1)).f81048a));
            dlsTextView2.setTextColor(((e) list.get(1)).b);
            dlsTextView2.setTextStyleV2(((e) list.get(1)).f81049c);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public d m381getDataModel() {
        return this.b;
    }
}
