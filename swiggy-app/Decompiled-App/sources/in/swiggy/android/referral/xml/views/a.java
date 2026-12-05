package in.swiggy.android.referral.xml.views;

import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.RiveEvent;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.referral.j0;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements RiveFileController.RiveEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RiveAnimationView f62716a;
    public final /* synthetic */ h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f62717c;

    public a(RiveAnimationView riveAnimationView, h0 h0Var, Function1 function1) {
        this.f62716a = riveAnimationView;
        this.b = h0Var;
        this.f62717c = function1;
    }

    @Override // app.rive.runtime.kotlin.controllers.RiveFileController.RiveEventListener
    public final void notifyEvent(RiveEvent riveEvent) {
        Haptic haptic;
        Object next;
        h0 h0Var = this.b;
        j0 j0Var = h0Var.f38229e;
        riveEvent.getClass();
        String name = riveEvent.getName();
        if (Intrinsics.e(name, "haptic_heavy")) {
            haptic = Haptic.LongPress;
        } else {
            haptic = Intrinsics.e(name, "haptic_light") ? Haptic.Weak : Haptic.None;
        }
        in.swiggy.android.widget.grid.meals.view.di.a.C(this.f62716a, haptic);
        if (Intrinsics.e(riveEvent.getName(), "create_ticket")) {
            j0Var.invoke("create-ticket");
            h0Var.f38228d.invoke("share-ticket");
        }
        List<ReferralMediaCta> cta = h0Var.b.getCta();
        if (cta != null) {
            Iterator<T> it = cta.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((ReferralMediaCta) next).getKey(), riveEvent.getName()));
            ReferralMediaCta referralMediaCta = (ReferralMediaCta) next;
            if (referralMediaCta != null) {
                if (!Intrinsics.e(referralMediaCta.getType(), FirebaseAnalytics.Event.SHARE)) {
                    h0Var.f38227c.invoke(referralMediaCta);
                    return;
                }
                String value = referralMediaCta.getValue();
                if (value == null) {
                    value = "";
                }
                this.f62717c.invoke(value);
                j0Var.invoke("share-ticket");
            }
        }
    }
}
