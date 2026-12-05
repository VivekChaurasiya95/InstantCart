package androidx.appcompat.view.menu;

import android.view.ActionProvider;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.c f503a;
    public final ActionProvider b;

    public q(u uVar, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        i.c cVar = this.f503a;
        if (cVar != null) {
            n nVar = ((p) cVar.b).n;
            nVar.f483h = true;
            nVar.q(true);
        }
    }
}
