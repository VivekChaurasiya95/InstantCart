package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.componentkit.databinding.w1;
import in.swiggy.dls.componentkit.databinding.x1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/dls/componentkit/orderTracking/orderStatus/DlsCkRatingItemsRow;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/orderTracking/orderStatus/models/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/componentkit/orderTracking/orderStatus/models/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/orderTracking/orderStatus/models/e;)V", "", "", "urls", "setRatingImages", "(Ljava/util/List;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DlsCkRatingItemsRow extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f81248a;
    public in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkRatingItemsRow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        z zVarD = androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.componentkit.i.dls_ck_rating_items_row, this, true, null);
        zVarD.getClass();
        this.f81248a = (x1) zVarD;
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e model) {
        model.getClass();
        this.b = model;
        x1 x1Var = this.f81248a;
        x1Var.z.setText(model.f81311a);
        x1Var.w.setVisibility(0);
        x1Var.z.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 26));
        setRatingImages(model.f81312c);
    }

    public final void setRatingImages(@NotNull List<String> urls) {
        urls.getClass();
        w1 w1Var = this.f81248a.y;
        List listJ = a0.j(new Pair(w1Var.x, w1Var.w), new Pair(w1Var.z, w1Var.y), new Pair(w1Var.B, w1Var.A));
        int size = listJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            Pair pair = (Pair) listJ.get(i2);
            Object obj = pair.f87263a;
            obj.getClass();
            MaterialCardView materialCardView = (MaterialCardView) obj;
            Object obj2 = pair.b;
            obj2.getClass();
            ImageView imageView = (ImageView) obj2;
            String str = (String) CollectionsKt.W(i2, urls);
            if (str == null || str.length() == 0) {
                com.bumptech.glide.c.e(imageView).m(imageView);
                imageView.setVisibility(8);
                materialCardView.setVisibility(8);
            } else {
                materialCardView.setVisibility(0);
                imageView.setVisibility(0);
                com.bumptech.glide.c.e(imageView).t(str).P(imageView);
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e m387getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkRatingItemsRow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkRatingItemsRow(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DlsCkRatingItemsRow(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
