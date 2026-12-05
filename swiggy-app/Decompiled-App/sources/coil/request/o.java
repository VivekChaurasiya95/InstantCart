package coil.request;

import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import in.swiggy.android.feature.homevideopopup.ui.RoundCornerProgressBarView;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f13376a;

    public o(coil3.network.k kVar) {
        Map map = kVar.f13737a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), CollectionsKt.G0((Collection) entry.getValue()));
        }
        this.f13376a = linkedHashMap;
    }

    public void a(String str) {
        String lowerCase = "Cache-Control".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        this.f13376a.put(lowerCase, a0.l(str));
    }

    public void b(int i2, int i3, String str, boolean z) {
        RoundCornerProgressBarView roundCornerProgressBarView = (RoundCornerProgressBarView) this.f13376a.get(str);
        if (roundCornerProgressBarView != null) {
            roundCornerProgressBarView.setMax(i3);
            if (!z) {
                roundCornerProgressBarView.setProgress(i2);
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(roundCornerProgressBarView, "progress", roundCornerProgressBarView.getProgress(), i2);
            objectAnimatorOfFloat.getClass();
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat.start();
        }
    }

    public o(int i2) {
        switch (i2) {
            case 2:
                this.f13376a = new LinkedHashMap();
                break;
            default:
                this.f13376a = new LinkedHashMap();
                break;
        }
    }

    public o(q qVar) {
        this.f13376a = p0.s(qVar.f13378a);
    }
}
