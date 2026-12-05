package androidx.localbroadcastmanager.content;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.network.connectionclass.e;
import in.swiggy.android.mndutils.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10898a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i2, Looper looper, Object obj) {
        super(looper);
        this.f10898a = i2;
        this.b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        n[] nVarArr;
        switch (this.f10898a) {
            case 0:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                c cVar = (c) this.b;
                while (true) {
                    synchronized (cVar.b) {
                        try {
                            size = cVar.f10906d.size();
                            if (size <= 0) {
                                return;
                            }
                            nVarArr = new n[size];
                            cVar.f10906d.toArray(nVarArr);
                            cVar.f10906d.clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        n nVar = nVarArr[i2];
                        int size2 = ((ArrayList) nVar.f57224c).size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            b bVar = (b) ((ArrayList) nVar.f57224c).get(i3);
                            if (!bVar.f10901d) {
                                bVar.b.onReceive(cVar.f10904a, (Intent) nVar.b);
                            }
                        }
                    }
                }
                break;
            default:
                if (message.what != 1) {
                    com.google.gson.internal.c.h(message.what, "Unknown what=");
                    return;
                } else {
                    ((e) this.b).a();
                    sendEmptyMessageDelayed(1, 1000L);
                    return;
                }
        }
    }
}
