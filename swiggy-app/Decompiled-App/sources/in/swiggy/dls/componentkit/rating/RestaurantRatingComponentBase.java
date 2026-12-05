package in.swiggy.dls.componentkit.rating;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.a;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.util.g;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005H$¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00028\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponentBase;", "Landroidx/viewbinding/a;", "V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/rating/b;", "getDataModel", "()Lin/swiggy/dls/componentkit/rating/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/rating/b;)V", "dataModel", "setRatingBackgroundForFilled", "getBinding", "()Landroidx/viewbinding/a;", CLConstants.CRED_TYPE_BINDING, "Landroid/view/ViewGroup;", "getListItemRatingLayout", "()Landroid/view/ViewGroup;", "listItemRatingLayout", "Lin/swiggy/android/dls/textview/DlsTextView;", "getListItemRatingV2", "()Lin/swiggy/android/dls/textview/DlsTextView;", "listItemRatingV2", "Landroid/view/View;", "getListItemRatingBackground", "()Landroid/view/View;", "listItemRatingBackground", "getListItemRatingIcon", "listItemRatingIcon", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RestaurantRatingComponentBase<V extends androidx.viewbinding.a> extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f81561a;

    @NotNull
    /* JADX INFO: renamed from: getBinding */
    public abstract V getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String();

    @NotNull
    public abstract View getListItemRatingBackground();

    @NotNull
    public abstract View getListItemRatingIcon();

    @NotNull
    public abstract ViewGroup getListItemRatingLayout();

    @NotNull
    public abstract DlsTextView getListItemRatingV2();

    public abstract void l();

    public void setDataModel(@NotNull b model) {
        int i2;
        int i3;
        int i4;
        int i5;
        model.getClass();
        this.f81561a = model;
        RatingAssetBracket ratingAssetBracket = model.b;
        RatingAssetBracket ratingAssetBracket2 = model.f81564a;
        ConfigurableRatingType configurableRatingType = model.f81565c;
        int i6 = model.f81567e;
        int i7 = a.b[ratingAssetBracket.ordinal()];
        if (i7 == 1) {
            getListItemRatingIcon().setVisibility(0);
            getListItemRatingBackground().setVisibility(0);
            getListItemRatingV2().setVisibility(8);
            getListItemRatingBackground().getLayoutParams().height = (int) getResources().getDimension(i6);
            getListItemRatingBackground().getLayoutParams().width = (int) getResources().getDimension(i6);
            getListItemRatingIcon().getLayoutParams().height = (int) getResources().getDimension(i6);
            getListItemRatingIcon().getLayoutParams().width = (int) getResources().getDimension(i6);
            View listItemRatingBackground = getListItemRatingBackground();
            ratingAssetBracket2.getClass();
            switch (g.f82243a[ratingAssetBracket2.ordinal()]) {
                case 1:
                    i2 = f.dls_ck_rating_background_grey;
                    break;
                case 2:
                    i2 = f.dls_ck_rating_background_orange;
                    break;
                case 3:
                    i2 = f.dls_ck_rating_background_green;
                    break;
                case 4:
                    i2 = f.dls_ck_rating_background_green_2;
                    break;
                case 5:
                    i2 = i.dls_ic_rating_20dp;
                    break;
                case 6:
                    i2 = i.dls_ic_rating_20dp;
                    break;
                default:
                    p.j();
                    return;
            }
            listItemRatingBackground.setBackgroundResource(i2);
            return;
        }
        if (i7 == 2) {
            getListItemRatingIcon().setVisibility(0);
            getListItemRatingBackground().setVisibility(0);
            getListItemRatingV2().setVisibility(8);
            getListItemRatingBackground().getLayoutParams().height = (int) getResources().getDimension(i6);
            getListItemRatingBackground().getLayoutParams().width = (int) getResources().getDimension(i6);
            getListItemRatingIcon().getLayoutParams().height = (int) getResources().getDimension(i6);
            getListItemRatingIcon().getLayoutParams().width = (int) getResources().getDimension(i6);
            View listItemRatingIcon = getListItemRatingIcon();
            AppCompatImageView appCompatImageView = listItemRatingIcon instanceof AppCompatImageView ? (AppCompatImageView) listItemRatingIcon : null;
            if (appCompatImageView != null) {
                ratingAssetBracket2.getClass();
                switch (g.f82243a[ratingAssetBracket2.ordinal()]) {
                    case 1:
                        i3 = f.dls_ck_rating_padded_bottom_grey;
                        break;
                    case 2:
                        i3 = f.dls_ck_rating_padded_bottom_orange;
                        break;
                    case 3:
                        i3 = f.dls_ck_rating_padded_bottom_green;
                        break;
                    case 4:
                        i3 = f.dls_ck_rating_padded_bottom_green2;
                        break;
                    case 5:
                        i3 = f.dls_ck_rating_padded_bottom_green;
                        break;
                    case 6:
                        i3 = f.dls_ck_rating_padded_bottom_green;
                        break;
                    default:
                        p.j();
                        return;
                }
                appCompatImageView.setImageResource(i3);
                return;
            }
            return;
        }
        getListItemRatingIcon().setVisibility(8);
        getListItemRatingBackground().setVisibility(8);
        getListItemRatingV2().setVisibility(0);
        getListItemRatingV2().setText(model.f81566d);
        int i8 = a.f81563a[configurableRatingType.ordinal()];
        if (i8 == 1 || i8 == 2) {
            setRatingBackgroundForFilled(model);
            l();
            getListItemRatingV2().setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
            if (configurableRatingType == ConfigurableRatingType.FILLED_MATCH_PARENT) {
                getListItemRatingV2().getLayoutParams().width = -1;
                getListItemRatingLayout().getLayoutParams().width = -1;
                return;
            }
            return;
        }
        if (i8 != 3) {
            p.j();
            return;
        }
        DlsTextView listItemRatingV2 = getListItemRatingV2();
        int[] iArr = g.f82243a;
        switch (iArr[ratingAssetBracket.ordinal()]) {
            case 1:
                i4 = f.dls_ck_rating_padded_bottom_grey;
                break;
            case 2:
                i4 = f.dls_ck_rating_padded_bottom_orange;
                break;
            case 3:
                i4 = f.dls_ck_rating_padded_bottom_green;
                break;
            case 4:
                i4 = f.dls_ck_rating_padded_bottom_green2;
                break;
            case 5:
                i4 = f.dls_ck_rating_padded_bottom_green;
                break;
            case 6:
                i4 = f.dls_ck_rating_padded_bottom_green;
                break;
            default:
                p.j();
                return;
        }
        listItemRatingV2.setCompoundDrawablesWithIntrinsicBounds(i4, 0, 0, 0);
        getListItemRatingV2();
        DlsTextView listItemRatingV3 = getListItemRatingV2();
        switch (iArr[ratingAssetBracket.ordinal()]) {
            case 1:
                i5 = f.dls_ck_rating_v2_partially_filled_background_grey;
                break;
            case 2:
                i5 = f.dls_ck_rating_v2_partially_filled_background_orange;
                break;
            case 3:
                i5 = f.dls_ck_rating_v2_partially_filled_background_green;
                break;
            case 4:
                i5 = f.dls_ck_rating_v2_partially_filled_background_green_2;
                break;
            case 5:
                i5 = f.dls_ck_rating_v2_partially_filled_background_green;
                break;
            case 6:
                i5 = f.dls_ck_rating_v2_partially_filled_background_green;
                break;
            default:
                p.j();
                return;
        }
        listItemRatingV3.setBackgroundResource(i5);
    }

    public abstract void setRatingBackgroundForFilled(@NotNull b dataModel);

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m395getDataModel() {
        return this.f81561a;
    }
}
