package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IBookingListLinkResolver;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/BookingListLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IBookingListLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "bookingListLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IBookingListLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BookingListLinkProcessor extends BaseLinkProcessor<IBookingListLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookingListLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IBookingListLinkResolver iBookingListLinkResolver) {
        super(swiggyApplication, iBookingListLinkResolver);
        swiggyApplication.getClass();
        iBookingListLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) BookingCardListActivity.class);
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        intent2.putExtra("deeplink", dataString);
        intent2.putExtra("landingActivity", "bookings");
        return intent2;
    }
}
