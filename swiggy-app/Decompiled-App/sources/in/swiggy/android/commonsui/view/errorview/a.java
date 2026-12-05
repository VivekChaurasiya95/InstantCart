package in.swiggy.android.commonsui.view.errorview;

import android.view.View;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.dodineoutwidgets.views.DineoutBookingSlotsView;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.android.referral.xml.views.ReferralErrorView;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.h;
import in.swiggy.android.widgetitem.dishfirst.item.RecommendedDishFirstImmersiveItem;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.im.componentkit.croutons.cart.gifting.GiftingCartCrouton;
import in.swiggy.dls.im.componentkit.items.tooltip.SpotlightTooltipView;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageProgressBarTab;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageSquareTab;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageTab;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32817a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ a(int i2, Function0 function0) {
        this.f32817a = i2;
        this.b = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f32817a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                int i3 = ErrorView.f32801i;
                function0.invoke();
                break;
            case 1:
                int i4 = ErrorViewV2.f32809i;
                function0.invoke();
                break;
            case 2:
                int i5 = AdvancedToolbar.V;
                function0.invoke();
                break;
            case 3:
                int i6 = AdvancedToolbar.V;
                function0.invoke();
                break;
            case 4:
                function0.invoke();
                break;
            case 5:
                int i7 = DineoutBookingSlotsView.f47018e;
                function0.invoke();
                break;
            case 6:
                int i8 = DineoutBookingSlotsView.f47018e;
                function0.invoke();
                break;
            case 7:
                function0.invoke();
                break;
            case 8:
                function0.invoke();
                break;
            case 9:
                function0.invoke();
                break;
            case 10:
                int i9 = EntityMastHeadWidgetItem.C;
                function0.invoke();
                break;
            case 11:
                int i10 = ReferralErrorView.b;
                function0.invoke();
                break;
            case 12:
                h hVar = LynxActivity.Companion;
                function0.invoke();
                break;
            case 13:
                h hVar2 = LynxActivity.Companion;
                function0.invoke();
                break;
            case 14:
                function0.invoke();
                break;
            case 15:
                function0.invoke();
                break;
            case 16:
                int i11 = RecommendedDishFirstImmersiveItem.f79471c;
                function0.invoke();
                break;
            case 17:
                function0.invoke();
                break;
            case 18:
                int i12 = OrderTrackingStatusCardView.N;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                function0.invoke();
                break;
            case 20:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 21:
                int i13 = GiftingCartCrouton.f83533f;
                function0.invoke();
                break;
            case 22:
                int i14 = SpotlightTooltipView.z;
                function0.invoke();
                break;
            case 23:
                int i15 = SpotlightTooltipView.z;
                function0.invoke();
                break;
            case 24:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 25:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 26:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int i16 = StackedWidgetImageProgressBarTab.q;
                function0.invoke();
                break;
            case 28:
                int i17 = StackedWidgetImageSquareTab.f84247h;
                function0.invoke();
                break;
            default:
                int i18 = StackedWidgetImageTab.f84254m;
                function0.invoke();
                break;
        }
    }
}
