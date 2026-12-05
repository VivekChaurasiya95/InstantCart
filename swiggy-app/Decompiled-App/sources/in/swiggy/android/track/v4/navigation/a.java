package in.swiggy.android.track.v4.navigation;

import android.os.Parcelable;
import com.squareup.wire.AnyMessage;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f66849a;

    public a(b bVar) {
        bVar.getClass();
        this.f66849a = bVar;
    }

    public static /* synthetic */ void b(a aVar, String str, AnyMessage anyMessage, int i2) {
        if ((i2 & 2) != 0) {
            anyMessage = null;
        }
        aVar.a(str, anyMessage, null);
    }

    public final void a(String str, AnyMessage anyMessage, Parcelable parcelable) {
        this.f66849a.b(str, anyMessage, parcelable);
    }
}
