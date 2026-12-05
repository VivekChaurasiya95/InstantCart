package in.swiggy.dls.im.componentkit.items;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\rJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/ShoppingListThreeColumnCardItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/w0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setImageStyle", "(Lin/swiggy/dls/im/componentkit/items/w0;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "setDescription", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/w0;", "setDataModel", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListThreeColumnCardItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.databinding.l f83742a;
    public w0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListThreeColumnCardItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ShoppingListThreeColumnCardItemComponent$binding$1.b);
        aVarO.getClass();
        this.f83742a = (in.swiggy.dls.im.componentkit.databinding.l) aVarO;
    }

    private final ImageCard getImageCard() {
        return this.f83742a.f83672c;
    }

    private final void setDescription(String description) {
        in.swiggy.dls.im.componentkit.databinding.l lVar = this.f83742a;
        if (description == null || description.length() == 0) {
            lVar.b.setVisibility(8);
        } else {
            lVar.b.setVisibility(0);
            lVar.b.setText(description);
        }
    }

    private final void setImageStyle(w0 model) {
        in.swiggy.dls.im.componentkit.databinding.l lVar = this.f83742a;
        ViewGroup.LayoutParams layoutParams = lVar.f83673d.getLayoutParams();
        layoutParams.height = model.f84191d.intValue();
        layoutParams.width = model.f84190c.intValue();
        lVar.f83673d.setLayoutParams(layoutParams);
    }

    private final void setTitle(String title) {
        in.swiggy.dls.im.componentkit.databinding.l lVar = this.f83742a;
        if (title == null || title.length() == 0) {
            lVar.f83674e.setVisibility(8);
        } else {
            lVar.f83674e.setVisibility(0);
            lVar.f83674e.setText(title);
        }
    }

    @NotNull
    public final View getEntryView() {
        View view = this.f83742a.f83671a;
        view.getClass();
        return view;
    }

    public void setDataModel(@NotNull w0 model) {
        model.getClass();
        this.b = model;
        in.swiggy.android.dls.imageloading.e eVar = model.f84189a;
        if (eVar != null) {
            ImageCard imageCard = getImageCard();
            String str = eVar.f45173a;
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
            hVar.getClass();
            gVar.getClass();
            imageCard.getClass();
            str.getClass();
            o6.w(imageCard, gVar, hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
            getImageCard().setAlpha(1.0f);
        }
        setImageStyle(model);
        setTitle(null);
        setDescription(null);
        setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
        this.f83742a.f83672c.getParent();
        setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
        setOnClickListener(new in.swiggy.dls.componentkit.restaurantlist.datamodels.q(this, 22));
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public w0 m478getDataModel() {
        return this.b;
    }
}
