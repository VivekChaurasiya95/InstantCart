package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IEditReceiverDetailsResolver;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/deeplinks/processor/EditReceiverDetailsProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IEditReceiverDetailsResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "editReceiverDetailsResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IEditReceiverDetailsResolver;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/net/Uri;", "data", "", "startHomeActivityWithExtras", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/net/Uri;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "childIntent", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "Companion", "in/swiggy/android/deeplinks/processor/o", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EditReceiverDetailsProcessor extends BaseLinkProcessor<IEditReceiverDetailsResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final o Companion = new o();

    @NotNull
    public static final String KEY_ADDRESS_ID = "address_id";

    @NotNull
    public static final String KEY_ADDRESS_TAG = "address_tag";

    @NotNull
    public static final String KEY_ORDER_ID = "orderId";

    @NotNull
    public static final String KEY_RECEIVER_NAME = "name";

    @NotNull
    public static final String KEY_RECEIVER_NUMBER = "phone";

    @NotNull
    private static final String TAG = "EditReceiverDetailsProcessor";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditReceiverDetailsProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IEditReceiverDetailsResolver iEditReceiverDetailsResolver) {
        super(commonAppApplication, iEditReceiverDetailsResolver);
        commonAppApplication.getClass();
        iEditReceiverDetailsResolver.getClass();
    }

    private final void startHomeActivityWithExtras(AppCompatActivity activity, Uri data) {
        Intent intent = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent.putExtra("landingActivity", "externalWidget");
        intent.setData(data);
        activity.startActivity(intent);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        Uri uri = Uri.parse(dataString);
        String queryParameter = uri.getQueryParameter("name");
        if (queryParameter != null) {
            intent.putExtra("name", StringsKt.u0(queryParameter).toString());
        }
        String queryParameter2 = uri.getQueryParameter(KEY_RECEIVER_NUMBER);
        if (queryParameter2 != null) {
            intent.putExtra(KEY_RECEIVER_NUMBER, StringsKt.u0(queryParameter2).toString());
        }
        String queryParameter3 = uri.getQueryParameter("orderId");
        if (queryParameter3 != null) {
            intent.putExtra("orderId", StringsKt.u0(queryParameter3).toString());
        }
        String queryParameter4 = uri.getQueryParameter(KEY_ADDRESS_TAG);
        if (queryParameter4 != null) {
            intent.putExtra(KEY_ADDRESS_TAG, StringsKt.u0(queryParameter4).toString());
        }
        String queryParameter5 = uri.getQueryParameter(KEY_ADDRESS_ID);
        if (queryParameter5 != null) {
            intent.putExtra(KEY_ADDRESS_ID, StringsKt.u0(queryParameter5).toString());
        }
        return intent;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        if (activity instanceof DeepLinkActivity) {
            startHomeActivityWithExtras(activity, childIntent.getData());
        } else {
            if (activity.getSupportFragmentManager().isDestroyed()) {
                return;
            }
            EditReceiverDetailsFragment editReceiverDetailsFragment = new EditReceiverDetailsFragment();
            editReceiverDetailsFragment.setArguments(childIntent.getExtras());
            in.swiggy.android.dodineoutwidgets.di.a.M(editReceiverDetailsFragment, activity.getSupportFragmentManager(), "EditReceiverDetailsFragment", false);
        }
    }
}
