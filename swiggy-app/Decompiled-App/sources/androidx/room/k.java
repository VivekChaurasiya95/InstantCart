package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends RemoteCallbackList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f11825a;

    public k(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f11825a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        ((f) iInterface).getClass();
        obj.getClass();
        this.f11825a.b.remove((Integer) obj);
    }
}
