package in.swiggy.android.dagger;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.formV2.AddressFormActivityV2;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.AddressActivityV2;
import in.swiggy.android.activities.AddressActivityV5;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.datasharing.DataShareActivity;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.receiver.AppUpdateBroadcastReceiver;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class j implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39781a;
    public final w1 b;

    public /* synthetic */ j(w1 w1Var, int i2) {
        this.f39781a = i2;
        this.b = w1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39781a;
        int i3 = 2;
        int i4 = 1;
        int i5 = 3;
        int i6 = 5;
        int i7 = 0;
        int i8 = 4;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                AccountContainerActivity accountContainerActivity = (AccountContainerActivity) obj;
                accountContainerActivity.getClass();
                return new l(w1Var, accountContainerActivity);
            case 1:
                ((AddressActivityV2) obj).getClass();
                return new r(w1Var, 0);
            case 2:
                ((AddressActivityV5) obj).getClass();
                return new s(w1Var, 0);
            case 3:
                AddressFormActivityV2 addressFormActivityV2 = (AddressFormActivityV2) obj;
                addressFormActivityV2.getClass();
                return new v(w1Var, addressFormActivityV2);
            case 4:
                ((AppUpdateBroadcastReceiver) obj).getClass();
                return new y(w1Var, i7);
            case 5:
                ((BookingCardListActivity) obj).getClass();
                return new r(w1Var, 2);
            case 6:
                ChatBotScreenActivity chatBotScreenActivity = (ChatBotScreenActivity) obj;
                chatBotScreenActivity.getClass();
                return new z(w1Var, chatBotScreenActivity);
            case 7:
                ((ChatBubbleService) obj).getClass();
                return new y(w1Var, i4);
            case 8:
                ((ChatNotificationReplyReceiver) obj).getClass();
                return new y(w1Var, i3);
            case 9:
                CollectionActivity collectionActivity = (CollectionActivity) obj;
                collectionActivity.getClass();
                return new g1(w1Var, new com.moengage.core.internal.repository.e(), collectionActivity);
            case 10:
                CombinedInventoryActivity combinedInventoryActivity = (CombinedInventoryActivity) obj;
                combinedInventoryActivity.getClass();
                return new x0(w1Var, combinedInventoryActivity);
            case 11:
                ComposeHostActivity composeHostActivity = (ComposeHostActivity) obj;
                composeHostActivity.getClass();
                return new j1(w1Var, composeHostActivity);
            case 12:
                ((ContactPickerActivity) obj).getClass();
                return new s(w1Var, 4);
            case 13:
                DashActivity dashActivity = (DashActivity) obj;
                dashActivity.getClass();
                return new y1(w1Var, dashActivity);
            case 14:
                ((DataShareActivity) obj).getClass();
                return new y(w1Var, i5);
            case 15:
                ((DeepLinkActivity) obj).getClass();
                return new l1(w1Var, 1);
            case 16:
                ((DineoutGalleryActivity) obj).getClass();
                return new f0(w1Var, 4);
            case 17:
                ((DineoutMenuActivity) obj).getClass();
                return new a0(w1Var, 8);
            case 18:
                DineoutRestaurantDetailActivity dineoutRestaurantDetailActivity = (DineoutRestaurantDetailActivity) obj;
                dineoutRestaurantDetailActivity.getClass();
                return new n(w1Var, dineoutRestaurantDetailActivity);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DineoutScenesActivity dineoutScenesActivity = (DineoutScenesActivity) obj;
                dineoutScenesActivity.getClass();
                return new c2(w1Var, dineoutScenesActivity);
            case 20:
                DoDigitalMenuActivity doDigitalMenuActivity = (DoDigitalMenuActivity) obj;
                doDigitalMenuActivity.getClass();
                return new e2(w1Var, doDigitalMenuActivity);
            case 21:
                ((DynamicWidgetFragment) obj).getClass();
                return new l(w1Var, 3);
            case 22:
                ((EditReceiverDetailsFragment) obj).getClass();
                return new s(w1Var, 5);
            case 23:
                EventsDetailActivity eventsDetailActivity = (EventsDetailActivity) obj;
                eventsDetailActivity.getClass();
                return new l2(w1Var, eventsDetailActivity);
            case 24:
                ((FileStorageListingActivity) obj).getClass();
                return new y(w1Var, i8);
            case 25:
                ((FiltersActivityV3) obj).getClass();
                return new y(w1Var, i6);
            case 26:
                ((ForceUpdateActivity) obj).getClass();
                return new a0(w1Var, 10);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((ForgotPasswordOTPActivityV2) obj).getClass();
                return new a0(w1Var, 11);
            case 28:
                ((FtuePopupDialog) obj).getClass();
                return new y(w1Var, 6);
            default:
                ((FullScreenPortraitVideoActivity) obj).getClass();
                return new c1(w1Var, 16);
        }
    }
}
