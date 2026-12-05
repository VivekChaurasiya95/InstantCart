package in.swiggy.android.tejas.feature.home.transformers.config.video;

import android.net.Uri;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.text.x;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String str = (String) obj;
        str.getClass();
        g gVar = g.f31990a;
        String strT = x.t(str, g.e(BusinessLine.Food).toString() + RemoteSettings.FORWARD_SLASH_STRING, "", false);
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("res.cloudinary.com").appendPath("swiggy").appendPath(CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO).appendPath("upload");
        builderAppendPath.getClass();
        return x.t(strT, builderAppendPath.toString() + RemoteSettings.FORWARD_SLASH_STRING, "", false);
    }
}
