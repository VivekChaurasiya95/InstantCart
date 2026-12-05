package coil3.map;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import coil3.request.l;
import coil3.t;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import okio.e0;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13681a;

    public final t a(Object obj, l lVar) {
        switch (this.f13681a) {
            case 0:
                return coil3.l.e(((Uri) obj).toString());
            case 1:
                return coil3.l.a(((File) obj).getPath());
            case 2:
                return coil3.l.a(((e0) obj).f88826a.u());
            case 3:
                int iIntValue = ((Number) obj).intValue();
                Context context = lVar.f13830a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) != null) {
                        return coil3.l.e("android.resource://" + context.getPackageName() + RemoteSettings.FORWARD_SLASH_STRING + iIntValue);
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            default:
                return coil3.l.e((String) obj);
        }
    }
}
