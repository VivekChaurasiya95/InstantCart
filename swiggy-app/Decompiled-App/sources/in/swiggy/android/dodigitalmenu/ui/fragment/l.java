package in.swiggy.android.dodigitalmenu.ui.fragment;

import android.os.Bundle;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;

/* JADX INFO: loaded from: classes6.dex */
public final class l {
    public static DoDigitalMenuSearchFragment a(String str) {
        str.getClass();
        DoDigitalMenuSearchFragment doDigitalMenuSearchFragment = new DoDigitalMenuSearchFragment();
        Bundle bundle = new Bundle();
        bundle.putString(CollectionLinkProcessor.THEME, str);
        doDigitalMenuSearchFragment.setArguments(bundle);
        return doDigitalMenuSearchFragment;
    }
}
