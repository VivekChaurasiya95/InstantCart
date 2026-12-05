package in.swiggy.android.feature.home.bookinghud;

import android.view.View;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f48994a;
    public final /* synthetic */ CroutonView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f48995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f48996d;

    public d(View view, CroutonView croutonView, String str, Function0 function0) {
        this.f48994a = view;
        this.b = croutonView;
        this.f48995c = str;
        this.f48996d = function0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f48994a.removeOnAttachStateChangeListener(this);
        CroutonView croutonView = this.b;
        Object tag = croutonView.getTag(croutonView.getId());
        String str = this.f48995c;
        if (Intrinsics.e(tag, str)) {
            return;
        }
        croutonView.setTag(croutonView.getId(), str);
        this.f48996d.invoke();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
