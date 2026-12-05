package in.swiggy.android.feature.chatbubble;

import android.app.Service;
import in.swiggy.android.feature.chatbubble.v2.FloatingBubbleServiceV2;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.foodcartcommons.services.c {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Service f47859c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Service service, int i2) {
        super(11);
        this.b = i2;
        this.f47859c = service;
    }

    public final void l0() {
        int i2 = this.b;
        Service service = this.f47859c;
        switch (i2) {
            case 0:
                ((FloatingBubbleService) service).stopSelf();
                in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m = true;
                break;
            default:
                ((FloatingBubbleServiceV2) service).stopSelf();
                in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m = true;
                break;
        }
    }
}
