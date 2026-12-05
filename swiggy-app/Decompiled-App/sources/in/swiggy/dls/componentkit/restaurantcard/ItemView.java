package in.swiggy.dls.componentkit.restaurantcard;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.componentkit.databinding.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/componentkit/restaurantcard/ItemView;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/componentkit/restaurantcard/datamodel/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/restaurantcard/datamodel/f;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/restaurantcard/datamodel/f;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f81746a;
    public in.swiggy.dls.componentkit.restaurantcard.datamodel.f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarP = androidx.work.impl.utils.a.p(this, ItemView$binding$1.b);
        aVarP.getClass();
        this.f81746a = (h0) aVarP;
        setBackground(context.getDrawable(in.swiggy.dls.componentkit.f.dls_ck_item_view_background));
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.restaurantcard.datamodel.f model) {
        model.getClass();
        this.b = model;
        this.f81746a.b.setText(model.f81773a);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.restaurantcard.datamodel.f m401getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ItemView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ItemView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
