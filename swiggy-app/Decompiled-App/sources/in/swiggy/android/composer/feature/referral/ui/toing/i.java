package in.swiggy.android.composer.feature.referral.ui.toing;

import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.RiveEvent;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.referral.j0;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements RiveFileController.RiveEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RiveAnimationView f38647a;
    public final /* synthetic */ h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaReferralData f38648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f38649d;

    public i(RiveAnimationView riveAnimationView, h0 h0Var, MediaReferralData mediaReferralData, Function1 function1) {
        this.f38647a = riveAnimationView;
        this.b = h0Var;
        this.f38648c = mediaReferralData;
        this.f38649d = function1;
    }

    @Override // app.rive.runtime.kotlin.controllers.RiveFileController.RiveEventListener
    public final void notifyEvent(RiveEvent riveEvent) {
        Object next;
        h0 h0Var = this.b;
        j0 j0Var = h0Var.f38229e;
        riveEvent.getClass();
        in.swiggy.android.widget.grid.meals.view.di.a.C(this.f38647a, Intrinsics.e(riveEvent.getName(), "haptic_light") ? Haptic.Weak : Haptic.None);
        l.i(riveEvent.getName(), h0Var.f38228d, j0Var);
        List<ReferralMediaCta> cta = this.f38648c.getCta();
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
                this.f38649d.invoke(value);
                j0Var.invoke("share-ticket");
            }
        }
    }
}
