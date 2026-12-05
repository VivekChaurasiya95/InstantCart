package in.swiggy.dls.componentkit.rating;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.d2;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.util.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponent;", "Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponentBase;", "Lin/swiggy/dls/componentkit/databinding/d2;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/componentkit/rating/b;", "dataModel", "", "setRatingBackgroundForFilled", "(Lin/swiggy/dls/componentkit/rating/b;)V", "b", "Lin/swiggy/dls/componentkit/databinding/d2;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/d2;", CLConstants.CRED_TYPE_BINDING, "Landroid/view/ViewGroup;", "getListItemRatingLayout", "()Landroid/view/ViewGroup;", "listItemRatingLayout", "Lin/swiggy/android/dls/textview/DlsTextView;", "getListItemRatingV2", "()Lin/swiggy/android/dls/textview/DlsTextView;", "listItemRatingV2", "Landroid/view/View;", "getListItemRatingBackground", "()Landroid/view/View;", "listItemRatingBackground", "getListItemRatingIcon", "listItemRatingIcon", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantRatingComponent extends RestaurantRatingComponentBase<d2> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final d2 binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantRatingComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        context.getClass();
        this.binding = (d2) androidx.work.impl.utils.a.p(this, RestaurantRatingComponent$binding$1.b);
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public View getListItemRatingBackground() {
        return getBinding().b;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public View getListItemRatingIcon() {
        return getBinding().f80429c;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public ViewGroup getListItemRatingLayout() {
        return getBinding().f80430d;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public DlsTextView getListItemRatingV2() {
        return getBinding().f80431e;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    public final void l() {
        getListItemRatingV2().setCompoundDrawablesWithIntrinsicBounds(f.dls_ck_rating_padded_bottom_white, 0, 0, 0);
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    public void setRatingBackgroundForFilled(@NotNull b dataModel) {
        int i2;
        dataModel.getClass();
        DlsTextView listItemRatingV2 = getListItemRatingV2();
        RatingAssetBracket ratingAssetBracket = dataModel.b;
        ratingAssetBracket.getClass();
        switch (g.f82243a[ratingAssetBracket.ordinal()]) {
            case 1:
                i2 = f.dls_ck_rating_v2_background_grey;
                break;
            case 2:
                i2 = f.dls_ck_rating_v2_background_orange;
                break;
            case 3:
                i2 = f.dls_ck_rating_v2_background_green;
                break;
            case 4:
                i2 = f.dls_ck_rating_v2_background_green_2;
                break;
            case 5:
                i2 = f.dls_ck_rating_v2_background_green;
                break;
            case 6:
                i2 = f.dls_ck_rating_v2_background_green;
                break;
            default:
                p.j();
                return;
        }
        listItemRatingV2.setBackgroundResource(i2);
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public d2 getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantRatingComponent(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ RestaurantRatingComponent(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
