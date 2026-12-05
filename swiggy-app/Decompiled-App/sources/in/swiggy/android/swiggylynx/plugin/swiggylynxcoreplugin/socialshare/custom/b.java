package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.net.Uri;
import android.os.Bundle;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static CustomIntentBottomSheetFragment a(Uri uri, String str, String str2, String str3) {
        uri.getClass();
        str3.getClass();
        CustomIntentBottomSheetFragment customIntentBottomSheetFragment = new CustomIntentBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("arg_uri", uri);
        bundle.putString("arg_title", str);
        bundle.putString("arg_message", str2);
        bundle.putString("arg_facebook_app_id", str3);
        bundle.putBoolean(CustomBottomSheetDialogFragment.V, true);
        customIntentBottomSheetFragment.setArguments(bundle);
        return customIntentBottomSheetFragment;
    }
}
