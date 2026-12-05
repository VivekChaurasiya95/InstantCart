package in.swiggy.dls.componentkit.searchbar;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.componentkit.databinding.n;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/componentkit/searchbar/DineoutScenesSearchBarItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/searchbar/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/searchbar/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/searchbar/a;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutScenesSearchBarItem extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f81975e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f81976a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f81977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f81978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesSearchBarItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DineoutScenesSearchBarItem$binding$1.b);
        aVarO.getClass();
        n nVar = (n) aVarO;
        this.f81976a = nVar;
        nVar.f80595a.setOnClickListener(new q(this, 2));
        setWillNotDraw(false);
    }

    public final void l(boolean z) {
        Float fValueOf = Float.valueOf(12.0f);
        in.swiggy.android.listingkit.e.k(this.f81976a.b, new CornerRadius(fValueOf, fValueOf, fValueOf, fValueOf), new in.swiggy.dls.componentkit.scenes.datamodel.d(getContext().getColor(in.swiggy.android.dls.g.chalk100Alpha40), getContext().getColor(in.swiggy.android.dls.g.chalkAlpha20), getContext().getColor(in.swiggy.android.dls.g.chalk100Alpha40), getContext().getColor(in.swiggy.android.dls.g.chalkAlpha20)), GradientDrawable.Orientation.TOP_BOTTOM, 1.5f, z ? new int[]{getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_scenes_searchbar_collapsed_background)} : new int[]{getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_scenes_searchbar_background)});
    }

    public final void m(boolean z) {
        this.f81978d = z;
        this.f81976a.b.setTextStyleV2(z ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM);
        l(z);
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        this.b = model;
        in.swiggy.android.dls.a aVar = model.f81989c;
        in.swiggy.android.discovery.b.O(this, aVar.b, null, null, aVar.f43904a, null, 94);
        this.f81977c = model.f81988a;
        l(this.f81978d);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m407getDataModel() {
        return this.b;
    }
}
