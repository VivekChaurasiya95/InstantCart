package in.swiggy.android.commons.utils;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.feature.dbbpopup.view.PopupFrame;
import in.swiggy.android.imCart.crouton.InstamartListItemView;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.android.widget.instamart.item.component.DescriptionContainerV4View;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponentV2;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponentV2PriceFirst;
import in.swiggy.android.widget.instamart.item.component.FullWidthHorizontalComponent;
import in.swiggy.android.widget.instamart.item.component.OfferFreebieDescriptionView;
import in.swiggy.android.widget.instamart.item.component.OpenItemV4LiteComponent;
import in.swiggy.android.widget.instamart.item.component.SwiggyFlowView;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.componentkit.databinding.q2;
import in.swiggy.dls.componentkit.databinding.u1;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32044a;
    public final /* synthetic */ Context b;

    public /* synthetic */ z(Context context, int i2) {
        this.f32044a = i2;
        this.b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f32044a;
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        Context context = this.b;
        switch (i2) {
            case 0:
                Object systemService = context.getSystemService("sensor");
                systemService.getClass();
                return (SensorManager) systemService;
            case 1:
                int i3 = SwipeSliderView.F;
                int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                return Float.valueOf(scaledTouchSlop * scaledTouchSlop);
            case 2:
                Intent intent = new Intent();
                intent.setAction("in.swiggy.android.ACTION_LOGIN");
                intent.setPackage(context.getPackageName());
                context.startActivity(intent);
                return Unit.f87273a;
            case 3:
                int i4 = AsyncViewStub.f45328e;
                return new androidx.asynclayoutinflater.view.f(context);
            case 4:
                int i5 = PopupFrame.f48384f;
                return new in.swiggy.android.feature.dbbpopup.view.g(context);
            case 5:
                int i6 = PopupFrame.f48384f;
                return new in.swiggy.android.feature.dbbpopup.view.h(context);
            case 6:
                Resources resources = context.getResources();
                resources.getClass();
                return resources;
            case 7:
                int i7 = InstamartListItemView.f52032d;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
                context.getClass();
                bucketKey$BucketKeyValue.getClass();
                return new in.swiggy.android.commonsui.utils.dls.c(-1, context, bucketKey$BucketKeyValue);
            case 8:
                int i8 = CriticalCommsWidgetView.f67863k;
                DlsTextView dlsTextView = new DlsTextView(context, attributeSet, 2, objArr == true ? 1 : 0);
                dlsTextView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                dlsTextView.setTextStyle(TextStyle.BUTTON4_BOLD);
                return dlsTextView;
            case 9:
                int i9 = DescriptionContainerV4View.f73765g;
                return new in.swiggy.android.widget.instamart.item.component.h(context);
            case 10:
                int i10 = FestiveYGTIComponentV2.f73773e;
                return new in.swiggy.android.widget.instamart.item.component.h(context);
            case 11:
                int i11 = FestiveYGTIComponentV2PriceFirst.f73777e;
                return new in.swiggy.android.widget.instamart.item.component.h(context);
            case 12:
                int i12 = FullWidthHorizontalComponent.q;
                return new in.swiggy.android.widget.instamart.item.component.h(context);
            case 13:
                int i13 = OfferFreebieDescriptionView.f73818d;
                return new in.swiggy.android.widget.instamart.item.component.h(context);
            case 14:
                int i14 = OpenItemV4LiteComponent.A;
                return com.bumptech.glide.e.q(context, in.swiggy.android.widget_instamart_item.d.stroke_1dp_corners_12dp);
            case 15:
                int i15 = OpenItemV4LiteComponent.A;
                return com.bumptech.glide.e.q(context, in.swiggy.android.widget_instamart_item.d.im_ck_dashed_stroke_1dp_corners_12dp);
            case 16:
                int i16 = SwiggyFlowView.f73860h;
                return new in.swiggy.android.widget.instamart.item.component.h(context);
            case 17:
                int i17 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_toggle_complete);
            case 18:
                int i18 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_close_complete);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int i19 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_checkmark_complete);
            case 20:
                int i20 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_toggle_to_close_animated);
            case 21:
                int i21 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_close_to_toggle_animated);
            case 22:
                int i22 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_toggle_to_checkmark_animated);
            case 23:
                int i23 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_checkmark_to_toggle_animated);
            case 24:
                int i24 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_checkmark_to_close_animated);
            case 25:
                int i25 = ToggleCrossView.f79735l;
                return context.getDrawable(in.swiggy.dls.common_component_kit.c.dls_ck_ic_close_to_checkmark_animated);
            case 26:
                int i26 = CroutonsHalfCard.f80194m;
                return new in.swiggy.dls.componentkit.basecrouton.ui.q(context);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int i27 = PayModalOfferWidget.f80285e;
                return (u1) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.componentkit.i.dls_ck_pay_modal_tooltip, null, false, null);
            case 28:
                int i28 = RestaurantCardItem.s;
                Resources.Theme theme = context.getTheme();
                theme.getClass();
                return Integer.valueOf(kotlin.jvm.internal.m.O(theme, TextColor.COLOR_BACKGROUND_PRIMARY.getColorAttr()));
            default:
                int i29 = RestaurantCardItem.s;
                return (q2) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.componentkit.i.dls_ck_top_tooltip, null, false, null);
        }
    }
}
