package in.swiggy.dls.componentkit.rating;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import com.facebook.appevents.c;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.e2;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0013\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u0006\""}, d2 = {"Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponentV2;", "Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponentBase;", "Lin/swiggy/dls/componentkit/databinding/e2;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/componentkit/rating/b;", "dataModel", "", "setRatingValueAndImage", "(Lin/swiggy/dls/componentkit/rating/b;)V", "setRatingBackgroundForFilled", "b", "Lin/swiggy/dls/componentkit/databinding/e2;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/e2;", CLConstants.CRED_TYPE_BINDING, "Landroid/view/ViewGroup;", "getListItemRatingLayout", "()Landroid/view/ViewGroup;", "listItemRatingLayout", "Lin/swiggy/android/dls/textview/DlsTextView;", "getListItemRatingV2", "()Lin/swiggy/android/dls/textview/DlsTextView;", "listItemRatingV2", "Landroid/view/View;", "getListItemRatingBackground", "()Landroid/view/View;", "listItemRatingBackground", "getListItemRatingIcon", "listItemRatingIcon", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantRatingComponentV2 extends RestaurantRatingComponentBase<e2> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final e2 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mxn_common.helpers.b f81562c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantRatingComponentV2(Context context, AttributeSet attributeSet) {
        View viewU;
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(i.dls_ck_restaurant_rating_item_v2, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = g.dash_line;
        View viewU2 = c.u(viewInflate, i2);
        if (viewU2 != null) {
            i2 = g.few_rating_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) c.u(viewInflate, i2);
            if (constraintLayout != null) {
                i2 = g.few_rating_container2;
                if (((ConstraintLayout) c.u(viewInflate, i2)) != null) {
                    i2 = g.few_rating_text;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) c.u(viewInflate, i2);
                    if (appCompatTextView != null) {
                        i2 = g.google_logo_iv;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewInflate, i2);
                        if (appCompatImageView != null && (viewU = c.u(viewInflate, (i2 = g.list_item_rating_background))) != null) {
                            i2 = g.list_item_rating_icon;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) c.u(viewInflate, i2);
                            if (appCompatImageView2 != null) {
                                i2 = g.list_item_rating_layout;
                                FrameLayout frameLayout = (FrameLayout) c.u(viewInflate, i2);
                                if (frameLayout != null) {
                                    i2 = g.list_item_rating_v2;
                                    DlsTextView dlsTextView = (DlsTextView) c.u(viewInflate, i2);
                                    if (dlsTextView != null) {
                                        i2 = g.user_ratings;
                                        DlsTextView dlsTextView2 = (DlsTextView) c.u(viewInflate, i2);
                                        if (dlsTextView2 != null) {
                                            this.binding = new e2((ConstraintLayout) viewInflate, viewU2, constraintLayout, appCompatTextView, appCompatImageView, viewU, appCompatImageView2, frameLayout, dlsTextView, dlsTextView2);
                                            this.f81562c = new in.swiggy.android.mxn_common.helpers.b(28);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    private final void setRatingValueAndImage(b dataModel) {
        getBinding().f80464j.setText(dataModel.f81568f);
        e eVar = dataModel.f81569g;
        if (eVar != null) {
            int dimensionPixelSize = getBinding().f80456a.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
            getBinding().f80459e.getLayoutParams().height = dimensionPixelSize;
            eVar.f45174c.a(eVar.b.b(dimensionPixelSize, -1, eVar.f45173a), getBinding().f80459e, this.f81562c);
        }
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public View getListItemRatingBackground() {
        return getBinding().f80460f;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public View getListItemRatingIcon() {
        return getBinding().f80461g;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public ViewGroup getListItemRatingLayout() {
        return getBinding().f80462h;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public DlsTextView getListItemRatingV2() {
        return getBinding().f80463i;
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    public final void l() {
        b bVarM395getDataModel = m395getDataModel();
        String str = bVarM395getDataModel != null ? bVarM395getDataModel.f81568f : null;
        b bVarM395getDataModel2 = m395getDataModel();
        RatingAssetBracket ratingAssetBracket = bVarM395getDataModel2 != null ? bVarM395getDataModel2.b : null;
        RatingAssetBracket ratingAssetBracket2 = RatingAssetBracket.NEW;
        int i2 = 8;
        if (ratingAssetBracket != ratingAssetBracket2 && ratingAssetBracket != RatingAssetBracket.GREY) {
            e2 binding = getBinding();
            binding.f80464j.setVisibility(0);
            binding.b.setVisibility(0);
            binding.f80459e.setVisibility(0);
            binding.f80457c.setVisibility(8);
            getListItemRatingV2().setCompoundDrawablesWithIntrinsicBounds(0, 0, f.dls_ck_rating_star_v2_white, 0);
            return;
        }
        DlsTextView dlsTextView = getBinding().f80464j;
        RatingAssetBracket ratingAssetBracket3 = RatingAssetBracket.GREY;
        dlsTextView.setVisibility(ratingAssetBracket == ratingAssetBracket3 ? 8 : 4);
        getBinding().f80458d.setText(str);
        getListItemRatingV2().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        e2 binding2 = getBinding();
        binding2.b.setVisibility(8);
        binding2.f80459e.setVisibility(8);
        binding2.f80457c.setVisibility(0);
        binding2.f80461g.setVisibility(8);
        ConstraintLayout constraintLayout = getBinding().f80457c;
        if (ratingAssetBracket == ratingAssetBracket3 && str != null && str.length() != 0) {
            i2 = 0;
        }
        constraintLayout.setVisibility(i2);
        if (ratingAssetBracket == ratingAssetBracket2) {
            int iB = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(5.0f, getContext()));
            int iB2 = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(6.0f, getContext()));
            int iB3 = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(4.0f, getContext()));
            getBinding().f80463i.setPadding(iB3, iB, iB3, iB2);
            return;
        }
        int iB4 = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(3.0f, getContext()));
        int iB5 = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(6.0f, getContext()));
        int iB6 = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(8.0f, getContext()));
        getBinding().f80463i.setPadding(iB6, iB4, iB6, iB5);
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    public void setRatingBackgroundForFilled(@NotNull b dataModel) {
        int i2;
        dataModel.getClass();
        DlsTextView listItemRatingV2 = getListItemRatingV2();
        RatingAssetBracket ratingAssetBracket = dataModel.b;
        ratingAssetBracket.getClass();
        switch (in.swiggy.dls.componentkit.util.g.f82243a[ratingAssetBracket.ordinal()]) {
            case 1:
                i2 = f.dls_ck_rating_new_v2_background_grey;
                break;
            case 2:
                i2 = f.dls_ck_rating_new_v2_background_orange;
                break;
            case 3:
                i2 = f.dls_ck_rating_new_v2_background_green;
                break;
            case 4:
                i2 = f.dls_ck_rating_new_v2_background_green_2;
                break;
            case 5:
                i2 = f.dls_ck_rating_new_v2_background_green;
                break;
            case 6:
                i2 = f.dls_ck_rating_new_v2_background_green;
                break;
            default:
                p.j();
                return;
        }
        listItemRatingV2.setBackgroundResource(i2);
        setRatingValueAndImage(dataModel);
    }

    @Override // in.swiggy.dls.componentkit.rating.RestaurantRatingComponentBase
    @NotNull
    public e2 getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantRatingComponentV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ RestaurantRatingComponentV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
