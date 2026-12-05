package in.swiggy.android.widget_item_dinersone_restaurant.view.featured.ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.accounts.components.ui.screen.c;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.g;
import in.swiggy.android.dls.cardcontainer.n;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.f;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget_item_dinersone_restaurant.databinding.d;
import in.swiggy.android.widget_item_dinersone_restaurant.view.featured.datamodels.a;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import in.swiggy.dls.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0011R(\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/widget_item_dinersone_restaurant/view/featured/ui/FeaturedDineoutRXListingItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget_item_dinersone_restaurant/view/featured/datamodels/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "", "setRXImage", "(Lin/swiggy/android/dls/imageloading/e;)V", "model", "setAccessibility", "(Lin/swiggy/android/widget_item_dinersone_restaurant/view/featured/datamodels/a;)V", "getDataModel", "()Lin/swiggy/android/widget_item_dinersone_restaurant/view/featured/datamodels/a;", "setDataModel", "value", "b", "Lin/swiggy/android/widget_item_dinersone_restaurant/view/featured/datamodels/a;", "setModel", "widget-item-dinersone-restaurant"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeaturedDineoutRXListingItem extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Haptic f79352a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public a model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f79353c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturedDineoutRXListingItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Haptic haptic = Haptic.Weak;
        this.f79352a = haptic;
        this.f79352a = m.v(context, attributeSet, haptic);
        d dVar = (d) h.d(LayoutInflater.from(context), x.dls_ck_featured_dineout_rx_list_item, this, true, null);
        this.f79353c = dVar;
        CardContainer cardContainer = dVar.y;
        CardContainer cardContainer2 = dVar.y;
        cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(n.b, new in.swiggy.android.dls.cardcontainer.d(e.dls_ck_dimen_20dp), new g(e.dls_ck_dimen_1dp), null, b.DEFAULT_ASPECT_RATIO, false, 56));
        if (Build.VERSION.SDK_INT >= 28) {
            cardContainer2.setOutlineSpotShadowColor(getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_shadow_spot_2));
            cardContainer2.setOutlineAmbientShadowColor(getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_shadow_ambient_2));
        }
    }

    private final void setAccessibility(a model) {
        setContentDescription(model.f79350f.f43904a);
        x0.o(this.f79353c.f10142e, new androidx.viewpager.widget.e(model, 15));
    }

    private final void setModel(a aVar) {
        this.model = aVar;
        if (aVar != null) {
            setAccessibility(aVar);
            in.swiggy.android.widget_item_dinersone_restaurant.h hVar = aVar.f79351g;
            d dVar = this.f79353c;
            dVar.f10142e.setOnClickListener(new c(23, (Object) this, (Object) hVar));
            dVar.B.setText(aVar.b);
            dVar.x.setText(aVar.f79346a);
            dVar.A.setText(aVar.f79347c);
            setRXImage(aVar.f79349e);
        }
    }

    private final void setRXImage(in.swiggy.android.dls.imageloading.e imageData) {
        int dimensionPixelSize = getResources().getDisplayMetrics().widthPixels - getResources().getDimensionPixelSize(e.dls_ck_dimen_32dp);
        String strB = imageData.b.b(kotlin.math.c.b(dimensionPixelSize / 1.7777778f), dimensionPixelSize, imageData.f45173a);
        in.swiggy.android.dls.imageloading.g gVar = imageData.f45174c;
        AppCompatImageView appCompatImageView = this.f79353c.z;
        appCompatImageView.getClass();
        gVar.a(strB, appCompatImageView, new f(26));
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m351getDataModel() {
        return this.model;
    }
}
