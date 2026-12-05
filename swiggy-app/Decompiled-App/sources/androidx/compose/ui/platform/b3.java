package androidx.compose.ui.platform;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class b3 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.b f8004a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(kotlinx.coroutines.channels.b bVar, Handler handler) {
        super(handler);
        this.f8004a = bVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        this.f8004a.g(Unit.f87273a);
    }
}
