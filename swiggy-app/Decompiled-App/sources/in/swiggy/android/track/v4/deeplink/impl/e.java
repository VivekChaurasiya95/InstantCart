package in.swiggy.android.track.v4.deeplink.impl;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.i0;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.squareup.wire.AnyMessage;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.track.v4.fragment.TrackActionsFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TrackActionsFragment f66797e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TrackActionsFragment trackActionsFragment, in.swiggy.android.navigation.a aVar, h hVar, in.swiggy.android.deeplink.c cVar) {
        super(trackActionsFragment, aVar, hVar, cVar);
        trackActionsFragment.getClass();
        aVar.getClass();
        hVar.getClass();
        cVar.getClass();
        this.f66797e = trackActionsFragment;
    }

    @Override // in.swiggy.android.track.v4.deeplink.impl.f
    public final void a(String str, AnyMessage anyMessage, Parcelable parcelable) {
        i0 onBackPressedDispatcher;
        str.getClass();
        if (!Intrinsics.e(Uri.parse(str).getHost(), "closePage")) {
            super.a(str, anyMessage, parcelable);
            return;
        }
        FragmentActivity activity = this.f66797e.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.c();
    }

    @Override // in.swiggy.android.track.v4.deeplink.impl.f
    public final void b(String str) {
        str.getClass();
        if (!StringsKt.K(str, "edit-receiver-details", false)) {
            super.b(str);
            return;
        }
        Uri uri = Uri.parse(str);
        EditReceiverDetailsFragment editReceiverDetailsFragment = new EditReceiverDetailsFragment();
        Bundle bundle = new Bundle();
        String queryParameter = uri.getQueryParameter("name");
        if (queryParameter != null) {
            bundle.putString("name", StringsKt.u0(queryParameter).toString());
        }
        String queryParameter2 = uri.getQueryParameter(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
        if (queryParameter2 != null) {
            bundle.putString(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, StringsKt.u0(queryParameter2).toString());
        }
        String queryParameter3 = uri.getQueryParameter("orderId");
        if (queryParameter3 != null) {
            bundle.putString("orderId", StringsKt.u0(queryParameter3).toString());
        }
        String queryParameter4 = uri.getQueryParameter(EditReceiverDetailsProcessor.KEY_ADDRESS_TAG);
        if (queryParameter4 != null) {
            bundle.putString(EditReceiverDetailsProcessor.KEY_ADDRESS_TAG, StringsKt.u0(queryParameter4).toString());
        }
        String queryParameter5 = uri.getQueryParameter(EditReceiverDetailsProcessor.KEY_ADDRESS_ID);
        if (queryParameter5 != null) {
            bundle.putString(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, StringsKt.u0(queryParameter5).toString());
        }
        bundle.putString("screen_name", "order_info_and_instructions");
        editReceiverDetailsFragment.setArguments(bundle);
        FragmentActivity activity = this.f66797e.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || appCompatActivity.getSupportFragmentManager().isDestroyed()) {
            return;
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(editReceiverDetailsFragment, appCompatActivity.getSupportFragmentManager(), "EditReceiverDetailsFragment", false);
    }
}
