package androidx.compose.ui.text.font;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.coroutines.a implements kotlinx.coroutines.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8443a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(kotlin.coroutines.h hVar, int i2) {
        super(hVar);
        this.f8443a = i2;
    }

    @Override // kotlinx.coroutines.b0
    public final void I(Throwable th, CoroutineContext coroutineContext) {
        String name;
        switch (this.f8443a) {
            case 0:
                break;
            case 1:
                in.swiggy.android.commons.utils.w.l("HomeActivity", th);
                break;
            case 2:
                in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
                if (in.swiggy.android.commons.utils.e.class.isAnonymousClass()) {
                    name = in.swiggy.android.commons.utils.e.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = in.swiggy.android.commons.utils.e.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, th);
                break;
            case 3:
                in.swiggy.android.commons.utils.w.l("ChatBubbleManager", th);
                break;
            case 4:
                in.swiggy.android.commons.utils.w.l(in.swiggy.android.feature.ozone.c.f49682j, th);
                break;
            case 5:
                in.swiggy.android.commons.utils.w.l("UrlPreheatingManager", th);
                break;
            case 6:
                String message = th.getMessage();
                if (message == null) {
                    message = "null message";
                }
                in.swiggy.android.commons.utils.w.e("IM_CART", message);
                break;
            default:
                in.swiggy.android.commons.utils.w.l("HudDebugTracking", th);
                break;
        }
    }

    private final void U(Throwable th, CoroutineContext coroutineContext) {
    }
}
